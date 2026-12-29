(ns gcp.dwim
  "Convert schema errors into human-readable cues with discovery hints."
  (:require [clojure.set :as set]
            [clojure.string :as string]
            [gcp.global :as g]
            [gcp.global.manifest :as manifest]
            [gcp.global.util :as gu]
            [malli.core :as m]
            [malli.error :as me])
  (:import (java.io StringWriter)
           (java.net URLEncoder)
           (java.util IdentityHashMap)))

#_(do (require :reload 'gcp.dwim) (in-ns 'gcp.dwim))

(def malli-path-schema [:vector [:or :keyword :string :int]])

(def malli-error-schema
  [:map {:closed true
         :doc    "Malli errors enriched with dwim path information."}
   [:path
    {:doc "Original error location reported by Malli."}
    malli-path-schema]
   [:normalized-path
    {:doc "Error location in the structural parent schema, with reference traversal removed."}
    malli-path-schema]
   [:local-path
    {:doc "Error location relative to the parameter candidate's schema boundary."}
    malli-path-schema]
   [:in
    {:doc "Error location in the input value."}
    malli-path-schema]
   [:value
    {:doc "The value that failed the schema producing this error."}
    :any]
   [:schema
    {:doc "Schema that produced this error."}
    :any]
   [:message {:optional true} :string]
   [:type {:optional true
           :doc      ":malli.core/invalid-type is absent on scalar schemas for some reason"
           :error/fn (fn [arg]
                       (str "unknown malli error type '" arg "'"))}
    [:enum
     :malli.core/invalid-type
     :malli.core/missing-key
     :malli.core/tuple-size
     :malli.core/limits
     :malli.core/extra-key]]])

(def known-schema-types
  #{:nil :any :string :int :double :float :number :boolean
    :keyword :symbol :uuid :bytes
    :seqable :tuple :vector :sequential :set
    :map :map-of :enum := :not= :< :<= :> :>= :not :multi :re
    :and :or :orn :alt :altn :cat :catn :maybe :fn :ref :malli.core/schema})

(def ^:dynamic *warn-unknown-schema-types* false)

(def schema-info-schema
  [:map {:closed true}
   [:schema/form :any]
   [:schema/compiled :any]
   [:schema/referent {:optional true} :keyword]
   [:schema/key {:optional true} :keyword]
   [:schema/props {:optional true} :map]
   [:schema/type
    [:and [:or :symbol :keyword]
     [:fn
      (fn [k]
        (when (and *warn-unknown-schema-types* (keyword? k))
          ;; would be nice to know them all!
          (when-not (contains? known-schema-types k)
            (println "unrecognized malli schema type " k)))
        true)]]]])

(def parameter-schema
  [:map {:closed true}
   [:param/name :any]
   [:param/props {:optional true} :map]
   [:param/schema-info schema-info-schema]])

