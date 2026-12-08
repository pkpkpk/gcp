(ns gcp.global.anonymize
  "Schema-aware allowlist EDN anonymizer for producing safe, diagnostically equivalent
   bug reports, schema-drift issues, and dwim rendering feedback without leaking user data."
  (:require
    [clojure.string :as string]
    [malli.core :as m])
  (:import
    (clojure.lang BigInt ExceptionInfo LazySeq Ratio)
    (java.math BigDecimal BigInteger)
    (java.time Duration Instant LocalDate LocalDateTime LocalTime OffsetDateTime ZoneOffset)
    (java.util Date IdentityHashMap UUID)
    (org.threeten.extra PeriodDuration)))

(defn- default-mopts
  []
  (if-let [f (requiring-resolve 'gcp.global/mopts)]
    (f)
    {}))

(defn- resolve-schema
  [schema opts]
  (cond
    (nil? schema) nil
    (m/schema? schema) schema
    :else (try
            (m/schema schema opts)
            (catch Throwable _ nil))))

(defn- deref-schema
  "Safely unwraps :malli.core/schema and :ref wrappers with cycle detection."
  ([schema opts]
   (deref-schema schema opts #{}))
  ([schema opts seen]
   (loop [cur  (resolve-schema schema opts)
          seen seen]
     (if-not cur
       nil
       (let [t (m/type cur)]
         (if (contains? #{:ref :malli.core/schema} t)
           (let [form (m/form cur)]
             (if (contains? seen form)
               cur
               (let [nxt (try (m/deref cur) (catch Throwable _ nil))]
                 (if (or (nil? nxt) (= nxt cur))
                   cur
                   (recur (resolve-schema nxt opts) (conj seen form))))))
           cur))))))

(defn- effective-props
  [schema opts]
  (when-let [s (resolve-schema schema opts)]
    (let [direct (m/properties s)
          derefed (deref-schema s opts)]
      (merge (when derefed (m/properties derefed))
             direct))))

(defn- allowed-map-keys
  "Collects all public map keys declared in a schema (including across :or/:orn/:maybe/:and)."
  [schema opts]
  (loop [stack [(resolve-schema schema opts)]
         seen  #{}
         acc   #{}]
    (if-let [cur (peek stack)]
      (let [stack (pop stack)
            form  (try (m/form cur) (catch Throwable _ nil))]
        (if (or (nil? cur) (contains? seen form))
          (recur stack seen acc)
          (let [seen    (conj seen form)
                unwrapped (deref-schema cur opts)]
            (case (some-> unwrapped m/type)
              :map
              (let [ks (keep first (m/children unwrapped))]
                (recur stack seen (into acc ks)))

              (:maybe :and :or :alt :cat)
              (recur (into stack (m/children unwrapped)) seen acc)

              (:orn :altn :catn)
              (recur (into stack (map #(nth % 2) (m/children unwrapped))) seen acc)

              (recur stack seen acc)))))
      acc)))

(defn- next-id!
  [ctx]
  (let [n (swap! (:counter ctx) inc)]
    n))

(defn- pad-string
  [base target-len ch]
  (let [n (count base)]
    (cond
      (= n target-len) base
      (> n target-len) (subs base 0 target-len)
      :else (str base (apply str (repeat (- target-len n) ch))))))

(defn- safe-string-for-schema
  [v props pattern opts schema ctx]
  (let [n       (next-id! ctx)
        min-len (:min props)
        max-len (:max props)
        valid?  (when schema
                  (try (m/validate schema v opts) (catch Throwable _ false)))
        orig-len (count v)]
    (cond
      pattern
      (let [re-pat (re-pattern (str pattern))]
        (if valid?
          (or (first (filter #(re-find re-pat %)
                             [(str "str-" n)
                              (str "a" n)
                              "abc"
                              "0"
                              "2020-01-01"
                              "projects/p/topics/t"
                              "projects/p/subscriptions/s"]))
              ;; Fallback that never echoes original characters if pattern is unusual.
              "str")
          "!invalid-re!"))

      ;; Explicit violation preservation for length constraints
      (and (some? min-len) (< orig-len min-len))
      (if (zero? orig-len)
        ""
        (apply str (repeat (min orig-len (max 0 (dec min-len))) \a)))

      (and (some? max-len) (> orig-len max-len))
      (apply str (repeat (inc max-len) \a))

      (zero? orig-len)
      (if (and min-len (pos? min-len))
        ""
        "")

      :else
      (let [base (str "str-" n)]
        (cond
          (and min-len max-len)
          (pad-string base (min max-len (max min-len (count base))) \a)

          min-len
          (if (< (count base) min-len)
            (pad-string base min-len \a)
            base)

          max-len
          (if (> (count base) max-len)
            (subs base 0 max-len)
            base)

          :else
          base)))))

(defn- coerce-number-class
  [orig n]
  (cond
    (instance? Long orig) (long n)
    (instance? Integer orig) (int n)
    (instance? Short orig) (short n)
    (instance? Byte orig) (byte n)
    (instance? Double orig) (double n)
    (instance? Float orig) (float n)
    (instance? BigDecimal orig) (bigdec n)
    (instance? BigInteger orig) (biginteger (long n))
    (instance? BigInt orig) (bigint (long n))
    (instance? Ratio orig) (/ (long n) 2)
    :else n))

(defn- safe-number-for-schema
  [v props schema opts]
  (let [min-v (:min props)
        max-v (:max props)
        float? (or (instance? Double v)
                   (instance? Float v)
                   (instance? BigDecimal v)
                   (instance? Ratio v))]
    (cond
      (and (some? min-v) (< v min-v))
      (coerce-number-class v (if float? (- (double min-v) 1.0) (dec (long min-v))))

      (and (some? max-v) (> v max-v))
      (coerce-number-class v (if float? (+ (double max-v) 1.0) (inc (long max-v))))

      :else
      (let [base (cond
                   (and (some? min-v) (some? max-v))
                   (if (<= min-v 1 max-v) 1 min-v)

                   (some? min-v)
                   (max min-v 1)

                   (some? max-v)
                   (min max-v 1)

                   (neg? v) -1
                   (zero? v) 0
                   :else 1)]
        (coerce-number-class v base)))))

(defn- anonymize-generic-scalar
  [v path ctx]
  (cond
    (nil? v) nil
    (boolean? v) v
    (string? v) (if (empty? v) "" (str "str-" (next-id! ctx)))
    (number? v) (coerce-number-class v (cond (neg? v) -1 (zero? v) 0 :else 1))
    (keyword? v) (let [n (next-id! ctx)]
                   (if (namespace v)
                     (keyword (str "ns-" n) (str "kw-" n))
                     (keyword (str "kw-" n))))
    (symbol? v) (let [n (next-id! ctx)]
                  (if (namespace v)
                    (symbol (str "ns-" n) (str "sym-" n))
                    (symbol (str "sym-" n))))
    (char? v) \a
    (uuid? v) (UUID. 0 0)
    (bytes? v) (byte-array (min 1 (alength ^bytes v)))
    (inst? v) (if (instance? Date v) (Date. 0) Instant/EPOCH)
    (instance? LocalDate v) (LocalDate/of 2020 1 1)
    (instance? LocalTime v) (LocalTime/of 0 0)
    (instance? LocalDateTime v) (LocalDateTime/of 2020 1 1 0 0)
    (instance? OffsetDateTime v) (OffsetDateTime/of 2020 1 1 0 0 0 0 ZoneOffset/UTC)
    (instance? Duration v) Duration/ZERO
    (instance? PeriodDuration v) PeriodDuration/ZERO
    :else
    (do
      (swap! (:java-instance-paths ctx) conj path)
      (tagged-literal 'gcp/instance (.getName (class v))))))

(declare anonymize-node)

(defn- best-or-branch
  [schema v opts]
  (let [children (case (m/type schema)
                   (:or :alt) (m/children schema)
                   (:orn :altn) (map #(nth % 2) (m/children schema)))]
    (or (some (fn [branch]
                (when (try (m/validate branch v opts) (catch Throwable _ false))
                  branch))
              children)
        (when (map? v)
          (let [v-keys (set (keys v))
                scored (keep (fn [branch]
                               (let [aks (allowed-map-keys branch opts)
                                     hit (count (filter aks v-keys))]
                                 (when (pos? hit)
                                   [hit branch])))
                             children)]
            (when (seq scored)
              (second (apply max-key first scored)))))
        (some (fn [branch]
                (let [btype (some-> (deref-schema branch opts) m/type)]
                  (cond
                    (and (map? v) (contains? #{:map :map-of} btype)) branch
                    (and (vector? v) (contains? #{:vector :tuple :sequential :seqable} btype)) branch
                    (and (set? v) (= :set btype)) branch
                    (and (sequential? v) (contains? #{:sequential :seqable :vector} btype)) branch
                    (and (string? v) (contains? #{:string :re :enum :=} btype)) branch
                    (and (int? v) (= :int btype)) branch
                    (and (number? v) (contains? #{:double :float :int :number} btype)) branch
                    :else nil)))
              children)
        (first children))))

(defn- pick-and-structural-child
  [schema v opts]
  (let [children (m/children schema)]
    (or (some (fn [child]
                (let [ctype (some-> (deref-schema child opts) m/type)]
                  (when (contains? #{:map :map-of :vector :sequential :seqable :set :tuple :or :orn :maybe} ctype)
                    child)))
              children)
        (first children))))

(defn- anonymize-map-generic
  [m path known-entries map-of-key-schema map-of-val-schema ctx]
  (let [max-entries (:max-map-entries ctx)
        entries     (cond->> (seq m)
                             max-entries (take max-entries))]
    (into {}
          (map (fn [[k v]]
                 (if-let [entry-schema (get known-entries k)]
                   [k (anonymize-node entry-schema v (conj path k) ctx)]
                   (let [anon-k (if map-of-key-schema
                                  (anonymize-node map-of-key-schema k (conj path [:key k]) ctx)
                                  (let [n (next-id! ctx)]
                                    (cond
                                      (keyword? k) (keyword (str "extra-key-" n))
                                      (string? k) (str "extra-key-" n)
                                      (symbol? k) (symbol (str "extra-key-" n))
                                      :else n)))
                         val-schema map-of-val-schema
                         anon-v (anonymize-node val-schema v (conj path anon-k) ctx)]
                     [anon-k anon-v]))))
          entries)))

(defn- wrap-same-coll
  [orig items]
  (cond
    (vector? orig) (vec items)
    (set? orig) (set items)
    (seq? orig) (apply list items)
    :else (vec items)))

(defn- anonymize-untyped-container
  [v path ctx]
  (cond
    (map? v)
    (anonymize-map-generic v path {} nil nil ctx)

    (or (vector? v) (set? v) (sequential? v))
    (let [max-items (:max-coll-items ctx)
          limited   (cond->> v max-items (take max-items))]
      (wrap-same-coll v
                      (map-indexed
                        (fn [idx elem]
                          (anonymize-node nil elem (conj path idx) ctx))
                        limited)))

    :else
    (anonymize-generic-scalar v path ctx)))

(defn- anonymize-node
  [schema v path ctx]
  (let [^IdentityHashMap seen-vals (:seen-values ctx)
        opts  (:mopts ctx)
        unwrapped (deref-schema schema opts)]
    (cond
      (nil? v) nil
      (boolean? v) v

      (and (instance? LazySeq v) (not (realized? ^LazySeq v)))
      (tagged-literal 'gcp/unrealized-lazy-seq nil)

      (and (or (map? v) (vector? v) (set? v) (sequential? v))
           (.containsKey seen-vals v))
      (tagged-literal 'gcp/cycle nil)

      :else
      (let [track? (or (map? v) (vector? v) (set? v) (sequential? v))]
        (when track? (.put seen-vals v true))
        (try
          (if-not unwrapped
            (anonymize-untyped-container v path ctx)
            (let [stype (m/type unwrapped)
                  props (effective-props schema opts)]
              (case stype
                (:or :orn :alt :altn)
                (let [branch (best-or-branch unwrapped v opts)]
                  (if (map? v)
                    ;; Preserve keys recognized by any map branch of the union
                    (let [all-keys (reduce (fn [acc s]
                                             (let [u (deref-schema s opts)]
                                               (if (= :map (some-> u m/type))
                                                 (into acc (map (fn [[k _ child]] [k child]) (m/children u)))
                                                 acc)))
                                           {}
                                           (case stype
                                             (:or :alt) (m/children unwrapped)
                                             (:orn :altn) (map #(nth % 2) (m/children unwrapped))))
                          branch-unwrapped (deref-schema branch opts)]
                      (if (= :map (some-> branch-unwrapped m/type))
                        (anonymize-node branch-unwrapped v path ctx)
                        (anonymize-map-generic v path all-keys nil nil ctx)))
                    (anonymize-node branch v path ctx)))

                :and
                (let [chosen (pick-and-structural-child unwrapped v opts)]
                  (anonymize-node chosen v path ctx))

                :maybe
                (anonymize-node (first (m/children unwrapped)) v path ctx)

                :enum
                (let [allowed (set (m/children unwrapped))]
                  (if (contains? allowed v)
                    v
                    (anonymize-generic-scalar v path ctx)))

                :=
                (let [expected (first (m/children unwrapped))]
                  (if (= v expected)
                    v
                    (anonymize-generic-scalar v path ctx)))

                :map
                (if (map? v)
                  (let [known-entries (into {} (map (fn [[k _ child]] [k child])) (m/children unwrapped))]
                    (anonymize-map-generic v path known-entries nil nil ctx))
                  (anonymize-untyped-container v path ctx))

                :map-of
                (if (map? v)
                  (let [[k-schema v-schema] (m/children unwrapped)]
                    (anonymize-map-generic v path {} k-schema v-schema ctx))
                  (anonymize-untyped-container v path ctx))

                (:vector :sequential :seqable :set)
                (if (or (vector? v) (set? v) (sequential? v))
                  (let [elem-schema (first (m/children unwrapped))
                        max-items   (:max-coll-items ctx)
                        limited     (cond->> v max-items (take max-items))]
                    (wrap-same-coll v
                                    (map-indexed
                                      (fn [idx elem]
                                        (anonymize-node elem-schema elem (conj path idx) ctx))
                                      limited)))
                  (anonymize-untyped-container v path ctx))

                :tuple
                (if (or (vector? v) (sequential? v))
                  (let [elem-schemas (vec (m/children unwrapped))]
                    (wrap-same-coll v
                                    (map-indexed
                                      (fn [idx elem]
                                        (anonymize-node (nth elem-schemas idx nil) elem (conj path idx) ctx))
                                      v)))
                  (anonymize-untyped-container v path ctx))

                :string
                (if (string? v)
                  (safe-string-for-schema v props nil opts schema ctx)
                  (anonymize-untyped-container v path ctx))

                :re
                (if (string? v)
                  (safe-string-for-schema v props (first (m/children unwrapped)) opts schema ctx)
                  (anonymize-untyped-container v path ctx))

                (:int :double :float :number)
                (if (number? v)
                  (safe-number-for-schema v props schema opts)
                  (anonymize-untyped-container v path ctx))

                (:boolean :nil :keyword :symbol :any)
                (if (contains? #{:boolean :nil} stype)
                  (if (or (boolean? v) (nil? v))
                    v
                    (anonymize-untyped-container v path ctx))
                  (anonymize-untyped-container v path ctx))

                ;; Predicates (:fn, symbol predicates like string?, int?, uuid?, etc.)
                (if (and (string? v) (some? (:min props)))
                  (safe-string-for-schema v props nil opts schema ctx)
                  (anonymize-untyped-container v path ctx)))))
          (finally
            (when track? (.remove seen-vals v))))))))

(defn anonymize
  "Anonymizes a Clojure value against a Malli schema using a strict allowlist:
   only container structure, nil/booleans, schema-declared :map keys, :enum/:=
   constants, and Java class names (never .toString()) are preserved."
  ([schema value]
   (anonymize schema value nil))
  ([schema value {:keys [mopts max-coll-items max-map-entries]
                  :or   {max-coll-items  20
                         max-map-entries 50}}]
   (let [opts    (or mopts (default-mopts))
         compiled (resolve-schema schema opts)
         ctx     {:mopts               opts
                  :counter             (atom 0)
                  :java-instance-paths (atom #{})
                  :seen-values         (IdentityHashMap.)
                  :max-coll-items      max-coll-items
                  :max-map-entries     max-map-entries}
         anon    (anonymize-node compiled value [] ctx)]
     {:value               anon
      :java-instance-paths @(:java-instance-paths ctx)})))

(defn anonymize-value
  "Convenience helper returning just the anonymized value."
  ([schema value]
   (:value (anonymize schema value)))
  ([schema value opts]
   (:value (anonymize schema value opts))))

(defn- error-path-prefixes
  [errors]
  (into #{}
        (mapcat (fn [{:keys [in]}]
                  (for [i (range 1 (inc (count in)))]
                    (subvec in 0 i))))
        errors))

(defn- prune-for-errors
  "Prunes large valid subtrees while keeping failing :in paths, required map keys,
   and literal (:enum/:=) discriminator keys so reports stay small and repro-faithful."
  ([value schema errors opts]
   (prune-for-errors value schema (error-path-prefixes errors) [] opts #{}))
  ([value schema prefixes path opts seen-schemas]
   (let [unwrapped (deref-schema schema opts seen-schemas)
         stype     (some-> unwrapped m/type)]
     (cond
       (and (instance? LazySeq value) (not (realized? ^LazySeq value)))
       value

       (map? value)
       (let [branch    (if (and unwrapped (contains? #{:or :orn :alt :altn} stype))
                         (deref-schema (best-or-branch unwrapped value opts) opts seen-schemas)
                         unwrapped)
             entries   (if (= :map (some-> branch m/type))
                         (into {} (map (fn [[k kprops child]] [k {:props kprops :schema child}])) (m/children branch))
                         {})
             keep-key? (fn [k]
                         (let [sub-path (conj path k)
                               entry    (get entries k)
                               cschema  (:schema entry)
                               cu       (deref-schema cschema opts seen-schemas)
                               ctype    (some-> cu m/type)]
                           (or (contains? prefixes sub-path)
                               (and entry (not (:optional (:props entry))))
                               (contains? #{:enum :=} ctype))))
             kept      (reduce-kv
                         (fn [acc k v]
                           (if (keep-key? k)
                             (assoc acc k (prune-for-errors v
                                                            (get-in entries [k :schema])
                                                            prefixes
                                                            (conj path k)
                                                            opts
                                                            seen-schemas))
                             acc))
                         {}
                         value)]
         (if (empty? kept)
           (into {} (take 3 value))
           kept))

       (or (vector? value) (sequential? value))
       (let [elem-schema (when (contains? #{:vector :sequential :seqable} stype)
                           (first (m/children unwrapped)))
             indexed     (map-indexed vector value)
             kept        (keep (fn [[idx elem]]
                                 (when (or (< idx 2) (contains? prefixes (conj path idx)))
                                   (let [es (if (= :tuple stype)
                                              (nth (vec (m/children unwrapped)) idx nil)
                                              elem-schema)]
                                     (prune-for-errors elem es prefixes (conj path idx) opts seen-schemas))))
                               indexed)]
         (if (vector? value) (vec kept) (vec kept)))

       :else
       value))))

(defn- bounded-pr-str
  [v max-chars]
  (let [s (pr-str v)]
    (if (<= (count s) max-chars)
      s
      (str (subs s 0 (max 0 (- max-chars 3))) "..."))))

(defn- comparable-errors
  [explanation java-instance-paths]
  (->> (:errors explanation)
       (remove (fn [{:keys [in]}]
                 (contains? java-instance-paths in)))
       (mapv (fn [{:keys [in type]}]
               {:in-depth (count in)
                :type     type}))
       (sort-by (juxt :in-depth (comp pr-str :type)))
       vec))

(defn anonymize-for-report
  "Prunes large valid branches around failing paths, anonymizes the value,
   re-validates the anonymized value against the schema, and verifies error equivalence.
   All error diagnostics returned are computed strictly from the anonymized value."
  ([schema value explanation]
   (anonymize-for-report schema value explanation nil))
  ([schema value explanation {:keys [mopts max-edn-chars max-coll-items max-map-entries]
                              :or   {max-edn-chars   1500
                                     max-coll-items  10
                                     max-map-entries 20}}]
   (let [opts          (or mopts (default-mopts))
         compiled      (resolve-schema schema opts)
         pruned        (if (seq (:errors explanation))
                         (prune-for-errors value compiled (:errors explanation) opts)
                         value)
         {:keys [value java-instance-paths]}
         (anonymize compiled pruned {:mopts           opts
                                     :max-coll-items  max-coll-items
                                     :max-map-entries max-map-entries})
         anon-exp      (when compiled
                         (try (m/explain compiled value opts) (catch Throwable _ nil)))
         orig-sig      (comparable-errors explanation #{})
         anon-sig      (comparable-errors anon-exp java-instance-paths)
         equiv?        (and (some? anon-exp) (= orig-sig anon-sig))
         edn-str       (bounded-pr-str value max-edn-chars)]
     (cond-> {:anonymized-value      value
              :anonymized-edn        edn-str
              :equivalence-verified? (boolean equiv?)}
             (some? anon-exp) (assoc :anon-explanation anon-exp)
             (seq java-instance-paths) (assoc :java-instance-paths java-instance-paths)))))
