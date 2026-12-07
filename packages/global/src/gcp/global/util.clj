(ns gcp.global.util
  (:refer-clojure :exclude [assoc get-in])
  (:require [gcp.global :as g]
            [malli.core :as m]
            [malli.registry :as mr]
            [malli.util :as mu]))

(defn fallback-registry
  "Creates a Malli registry that resolves missing keys to a tagged [:any] instead of throwing :malli.core/invalid-ref.
   Used to break the 'invalid-ref' deadlock during schema composition."
  ([] (fallback-registry {}))
  ([reg-map]
   (let [base (if (mr/registry? reg-map) reg-map (mr/simple-registry reg-map))]
     (mr/composite-registry
       base
       (reify
         mr/Registry
         (-schemas [_] {})
         (-schema [_ k] (m/schema [:any {::forward-ref k}])))))))

(defn assoc [schema key value]
  (let [reg (fallback-registry (g/get-all-schemas))
        opts (g/mopts reg)
        ;; If schema is a keyword, resolve it to its form to avoid [:ref kw] wrapping if possible
        base (if (keyword? schema)
               (or (g/get-schema schema reg) [:ref schema])
               schema)]
    (mu/assoc base key value opts)))

(defn subschemas
  ([schema]
   (subschemas schema nil))
  ([schema options]
   (let [reg  (fallback-registry (g/get-all-schemas))
         opts (merge (g/mopts reg) options)
         base (if (keyword? schema)
                (or (g/get-schema schema reg) [:ref schema])
                schema)]
     (mu/subschemas base opts))))

(defn deref-all
  ([schema]
   (deref-all schema nil))
  ([schema options]
   (let [reg  (fallback-registry (g/get-all-schemas))
         opts (merge (g/mopts reg) options)
         base (if (keyword? schema)
                (or (g/get-schema schema reg) [:ref schema])
                schema)]
     (m/walk
       (m/schema base opts)
       (fn [schema _ children _]
         (cond
           (#{:ref :malli.core/schema} (m/type schema))
           (first children)

           :else
           (m/-set-children schema children)))
       (clojure.core/assoc opts
              ::m/walk-refs true
              ::m/walk-schema-refs true)))))