(ns gcp.dwim
  "DWIM dispatch with abstract error models and pluggable formatters."
  (:require [clojure.string :as string]
            [gcp.global :as g]
            [malli.core :as m])
  (:import (java.io StringWriter Writer)
           (java.util IdentityHashMap)))

(def ^:dynamic *safe-str-max-chars* 180)
(def ^:dynamic *safe-str-print-length* 12)
(def ^:dynamic *safe-str-print-level* 4)
(def ^:dynamic *safe-str-segment-limit* 16)

(defn- truncate
  [x]
  (cond
    (string? x)
    (if (> (count x) *safe-str-segment-limit*)
      (str (subs x 0 *safe-str-segment-limit*) "…")
      x)

    (bytes? x)
    (let [n (alength ^bytes x)]
      (if (> n *safe-str-segment-limit*)
        (str "#bytes[" n "]("
             (subs (String. ^bytes x "UTF-8") 0 *safe-str-segment-limit*)
             "…)")
        (str "#bytes[" n "]")))

    :else
    x))

(defn safe-str
  "Bounded, cycle-aware printer. Never fully realizes lazy sequences."
  [x]
  (let [writer (StringWriter.)
        seen   (IdentityHashMap.)]
    (binding [*out*          writer
              *print-length* *safe-str-print-length*
              *print-level*  *safe-str-print-level*]
      (letfn [(print-bounded [x level]
                (cond
                  ;; Reference types get cycle detection.
                  (and (instance? Object x)
                       (not (keyword? x))
                       (not (number? x))
                       (not (string? x))
                       (not (char? x))
                       (not (boolean? x))
                       (not (nil? x)))
                  (if (.containsKey seen x)
                    (print "#ref")
                    (do
                      (.put seen x true)
                      (try
                        (print-truncated x level)
                        (finally
                          (.remove seen x)))))

                  :else
                  (print-truncated x level)))

              (print-truncated [x level]
                (if (>= level *safe-str-print-level*)
                  (print "#")
                  (let [x' (truncate x)]
                    (cond
                      (or (nil? x')
                          (boolean? x')
                          (char? x')
                          (keyword? x')
                          (symbol? x')
                          (number? x')
                          (string? x'))
                      (pr x')

                      (map? x')
                      (let [s (seq x')]
                        (print "{")
                        (when s
                          (loop [xs s
                                 i  0]
                            (when (pos? i)
                              (print ", "))
                            (let [[k v] (first xs)]
                              (print-bounded k (inc level))
                              (print " ")
                              (print-bounded v (inc level)))
                            (let [n (next xs)]
                              (if (and n
                                       (< (inc i) *safe-str-print-length*))
                                (recur n (inc i))
                                (when n
                                  (print ", …"))))))
                        (print "}"))

                      ;; Lists / lazy seqs.
                      (seq? x')
                      (let [s (seq x')]
                        (print "(")
                        (when s
                          (loop [xs s
                                 i  0]
                            (when (pos? i)
                              (print " "))
                            (print-bounded (first xs) (inc level))
                            (let [n (next xs)]
                              (if (and n
                                       (< (inc i) *safe-str-print-length*))
                                (recur n (inc i))
                                (when n
                                  (print " …"))))))
                        (print ")"))

                      ;; Vectors, sets, and other seqables.
                      (seqable? x')
                      (let [s (seq x')]
                        (print "[")
                        (when s
                          (loop [xs s
                                 i  0]
                            (when (pos? i)
                              (print " "))
                            (print-bounded (first xs) (inc level))
                            (let [n (next xs)]
                              (if (and n
                                       (< (inc i) *safe-str-print-length*))
                                (recur n (inc i))
                                (when n
                                  (print " …"))))))
                        (print "]"))

                      :else
                      (print "#<" (.getName (class x')) ">")))))]
        (print-bounded x 0)
        (flush)
        (let [s (.toString writer)]
          (if (> (count s) *safe-str-max-chars*)
            (str (subs s 0 *safe-str-max-chars*) "…")
            s))))))

(defn gcp-schema-ref? [k]
  (and (keyword? k)
       (namespace k)
       (string/starts-with? (namespace k) "gcp")))

(defn- extract-parse-values [parsed]
  (cond
    (and (map? parsed) (:value parsed) (:key parsed))
    (extract-parse-values (:value parsed))

    (and (map? parsed) (:values parsed))
    (:values parsed)

    (map? parsed)
    parsed

    :else parsed))

(defn compile-arity-schemas [edn-map]
  (into {} (map (fn [[arity edn]] [arity (g/schema edn)])) edn-map))

(defn- extract-branch-params
  "Extract named argument branches from a Malli schema expressed as EDN.

   Walks `:altn` alternatives and extracts each branch's `:catn` parameters,
   preserving the alternative's name in namespaced keys.

   Returns a sequence of maps with the shape:
     [{:branch/name :branch-name
       :branch/params [[:arg-name arg-schema] ...]}
      ...]

   For example:
     [:altn
      [:query-namedParams
       [:catn [:query :string]
        [:namedParameters NamedParameters]]]]

   Returns:
     [{:branch/name :query-namedParams
       :branch/params [[:query :string]
                       [:namedParameters NamedParameters]]}]"
  [edn]
  (letfn [(walk [x]
            (cond
              (and (vector? x) (= :altn (first x)))
              (mapcat (fn [child]
                        (if (and (vector? child)
                                 (keyword? (first child))
                                 (= 2 (count child)))
                          (let [name (first child)
                                branches (walk (second child))]
                            (map #(assoc % :branch/name name) branches))
                          (walk child)))
                      (rest x))

              (and (vector? x) (= :catn (first x)))
              [{:branch/params (vec (rest x))}]

              :else
              []))]
    (walk edn)))

(defn- flatten-or-schema
  [schema]
  (if (and (vector? schema)
           (= :or (first schema)))
    (mapcat flatten-or-schema (rest schema))
    [schema]))

(defn- reduce-or-schema [schema]
  (if (and (vector? schema)
           (= :or (first schema)))
    (into [:or]
        (mapcat (fn [schema]
                    (let [reduced (reduce-or-schema schema)]
                      (if (and (vector? reduced)
                               (= :or (first reduced)))
                        (rest reduced)
                        [reduced])))
                  (rest schema)))
    schema))

(defn- normalize-position-schema
  [schemas]
  (let [schemas (->> schemas
                     (mapcat flatten-or-schema)
                     distinct
                     vec)]
    (if (= 1 (count schemas))
      (first schemas)
      (into [:or] schemas))))

(defn branch-error
  [{:keys [arities compiled-arities argv facade] :as call}]
  (let [arity             (count argv)
        schema            (get compiled-arities arity)
        {:keys [errors] :as explanation} (g/explain schema argv)
        arity-schema      (get arities arity)
        branches          (extract-branch-params arity-schema)
        branch-mismatches (mapv
                            (fn [branch]
                              (let [branch-schema (into [:catn] (:branch/params branch))
                                    errors        (:errors (g/explain branch-schema argv))
                                    mismatches    (->> (range arity)
                                                       (keep (fn [i]
                                                               (let [schema (second (nth (:branch/params branch) i))
                                                                     value  (nth argv i)]
                                                                 (when-not (g/valid? schema value)
                                                                   {:index    i
                                                                    :value    (safe-str value)
                                                                    :expected schema}))))
                                                       vec)
                                    valid?        (g/valid? branch-schema argv)]
                                {:branch/name (:branch/name branch)
                                 :branch/valid? valid?
                                 :branch/errors errors
                                 :branch/mismatches mismatches}))
                            branches)
        closest           (let [invalid-branches (remove :branch/valid? branch-mismatches)
                                min-mismatches   (some->> invalid-branches
                                                          (map #(count (:branch/mismatches %)))
                                                          seq
                                                          (apply min))]
                            (filter #(= min-mismatches
                                        (count (:branch/mismatches %)))
                                    invalid-branches))
        mismatches        (->> closest
                               (mapcat :branch/mismatches)
                               (group-by :index)
                               (sort-by key)
                               (mapv
                                 (fn [[index entries]]
                                   (let [expected (normalize-position-schema
                                                    (map :expected entries))]
                                     {:index    index
                                      :value    (:value (first entries))
                                      :expected (reduce-or-schema
                                                  (if (and (vector? expected)
                                                           (= :or (first expected)))
                                                    expected
                                                    [:or expected]))}))))
        _                 (when-not (seq mismatches)
                            (throw (ex-info "Failed to derive argument mismatches from invalid DWIM arguments"
                                            {:arity             arity
                                             :argv              (safe-str argv)
                                             :arity-schema      arity-schema
                                             :branches          branches
                                             :branch-mismatches branch-mismatches
                                             :explanation       explanation
                                             :compiled-schema   schema})))]
    (assoc call
      ::type ::branch-error
      :arity arity
      :argv (:value explanation)
      :mismatches mismatches
      :branch-errors (mapv #(select-keys % [:branch/name
                                            :branch/valid?
                                            :branch/errors
                                            :branch/mismatches])
                                   branch-mismatches))))

(defn- format-mismatch
  [{:keys [index value expected]}]
  (let [expected (if (sequential? expected) expected [expected])]
    (str "  arg " index "\n"
         "    expected: "
         (if (= 1 (count expected))
           (pr-str (first expected))
           (if (and (= 2 (count expected))
                    (#{:and :or} (first expected)))
             (pr-str (second expected))
             (pr-str expected)))
         \newline
         "    actual: " value)))

(defn format-branch-error-message
  [{:keys [facade arity mismatches branch-errors]}]
  (let [args       (mapv #(str "<arg" % ">") (range arity))
        invocation (str "(" facade
                        (when (seq args)
                          (str " " (string/join " " args)))
                        ")")
        start      (count (str "(" facade " "))
        positions  (reductions + start (map #(inc (count %)) (butlast args)))
        bad-args   (set (map :index mismatches))
        markers    (loop [positions positions
                          index     0
                          column    0
                          out       ""]
                     (if-let [position (first positions)]
                       (recur (next positions)
                              (inc index)
                              (inc position)
                              (str out
                                   (apply str
                                          (repeat (- position column) " "))
                                   (if (bad-args index) "✗" "✓")))
                       out))
        branches (when (seq branch-errors)
                   (string/join
                     "\n\n"
                     (map (fn [{:branch/keys [name valid? mismatches]}]
                            (str "  " name
                                 (when valid? " (valid)")
                                 (when (seq mismatches)
                                   (str "\n"
                                        (string/join
                                          "\n"
                                          (map #(str "    " (format-mismatch %))
                                               mismatches))))))
                          branch-errors)))]
    (str "Invalid arguments to " facade " for arity " arity "."
         "\n\n"
         invocation "\n"
         markers
         (when (seq mismatches)
           (str "\n\n"
                (string/join "\n" (map format-mismatch mismatches))))
         (when branches
           (str "\n\nCandidate branches:\n" branches))
         "\n\nMore Info:\n"
         "  (clojure.repl/doc " facade ")")))

(defn- format-arity-error-message
  "the user called with an unsupported argument count"
  [call]
  (str (:facade call) " accepts arities "
       (string/join ", " (:supported-arities call))
       ", got " (:arity call) ".\n\n"
       "More Info:" \newline
       "  (clojure.repl/doc " (:facade call) ")"))

(defn build-arity-exception
  [{:keys [argv] :as arity-error}]
  (ex-info (format-arity-error-message arity-error)
           (-> (select-keys arity-error [::type :arity :mismatches])
               (assoc :argv (safe-str argv)))))

(defn build-branch-exception
  [{:keys [facade argv mismatches] :as branch-error}]
  (assert (seq mismatches))
  (let [suggested-keys    (into (sorted-set)
                                (comp (map :expected)
                                      (mapcat flatten)
                                      (filter gcp-schema-ref?))
                                mismatches)
        explain-forms (into {}
                            (map (fn [{:keys [index expected]}]
                                   (let [schemas (if (and (vector? expected)
                                                          (#{:or :and} (first expected)))
                                                   (rest expected)
                                                   [expected])]
                                     [index
                                      (mapv #(list 'g/explain % (nth argv index))
                                            (distinct schemas))])))
                                 mismatches)
        suggested-forms   (into [(list 'clojure.repl/doc facade)]
                                (map (fn [k] (list 'gcp.global/get-schema k)))
                                suggested-keys)
        message (format-branch-error-message branch-error)
        data (-> branch-error
                 (select-keys [::type :arity :mismatches])
                 (assoc :argv (safe-str argv)
                        :suggested-keys suggested-keys
                        :suggested-forms suggested-forms
                        :explain-forms/by-idx explain-forms))]
    (ex-info message data)))

(defmulti build-ex-info ::type)
(defmethod build-ex-info ::arity-error  [err] (build-arity-exception err))
(defmethod build-ex-info ::branch-error [err] (build-branch-exception err))

(defn _match-arity
  "Tests user's passed argv against the op's arity schema.
   When matched, argv will be given names and result map given to normalize
   Normalize is expected to return the canonical cmd map representation
   {:ok <cmd-map>}  OR  {:error <error-call-map>}"
  [{:keys [_facade compiled-arities cmd argv normalize] :as call}]
  (let [arity  (count argv)
        schema (get compiled-arities arity)
        normalize (or normalize identity)]
    (assert (fn? normalize))
    (if-not schema
      {:error (assoc call ::type ::arity-error
                          :arity (count argv)
                          :argv (safe-str argv)
                          :supported-arities (vec (sort (keys compiled-arities))))}
      (let [parsed (m/parse schema argv)]
        (if (= ::m/invalid parsed)
          {:error (branch-error call)}
          (let [parse-values (extract-parse-values parsed)
                normalized (normalize parse-values)]
            (when-some [explanation (g/explain cmd normalized)]
              (throw (ex-info (str "normalize function for cmd " cmd " did not return correct shape")
                              {:cmd        cmd
                               :normalized normalized
                               :errors     (get explanation :errors)})))
            {:ok normalized}))))))

(defn resolve-command-arities
  [{:keys [cmd arities]}]
  (let [arities (if (symbol? arities)
                  (deref (resolve (symbol (str *ns*) (name arities))))
                  arities)]
    (g/coerce [:map-of :int vector?] arities)
    (doseq [[n [head & body]] arities]
      (if (= :catn head)
        (assert (= n (count body)))
        (if (= :altn head)
          (doseq [[_ [_ & branch]] body]
            (assert (= n (count branch)) (str cmd " arity " n " has branch with " (count branch) " args " (pr-str branch)))))))
    arities))

(defmacro defdwim
  [fn-name {:keys [facade cmd arities] :as command}]
  (let [arities# (resolve-command-arities command)
        command-sym (symbol (str (name cmd) "-command"))
        command#    (assoc command
                      :arities arities ;; This is testing concern... must expose raw schemas so can be compiled with test-registry
                      :facade `(quote ~facade)
                      :impl `(quote ~(symbol (str *ns*) (name fn-name)))
                      :compiled-arities (compile-arity-schemas arities#))]
    `(do
       (def ~(with-meta command-sym {:gcp.dwim/command true}) ~command#)
       (defn ~fn-name [argv#]
         (let [call# (assoc ~command-sym :argv argv#)
               res#  (_match-arity call#)]
           (if-let [err# (:error res#)]
             (throw (build-ex-info err#))
             (:ok res#)))))))

(defn discover-commands
  "Find all defdwim commands in a namespace, sorted by op."
  [ns-sym]
  (into (sorted-map)
        (comp
          (filter (fn [[_ var]]
                    (-> var meta :gcp.dwim/command)))
          (map (fn [[_ var]]
                 (let [command @var
                       op      (:cmd command)]
                   [op command]))))
        (ns-interns ns-sym)))