(def param-candidate-map-schema
  [:map {:closed true
         :doc "Represents one possible subschema satisfying a positional schema for a given arity.
               Necessary where positional schemas are themselves composed of unions."}
   [:param-candidate/parent parameter-schema]
   [:param-candidate/schema-info
    {:doc "Subschema derived from parent schema."}
    schema-info-schema]
   [:param-candidate/schema-path
    {:doc "Identity path from parent schema, before reference resolution or expansion."}
    malli-path-schema]
   [:param-candidate/errors
    {:doc "Errors associated with this interpretation. These errors are derived from the root positional explanation.
            Their :normalized-path is relative to that root schema. Errors are grouped into common subschemas which
            definitionally share a common prefix, stored in :param-candidate/schema-path.

            Each error is given a :local-path relative to :param-candidate/schema-path."}
    [:vector {:min 1} malli-error-schema]]])

(def param-candidate-invariant
  [:fn
   {:error/fn
    (fn [{:keys [value]}]
      (let [schema-path (:param-candidate/schema-path value)
            mismatches (keep (fn [{:keys [normalized-path local-path] :as error}]
                               (let [expected (into schema-path local-path)]
                                 (when-not (= normalized-path expected)
                                   {:actual normalized-path
                                    :expected expected
                                    :local-path local-path
                                    :error-type (:type error)})))
                             (:param-candidate/errors value))]
        (str "ParamCandidate contains incoherent normalized error paths: "
             (pr-str (vec mismatches)))))}
   (fn [{:keys [param-candidate/schema-path
                param-candidate/errors]}]
     (every?
       (fn [{:keys [normalized-path local-path]}]
         (= normalized-path (into schema-path local-path)))
       errors))])

(def param-candidate-schema
  [:and
   param-candidate-map-schema
   param-candidate-invariant])

(def arity-candidate-schema
  [:map {:closed true}
   [:name {:optional true} 'some?]
   [:props {:optional true} :map]
   [:param/by-pos
    {:doc "Argument schema information indexed by argument position."}
    [:map-of :int parameter-schema]]
   [:param-candidates
    {:doc "Malli validation errors indexed by argument position."}
    [:map-of :int [:map-of malli-path-schema param-candidate-schema]]]])

(def parse-error-schema
  [:map
   [:argv [:vector :any]]
   [:props {:optional true} :map]
   [:arity-candidates
    {:doc "Possible invocation signatures for the supplied arguments."}
    [:vector {:min 1} arity-candidate-schema]]])

#!----------------------------------------------------------------------------------------------------------------------
#! evidence schemas

(def base-evidence-schema
  [:map {:closed true}
   [:schema/path
    {:doc "Path within the positional schema, including the ParamCandidate branch path."}
    malli-path-schema]
   [:input/path
    {:doc "Path within the supplied argument value."}
    malli-path-schema]
   [:evidence/type [:enum :type :map :sequential :set :tuple :predicate :nilability]]
   [:evidence/polarity
    {:doc ":supports — affirmative evidence for this interpretation.
           :contradicts — affirmative evidence against this interpretation.
           :neutral — a known finding that does not favor or disfavor the interpretation."}
    [:enum :supports :contradicts :neutral]]])

(def type-evidence-schema
  (g/merge base-evidence-schema
           [:map {:closed true}
            [:evidence/type [:= :type]]
            [:expected/type
             {:doc      "Expected outer type derived from the schema, when known."
              :optional true}
             [:or :keyword :symbol]]
            [:actual/type
             {:doc      "Observed outer type of the supplied value."
              :optional true}
             :keyword]
            [:relation
             {:doc "Broad compatibility between expected and actual outer types."}
             [:enum :match :mismatch :unknown]]]))

(def map-evidence-map-schema
  (g/merge base-evidence-schema
           [:map {:closed true
                  :doc    "Multi-faceted map match evidence. Because a single map observation often carries
                           both affirmative support (:recognized-keys) and discrepancies (:missing-required-keys,
                           closed :unrecognized-keys), :evidence/polarity is only a coarse summary for display.
                           Deep filtering must compare the disjoint key-set dimensions directly via Pareto
                           dominance rather than collapsing a map observation to :evidence/polarity."}
            [:evidence/type [:= :map]]
            [:closed?
             {:doc "Whether the map schema disallows undeclared keys."}
             :boolean]
            [:recognized-keys
             {:doc "Supplied keys declared by this map schema, regardless of value validity."}
             [:set :any]]
            [:unrecognized-keys
             {:doc "Supplied keys not declared by this map schema."}
             [:set :any]]
            [:missing-required-keys
             {:doc "Required keys declared by this map schema but absent from the supplied map."}
             [:set :any]]]))

(def map-evidence-invariant
  [:fn
   {:doc "enforce pairwise disjointness across all three key categories"
    :error/fn
    (fn [{:keys [value]}]
      (let [{:keys [recognized-keys
                    unrecognized-keys
                    missing-required-keys]} value
            overlaps
                     {:recognized/unrecognized
                      (into #{} (filter recognized-keys) unrecognized-keys)

                      :recognized/missing-required
                      (into #{} (filter recognized-keys) missing-required-keys)

                      :unrecognized/missing-required
                      (into #{} (filter unrecognized-keys) missing-required-keys)}
            overlaps (into {} (remove (comp empty? val)) overlaps)]
        (str "Map observation contains overlapping key categories: "
             (pr-str overlaps))))}
   (fn [{:keys [recognized-keys
                unrecognized-keys
                missing-required-keys]}]
     (and
       (not-any? recognized-keys unrecognized-keys)
       (not-any? recognized-keys missing-required-keys)
       (not-any? unrecognized-keys missing-required-keys)))])

(def map-evidence-schema
  [:and
   map-evidence-map-schema
   map-evidence-invariant])

(def sequential-evidence-schema
  (g/merge base-evidence-schema
           [:map {:closed true}
            [:evidence/type [:= :sequential]]
            [:value/count
             {:doc      "Number of elements in the supplied sequential value."
              :optional true}
             :int]
            [:min
             {:doc "Minimum element count when constrained."
              :optional true}
             :int]
            [:max
             {:doc "Maximum element count when constrained."
              :optional true}
             :int]]))

(def set-evidence-schema
  (g/merge base-evidence-schema
           [:map {:closed true}
            [:evidence/type [:= :set]]
            [:value/count
             {:doc "Number of elements in the supplied set."}
             :int]
            [:min
             {:doc "Minimum element count when constrained."
              :optional true}
             :int]
            [:max
             {:doc "Maximum element count when constrained."
              :optional true}
             :int]]))

(def tuple-evidence-schema
  (g/merge base-evidence-schema
           [:map {:closed true}
            [:evidence/type [:= :tuple]]
            [:schema/count
             {:doc "Number of positional element schemas in the tuple."}
             :int]
            [:value/count
             {:doc "Number of elements in the supplied tuple value."}
             :int]]))

(def schema-observation-schema
  [:map {:closed true
         :doc "A reachable schema node paired with its runtime value and relevant validation errors."}
   [:schema/path malli-path-schema]
   [:input/path malli-path-schema]
   [:schema-info schema-info-schema]
   [:value :any]
   [:errors {:optional true}
    [:vector {:min 1} malli-error-schema]]
   [:nullable? :boolean]])

(def predicate-evidence-schema
  (g/merge base-evidence-schema
           [:map {:closed true}
            [:evidence/type [:= :predicate]]
            [:evidence/polarity [:enum :supports :contradicts]]
            [:predicate/type
             {:doc "Leaf constraint kind (:fn, :enum, :=, :re, or predicate symbol)."}
             [:or :keyword :symbol]]
            [:schema/key
             {:doc      "Registered GCP schema identity when the predicate represents a named schema."
              :optional true}
             :keyword]
            [:message
             {:doc      "Validation failure message from Malli when this predicate failed at exact path."
              :optional true}
             :string]]))

(def nilability-evidence-schema
  (g/merge base-evidence-schema
           [:map {:closed true}
            [:evidence/type [:= :nilability]]
            [:evidence/polarity [:enum :supports :contradicts]]
            [:governing/schema-path malli-path-schema]]))

(def evidence-schema
  [:map {:closed true}
   [:type-observations
    {:doc "Broad expected-versus-actual type compatibility."
     :optional true}
    [:vector {:min 1} type-evidence-schema]]
   [:map-observations
    {:doc "Key recognition, unexpected keys, and missing required keys."
     :optional true}
    [:vector {:min 1} map-evidence-schema]]
   [:sequential-observations
    {:doc "Sequential structure and cardinality for vector and sequential schemas."
     :optional true}
    [:vector {:min 1} sequential-evidence-schema]]
   [:set-observations
    {:doc "Set structure and cardinality."
     :optional true}
    [:vector {:min 1} set-evidence-schema]]
   [:tuple-observations
    {:doc "Tuple positional structure and cardinality."
     :optional true}
    [:vector {:min 1} tuple-evidence-schema]]
   [:predicate-observations
    {:doc "Pass/fail evidence from leaf predicates, instance checks, enums, constants, and regexes."
     :optional true}
    [:vector {:min 1} predicate-evidence-schema]]
   [:nilability-evidence
    {:doc "Positive or negative evidence about whether a governing schema accepts nil."
     :optional true}
    [:vector {:min 1} nilability-evidence-schema]]])

(def evidence-path-invariant
  [:fn
   {:error/fn
    (fn [{:keys [value]}]
      (let [schema-path (:param-candidate/schema-path value)
            invalid-paths
                        (->> (:param-candidate/evidence value)
                             vals
                             (mapcat identity)
                             (keep (fn [{observation-path :schema/path}]
                                     (when-not (and
                                                 (<= (count schema-path) (count observation-path))
                                                 (= schema-path
                                                    (subvec observation-path 0 (count schema-path))))
                                       observation-path)))
                             vec)]
        (str "ParamCandidate contains evidence outside its schema branch: "
             (pr-str invalid-paths))))}
   (fn [{:keys [param-candidate/schema-path
                param-candidate/evidence]}]
     (every?
       (fn [{observation-path :schema/path}]
         (and
           (<= (count schema-path) (count observation-path))
           (= schema-path
              (subvec observation-path 0 (count schema-path)))))
       (mapcat identity (vals evidence))))])

(def evidence-annotated-param-candidate-map-schema
  (gu/assoc param-candidate-map-schema
            :param-candidate/evidence
            evidence-schema))

(def evidence-annotated-param-candidate-schema
  [:and
   evidence-annotated-param-candidate-map-schema
   param-candidate-invariant
   evidence-path-invariant])

(def evidence-annotated-arity-candidate-schema
  (gu/assoc arity-candidate-schema
            :param-candidates
            [:map-of :int
             [:map-of malli-path-schema
              evidence-annotated-param-candidate-schema]]))

(def evidence-annotated-parse-error-schema
  (gu/assoc parse-error-schema
            :arity-candidates
            [:vector {:min 1}
             evidence-annotated-arity-candidate-schema]))

#!----------------------------------------------------------------------------------------------------------------------

(defn- gcp-schema-ref? [k]
  (and (keyword? k)
       (or (contains? g/built-in-schemas k)
           (some-> (namespace k)
                   (string/starts-with? "gcp")))))

(defn schema-referent
  "Unwraps a registered Malli schema to its underlying schema.

   Registered schemas are represented by :malli.core/schema wrappers.
   Their underlying schema is the child at [0] in the subschema traversal.

   This is intentionally not a general reference resolver. Explicit [:ref key]
   forms are preserved; they serve a separate purpose in GCP's recursive
   schema construction and are resolved through the registry during validation."
  [schema]
  (if (= :malli.core/schema (g/type schema))
    (or (some (fn [{subschema-path :path subschema :schema}]
                (when (= [0] subschema-path)
                  subschema))
              (gu/subschemas schema))
        schema)
    schema))

(defn- unwrap-schema-with-seen
  "Unwraps :malli.core/schema and :ref wrappers until reaching an underlying
   structural schema or a cycle, returning [resolved seen']."
  ([schema]
   (unwrap-schema-with-seen schema #{}))
  ([schema seen]
   (loop [current (if (m/schema? schema) schema (g/schema schema))
          seen    seen]
     (if (contains? #{:malli.core/schema :ref} (g/type current))
       (let [form (g/form current)]
         (if (contains? seen form)
           [current seen]
           (let [next-schema (m/deref current)]
             (if (or (nil? next-schema) (= next-schema current))
               [current seen]
               (recur next-schema (conj seen form))))))
       [current seen]))))

(defn- unwrap-schema
  "Unwraps :malli.core/schema and :ref wrappers until reaching an underlying
   structural schema or a cycle."
  [schema]
  (first (unwrap-schema-with-seen schema)))

(defn schema-info [schema]
  {:post [(g/coerce schema-info-schema %)]}
  (let [schema-form (g/form schema)
        ;; Preserve the target of an explicit [:ref key] separately from the
        ;; schema's own form. This is identity/reference information, not a
        ;; request to replace the schema with its referent.
        referent    (when (and (vector? schema-form)
                               (= :ref (first schema-form)))
                      (second schema-form))

        ;; Select the schema definition whose properties should be considered:
        ;; - A registered GCP schema keyword lets Malli resolve properties
        ;;   from the registry, even when the encountered schema is a wrapper.
        ;; - An explicit ref uses its referenced key.
        ;; - Otherwise, inspect the schema itself.
        ;;
        ;; Importantly, this does not recursively inspect descendants. A
        ;; property on a nested schema (e.g. :closed on a map inside :maybe)
        ;; belongs to that nested schema and must not be promoted here.
        definition  (cond
                      (and (keyword? schema-form)
                           (gcp-schema-ref? schema-form))
                      schema-form

                      referent
                      referent

                      :else
                      schema)
        ;; Retain properties exposed by the definition and by the encountered
        ;; schema. The latter takes precedence when both define the same key,
        ;; allowing properties on the encountered wrapper to override defaults
        ;; from the referenced/registered definition.
        props (merge (some-> definition g/properties)
                     (some-> schema g/properties))
        ;; Prefer an explicit GCP schema identity when supplied in properties.
        ;; Otherwise, infer the key from a registered GCP keyword form.
        schema-key  (or (:gcp/key props)
                        (and (keyword? schema-form)
                             (gcp-schema-ref? schema-form)
                             schema-form))]
    (cond->
      ;; These fields always describe the schema as encountered. In particular,
      ;; keep its original form and compiled representation rather than
      ;; substituting the definition used above to collect properties.
      {:schema/type     (g/type schema)
       :schema/form     schema-form
       :schema/compiled schema}
      ;; Record explicit reference information without conflating it with the
      ;; schema's own identity.
      referent (assoc :schema/referent referent)
      schema-key (assoc :schema/key schema-key)
      ;; Omit the properties field when there are no properties to preserve.
      (not-empty props) (assoc :schema/props props))))

(defn schema-info= [a b]
  (= (dissoc a :schema/compiled)
     (dissoc b :schema/compiled)))

;; Malli error paths
;;
;; Malli's :path can include components introduced by reference traversal.
;; Consequently, equivalent inline and referenced schemas can produce
;; different paths for the same structural error.
;;
;; Preserve Malli's original :path unchanged. Derive :normalized-path by
;; explaining the value against a reference-expanded version of the schema.
;; This removes reference-traversal components without rewriting or guessing
;; at the structure of Malli's original path.
;;
;; For example:
;;
;;   Schema                          :path       :normalized-path
;;   [:set [:string {:min 1}]]       [0]         [0]
;;   [:set [:ref ::string]]          [0 0 0]     [0]
;;   [:set ::string]                 [0 0]       [0]
;;
;; :normalized-path therefore identifies the error's structural location
;; in the parent schema, independently of how references are expressed.
;;
;; :local-path is subsequently derived relative to the enclosing
;; ParamCandidate's schema boundary.

(defn- malli-errors
  "Explains a value against a positional schema and enriches each Malli error
   with a :normalized-path.

   Malli's :path is preserved unchanged. When validation traverses a :ref or
   registered schema, that path can include additional components representing
   reference traversal rather than structural positions in the parent schema.
   Those components make paths unsuitable for grouping errors by subschema:
   equivalent inline and referenced schemas would produce different paths.

   To derive :normalized-path, the value is explained again against the
   reference-expanded schema. Its error paths identify structural positions
   without reference-traversal components. The original errors remain
   authoritative; only their :normalized-path is enriched."
  [schema val]
  (let [schema            (schema-referent schema)
        errors            (-> (g/explain schema val)
                              g/with-error-messages
                              :errors)
        expanded-schema   (gu/deref-all schema)
        normalized-errors (-> (g/explain expanded-schema val)
                              g/with-error-messages
                              :errors)]
    ;; Both explanations must describe the same failures in the same order.
    (assert (= (count errors) (count normalized-errors))
            "Reference expansion changed the number of Malli errors")
    (mapv
      (fn [error normalized-error]
        ;; Pairing errors by position is valid only while their identities agree.
        (assert (= (select-keys error [:in :value :type])
                   (select-keys normalized-error [:in :value :type]))
                "Reference expansion changed error ordering or identity")
        ;; Keep Malli's original :path and all its other diagnostic information.
        (assoc error :normalized-path (:path normalized-error)))
      errors
      normalized-errors)))

(defn- parameters-by-pos
  [schemas]
  (into {}
        (map-indexed
          (fn [i [param-name properties schema]]
            [i
             (cond-> {:param/schema-info (schema-info schema)
                      :param/name param-name}
                     (not-empty properties) (assoc :param/props properties))]))
        schemas))

(defn- group-errors
  [param errors]
  (let [root-schema (get-in param [:param/schema-info :schema/compiled])
        alternatives #{:or :orn :alt :altn}
        direct-subs
        (fn [schema]
          (->> (gu/subschemas schema)
               (filter #(= 1 (count (:path %))))
               (sort-by :path)))
        expand
        (fn expand [path schema seen]
          (let [[resolved seen'] (unwrap-schema-with-seen schema seen)]
            (if (contains? alternatives (g/type resolved))
              (mapcat (fn [{child-path :path child-schema :schema}]
                        (expand (into path child-path) child-schema seen'))
                      (direct-subs resolved))
              [{:path path :schema schema}])))
        candidates (into (array-map)
                         (map (juxt :path :schema))
                         (expand [] root-schema #{}))
        candidate-path
        (fn [path]
          (or (->> (keys candidates)
                   (filter (fn [candidate-path]
                             (and (<= (count candidate-path) (count path))
                                  (= candidate-path
                                     (subvec path 0 (count candidate-path))))))
                   (sort-by count)
                   last)
              []))
        grouped
        (reduce
          (fn [groups error]
            (let [path        (:normalized-path error)
                  schema-path (candidate-path path)
                  local-path  (subvec path (count schema-path))]
              (assert (= path (into schema-path local-path)))
              (update groups schema-path
                      (fnil conj [])
                      (assoc error :local-path local-path))))
          (array-map)
          errors)]
    (into (array-map)
          (map
            (fn [[schema-path candidate-errors]]
              (let [candidate-schema (get candidates schema-path root-schema)]
                [schema-path
                 {:param-candidate/parent param
                  :param-candidate/schema-info (schema-info candidate-schema)
                  :param-candidate/schema-path schema-path
                  :param-candidate/errors (vec candidate-errors)}]))
            grouped))))

(defn parse-error
  "ArityCandidate: one whole-invocation interpretation.
   ParamCandidate: one positional schema interpretation for one argument, created only when that position has errors."
  [{:keys [arity-schema argv] :as call}]
  {:post [(g/coerce parse-error-schema %)]}
  (let [alternates? (= :altn (g/type arity-schema))
        candidates  (if alternates?
                      (mapv
                        (fn [[name properties schema]]
                          (let [props (merge (g/properties schema) properties)]
                            (cond->
                              {:param/by-pos (-> schema g/schema g/children parameters-by-pos)}
                              (some? name) (assoc :name name)
                              (not-empty props) (assoc :props props))))
                        (g/children arity-schema))
                      (let [props (g/properties arity-schema)]
                        [(cond->
                           {:param/by-pos (parameters-by-pos (g/children arity-schema))}
                           (not-empty props) (assoc :props props))]))
        candidates (mapv
                     (fn [candidate]
                       (assoc candidate
                         :param-candidates
                         (into {}
                               (keep
                                 (fn [[index param]]
                                   (let [schema (get-in param [:param/schema-info :schema/compiled])
                                         errors (malli-errors schema (nth argv index))]
                                     (when (seq errors)
                                       [index (group-errors param errors)])))
                                 (:param/by-pos candidate)))))
                     candidates)]
    (cond-> (-> call
                (assoc :arity-candidates candidates)
                (dissoc :arity-schema))
            (and alternates? (seq (g/properties arity-schema)))
            (assoc :props (g/properties arity-schema)))))

#!----------------------------------------------------------------------------------------------------------------------
#! shallow filtering; before positional-candidate-expansion

(defn- unambiguous-arity-candidate?
  [{:keys [arity-candidates]}]
  (= 1 (count arity-candidates)))

(def ^:private aggregate-outer-types
  #{:map :vector :set :sequential})

(defn- shallow-type-compatible?
  [expected actual]
  (cond
    ;; Missing classifications mean insufficient evidence to reject.
    (or (nil? expected) (nil? actual))
    true

    ;; GCP instance predicates use :scalar to reject aggregate values,
    ;; while accepting ordinary scalar values and opaque Java objects.
    (= :scalar expected)
    (not (contains? aggregate-outer-types actual))

    ;; Malli :sequential accepts vectors as well as other sequences.
    (= :sequential expected)
    (contains? #{:vector :sequential} actual)

    :else
    (= expected actual)))

(defn- value-outer-type
  [value]
  (cond
    (string? value) :string
    (number? value) :number
    (boolean? value) :boolean
    (keyword? value) :keyword
    (symbol? value) :symbol
    (map? value) :map
    (vector? value) :vector
    (set? value) :set
    (sequential? value) :sequential
    :else nil))

(defn- schema-outer-type
  "Maps a schema's Malli type to the coarse outer type used by shallow
   candidate filtering, peeling :malli.core/schema, :ref, :maybe, and :and
   wrappers when they yield a consistent structural outer type.

   Returns nil when the schema type provides no reliable outer-type
   evidence. In particular, :fn schemas are opaque: their predicates may
   constrain entity maps, scalar values, or arbitrary domain-specific
   types. A nil result means abstain from filtering, not that the schema
   accepts every value."
  ([schema-info]
   {:pre [(g/coerce schema-info-schema schema-info)]}
   (schema-outer-type schema-info #{}))
  ([si seen]
   (or                                                      ;; g/instance-schema automatically decorates this with :scalar
     (get-in si [:schema/props :gcp/outer-type])
     (case (:schema/type si)
       (:string :re) :string
       (:int :double :float) :number
       :boolean :boolean
       :keyword :keyword
       :symbol :symbol
       (:map :map-of) :map
       (:vector :tuple) :vector
       :sequential :sequential
       :set :set

       (:malli.core/schema :ref)
       (let [compiled          (:schema/compiled si)
             [unwrapped seen'] (unwrap-schema-with-seen compiled seen)]
         (when (not= unwrapped compiled)
           (schema-outer-type (schema-info unwrapped) seen')))

       :maybe
       (when-let [child (first (g/children (:schema/compiled si)))]
         (schema-outer-type (schema-info child) seen))

       :and
       (let [types (distinct (keep #(schema-outer-type (schema-info %) seen)
                                   (g/children (:schema/compiled si))))]
         (cond
           (= 1 (count types)) (first types)
           (= #{:sequential :vector} (set types)) :vector
           :else nil))

       nil))))

(defn shallow-count-filter-candidates
  "Retains arity candidates with the fewest argument positions containing validation errors."
  [{:keys [arity-candidates] :as err}]
  {:post [(g/coerce parse-error-schema %)]}
  (if (unambiguous-arity-candidate? err)
    err
    (let [candidates (mapv (fn [candidate]
                             (assoc candidate
                               ;; Count failed argument positions, not errors or alternatives.
                               ::error-count (count (:param-candidates candidate))))
                           arity-candidates)
          min-errors (apply min (map ::error-count candidates))
          filtered   (filterv #(= min-errors (::error-count %)) candidates)]
      (assoc err :arity-candidates
                 (mapv #(dissoc % ::error-count) filtered)))))

(defn shallow-type-filter-candidates
  "Prefers arity candidates with at least one outer-type-compatible schema
   interpretation for every failed argument position."
  [{:keys [arity-candidates argv] :as err}]
  {:post [(g/coerce parse-error-schema %)]}
  (if (unambiguous-arity-candidate? err)
    err
    (let [compatible?
          (fn [index param-candidates]
            (let [actual (value-outer-type (nth argv index))]
              (some
                (fn [param-candidate]
                  (let [expected (schema-outer-type (:param-candidate/schema-info param-candidate))]
                    (shallow-type-compatible? expected actual)))
                (vals param-candidates))))
          matching
          (filterv
            (fn [arity-candidate]
              (every?
                (fn [[index param-candidates]]
                  (compatible? index param-candidates))
                (:param-candidates arity-candidate)))
            arity-candidates)]
      (if (seq matching)
        (assoc err :arity-candidates matching)
        err))))

#! /shallow-filtering
#!----------------------------------------------------------------------------------------------------------------------
#! Evidence collection & Pareto Dominance strategy

;; Overall Strategy: Multi-Dimensional Evidence → Pareto Dominance
;; ------------------------------------------------------------------
;; Why not numeric scores or raw error counts?
;;   Scoring heuristics (e.g. "+2 per recognized key, -1 per missing key")
;;   collapse orthogonal dimensions into an arbitrary scalar. That either
;;   breaks ties that are genuinely ambiguous or lets irrelevant volume
;;   drown out a structural mismatch.
;;
;; Instead, evidence collection turns each ParamCandidate's schema branch
;; into structured, path-indexed facts across independent channels:
;;   1. :type-observations       — outer-type compatibility (:match / :mismatch / :unknown),
;;                                 including :gcp/outer-type :scalar vs. aggregates.
;;   2. :map-observations        — disjoint key-set dimensions (:recognized-keys,
;;                                 :unrecognized-keys, :missing-required-keys, :closed?).
;;                                 Note: :evidence/polarity on maps is only a coarse summary;
;;                                 deep filtering compares the key sets directly so mixed
;;                                 maps (some recognized keys + some missing keys) are
;;                                 never flattened prematurely.
;;   3. :predicate-observations  — leaf constraint pass/fail (:fn, instance-schema, :enum,
;;                                 :=, :re, predicate symbols) derived from exact-path
;;                                 validation, turning valid leaf matches into :supports.
;;   4. :sequential / :set / :tuple-observations — container cardinality & bounds.
;;   5. :nilability-evidence     — governing nil acceptance/rejection per :input/path.
;;
;; What is Pareto Dominance?
;;   Given two candidate interpretations A and B evaluated across dimensions i ∈ D:
;;     A strictly dominates B (written A ≻ B) iff:
;;       1. ∀ i ∈ D, Aᵢ is at least as good as Bᵢ  (A never loses on any dimension), AND
;;       2. ∃ j ∈ D, Aⱼ is strictly better than Bⱼ (A wins on at least one dimension).
;;   If A wins on dimension 1 while B wins on dimension 2, neither dominates the
;;   other (A ∥ B — incomparable). Both survive on the Pareto frontier so we never
;;   guess a winner when the evidence is genuinely split.
;;
;; Two-Tier Application in deep-filter-candidates:
;;   - Tier 1 (within each [arity-candidate, pos]): compare sibling ParamCandidates
;;     from :or/:orn unions against the same argv[pos], normalized/indexed by :input/path
;;     so stacked wrappers (:maybe, :and, registered refs) at one location are not
;;     double-counted as independent support.
;;   - Tier 2 (across ArityCandidates over 0 ..< arity): compare arities componentwise
;;     by argument position. An error-free position (absent from :param-candidates)
;;     acts as Top (⊤ — strictly dominates any failed position).
;;
;; Worked Example (`fix` with argv = [{:z 42}]):
;;   - Within ::client (pos 0): branch [1 1] ([:maybe [:map [:y :string] [:z :string]]])
;;     matches :map outer type and recognizes :z, whereas [0] (Client) and [1 0]
;;     (ClientOpts) fail both :scalar-vs-map type and instance predicate checks.
;;     Thus [1 1] strictly dominates [0] and [1 0] in Tier 1.
;;   - Across arities in Tier 2: :client [1 1] recognizes #{:z} with unrecognized #{},
;;     whereas :cmd and :opts recognize #{} with unrecognized #{:z}. Therefore
;;     :client ≻ :cmd and :client ≻ :opts, leaving :client ([1 1]) as the sole winner.

;; Each existing ParamCandidate represents an invocation interpretation that
;; has validation errors at a particular positional argument.

;; Within that candidate's schema branch, we enumerate compiled subschemas and
;; expand each subschema's Malli :in template against the actual argument to
;; discover reachable schema/value pairs

;; Each pair becomes an observation, regardless of whether validation
;; errors occurred there. We then attach any errors relevant to that schema
;; branch and input subtree, omitting :errors when none apply. Evidence
;; collectors consume these observations to gather structural and type
;; evidence from both valid and invalid values. This preserves the
;; error-driven nature of candidate generation while making evidence
;; collection value-driven, allowing valid structure—including positive
;; key matches—to help distinguish competing interpretations.

;; + Observations are transient implementation details. They should not survive evidence collection.
;; + WE ARE TRYING TO DISTILL INFORMATION FOR SLICK BEAUTIFUL ERROR REPORTING. THAT IS ALL.

(defn- sequential-schema?
  [{:schema/keys [type] :as schema-info}]
  (case type
    (:vector :sequential :seqable) true
    false))

(defn- observation-paths
  [observation]
  (select-keys observation [:schema/path :input/path]))

(defn- observation-schema-type
  [observation]
  (get-in observation [:schema-info :schema/type]))

(defn- compiled-schema-props
  [observation]
  (or (get-in observation [:schema-info :schema/props])
      (g/properties (get-in observation [:schema-info :schema/compiled]))
      {}))

(declare nil-acceptance)

(defn- nullable-schema?
  "false means we cannot establish that this schema accepts nil"
  [si]
  (= :accept (nil-acceptance si)))

(defn- array-value?
  [x]
  (and x (.isArray (class x))))

(defn- value-schema-type
  [value]
  (cond
    (nil? value) :nil
    (string? value) :string
    (keyword? value) :keyword
    (symbol? value) :symbol
    (integer? value) :int
    (instance? Double value) :double
    (instance? Float value) :float
    (boolean? value) :boolean
    (map? value) :map
    (vector? value) :vector
    (set? value) :set
    (sequential? value) :sequential
    (array-value? value) :array
    :else nil))

(def ^:private aggregate-value-types
  #{:map :vector :set :sequential :array})

(defn- type-relation
  [{:keys [schema-info value nullable?]}]
  (let [expected   (:schema/type schema-info)
        actual     (value-schema-type value)
        outer-type (get-in schema-info [:schema/props :gcp/outer-type])]
    (cond
      (= :any expected)
      :unknown

      (and (nil? value) nullable?)
      :match

      ;; GCP instance predicates carry :gcp/outer-type :scalar; any aggregate
      ;; container is a definitive outer-type mismatch, while scalars/opaque
      ;; objects remain :unknown here and are resolved by predicate evidence.
      (and (= :scalar outer-type)
           (contains? aggregate-value-types actual))
      :mismatch

      (or (nil? expected)
          (not (keyword? expected))
          (contains? #{:and :or :orn :alt :altn :cat :catn :maybe :fn :ref :malli.core/schema :enum :=} expected))
      :unknown

      (= :seqable expected)
      (if (seqable? value) :match :mismatch)

      (= :sequential expected)
      (if (contains? #{:vector :sequential} actual) :match :mismatch)

      (= :vector expected)
      (if (= :vector actual) :match :mismatch)

      (= :map-of expected)
      (if (= :map actual) :match :mismatch)

      (= :tuple expected)
      (if (= :vector actual) :match :mismatch)

      (= :re expected)
      (if (= :string actual) :match :mismatch)

      (nil? actual)
      :unknown

      (= expected actual)
      :match

      :else
      :mismatch)))

(defn- combine-any
  "Combine alternatives: an :or accepts nil if any branch accepts it."
  [results]
  (cond
    (some #{:accept} results) :accept
    (and (seq results) (every? #{:reject} results)) :reject
    :else :unknown))

(defn- combine-all
  "Combine conjuncts: an :and rejects nil if any branch rejects it."
  [results]
  (cond
    (some #{:reject} results) :reject
    (and (seq results) (every? #{:accept} results)) :accept
    :else :unknown))

(defn- atomic-nil-acceptance
  [schema-info]
  (let [type (:schema/type schema-info)]
    (cond
      (contains? #{:nil :maybe :any} type)
      :accept

      (= :seqable type)
      (if (some-> (get-in schema-info [:schema/props :min]) pos?)
        :reject
        :accept)

      (contains? #{:string :int :double :float :boolean
                   :keyword :symbol :map :map-of :vector :sequential
                   :set :tuple :re}
                 type)
      :reject

      :else
      :unknown)))

(defn- nil-acceptance
  [si]
  (case (:schema/type si)
    :or
    (combine-any
      (mapv (comp nil-acceptance schema-info)
            (g/children (:schema/compiled si))))

    :orn
    (combine-any
      (mapv (comp nil-acceptance schema-info #(nth % 2))
            (g/children (:schema/compiled si))))

    :and
    (combine-all
      (mapv (comp nil-acceptance schema-info)
            (g/children (:schema/compiled si))))

    (:malli.core/schema :ref)
    (let [compiled  (:schema/compiled si)
          unwrapped (unwrap-schema compiled)]
      (if (= unwrapped compiled)
        :unknown
        (nil-acceptance (schema-info unwrapped))))

    :maybe :accept
    :nil :accept

    (atomic-nil-acceptance si)))

(defn- logical-schema-type?
  [schema-type]
  (contains? #{:or :orn :and} schema-type))

(defn- logical-schema?
  [schema]
  (logical-schema-type? (g/type schema)))

(defn- path-prefix? [prefix path]
  (and (<= (count prefix) (count path))
       (= prefix (subvec path 0 (count prefix)))))

(defn- logical-child-at
  [schema seg]
  (case (g/type schema)
    (:or :and :alt)
    (when (integer? seg)
      (nth (vec (g/children schema)) seg nil))

    (:orn :altn)
    (some (fn [[k _ s]]
            (when (= k seg)
              s))
          (g/children schema))

    nil))

(defn- parent-logical-observations
  [param-candidate]
  (let [parent-schema (get-in param-candidate
                              [:param-candidate/parent
                               :param/schema-info
                               :schema/compiled])
        branch-path   (:param-candidate/schema-path param-candidate)]
    (loop [prefix    []
           remaining (seq branch-path)
           current   parent-schema
           acc       []]
      (if-not current
        acc
        (let [unwrapped (unwrap-schema current)
              acc'      (if (logical-schema? unwrapped)
                          (conj acc {:schema/path prefix
                                     :schema-info (schema-info unwrapped)})
                          acc)]
          (if-let [seg (first remaining)]
            (recur (conj prefix seg)
                   (next remaining)
                   (logical-child-at unwrapped seg)
                   acc')
            acc'))))))

(defn- governing-nil-observations
  [param-candidate observations]
  (let [parent-logical (parent-logical-observations param-candidate)
        logical-observations
                       (filterv #(logical-schema-type?
                                   (get-in % [:schema-info :schema/type]))
                                observations)]
    (->> observations
         (filter #(nil? (:value %)))
         (group-by :input/path)
         (map (fn [[input-path path-observations]]
                (let [shallowest (apply min-key #(count (:schema/path %)) path-observations)
                      enclosing  (cond-> (filterv (fn [{:keys [schema/path] :as obs}]
                                                    (and (= input-path (:input/path obs))
                                                         (path-prefix? path (:schema/path shallowest))))
                                                  logical-observations)
                                         (empty? input-path)
                                         (into (filter (fn [{:keys [schema/path]}]
                                                         (path-prefix? path (:schema/path shallowest)))
                                                       parent-logical)))
                      governing  (if (seq enclosing)
                                   (apply min-key #(count (:schema/path %)) enclosing)
                                   shallowest)]
                  {:schema/path           (:schema/path shallowest)
                   :input/path            input-path
                   :governing/schema-path (:schema/path governing)
                   :schema-info           (:schema-info governing)})))
         vec)))

(defn- classify-nilability-observation
  "Produce positive or negative evidence from a governing nil observation."
  [observation]
  (let [polarity (case (nil-acceptance (:schema-info observation))
                   :accept :supports
                   :reject :contradicts
                   :unknown nil)]
    (when polarity
      {:evidence/type         :nilability
       :evidence/polarity     polarity
       :schema/path           (:schema/path observation)
       :input/path            (:input/path observation)
       :governing/schema-path (:governing/schema-path observation)})))

(defn- collect-nilability-evidence
  "Classify nil observations without treating individual alternatives
   as independent constraints."
  [param-candidate observations]
  {:post [(g/coerce [:vector nilability-evidence-schema] %)]}
  (into []
        (keep classify-nilability-observation)
        (governing-nil-observations param-candidate observations)))

(defn- collect-type-evidence
  [observation]
  {:pre [(g/coerce schema-observation-schema observation)]
   :post [(g/coerce [:vector {:min 1} type-evidence-schema] %)]}
  (let [relation (type-relation observation)
        polarity (case relation
                   :match :supports
                   :mismatch :contradicts
                   :unknown :neutral)
        expected (observation-schema-type observation)
        actual   (value-schema-type (:value observation))]
    [(cond-> (merge
               (observation-paths observation)
               {:evidence/type     :type
                :evidence/polarity polarity
                :relation          relation})
             (some? expected) (assoc :expected/type expected)
             (some? actual) (assoc :actual/type actual))]))

(defn- predicate-schema?
  "Returns true for leaf constraint schemas whose validity is determined by
   a predicate, membership/equality check, or regex rather than container
   shape alone."
  [{:schema/keys [type]}]
  (or (symbol? type)
      (contains? #{:fn :enum := :re} type)))

(defn- collect-predicate-evidence
  "Collects pass/fail validation evidence for leaf constraint schemas (:fn,
   g/instance-schema, :enum, :=, :re, and predicate symbols).

   Uses exact-path Malli errors first; when no exact error was recorded
   (e.g., because the leaf passed inside a failing parent map, or because a
   sibling branch of an :or passed and Malli short-circuited), validates the
   value against the compiled leaf schema so we never emit false :supports
   for an unvisited failing :or branch. Guards against forcing unrealized
   LazySeqs and omits :re on non-strings (already captured by :type-observations)."
  [observation]
  {:pre  [(g/coerce schema-observation-schema observation)
          (predicate-schema? (:schema-info observation))]
   :post [(g/coerce [:vector predicate-evidence-schema] %)]}
  (let [{:keys [schema-info value errors]} observation
        schema-type      (:schema/type schema-info)
        compiled         (:schema/compiled schema-info)
        schema-path      (:schema/path observation)
        input-path       (:input/path observation)
        exact-err        (some (fn [err]
                                 (when (and (= schema-path (:normalized-path err))
                                            (= input-path (:in err)))
                                   err))
                               errors)
        unrealized-lazy? (and (instance? clojure.lang.LazySeq value)
                              (not (realized? value)))]
    (cond
      (and (= :re schema-type) (not (string? value)))
      []

      (and unrealized-lazy? (nil? exact-err))
      []

      :else
      (let [polarity   (cond
                         exact-err :contradicts
                         (g/valid? compiled value) :supports
                         :else :contradicts)
            schema-key (:schema/key schema-info)
            message    (:message exact-err)]
        [(cond-> (merge
                   (observation-paths observation)
                   {:evidence/type     :predicate
                    :evidence/polarity polarity
                    :predicate/type    schema-type})
                 (some? schema-key) (assoc :schema/key schema-key)
                 (some? message) (assoc :message message))]))))

(defn- collect-map-evidence [observation]
  {:pre  [(g/coerce schema-observation-schema observation)
          (= :map (observation-schema-type observation))]
   :post [(g/coerce [:vector map-evidence-schema] %)]}
  (let [{:keys [value]} observation]
    (if-not (map? value)
      []
      (let [compiled              (get-in observation [:schema-info :schema/compiled])
            closed?               (true? (:closed (compiled-schema-props observation)))
            entries               (g/children compiled)
            declared-keys         (into #{} (map first) entries)
            required-keys         (into #{}
                                        (keep (fn [[k props _]]
                                                (when-not (:optional props)
                                                  k)))
                                        entries)
            actual-keys           (into #{} (keys value))
            recognized-keys       (into #{} (filter declared-keys) actual-keys)
            unrecognized-keys     (into #{} (remove declared-keys) actual-keys)
            missing-required-keys (into #{} (remove actual-keys) required-keys)
            polarity              (cond
                                    (seq recognized-keys) :supports
                                    (or (seq missing-required-keys)
                                        (and closed? (seq unrecognized-keys))) :contradicts
                                    :else :neutral)]
        [(merge
           (observation-paths observation)
           {:evidence/type         :map
            :evidence/polarity     polarity
            :closed?               closed?
            :recognized-keys       recognized-keys
            :unrecognized-keys     unrecognized-keys
            :missing-required-keys missing-required-keys})]))))

(defn- collect-sequential-evidence [observation]
  {:pre  [(g/coerce schema-observation-schema observation)
          (sequential-schema? (:schema-info observation))]
   :post [(g/coerce [:vector sequential-evidence-schema] %)]}
  (let [{:keys [value]} observation]
    (if-not
      (case (observation-schema-type observation)
        :vector (vector? value)
        :sequential (sequential? value)
        :seqable (seqable? value)
        false)
      []
      (let [{:keys [min max]} (compiled-schema-props observation)
            unrealized-lazy? (and (instance? clojure.lang.LazySeq value)
                                  (not (realized? value)))
            value-count (when-not unrealized-lazy?
                          (count value))
            violates-bounds? (and (some? value-count)
                                  (or (and (some? min) (< value-count min))
                                      (and (some? max) (> value-count max))))
            polarity (cond
                       violates-bounds? :contradicts
                       (and (some? value-count) (or (some? min) (some? max))) :supports
                       :else :neutral)]
        [(cond-> (merge
                   (observation-paths observation)
                   {:evidence/type     :sequential
                    :evidence/polarity polarity})
                 (some? value-count) (assoc :value/count value-count)
                 (some? min) (assoc :min min)
                 (some? max) (assoc :max max))]))))

(defn- collect-set-evidence [observation]
  {:pre  [(g/coerce schema-observation-schema observation)
          (= :set (observation-schema-type observation))]
   :post [(g/coerce [:vector set-evidence-schema] %)]}
  (let [{:keys [value]} observation]
    (if-not (set? value)
      []
      (let [{:keys [min max]} (compiled-schema-props observation)
            value-count (count value)
            violates-bounds? (or (and (some? min) (< value-count min))
                                 (and (some? max) (> value-count max)))
            polarity (cond
                       violates-bounds? :contradicts
                       (or (some? min) (some? max)) :supports
                       :else :neutral)]
        [(cond-> (merge
                   (observation-paths observation)
                   {:evidence/type     :set
                    :evidence/polarity polarity
                    :value/count       value-count})
                 (some? min) (assoc :min min)
                 (some? max) (assoc :max max))]))))

(defn- collect-tuple-evidence [observation]
  {:pre  [(g/coerce schema-observation-schema observation)
          (= :tuple (observation-schema-type observation))]
   :post [(g/coerce [:vector tuple-evidence-schema] %)]}
  (let [{:keys [value]} observation]
    (if-not (vector? value)
      []
      (let [schema-count (count (g/children (get-in observation [:schema-info :schema/compiled])))
            value-count  (count value)
            polarity     (if (= schema-count value-count)
                           :supports
                           :contradicts)]
        [(merge
           (observation-paths observation)
           {:evidence/type     :tuple
            :evidence/polarity polarity
            :schema/count      schema-count
            :value/count       value-count})]))))

(defn- schema-path-prefix?
  [schema-path normalized-path]
  (and
    (<= (count schema-path)
        (count normalized-path))
    (every?
      true?
      (map
        (fn [schema-segment error-segment]
          (or (= :malli.core/in schema-segment)
              (= schema-segment error-segment)))
        schema-path
        normalized-path))))

(defn- input-children
  "Return the addressable children of a runtime value as [segment value] pairs.

  This defines the traversal semantics used for sequential/collection
  observations:
  - maps use their keys;
  - arrays and sequential values use numeric indexes;
  - sets use their members as both segment and value."
  [value]
  (cond
    (map? value)
    (seq value)

    (array-value? value)
    (map (fn [i]
           [i (aget value i)])
         (range (alength value)))

    (sequential? value)
    (when (or (not (instance? clojure.lang.LazySeq value))
              (realized? value))
      (map-indexed vector value))

    (set? value)
    (map (fn [x] [x x]) value)

    :else
    []))

(defn- relevant-errors
  "Return errors belonging to a schema node and its observed input subtree.

  Schema paths must match the observation's schema branch. Input paths
  are prefix-matched so a parent observation retains errors from its
  descendants, while a child observation receives only errors below
  that child."
  [schema-path input-path errors]
  (filterv (fn [{:keys [normalized-path in]}]
             (and (schema-path-prefix? schema-path normalized-path)
                  (path-prefix? input-path in)))
           errors))

(defn- walk-observations
  [schema schema-path value input-path all-errors]
  (let [raw-si       (schema-info schema)
        unwrapped    (unwrap-schema schema)
        unwrapped-si (schema-info unwrapped)
        si           (if (and (:schema/key raw-si)
                              (nil? (:schema/key unwrapped-si)))
                       (assoc unwrapped-si :schema/key (:schema/key raw-si))
                       unwrapped-si)
        errs         (relevant-errors schema-path input-path all-errors)
        obs          (cond-> {:schema/path schema-path
                              :input/path  input-path
                              :schema-info si
                              :value       value
                              :nullable?   (nullable-schema? si)}
                             (seq errs) (assoc :errors errs))
        children     (case (:schema/type si)
                       :map
                       (when (map? value)
                         (mapcat (fn [[k _ child-schema]]
                                   (when (contains? value k)
                                     (walk-observations
                                       child-schema
                                       (conj schema-path k)
                                       (get value k)
                                       (conj input-path k)
                                       all-errors)))
                                 (g/children unwrapped)))

                       :map-of
                       (when (map? value)
                         (let [[key-schema val-schema] (g/children unwrapped)]
                           (mapcat (fn [[k v]]
                                     (concat
                                       (walk-observations
                                         key-schema
                                         (conj schema-path 0)
                                         k
                                         (conj input-path k)
                                         all-errors)
                                       (walk-observations
                                         val-schema
                                         (conj schema-path 1)
                                         v
                                         (conj input-path k)
                                         all-errors)))
                                   value)))

                       (:vector :sequential :seqable)
                       (when (case (:schema/type si)
                               :vector (vector? value)
                               :sequential (sequential? value)
                               :seqable (seqable? value))
                         (let [elem-schema (first (g/children unwrapped))]
                           (when elem-schema
                             (mapcat (fn [[child-seg child-val]]
                                       (walk-observations
                                         elem-schema
                                         (conj schema-path 0)
                                         child-val
                                         (conj input-path child-seg)
                                         all-errors))
                                     (input-children value)))))

                       :set
                       (when (set? value)
                         (let [elem-schema (first (g/children unwrapped))]
                           (when elem-schema
                             (mapcat (fn [elem]
                                       (walk-observations
                                         elem-schema
                                         (conj schema-path 0)
                                         elem
                                         (conj input-path elem)
                                         all-errors))
                                     value))))

                       :tuple
                       (when (vector? value)
                         (let [elem-schemas (vec (g/children unwrapped))
                               n            (min (count elem-schemas) (count value))]
                           (mapcat (fn [i]
                                     (walk-observations
                                       (nth elem-schemas i)
                                       (conj schema-path i)
                                       (nth value i)
                                       (conj input-path i)
                                       all-errors))
                                   (range n))))

                       :maybe
                       (when (some? value)
                         (when-let [child-schema (first (g/children unwrapped))]
                           (walk-observations
                             child-schema
                             (conj schema-path 0)
                             value
                             input-path
                             all-errors)))

                       (:and :or)
                       (mapcat (fn [[i child-schema]]
                                 (walk-observations
                                   child-schema
                                   (conj schema-path i)
                                   value
                                   input-path
                                   all-errors))
                               (map-indexed vector (g/children unwrapped)))

                       :orn
                       (mapcat (fn [[branch-key _ child-schema]]
                                 (walk-observations
                                   child-schema
                                   (conj schema-path branch-key)
                                   value
                                   input-path
                                   all-errors))
                               (g/children unwrapped))

                       nil)]
    (into [obs] children)))

(defn- schema-observations
  "Discover reachable schema/value observations for one ParamCandidate.

  Observation discovery is driven by co-traversing the compiled schema
  alongside the actual argument, stepping transparently through
  :malli.core/schema and :ref wrappers so observation paths align with
  normalized error paths. This preserves positive structural evidence from
  valid nested values and terminates naturally on finite runtime arguments
  even for recursive schemas.

  The ParamCandidate still determines which schema branch is being
  considered. Its errors are attached to each observation afterward,
  and may therefore be empty."
  [param-candidate arg]
  {:pre [(g/coerce param-candidate-schema param-candidate)]
   :post [(vector? %)]}
  (let [candidate-schema-info (:param-candidate/schema-info param-candidate)
        candidate-schema-path (:param-candidate/schema-path param-candidate)
        errors (:param-candidate/errors param-candidate)
        compiled-schema (:schema/compiled candidate-schema-info)]
    (walk-observations compiled-schema candidate-schema-path arg [] errors)))

(defn- conj-evidence
  [evidence k items]
  (if (seq items)
    (update evidence k (fnil into []) items)
    evidence))

(defn- collect-param-evidence
  [param-candidate arg]
  {:pre  [(g/coerce param-candidate-schema param-candidate)]
   :post [(g/coerce evidence-schema %)]}
  (let [observations (schema-observations param-candidate arg)
        evidence     (reduce
                       (fn [evidence observation]
                         (let [schema-info (:schema-info observation)
                               schema-type (:schema/type schema-info)]
                           (cond-> (conj-evidence evidence :type-observations
                                                  (collect-type-evidence observation))
                                   (= :map schema-type)
                                   (conj-evidence :map-observations
                                                  (collect-map-evidence observation))

                                   (sequential-schema? schema-info)
                                   (conj-evidence :sequential-observations
                                                  (collect-sequential-evidence observation))

                                   (= :set schema-type)
                                   (conj-evidence :set-observations
                                                  (collect-set-evidence observation))

                                   (= :tuple schema-type)
                                   (conj-evidence :tuple-observations
                                                  (collect-tuple-evidence observation))

                                   (predicate-schema? schema-info)
                                   (conj-evidence :predicate-observations
                                                  (collect-predicate-evidence observation)))))
                       {}
                       observations)
        nilability (collect-nilability-evidence param-candidate observations)]
    (cond-> evidence
            (seq nilability)
            (assoc :nilability-evidence nilability))))

(defn collect-evidence
  [err]
  {:pre [(g/coerce parse-error-schema err)]
   :post [(g/coerce evidence-annotated-parse-error-schema %)]}
  (let [argv (:argv err)]
    (update err :arity-candidates
            (fn [arity-candidates]
              (mapv
                (fn [arity-candidate]
                  (update arity-candidate :param-candidates
                          (fn [param-candidates]
                            (reduce-kv
                              (fn [result pos candidates]
                                (assoc result pos
                                              (reduce-kv
                                                (fn [result schema-path candidate]
                                                  (assoc result schema-path
                                                                (assoc candidate
                                                                  :param-candidate/evidence
                                                                  (collect-param-evidence
                                                                    candidate
                                                                    (get argv pos)))))
                                                (empty candidates)
                                                candidates)))
                              (empty param-candidates)
                              param-candidates))))
                arity-candidates)))))

(comment
  [(schema-info :string)
   (schema-info [:maybe :string])
   (schema-info [:and [:map [:a {:optional true} :int] [:b :int]] [:fn (fn [m] (= (:b m) 42))]])
   (schema-info [:or :string :int])
   (schema-info [:vector :string])
   (schema-info [:tuple :string :int])]
  )

#! /evidence-collection
#!----------------------------------------------------------------------------------------------------------------------
#! deep-filtering

;; Selection should operate at the ArityCandidate level, after evidence
;; has been collected for its positional candidates. Each ArityCandidate
;; represents a complete interpretation of the invocation. Its evidence
;; should retain positional context, schema identity, schema path, input
;; path, and the observation from which it was derived.
;;
;; The central purpose of selection is to compare competing interpretations
;; using positive evidence gathered from reachable schema/value pairs.
;; When an actual value exhibits structure expected by a candidate's
;; schema, that match supports the candidate. Examples include recognized
;; map keys, compatible nested values, and successful matches against
;; more specific schema structure. These matches are meaningful even
;; when the corresponding observations have no validation errors.
;;
;; Positive evidence must be accumulated independently for each candidate.
;; For example, when evaluating (bq/list-datasets {:projectId 42}), a
;; candidate whose schema recognizes :projectId should receive positive
;; key-match evidence. This is affirmative support for that interpretation,
;; not merely an absence of a validation error.
;;
;; Lack of a particular match is not automatically negative evidence.
;; A candidate should not be penalized merely because another candidate
;; recognizes a key or structure that it does not. Evidence should only
;; distinguish candidates when there is a meaningful basis for comparison.
;; Unknown, unavailable, or inconclusive evidence remains neutral.
;;
;; Evidence should be compared structurally rather than reduced to a
;; confidence score or simple count. One candidate should eliminate
;; another only when its evidence strictly dominates the other's. When
;; evidence is incomparable, both candidates should survive. Selection
;; should never force a winner when the observations do not justify one.
;;
;; Error information remains useful context, but the number of errors
;; alone should not determine the result. Earlier shallow filtering stages
;; already handle basic error-count and type distinctions. Deep selection
;; should focus on discriminating structural evidence from actual values,
;; including positive matches in otherwise valid nested structures.
;;
;; Care is needed when aggregating positional evidence: observations can
;; overlap, since a parent schema observation may contain the same nested
;; structure as one of its child observations. Selection should preserve
;; evidence provenance and avoid treating duplicated observations as
;; independent support.
;;
;; The result should be the surviving ArityCandidates, with their evidence
;; retained for rendering. This gives the renderer access to the structural
;; matches that supported a decision, while preserving ambiguity when the
;; available evidence cannot distinguish the remaining interpretations.

;; ---------------------------------------------------------------------------------------------------------------------
;; Order algebra & Pareto frontier extraction
;;
;; All comparisons return one of four strict-partial-order outcomes:
;;   :better        — left strictly beats right on this dimension/aggregate
;;   :worse         — right strictly beats left
;;   :tie           — indistinguishable (equal on all compared dimensions)
;;   :incomparable  — left wins on at least one dimension and right wins on another

(defn- combine-relations
  "Aggregates pairwise order relations across independent dimensions.
   Any conflict (:better alongside :worse, or any :incomparable) yields :incomparable
   so ambiguous candidates are never collapsed by arbitrary tie-breaking."
  [relations]
  (let [rs (set relations)]
    (cond
      (contains? rs :incomparable) :incomparable
      (and (contains? rs :better) (contains? rs :worse)) :incomparable
      (contains? rs :better) :better
      (contains? rs :worse) :worse
      :else :tie)))

(defn- pareto-frontier
  "Retains every item not strictly dominated (`:better`) by any other item.
   Ties and incomparable items remain together on the frontier."
  [cmp items]
  (let [items (vec items)]
    (if (<= (count items) 1)
      items
      (let [frontier (filterv
                       (fn [candidate]
                         (not-any?
                           (fn [other]
                             (and (not (identical? other candidate))
                                  (= :better (cmp other candidate))))
                           items))
                       items)]
        (assert (seq frontier) "Pareto frontier cannot be empty for a strict partial order")
        frontier))))

(defn- compare-subset-greater
  "Set comparison where strictly larger supersets are :better (e.g. recognized keys)."
  [a b]
  (cond
    (= a b) :tie
    (set/superset? a b) :better
    (set/subset? a b) :worse
    :else :incomparable))

(defn- compare-subset-fewer
  "Set comparison where strictly smaller subsets are :better (e.g. missing required keys)."
  [a b]
  (cond
    (= a b) :tie
    (set/subset? a b) :better
    (set/superset? a b) :worse
    :else :incomparable))

(defn- compare-rank
  "Numeric rank comparison where higher rank is :better."
  [a b]
  (cond
    (< b a) :better
    (< a b) :worse
    :else :tie))

;; ---------------------------------------------------------------------------------------------------------------------
;; :input/path-indexed evidence normalization (wrapper deduplication)
;;
;; Stacked wrappers (:maybe, :and, registered refs) produce multiple observations at
;; the same :input/path. Indexing by :input/path collapses wrapper chains to at most
;; one summary per channel per value location so wrapping does not inflate support.

(defn- summarize-polarity
  "Collapse observations at one :input/path for an atomic channel.
   Returns :supports, :contradicts, or nil (omitted when only :neutral)."
  [observations]
  (cond
    (some #(= :supports (:evidence/polarity %)) observations) :supports
    (some #(= :contradicts (:evidence/polarity %)) observations) :contradicts
    :else nil))

(defn- compare-map-observations
  "Lexicographic strict partial order over multi-faceted map evidence:
   1. Primary: recognized keys (strict superset wins; disjoint/overlapping sets are :incomparable).
   2. Secondary (only when recognized keys are identical):
      - Open map tolerates unrecognized keys better than closed map (when extra keys exist).
      - Fewer missing required keys wins (only when at least one key was recognized, so
        all-optional maps with 0 recognized keys do not beat maps with required keys)."
  [map-a map-b]
  (let [rec-rel (compare-subset-greater (:recognized-keys map-a)
                                        (:recognized-keys map-b))]
    (if (not= :tie rec-rel)
      rec-rel
      (combine-relations
        (cond-> []
                (seq (:unrecognized-keys map-a))
                (conj (compare-rank (if (:closed? map-a) 0 1)
                                    (if (:closed? map-b) 0 1)))

                (seq (:recognized-keys map-a))
                (conj (compare-subset-fewer (:missing-required-keys map-a)
                                            (:missing-required-keys map-b))))))))

(defn- summarize-map-observations
  "Reduce multiple map observations at the same :input/path (e.g., from :and) to
   a single representative map summary on the Pareto frontier."
  [maps]
  (if (= 1 (count maps))
    (first maps)
    (let [best (pareto-frontier compare-map-observations maps)]
      (if (= 1 (count best))
        (first best)
        {:recognized-keys       (apply set/union (map :recognized-keys best))
         :unrecognized-keys     (apply set/intersection (map :unrecognized-keys best))
         :missing-required-keys (apply set/intersection (map :missing-required-keys best))
         :closed?               (boolean (every? :closed? best))}))))

(defn- normalize-param-evidence
  "Index a ParamCandidate's :param-candidate/evidence by :input/path, omitting
   absent/neutral channel entries so internal summaries carry no nil values."
  [param-candidate]
  (let [evidence  (:param-candidate/evidence param-candidate)
        by-path   (fn [k] (group-by :input/path (get evidence k)))
        types     (by-path :type-observations)
        maps      (by-path :map-observations)
        preds     (by-path :predicate-observations)
        cards     (group-by :input/path
                            (concat (:sequential-observations evidence)
                                    (:set-observations evidence)
                                    (:tuple-observations evidence)))
        nils      (by-path :nilability-evidence)
        all-paths (into #{[]}
                        (comp (mapcat val)
                              (map :input/path))
                        evidence)]
    (into {}
          (map (fn [input-path]
                 (let [type-pol    (summarize-polarity (get types input-path))
                       map-obs     (get maps input-path)
                       map-summary (when (seq map-obs)
                                     (summarize-map-observations map-obs))
                       pred-pol    (summarize-polarity (get preds input-path))
                       card-pol    (summarize-polarity (get cards input-path))
                       nil-pol     (summarize-polarity (get nils input-path))
                       summary     (cond-> {}
                                           type-pol (assoc :type type-pol)
                                           map-summary (assoc :map map-summary)
                                           pred-pol (assoc :predicate pred-pol)
                                           card-pol (assoc :cardinality card-pol)
                                           nil-pol (assoc :nilability nil-pol))]
                   [input-path summary])))
          all-paths)))

;; ---------------------------------------------------------------------------------------------------------------------
;; Two-tier Pareto comparison (Tier 1: ParamCandidates, Tier 2: ArityCandidates)

(defn- compare-atomic-channel
  "Compare an atomic channel (:type, :predicate, :cardinality, :nilability) at one :input/path.
   At root or when both candidates reached the nested path, full {:supports 2, nil 1, :contradicts 0}
   ordering applies. When only one candidate descended into a nested path (e.g., via a recognized
   map key), only affirmative :supports counts so unreached paths never penalize deeper inspection."
  [root? both-reached? status-a status-b]
  (if (or root? both-reached?)
    (let [rank {nil 1 :supports 2 :contradicts 0}]
      (compare-rank (get rank status-a) (get rank status-b)))
    (compare-rank (if (= :supports status-a) 1 0)
                  (if (= :supports status-b) 1 0))))

(defn- compare-map-channel
  "Compare map summaries at one :input/path. If only one candidate inspected a map here,
   it wins only when it actually recognized keys."
  [map-a map-b]
  (cond
    (and map-a map-b) (compare-map-observations map-a map-b)
    map-a             (if (seq (:recognized-keys map-a)) :better :tie)
    map-b             (if (seq (:recognized-keys map-b)) :worse :tie)
    :else             :tie))

(defn- compare-path-summaries
  "Compare all evidence dimensions at a single :input/path."
  [input-path summary-a summary-b]
  (let [root?         (empty? input-path)
        both-reached? (and (some? summary-a) (some? summary-b))]
    (combine-relations
      [(compare-atomic-channel root? both-reached? (:type summary-a) (:type summary-b))
       (compare-map-channel (:map summary-a) (:map summary-b))
       (compare-atomic-channel root? both-reached? (:predicate summary-a) (:predicate summary-b))
       (compare-atomic-channel root? both-reached? (:cardinality summary-a) (:cardinality summary-b))
       (compare-atomic-channel root? both-reached? (:nilability summary-a) (:nilability summary-b))])))

(defn- compare-normalized-evidence
  "Compare two normalized ParamCandidate evidence maps across every observed :input/path."
  [norm-a norm-b]
  (let [paths (set/union (set (keys norm-a)) (set (keys norm-b)))]
    (combine-relations
      (map (fn [input-path]
             (compare-path-summaries input-path
                                     (get norm-a input-path)
                                     (get norm-b input-path)))
           paths))))

(defn- prune-param-candidates
  "Tier 1: keep only Pareto-undominated ParamCandidates at one argument position."
  [param-candidates-map]
  (if (<= (count param-candidates-map) 1)
    param-candidates-map
    (let [entries   (mapv (fn [[schema-path pc]]
                            {:schema-path schema-path
                             :pc          pc
                             :norm        (normalize-param-evidence pc)})
                          param-candidates-map)
          survivors (pareto-frontier
                      (fn [a b]
                        (compare-normalized-evidence (:norm a) (:norm b)))
                      entries)]
      (into (array-map)
            (map (juxt :schema-path :pc))
            survivors))))

(defn- compare-param-frontiers
  "Lift ParamCandidate dominance to compare two failed positions that may each
   retain multiple incomparable ParamCandidate union branches."
  [norms-a norms-b]
  (let [a-beats-all-b? (every? (fn [nb]
                                 (some #(= :better (compare-normalized-evidence % nb)) norms-a))
                               norms-b)
        b-beats-all-a? (every? (fn [na]
                                 (some #(= :better (compare-normalized-evidence % na)) norms-b))
                               norms-a)
        ties?          (and (every? (fn [nb]
                                      (some #(= :tie (compare-normalized-evidence % nb)) norms-a))
                                    norms-b)
                            (every? (fn [na]
                                      (some #(= :tie (compare-normalized-evidence % na)) norms-b))
                                    norms-a))]
    (cond
      a-beats-all-b? :better
      b-beats-all-a? :worse
      ties?          :tie
      :else          :incomparable)))

(defn- arity-positional-norms
  [arity-candidate]
  (reduce-kv (fn [acc pos pcs]
               (assoc acc pos (mapv normalize-param-evidence (vals pcs))))
             {}
             (:param-candidates arity-candidate)))

(defn- compare-arity-candidates
  "Tier 2: compare two ArityCandidates componentwise across all positional arguments.
   A position absent from :param-candidates (zero errors) is Top (⊤) and strictly
   dominates any failed position."
  [arity-count norms-by-pos-a norms-by-pos-b]
  (combine-relations
    (map (fn [pos]
           (let [na (get norms-by-pos-a pos)
                 nb (get norms-by-pos-b pos)]
             (cond
               (and (empty? na) (empty? nb)) :tie
               (empty? na)                   :better
               (empty? nb)                   :worse
               :else                         (compare-param-frontiers na nb))))
         (range arity-count))))

(defn deep-filter-candidates
  "Applies two-tier Pareto dominance filtering over collected evidence:
   1. Prunes strictly dominated ParamCandidate branches within each failed position.
   2. Prunes strictly dominated ArityCandidates across all argument positions.
   Ties and incomparable interpretations are preserved with their evidence intact."
  [err]
  {:pre  [(g/coerce evidence-annotated-parse-error-schema err)]
   :post [(g/coerce evidence-annotated-parse-error-schema %)]}
  (let [pruned-arities
        (mapv (fn [arity-candidate]
                (update arity-candidate :param-candidates
                        (fn [pcs-by-pos]
                          (reduce-kv (fn [acc pos pcs]
                                       (assoc acc pos (prune-param-candidates pcs)))
                                     (empty pcs-by-pos)
                                     pcs-by-pos))))
              (:arity-candidates err))
        surviving-arities
        (if (<= (count pruned-arities) 1)
          pruned-arities
          (let [arity-count (count (:argv err))
                annotated   (mapv (fn [arity]
                                    {:arity arity
                                     :norms (arity-positional-norms arity)})
                                  pruned-arities)
                survivors   (pareto-frontier
                              (fn [a b]
                                (compare-arity-candidates arity-count (:norms a) (:norms b)))
                              annotated)]
            (mapv :arity survivors)))]
    (assoc err :arity-candidates surviving-arities)))

;; ---------------------------------------------------------------------------------------------------------------------
;; Safe bounded printing & invocation markers

(def ^:dynamic *safe-str-max-chars* 180)
(def ^:dynamic *safe-str-print-length* 12)
(def ^:dynamic *safe-str-print-level* 4)
(def ^:dynamic *safe-str-segment-limit* 16)

(defn- truncate-str
  [s]
  (if (> (count s) *safe-str-segment-limit*)
    (str (subs s 0 *safe-str-segment-limit*) "…")
    s))

(defn safe-str
  "Bounded, cycle-aware printer. Never forces unrealized LazySeqs."
  [x]
  (let [writer (StringWriter.)
        seen   (IdentityHashMap.)]
    (binding [*out*          writer
              *print-length* *safe-str-print-length*
              *print-level*  *safe-str-print-level*]
      (letfn [(print-bounded [v level]
                (if (and (instance? Object v)
                         (not (keyword? v))
                         (not (symbol? v))
                         (not (number? v))
                         (not (string? v))
                         (not (char? v))
                         (not (boolean? v))
                         (not (nil? v)))
                  (if (.containsKey seen v)
                    (print "#ref")
                    (do
                      (.put seen v true)
                      (try
                        (print-truncated v level)
                        (finally
                          (.remove seen v)))))
                  (print-truncated v level)))

              (print-seq-items [xs open-delim close-delim sep level]
                (print open-delim)
                (when xs
                  (loop [items xs
                         i     0]
                    (when (pos? i)
                      (print sep))
                    (print-bounded (first items) (inc level))
                    (let [n (next items)]
                      (if (and n (< (inc i) *safe-str-print-length*))
                        (recur n (inc i))
                        (when n
                          (print (str sep "…")))))))
                (print close-delim))

              (print-truncated [v level]
                (if (>= level *safe-str-print-level*)
                  (print "#")
                  (cond
                    (or (nil? v)
                        (boolean? v)
                        (char? v)
                        (keyword? v)
                        (symbol? v)
                        (number? v))
                    (pr v)

                    (string? v)
                    (pr (truncate-str v))

                    (bytes? v)
                    (let [n (alength ^bytes v)]
                      (if (> n *safe-str-segment-limit*)
                        (print (str "#bytes[" n "]("
                                    (subs (String. ^bytes v "UTF-8") 0 *safe-str-segment-limit*)
                                    "…)"))
                        (print (str "#bytes[" n "]"))))

                    (and (instance? clojure.lang.LazySeq v)
                         (not (realized? v)))
                    (print "#<LazySeq (unrealized)>")

                    (array-value? v)
                    (let [n (alength v)]
                      (print "#array[")
                      (loop [i 0]
                        (when (and (< i n) (< i *safe-str-print-length*))
                          (when (pos? i)
                            (print " "))
                          (print-bounded (aget v i) (inc level))
                          (recur (inc i))))
                      (when (> n *safe-str-print-length*)
                        (print " …"))
                      (print "]"))

                    (map? v)
                    (let [s (seq v)]
                      (print "{")
                      (when s
                        (loop [xs s
                               i  0]
                          (when (pos? i)
                            (print ", "))
                          (let [[mk mv] (first xs)]
                            (print-bounded mk (inc level))
                            (print " ")
                            (print-bounded mv (inc level)))
                          (let [n (next xs)]
                            (if (and n (< (inc i) *safe-str-print-length*))
                              (recur n (inc i))
                              (when n
                                (print ", …"))))))
                      (print "}"))

                    (set? v)
                    (print-seq-items (seq v) "#{" "}" " " level)

                    (vector? v)
                    (print-seq-items (seq v) "[" "]" " " level)

                    (seq? v)
                    (print-seq-items (seq v) "(" ")" " " level)

                    (seqable? v)
                    (print-seq-items (seq v) "[" "]" " " level)

                    :else
                    (print (str "#<" (.getName (class v)) ">")))))]
        (print-bounded x 0)
        (flush)
        (let [s (.toString writer)]
          (if (> (count s) *safe-str-max-chars*)
            (str (subs s 0 *safe-str-max-chars*) "…")
            s))))))

(defn- invocation-with-markers
  [facade argv errors-by-pos]
  (str "(" (or facade 'call)
       (when (seq argv)
         (str " "
              (string/join
                " "
                (map-indexed
                  (fn [index _]
                    (if (seq (get errors-by-pos index))
                      "❌"
                      "✅"))
                  argv))))
       ")"))

;; ---------------------------------------------------------------------------------------------------------------------
;; Render IR schemas

(def render-problem-schema
  [:map {:closed true}
   [:input/path malli-path-schema]
   [:schema/path malli-path-schema]
   [:message :string]
   [:expected {:optional true} :string]
   [:received {:optional true} :string]
   [:error/type {:optional true} :keyword]])

(def render-match-schema
  [:map {:closed true}
   [:input/path malli-path-schema]
   [:kind [:enum :recognized-keys :predicate :nilability :cardinality]]
   [:summary :string]
   [:keys {:optional true} [:vector {:min 1} :any]]])

(def render-param-branch-schema
  [:map {:closed true}
   [:schema/path malli-path-schema]
   [:schema/key {:optional true} :keyword]
   [:expected :string]
   [:expected/mode {:optional true} [:enum :any-of :all-of]]
   [:expected/items {:optional true} [:vector {:min 1} :string]]
   [:matches {:optional true} [:vector {:min 1} render-match-schema]]
   [:problems [:vector {:min 1} render-problem-schema]]
   [:error/value {:optional true} :string]])

(def render-param-schema
  [:map {:closed true}
   [:pos :int]
   [:param/name :any]
   [:schema/key {:optional true} :keyword]
   [:status [:enum :ok :error]]
   [:expected :string]
   [:branches {:optional true} [:vector {:min 1} render-param-branch-schema]]])

(def render-where-binding-schema
  [:map {:closed true}
   [:label :string]
   [:schema :string]])

(def render-arity-schema
  [:map {:closed true}
   [:name {:optional true} 'some?]
   [:signature :string]
   [:markers :string]
   [:where {:optional true} [:vector {:min 1} render-where-binding-schema]]
   [:params [:vector render-param-schema]]])

(def render-model-schema
  [:map {:closed true}
   [:facade {:optional true} :any]
   [:arity :int]
   [:unambiguous? :boolean]
   [:markers {:optional true} :string]
   [:where {:optional true} [:vector {:min 1} render-where-binding-schema]]
   [:arities [:vector {:min 1} render-arity-schema]]
   [:suggested-forms {:optional true} [:vector {:min 1} :any]]])

;; ---------------------------------------------------------------------------------------------------------------------
;; Schema description (traversal separated from semantic descriptors)

(defn- describe-bounds
  [base {:keys [min max]} unit]
  (cond
    (and (some? min) (= min max))
    (str base " (exact " min (when unit (str " " unit)) ")")

    (and (some? min) (some? max))
    (str base " (" min ".." max (when unit (str " " unit)) ")")

    (some? min)
    (str base " (min " min (when unit (str " " unit)) ")")

    (some? max)
    (str base " (max " max (when unit (str " " unit)) ")")

    :else
    base))

(defn- describe-symbol-predicate
  [sym]
  (case sym
    number? "number"
    inst? "instant"
    decimal? "decimal"
    char? "character"
    float? "float"
    int? "integer"
    string? "string"
    boolean? "boolean"
    keyword? "keyword"
    symbol? "symbol"
    nil? "nil"
    (name sym)))

(defn describe-schema
  "Produces a concise human-readable description of a schema, honoring
   :description/:title properties, schema identity keys, and structural constraints."
  ([schema]
   (describe-schema schema #{} 0))
  ([schema seen depth]
   (let [compiled (if (m/schema? schema) schema (g/schema schema))
         si       (schema-info compiled)
         props    (or (:schema/props si) (g/properties compiled) {})
         stype    (:schema/type si)
         form     (:schema/form si)]
     (cond
       (or (:description props) (:title props))
       (str (or (:description props) (:title props)))

       (contains? #{:malli.core/schema :ref} stype)
       (if-let [named (or (:schema/key si)
                          (:schema/referent si)
                          (when (keyword? form) form))]
         (pr-str named)
         (if (or (>= depth 3) (contains? seen form))
           "..."
           (let [derefed (m/deref compiled)]
             (if (or (nil? derefed) (= derefed compiled))
               "schema"
               (describe-schema derefed (conj seen form) (inc depth))))))

       (>= depth 3)
       (if (keyword? stype) (name stype) (str stype))

       (symbol? stype)
       (describe-symbol-predicate stype)

       :else
       (case stype
         :string  (describe-bounds "string" props "chars")
         :int     (describe-bounds "integer" props nil)
         :double  (describe-bounds "double" props nil)
         :float   (describe-bounds "float" props nil)
         :boolean "boolean"
         :keyword "keyword"
         :symbol  "symbol"
         :nil     "nil"
         :any     "any value"

         :enum
         (let [vals (g/children compiled)]
           (str "one of "
                (string/join ", " (map safe-str (take 5 vals)))
                (when (> (count vals) 5) ", …")))

         :=
         (str "exact value " (safe-str (first (g/children compiled))))

         :re
         (str "string matching #\"" (first (g/children compiled)) "\"")

         :fn
         (let [err-msg (:error/message props)]
           (cond
             (and (string? err-msg) (string/starts-with? err-msg "not an instance of "))
             (str "instance of " (subs err-msg (count "not an instance of ")))

             (string? err-msg)
             err-msg

             :else
             "predicate"))

         :maybe
         (if-let [child (first (g/children compiled))]
           (str (describe-schema child seen (inc depth)) " or nil")
           "nullable value")

         (:vector :sequential :seqable :set)
         (let [label (case stype
                       :vector "vector"
                       :sequential "sequence"
                       :seqable "seqable"
                       :set "set")
               elem  (first (g/children compiled))
               base  (if elem
                       (str label " of " (describe-schema elem seen (inc depth)))
                       label)]
           (describe-bounds base props "elements"))

         :tuple
         (let [elems (map #(describe-schema % seen (inc depth)) (g/children compiled))]
           (str "tuple of [" (string/join ", " elems) "]"))

         :map
         (let [entries (g/children compiled)
               prefix  (if (:closed props) "closed map" "map")]
           (if (empty? entries)
             (str "empty " prefix)
             (let [sorted (sort-by (fn [[_ kprops _]] (if (:optional kprops) 1 0)) entries)
                   ks     (map (fn [[k kprops _]]
                                 (str (safe-str k) (when (:optional kprops) "?")))
                               (take 5 sorted))]
               (str prefix " (" (string/join ", " ks)
                    (when (> (count entries) 5) ", …")
                    ")"))))

         :map-of
         (let [[k-schema v-schema] (g/children compiled)]
           (str "map of " (describe-schema k-schema seen (inc depth))
                " to " (describe-schema v-schema seen (inc depth))))

         :and
         (let [descs    (map #(describe-schema % seen (inc depth)) (g/children compiled))
               filtered (remove #{"predicate"} descs)
               chosen   (distinct (if (seq filtered) filtered descs))]
           (string/join " and " chosen))

         (:or :orn)
         (let [children (if (= :orn stype)
                          (map #(nth % 2) (g/children compiled))
                          (g/children compiled))
               descs    (distinct (map #(describe-schema % seen (inc depth)) children))]
           (string/join " or " descs))

         (if (keyword? stype) (name stype) "valid value"))))))

(defn- build-expected-outline
  "Decomposes top-level :maybe/:or/:orn/:and schemas into outline items when
   multiple distinct expectations exist, preserving single-line `describe-schema`
   for atomic schemas and named references."
  [schema]
  (let [compiled (if (m/schema? schema) schema (g/schema schema))
        si       (schema-info compiled)
        props    (or (:schema/props si) (g/properties compiled) {})
        stype    (:schema/type si)
        expected (describe-schema compiled)]
    (cond
      (or (:description props)
          (:title props)
          (contains? #{:malli.core/schema :ref} stype))
      {:expected expected}

      (= :maybe stype)
      (let [child      (first (g/children compiled))
            child-type (when child (g/type child))
            base-items (cond
                         (nil? child) []
                         (= :or child-type) (mapv describe-schema (g/children child))
                         (= :orn child-type) (mapv (comp describe-schema #(nth % 2)) (g/children child))
                         :else [(describe-schema child)])
            items      (vec (distinct (conj base-items "nil")))]
        (if (> (count items) 1)
          {:expected       expected
           :expected/mode  :any-of
           :expected/items items}
          {:expected expected}))

      (contains? #{:or :orn} stype)
      (let [children (if (= :orn stype)
                       (map #(nth % 2) (g/children compiled))
                       (g/children compiled))
            items    (vec (distinct (map describe-schema children)))]
        (if (> (count items) 1)
          {:expected       expected
           :expected/mode  :any-of
           :expected/items items}
          {:expected expected}))

      (= :and stype)
      (let [descs    (mapv describe-schema (g/children compiled))
            filtered (remove #{"predicate"} descs)
            items    (vec (distinct (if (seq filtered) filtered descs)))]
        (if (> (count items) 1)
          {:expected       expected
           :expected/mode  :all-of
           :expected/items items}
          {:expected expected}))

      :else
      {:expected expected})))

;; ---------------------------------------------------------------------------------------------------------------------
;; Render IR construction & text formatting

(defn- extract-render-matches
  "Collect concise positive structural matches from a ParamCandidate's evidence."
  [evidence]
  (let [map-matches  (for [obs (:map-observations evidence)
                           :let [sorted-keys (vec (sort-by pr-str (:recognized-keys obs)))]
                           :when (seq sorted-keys)]
                       {:input/path (:input/path obs)
                        :kind       :recognized-keys
                        :summary    (str "recognized keys: "
                                         (string/join ", " (map safe-str sorted-keys)))
                        :keys       sorted-keys})
        pred-matches (for [obs (:predicate-observations evidence)
                           :when (= :supports (:evidence/polarity obs))]
                       {:input/path (:input/path obs)
                        :kind       :predicate
                        :summary    (str "matched " (or (:schema/key obs) (:predicate/type obs)))})
        nil-matches  (for [obs (:nilability-evidence evidence)
                           :when (= :supports (:evidence/polarity obs))]
                       {:input/path (:input/path obs)
                        :kind       :nilability
                        :summary    "nil accepted"})
        card-matches (for [obs (concat (:sequential-observations evidence)
                                       (:set-observations evidence)
                                       (:tuple-observations evidence))
                           :when (= :supports (:evidence/polarity obs))]
                       {:input/path (:input/path obs)
                        :kind       :cardinality
                        :summary    (cond
                                      (= :tuple (:evidence/type obs))
                                      (str "tuple size " (:value/count obs))

                                      (some? (:value/count obs))
                                      (str "count " (:value/count obs) " within bounds")

                                      :else
                                      "valid bounds")})]
    (loop [items (concat map-matches pred-matches nil-matches card-matches)
           seen  #{}
           acc   []]
      (if-let [m (first items)]
        (let [sig [(:input/path m) (:kind m) (:summary m)]]
          (if (contains? seen sig)
            (recur (next items) seen acc)
            (recur (next items) (conj seen sig) (conj acc m))))
        acc))))

(defn- build-render-problem
  [err]
  (let [message     (or (:message err) "invalid value")
        err-type    (:type err)
        schema      (:schema err)
        schema-path (or (:local-path err) (:normalized-path err) (:path err))
        input-path  (:in err)]
    (cond-> {:input/path  input-path
             :schema/path schema-path
             :message     message}
            (some? err-type)
            (assoc :error/type err-type)

            (= :malli.core/missing-key err-type)
            (as-> p
                  (let [missing-key  (last input-path)
                        entry-schema (some (fn [[k _ s]]
                                             (when (= k missing-key) s))
                                           (g/children schema))]
                    (cond-> p
                            entry-schema (assoc :expected (describe-schema entry-schema)))))

            (= :malli.core/extra-key err-type)
            (assoc :received (safe-str (:value err)))

            (not (contains? #{:malli.core/missing-key :malli.core/extra-key} err-type))
            (as-> p
                  (cond-> (assoc p :received (safe-str (:value err)))
                          (or (contains? #{"invalid type" "unknown error"} message)
                              (not (string/includes? message "should")))
                          (assoc :expected (describe-schema schema)))))))

(defn- project-error-value
  "Project the portion of arg implicated by a ParamCandidate's errors without forcing
   unrealized LazySeqs or producing noisy nil projections."
  [param-candidate arg]
  (let [unrealized-lazy? (and (instance? clojure.lang.LazySeq arg)
                              (not (realized? arg)))
        errors           (:param-candidate/errors param-candidate)]
    (when (and (not unrealized-lazy?)
               (or (map? arg) (vector? arg) (set? arg) (sequential? arg))
               (some (comp seq :in) errors))
      (when-some [projected (me/error-value {:value arg :errors errors})]
        (safe-str projected)))))

(defn- param-display-name
  [pos param]
  (let [n (:param/name param)]
    (cond
      (or (keyword? n) (symbol? n)) (name n)
      (some? n) (safe-str n)
      :else (str "arg" pos))))

(defn- named-schema-key
  [schema]
  (let [si (schema-info schema)]
    (or (:schema/key si) (:schema/referent si))))

(defn- branch-schema-keys
  "Walks `:param-candidate/schema-path` from the parameter's root schema and returns
   all named schema keys encountered along the path in root-to-leaf order."
  [param-candidate]
  (let [parent-schema (get-in param-candidate [:param-candidate/parent :param/schema-info :schema/compiled])
        branch-path   (:param-candidate/schema-path param-candidate)
        collect-chain (fn [schema]
                        (loop [cur  schema
                               seen #{}
                               ks   []]
                          (if (nil? cur)
                            [nil ks]
                            (let [k    (named-schema-key cur)
                                  ks'  (if (and k (not= k (peek ks)))
                                         (conj ks k)
                                         ks)
                                  form (g/form cur)]
                              (if (or (contains? seen form)
                                      (not (contains? #{:ref :malli.core/schema} (g/type cur))))
                                [cur ks']
                                (let [derefed (m/deref cur)]
                                  (if (or (nil? derefed) (= derefed cur))
                                    [cur ks']
                                    (recur derefed (conj seen form) ks'))))))))]
    (loop [remaining (seq branch-path)
           current   parent-schema
           acc       []]
      (if-not current
        acc
        (let [[unwrapped found] (collect-chain current)
              acc' (reduce (fn [v k] (if (= k (peek v)) v (conj v k))) acc found)]
          (if-let [seg (first remaining)]
            (recur (next remaining)
                   (logical-child-at unwrapped seg)
                   acc')
            acc'))))))

(defn- build-render-branch
  [param-candidate arg]
  (let [si        (:param-candidate/schema-info param-candidate)
        evidence  (:param-candidate/evidence param-candidate)
        matches   (extract-render-matches evidence)
        problems  (->> (:param-candidate/errors param-candidate)
                       (mapv build-render-problem)
                       (sort-by (juxt (comp #(mapv pr-str %) :input/path)
                                      (comp #(mapv pr-str %) :schema/path)))
                       vec)
        err-val   (project-error-value param-candidate arg)
        sch-key   (or (:schema/key si)
                      (:schema/referent si)
                      (last (branch-schema-keys param-candidate)))]
    (cond-> (merge {:schema/path (:param-candidate/schema-path param-candidate)
                    :problems    problems}
                   (build-expected-outline (:schema/compiled si)))
            (some? sch-key) (assoc :schema/key sch-key)
            (seq matches)   (assoc :matches matches)
            (some? err-val) (assoc :error/value err-val))))

(defn- describe-param-binding
  "Concise schema identifier for a placeholder in a `where <param> is <schema>` binding.
   Prefers registered schema keys/referents and bare keyword schemas (e.g. :gcp.bigquery/client, :string),
   falling back to `describe-schema` for compound inline schemas."
  [si]
  (let [compiled (:schema/compiled si)
        form     (:schema/form si)
        named    (or (:schema/key si)
                     (:schema/referent si)
                     (when (keyword? form) form))]
    (if named
      (pr-str named)
      (describe-schema compiled))))

(defn hoist-shared-where
  "Collects placeholder->schema bindings across multiple arity candidates when every
   shared placeholder label maps to the same schema string. Returns nil on conflict."
  [arities]
  (loop [entries (mapcat :where arities)
         by-label {}
         ordered  []]
    (if-let [{:keys [label schema] :as entry} (first entries)]
      (if-let [existing (get by-label label)]
        (if (= existing schema)
          (recur (next entries) by-label ordered)
          nil)
        (recur (next entries)
               (assoc by-label label schema)
               (conj ordered entry)))
      (when (seq ordered)
        ordered))))

(defn- build-render-arity
  [facade argv arity-candidate]
  (let [ordered-params (sort-by key (:param/by-pos arity-candidate))
        pcs-by-pos     (:param-candidates arity-candidate)
        labels         (mapv (fn [[pos param]]
                               (str "<" (param-display-name pos param) ">"))
                             ordered-params)
        signature      (str "(" (or facade 'call)
                            (when (seq labels)
                              (str " " (string/join " " labels)))
                            ")")
        markers        (invocation-with-markers facade argv pcs-by-pos)
        where-bindings (into []
                             (distinct)
                             (map (fn [[pos param]]
                                    {:label  (str "<" (param-display-name pos param) ">")
                                     :schema (describe-param-binding (:param/schema-info param))})
                                  ordered-params))
        params         (mapv (fn [[pos param]]
                               (let [pcs       (get pcs-by-pos pos)
                                     si        (:param/schema-info param)
                                     compiled  (:schema/compiled si)
                                     param-key (or (:schema/key si) (:schema/referent si))
                                     arg       (nth argv pos)]
                                 (cond-> (if (seq pcs)
                                           {:pos        pos
                                            :param/name (:param/name param)
                                            :status     :error
                                            :expected   (describe-schema compiled)
                                            :branches   (mapv #(build-render-branch % arg) (vals pcs))}
                                           {:pos        pos
                                            :param/name (:param/name param)
                                            :status     :ok
                                            :expected   (describe-schema compiled)})
                                         (some? param-key) (assoc :schema/key param-key))))
                             ordered-params)
        arity-name     (:name arity-candidate)]
    (cond-> {:signature signature
             :markers   markers
             :params    params}
            (seq where-bindings) (assoc :where where-bindings)
            (some? arity-name)   (assoc :name arity-name))))

(defn- collect-suggested-schema-keys
  [arity-candidates]
  (into (sorted-set)
        (mapcat (fn [arity]
                  (concat
                    (keep #(get-in % [:param/schema-info :schema/key])
                          (vals (:param/by-pos arity)))
                    (mapcat (fn [pcs]
                              (mapcat (fn [pc]
                                        (concat
                                          (keep identity [(get-in pc [:param-candidate/schema-info :schema/key])])
                                          (branch-schema-keys pc)
                                          (keep :schema/key (get-in pc [:param-candidate/evidence :predicate-observations]))))
                                      (vals pcs)))
                            (vals (:param-candidates arity))))))
        arity-candidates))

(defn build-render-model
  "Constructs a closed, structured diagnostic IR from filtered ParseError data."
  [{:keys [facade argv arity-candidates] :as err}]
  {:pre  [(g/coerce evidence-annotated-parse-error-schema err)]
   :post [(g/coerce render-model-schema %)]}
  (let [unambiguous?   (= 1 (count arity-candidates))
        arities        (mapv #(build-render-arity facade argv %) arity-candidates)
        marker-set     (into #{} (map :markers) arities)
        shared-markers (when (= 1 (count marker-set)) (first marker-set))
        shared-where   (when-not unambiguous? (hoist-shared-where arities))
        schema-keys    (collect-suggested-schema-keys arity-candidates)
        facade-ns      (when (and (symbol? facade) (namespace facade))
                         (namespace facade))
        discover-sym   (when facade-ns
                         (symbol facade-ns "discover"))
        suggested      (cond-> []
                               (some? facade) (conj (list 'clojure.repl/doc facade))
                               (some? discover-sym) (conj (list discover-sym :examples (list 'quote (symbol (name facade)))))
                               (seq schema-keys) (into (map #(list 'gcp.global/get-schema %)) schema-keys)
                               (and (some? discover-sym) (seq schema-keys))
                               (into (map #(list discover-sym :schema % {:depth 2})) schema-keys))]
    (cond-> {:arity        (count argv)
             :unambiguous? unambiguous?
             :arities      arities}
            (some? facade)         (assoc :facade facade)
            (some? shared-markers) (assoc :markers shared-markers)
            (seq shared-where)     (assoc :where shared-where)
            (seq suggested)        (assoc :suggested-forms suggested))))

(defn- format-path-prefix
  [input-path]
  (when (seq input-path)
    (if (= 1 (count input-path))
      (safe-str (first input-path))
      (safe-str input-path))))

(defn- format-problem-body
  [{:keys [message expected received]}]
  (let [details (cond-> []
                        expected (conj (str "expected " expected))
                        received (conj (str "got " received)))
        suffix  (when (seq details)
                  (str " (" (string/join ", " details) ")"))]
    (str message suffix)))

(defn- format-problem-line
  [indent {:keys [input/path] :as problem}]
  (let [loc (format-path-prefix path)]
    (str indent "- " (when loc (str loc " — ")) (format-problem-body problem))))

(defn- format-expected-lines
  [indent {:keys [expected expected/mode expected/items]}]
  (if (and mode (seq items))
    (into [(str indent (case mode
                         :any-of "expected any of:"
                         :all-of "expected all of:"))]
          (map #(str indent "  - " %) items))
    [(str indent "expected: " expected)]))

(defn- format-recognized-keys-match
  [indent match indexed-problems]
  (let [match-path (:input/path match)
        header     (if (seq match-path)
                     (str indent "  - recognized keys at " (format-path-prefix match-path) ":")
                     (str indent "  - recognized keys:"))]
    (loop [ks            (seq (:keys match))
           valid-count   0
           lines         [header]
           consumed-idxs #{}]
      (if-let [k (first ks)]
        (let [k-path        (conj match-path k)
              direct-probs  (filterv (fn [[_ p]]
                                       (and (= (:input/path p) k-path)
                                            (not (contains? #{:malli.core/missing-key
                                                              :malli.core/extra-key}
                                                            (:error/type p)))))
                                     indexed-problems)
              nested-probs? (some (fn [[_ p]]
                                    (and (> (count (:input/path p)) (count k-path))
                                         (path-prefix? k-path (:input/path p))))
                                  indexed-problems)]
          (cond
            (seq direct-probs)
            (recur (next ks)
                   valid-count
                   (into lines
                         (map (fn [[_ p]]
                                (str indent "      - " (safe-str k) " ❌ — " (format-problem-body p)))
                              direct-probs))
                   (into consumed-idxs (map first direct-probs)))

            nested-probs?
            (recur (next ks)
                   valid-count
                   (conj lines (str indent "      - " (safe-str k)))
                   consumed-idxs)

            :else
            (recur (next ks)
                   (inc valid-count)
                   (cond
                     (< valid-count 5) (conj lines (str indent "      - " (safe-str k) " ✅"))
                     (= valid-count 5) (conj lines :more-valid-placeholder)
                     :else lines)
                   consumed-idxs)))
        (let [extra-valid (- valid-count 5)
              final-lines (mapv (fn [line]
                                  (if (= :more-valid-placeholder line)
                                    (str indent "      - … +" extra-valid " more valid keys")
                                    line))
                                lines)]
          [final-lines consumed-idxs])))))

(defn- format-matched-and-errors
  [indent matches problems]
  (let [indexed-problems (mapv vector (range) problems)
        [match-lines consumed]
        (reduce
          (fn [[acc-lines acc-consumed] match]
            (if (and (= :recognized-keys (:kind match)) (seq (:keys match)))
              (let [[lines newly-consumed] (format-recognized-keys-match indent match indexed-problems)]
                [(into acc-lines lines) (into acc-consumed newly-consumed)])
              (let [loc (format-path-prefix (:input/path match))]
                [(conj acc-lines (str indent "  - " (when loc (str loc ": ")) (:summary match)))
                 acc-consumed])))
          [[] #{}]
          matches)
        remaining-problems (keep (fn [[idx p]]
                                   (when-not (contains? consumed idx) p))
                                 indexed-problems)
        matched-section    (when (seq match-lines)
                             (into [(str indent "matched:")] match-lines))
        errors-section     (when (seq remaining-problems)
                             (into [(str indent "errors:")]
                                   (map #(format-problem-line (str indent "  ") %) remaining-problems)))]
    (concat matched-section errors-section)))

(defn- format-branch-lines
  [indent show-schema-key? {:keys [schema/key expected matches problems error/value] :as branch}]
  (cond-> (cond-> []
                  (and show-schema-key? (some? key) (not= (pr-str key) expected))
                  (conj (str indent "schema: " (pr-str key)))

                  true
                  (into (format-expected-lines indent branch)))
          true
          (into (format-matched-and-errors indent matches problems))

          (some? value)
          (conj (str indent "implicated: " value))))

(defn- format-param-lines
  [{param-name :param/name param-key :schema/key :keys [pos status branches]}]
  (let [base-name  (param-display-name pos {:param/name param-name})
        base-label (str "<" base-name ">")]
    (if (= :ok status)
      [(str "    ✅ " base-label)]
      (if (= 1 (count branches))
        (let [branch       (first branches)
              branch-key   (:schema/key branch)
              narrowed?    (and (some? branch-key) (not= branch-key param-key))
              header-label (if (and narrowed? (not= (name branch-key) base-name))
                             (str "<" base-name ": " (name branch-key) ">")
                             base-label)]
          (into [(str "    ❌ " header-label)]
                (format-branch-lines "        " narrowed? branch)))
        (into [(str "    ❌ " base-label " — could match any of:")]
              (mapcat (fn [[i branch]]
                        (let [branch-key (:schema/key branch)
                              narrowed?  (and (some? branch-key) (not= branch-key param-key))
                              hdr        (if narrowed?
                                           (str "        [" (inc i) "] " (pr-str branch-key))
                                           (str "        [" (inc i) "]"))]
                          (into [hdr]
                                (format-branch-lines "            " false branch))))
                      (map-indexed vector branches)))))))

(defn format-aligned-where
  [first-prefix rest-prefix bindings]
  (let [max-len (apply max (map (comp count :label) bindings))]
    (map-indexed
      (fn [i {:keys [label schema]}]
        (let [pad (apply str (repeat (- max-len (count label)) \space))]
          (str (if (zero? i) first-prefix rest-prefix)
               label pad " is " schema)))
      bindings)))

(defn- format-arity-block
  [show-markers? show-where? {:keys [signature markers where params]}]
  (let [header      (if show-markers?
                      [(str "  " markers)
                       (str "  " signature)]
                      [(str "  " signature)])
        where-lines (when (and show-where? (seq where))
                      (conj (vec (format-aligned-where "    where " "          " where)) ""))]
    (string/join "\n"
                 (concat header where-lines (mapcat format-param-lines params)))))

(defn format-render-model
  "Formats a structured render model into a human-readable diagnostic message."
  [{:keys [facade arity unambiguous? markers where arities suggested-forms] :as model}]
  {:pre  [(g/coerce render-model-schema model)]
   :post [(string? %)]}
  (let [title         (if facade
                        (str "Invalid arguments to " facade " (arity " arity "):")
                        (str "Invalid arguments (arity " arity "):"))
        sep           "  --------------------------------------------------------------------"
        body          (if unambiguous?
                        [""
                         (str "  " markers)
                         ""
                         "Closest matching signature:"
                         ""
                         (format-arity-block false true (first arities))]
                        (cond-> []
                                (some? markers)
                                (into ["" (str "  " markers)])

                                true
                                (into [""
                                       "Could not uniquely determine signature. Closest matching interpretations:"
                                       ""
                                       (string/join (str "\n" sep "\n")
                                                    (map #(format-arity-block (nil? markers) (nil? where) %) arities))])))
        where-section (when (seq where)
                        (into ["" "Where:"]
                              (format-aligned-where "  " "  " where)))
        footer        (when (seq suggested-forms)
                        (into ["" "More Info:"]
                              (map #(str "  " (pr-str %)) suggested-forms)))]
    (string/join "\n" (concat [title] body where-section footer))))

(defn render
  "Renders an evidence-annotated, filtered ParseError into a human-readable string."
  [err]
  (-> err build-render-model format-render-model))

(defn analyze-parse-error
  "Runs the complete dwim analysis pipeline from ParseError through Pareto selection."
  [call]
  (-> call
      parse-error
      shallow-count-filter-candidates
      shallow-type-filter-candidates
      collect-evidence
      deep-filter-candidates))

(defn render-parse-error
  "Analyzes and renders an invalid invocation map into a human-readable diagnostic string."
  [call]
  (-> call analyze-parse-error render))

(defn ParseException
  "Builds an ExceptionInfo carrying the rendered dwim diagnostic and structured ex-data."
  [{:keys [facade cmd argv] :as call}]
  (assert (= (count argv) (:arity call (count argv))))
  (let [analyzed (analyze-parse-error call)
        model    (build-render-model analyzed)
        msg      (format-render-model model)
        data     (cond-> {:arity (:arity model)
                          :argv  argv}
                         (some? facade) (assoc :facade facade)
                         (some? cmd) (assoc :cmd cmd)
                         (seq (:suggested-forms model))
                         (assoc :suggested-forms (:suggested-forms model)))]
    (ex-info msg data)))

(defn- positional-schema-at
  [arity-schema pos]
  (let [branches (if (= :altn (g/type arity-schema))
                   (map #(nth % 2) (g/children arity-schema))
                   [arity-schema])
        schemas  (into []
                       (comp
                         (keep (fn [branch]
                                 (some-> (nth (vec (g/children branch)) pos nil)
                                         (nth 2 nil))))
                         (distinct))
                       branches)]
    (cond
      (empty? schemas) :any
      (= 1 (count schemas)) (first schemas)
      :else (into [:or] schemas))))

(defn- analysis-fingerprint
  [analyzed]
  (mapv (fn [arity-cand]
          {:name (:name arity-cand)
           :errors
           (into {}
                 (map (fn [[pos pcs]]
                        [pos (into #{}
                                   (map (fn [pc]
                                          {:schema-path (:param-candidate/schema-path pc)
                                           :errors (mapv (juxt :in :type) (:param-candidate/errors pc))}))
                                   (vals pcs))]))
                 (:param-candidates arity-cand))})
        (:arity-candidates analyzed)))

(defn anonymize-call
  "Produces a shareable, schema-anonymized copy of an invalid call map along with its
   anonymized dwim rendered diagnostic and diagnostic-equivalence verification."
  [{:keys [facade cmd arity arity-schema argv] :as call}]
  (let [anonymize-val (requiring-resolve 'gcp.global.anonymize/anonymize-value)
        arity         (or arity (count argv))
        orig-analyzed (analyze-parse-error (assoc call :arity arity))
        mopts         (g/mopts)
        anon-argv     (mapv (fn [pos arg]
                              (let [pos-schema (positional-schema-at arity-schema pos)]
                                (anonymize-val pos-schema arg {:mopts mopts})))
                            (range arity)
                            argv)
        anon-call     (assoc call :arity arity :argv anon-argv)
        anon-analyzed (analyze-parse-error anon-call)
        rendered      (render anon-analyzed)
        equiv?        (= (analysis-fingerprint orig-analyzed)
                         (analysis-fingerprint anon-analyzed))]
    (cond-> {:arity                 arity
             :argv                  anon-argv
             :rendered              rendered
             :equivalence-verified? equiv?}
            (some? facade) (assoc :facade facade)
            (some? cmd)    (assoc :cmd cmd))))

;#!----------------------------------------------------------------------------------------------------------------------
;#! arity exception rendering
;#! -- convert arity mismatches into friendly ex-info
;
(defn- format-arity-signature
  [facade arity branch-name schema]
  (let [args (mapv (fn [[arg-name _properties _schema]]
                     (str "<"
                          (if (or (keyword? arg-name)
                                  (symbol? arg-name))
                            (name arg-name)
                            (safe-str arg-name))
                          ">"))
                   (g/children schema))]
    (str "  [" arity "] "
         (when branch-name
           (str (safe-str branch-name) " "))
         "(" facade
         (when (seq args)
           (str " " (string/join " " args)))
         ")")))

(defn- invocation
  [facade argv]
  (str "(" facade
       (when (seq argv)
         (str " "
              (string/join " "
                           (map-indexed
                             (fn [index _]
                               (str "<arg" index ">"))
                             argv))))
       ")"))

(defn- arity-branches
  [schema]
  (if (= :altn (g/type schema))
    (mapv (fn [[branch-name _properties branch-schema]]
            [branch-name branch-schema])
          (g/children schema))
    [[nil schema]]))

(defn- ArityException
  [{:keys [arity argv arities cmd facade]}]
  (let [supported-arities (vec (sort (keys arities)))
        signatures        (for [[n schema] (sort-by key arities)
                                [branch-name branch-schema] (arity-branches schema)]
                            (format-arity-signature
                              facade n branch-name branch-schema))
        message           (string/join
                            "\n"
                            [(str "Invalid arity for " facade ".")
                             ""
                             (str "Received " arity " arguments.")
                             ""
                             "Invocation:"
                             (str "  " (invocation facade argv))
                             ""
                             "Supported signatures:"
                             (string/join "\n" signatures)
                             ""
                             "More Info:"
                             (str "  (clojure.repl/doc " facade ")")])
        data              {:facade            facade
                           :cmd               cmd
                           :arity             arity
                           :argv              (safe-str argv)
                           :supported-arities supported-arities
                           :arities           (into (sorted-map)
                                                    (map (fn [[n schema]]
                                                           [n (g/form schema)]))
                                                    arities)
                           :suggested-forms   [(list 'clojure.repl/doc facade)]}]
    (ex-info message data)))

#! /parse-error handling
#!------------------------------------------------------------------------------------------------------------
#! arities schema validation

(defn disallowed-top-level?
  [[_name properties schema]]
  (or (:optional properties)
      (contains? #{:*} (g/type schema))))

(defn assert-fixed-arity!
  [arity children]
  (doseq [child children]
    (assert (not (disallowed-top-level? child))
            (str "arity " arity
                 " has a disallowed optional or variadic top-level argument: "
                 (pr-str child))))
  (assert (= arity (count children))
          (str "arity " arity
               " has " (count children)
               " positional arguments: "
               (pr-str children))))

(defn- schema-signature
  [schema]
  (loop [tasks   [[:visit schema]]
         results []]
    (if (seq tasks)
      (let [[op arg] (peek tasks)
            tasks   (pop tasks)]
        (case op
          :visit
          (let [type     (g/type arg)
                children (g/children arg)]
            (cond
              (= :fn type)
              (recur tasks
                     (conj results [:fn (first children)]))

              (contains? #{:enum :=} type)
              (recur tasks
                     (conj results [:literal type children]))

              (= :ref type)
              (recur tasks
                     (conj results [:ref (first children)]))

              (= :re type)
              (recur tasks
                     (conj results [:re (str (first children))]))

              (= :map type)
              (let [entries (mapv (fn [[key properties child-schema]]
                                    [key (select-keys properties [:optional])])
                                  children)
                    child-schemas (mapv #(nth % 2) children)]
                (recur (into (conj tasks [:build-map entries])
                             (map (fn [child] [:visit child])
                                  (reverse child-schemas)))
                       results))

              (seq children)
              (let [child-schemas
                    (mapv (fn [child]
                            (if (and (vector? child)
                                     (= 3 (count child)))
                              (nth child 2)
                              child))
                          children)]
                (recur (into (conj tasks [:build-node [type (count child-schemas)]])
                             (map (fn [child] [:visit child])
                                  (reverse child-schemas)))
                       results))

              :else
              (recur tasks
                     (conj results [type children]))))

          :build-node
          (let [[type child-count] arg
                split-at (- (count results) child-count)
                child-results (subvec results split-at)]
            (recur tasks
                   (conj (subvec results 0 split-at)
                         [type child-results])))

          :build-map
          (let [split-at (- (count results) (count arg))
                child-results (subvec results split-at)
                entries (mapv (fn [[key properties] child-signature]
                                [key properties child-signature])
                              arg
                              child-results)]
            (recur tasks
                   (conj (subvec results 0 split-at)
                         [:map entries])))))
      (peek results))))

(defn- branch-signature
  [branch]
  (mapv (fn [[_name _properties schema]]
          (schema-signature schema))
        (g/children branch)))

(defn- assert-unique-branches!
  [arity children]
  (let [signatures (mapv (comp branch-signature last) children)]
    (assert (= (count signatures) (count (distinct signatures)))
            (str "arity " arity " has duplicate alternate schemas (ignoring names and properties): "
                 (pr-str signatures)))))

(defn compile-arity-schemas
  [arities]
  (g/coerce [:map-of :int vector?] arities)
  (doseq [[arity schema] arities]
    (case (g/type schema)
      :catn
      (assert-fixed-arity! arity (g/children schema))

      :altn
      (let [children (g/children schema)]
        (doseq [[_name :as alt-child] children]
          (let [branch (last alt-child)]
            (assert (= :catn (g/type branch))
                    "alt children must be [named [:catn ..]] pairs representing a named positional sequence")
            (assert-fixed-arity! arity (g/children branch))))
        (assert-unique-branches! arity children))))
  (into {}
        (map (fn [[arity edn]]
               [arity (g/schema edn)]))
        arities))

;; Lazy per-(registry, classes) cache so defdwim emits pure EDN data with zero
;; load-time Malli compilation cost and full consumer AOT print-dup safety.
(defonce ^:private *arity-cache
  (atom {:registry nil :classes nil :entries {}}))

(defn clear-arity-cache!
  "Clears the lazy compiled-arity cache."
  []
  (reset! *arity-cache {:registry nil :classes nil :entries {}}))

(defn- compiled-arities-for
  [{:keys [cmd arities compiled-arities]}]
  (if (some? compiled-arities)
    compiled-arities
    (let [reg     g/*registry*
          classes @g/*classes
          k       (if (some? cmd) cmd arities)
          cache   @*arity-cache
          hit     (when (and (identical? (:registry cache) reg)
                             (identical? (:classes cache) classes))
                    (get (:entries cache) k))]
      (if (and hit
               (or (identical? (:arities hit) arities)
                   (= (:arities hit) arities)))
        (:compiled hit)
        (let [compiled (compile-arity-schemas arities)]
          (swap! *arity-cache
                 (fn [c]
                   (let [same-env? (and (identical? (:registry c) reg)
                                        (identical? (:classes c) classes))
                         base      (if same-env? (:entries c) {})
                         entry     {:arities arities :compiled compiled}]
                     {:registry reg
                      :classes  classes
                      :entries  (if (< (count base) 4096)
                                  (assoc base k entry)
                                  {k entry})})))
          compiled)))))

#!------------------------------------------------------------------------------------------------------------

(defn- extract-parse-values [parsed]
  (cond
    (and (map? parsed) (:value parsed) (:key parsed))
    (extract-parse-values (:value parsed))

    (and (map? parsed) (:values parsed))
    (:values parsed)

    (map? parsed)
    parsed

    :else parsed))

(def issue-url-base "https://github.com/pkpkpk/gcp/issues/new?template=dwim-internal-error.yml")

(defn- dwim-stacktrace
  [^Throwable cause]
  (let [frames (->> (.getStackTrace cause)
                    (filter (fn [^StackTraceElement frame]
                              (let [class-name (.getClassName frame)]
                                (or (= class-name "gcp.dwim")
                                    (string/starts-with? class-name "gcp.dwim$")
                                    (string/starts-with? class-name "gcp.dwim.")))))
                    (map #(str "at " %)))]
    (if (seq frames)
      (string/join "\n" frames)
      "No gcp.dwim stack frames found.")))

(defn- internal-error
  [{:keys [facade cmd argv]} ^Exception cause]
  (let [message (str "An unexpected internal error occurred while processing "
                     facade ". This is a library error, not an argument error.")
        encode  #(URLEncoder/encode (str %) "UTF-8")
        params  {"title"           message
                 "command"         (safe-str cmd)
                 "library_version" (manifest/library-version (or facade cmd))
                 "java_version"    (System/getProperty "java.version")
                 "clojure_version" (clojure-version)
                 "exception_type"  (.getName (class cause))
                 "stack_trace"     (dwim-stacktrace cause)}
        issue-url (str issue-url-base
                     "&"
                     (string/join
                       "&"
                       (map (fn [[k v]]
                              (str (encode k) "=" (encode v)))
                            params)))]
    (ex-info (str message "\n\nPlease report: " issue-url)
             {:facade    facade
              :cmd       cmd
              :argv      (str "<redacted; " (count argv) " arguments>")
              :arity     (count argv)
              :issue-url issue-url}
             cause)))

(defn _match-arity
  "Tests user's passed argv against the op's arity schema.
   Returns {:ok normalized} or {:error ex-info}."
  [{:keys [facade cmd argv normalize] :as call}]
  (try
    (let [compiled-arities (compiled-arities-for call)
          arity            (count argv)
          arity-schema     (get compiled-arities arity)]
      (if-not arity-schema
        {:error (ArityException
                  (assoc call :arity arity
                              :argv argv
                              :arities compiled-arities))}
        (let [parsed (m/parse arity-schema argv)]
          (if (= ::m/invalid parsed)
            {:error (ParseException
                      {:facade       facade
                       :argv         argv
                       :cmd          cmd
                       :arity        arity
                       :arity-schema arity-schema})}
            (let [parse-values (extract-parse-values parsed)
                  normalized   ((or normalize identity) parse-values)]
              (when-some [explanation (g/explain cmd normalized)]
                (throw
                  (ex-info
                    (str "normalize function for cmd " cmd
                         " did not return correct shape")
                    {:cmd        cmd
                     :normalized normalized
                     :errors     (:errors explanation)})))
              {:ok normalized})))))
      (catch Exception e
        {:error (internal-error call e)})))

(defonce ^:dynamic *commands* (atom {}))

(def ^:private optional-command-meta-keys
  [:returns :semantics :group :java/method :return-tag :aliases])

(defn register-command!
  "Registers a defdwim command map in the global *commands* registry keyed by :cmd."
  [command]
  (when-some [cmd (:cmd command)]
    (swap! *arity-cache update :entries dissoc cmd)
    (swap! *commands* assoc cmd command))
  command)

(defn commands
  "Returns all globally registered defdwim commands keyed by :cmd."
  []
  @*commands*)

(defn command-by-cmd
  "Looks up a globally registered defdwim command by its :cmd keyword."
  [cmd-kw]
  (get @*commands* cmd-kw))

(defn command-by-facade
  "Looks up a globally registered defdwim command by its :facade symbol (or string)."
  [facade-sym]
  (let [target (if (symbol? facade-sym)
                 facade-sym
                 (symbol (str facade-sym)))]
    (some (fn [[_ cmd]]
            (when (= target (:facade cmd))
              cmd))
          @*commands*)))

(defn commands-for-ns
  "Returns a sorted-map of {cmd-kw command} for commands whose :facade namespace matches ns-sym."
  [ns-sym]
  (let [target-ns (cond
                    (string? ns-sym) ns-sym
                    (symbol? ns-sym) (str ns-sym)
                    (keyword? ns-sym) (name ns-sym)
                    :else (str ns-sym))]
    (into (sorted-map)
          (filter (fn [[_ cmd]]
                    (when-let [f (:facade cmd)]
                      (= target-ns (namespace f)))))
          @*commands*)))

;; Emits pure EDN command maps (never spliced Malli Schema objects) so downstream
;; tools.build/compile-clj AOT compilation never crashes on print-dup.
(defmacro defdwim
  [fn-name {:keys [facade cmd arities] :as command}]
  (let [command-sym (symbol (str (name cmd) "-command"))
        cleaned#    (reduce (fn [m k]
                              (if (and (contains? m k) (nil? (get m k)))
                                (dissoc m k)
                                m))
                            command
                            optional-command-meta-keys)
        command#    (assoc cleaned#
                      :arities arities
                      :facade `(quote ~facade)
                      :impl `(quote ~(symbol (str *ns*) (name fn-name))))]
    `(do
       (def ~(with-meta command-sym {:gcp.dwim/command true}) ~command#)
       (register-command! ~command-sym)
       (defn ~fn-name [argv#]
         (let [call# (assoc ~command-sym :argv argv#)
               res#  (_match-arity call#)]
           (if-let [err# (:error res#)]
             (throw err#)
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

(defn- command-matches-prefix?
  [prefix prefix-dot cmd]
  (some (fn [sym-or-kw]
          (when-let [ns-part (when (or (symbol? sym-or-kw) (keyword? sym-or-kw))
                               (namespace sym-or-kw))]
            (or (= ns-part prefix)
                (string/starts-with? ns-part prefix-dot))))
        [(:facade cmd) (:cmd cmd) (:impl cmd)]))

(defn verify-commands!
  "Verifies defdwim command maps are pure data, print-dup safe, and compile cleanly
   against the active g/*registry* (bypassing the lazy arity cache).
   - 0-arity: verifies all commands currently in *commands*.
   - 1-arity: accepts a package/namespace prefix (string, symbol, keyword),
     a single command map (containing :arities), a {cmd-kw command} map
     (e.g. from discover-commands), or a collection of command maps."
  ([]
   (verify-commands! (vals @*commands*) "*commands*"))
  ([target]
   (cond
     (or (string? target) (symbol? target) (keyword? target))
     (let [prefix     (if (keyword? target)
                        (if-let [ns-part (namespace target)]
                          (str ns-part "." (name target))
                          (name target))
                        (str target))
           prefix-dot (str prefix ".")
           cmds       (filter #(command-matches-prefix? prefix prefix-dot %)
                              (vals @*commands*))]
       (verify-commands! cmds prefix))

     (and (map? target) (contains? target :arities))
     (verify-commands! [target] (str (or (:cmd target) (:facade target) "<command>")))

     (map? target)
     (verify-commands! (vals target) "<command-map>")

     (coll? target)
     (verify-commands! target "<commands>")

     :else
     (throw (ex-info (str "invalid verify-commands! target: " (pr-str target))
                     {:target target}))))
  ([cmds target-label]
   (let [sorted   (sort-by #(str (or (:cmd %) (:facade %))) cmds)
         total    (count sorted)
         failures (reduce
                    (fn [acc [idx cmd]]
                      (let [k (or (:cmd cmd) (:facade cmd) (str idx))]
                        (try
                          (when (contains? cmd :compiled-arities)
                            (throw (ex-info "command map must not contain pre-compiled :compiled-arities"
                                            {:cmd k :facade (:facade cmd)})))
                          (when-not (map? cmd)
                            (throw (ex-info "command entry must be a map"
                                            {:cmd k :value cmd})))
                          (when-not (contains? cmd :arities)
                            (throw (ex-info "command map is missing :arities"
                                            {:cmd k :facade (:facade cmd)})))
                          (binding [*print-dup* true]
                            (pr-str (:arities cmd)))
                          (compile-arity-schemas (:arities cmd))
                          acc
                          (catch Throwable t
                            (assoc acc k {:facade (:facade cmd)
                                          :error  (or (ex-message t) (str t))
                                          :cause  t})))))
                    (sorted-map)
                    (map-indexed vector sorted))]
     (when (seq failures)
       (throw (ex-info (str "dwim command verification failed for "
                            (count failures) " command(s) in " target-label)
                       {:target   target-label
                        :total    total
                        :verified (- total (count failures))
                        :failures failures})))
     {:verified total
      :target   target-label})))

(defn- catn-entry-schemas
  [catn-form]
  (when (and (vector? catn-form) (= :catn (first catn-form)))
    (mapv (fn [entry]
            (cond
              (and (vector? entry) (= 3 (count entry)) (map? (second entry))) (nth entry 2)
              (and (vector? entry) (= 2 (count entry))) (second entry)
              :else :any))
          (rest catn-form))))

(defn- arity-schema->branches
  [schema]
  (cond
    (and (vector? schema) (= :catn (first schema)))
    [(or (catn-entry-schemas schema) [])]

    (and (vector? schema) (= :altn (first schema)))
    (->> (rest schema)
         (mapcat (fn [child]
                   (let [branch (if (and (vector? child) (= 2 (count child)) (keyword? (first child)))
                                  (second child)
                                  (last child))]
                     (arity-schema->branches branch))))
         vec)

    :else [[]]))

(defn- merge-pos-schemas
  [schemas]
  (let [uniq (vec (distinct schemas))]
    (cond
      (= 1 (count uniq)) (first uniq)
      (some #{:any} uniq) :any
      :else (into [:or] uniq))))

(defn- arity-form->input-cat
  [arity schema]
  (if (zero? arity)
    [:cat]
    (let [branches (arity-schema->branches schema)
          pos-cats (mapv (fn [idx]
                           (merge-pos-schemas (keep #(nth % idx nil) branches)))
                         (range arity))]
      (into [:cat] pos-cats))))

;; Derived lazily on demand so namespace load pays zero Malli compilation cost.
(defn command->fn-schema
  "Lazily derives a pure EDN Malli [:function [:=> input output] ...] schema form
   from a defdwim command map, facade symbol, or var carrying :gcp/contract metadata."
  [cmd-or-facade]
  (let [cmd (cond
              (map? cmd-or-facade) cmd-or-facade
              (symbol? cmd-or-facade)
              (or (command-by-facade cmd-or-facade)
                  (when-let [v (try (resolve cmd-or-facade) (catch Throwable _ nil))]
                    (when-let [c (:gcp/contract (meta v))]
                      (assoc c :facade cmd-or-facade))))
              :else nil)]
    (when (map? cmd)
      (let [out-schema (g/return-contract->malli-schema (:returns cmd))
            arities    (:arities cmd)]
        (when (seq arities)
          (into [:function]
                (for [[arity schema] (sort-by key arities)]
                  [:=> (arity-form->input-cat arity schema) out-schema])))))))