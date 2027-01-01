;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ExternalApiSimpleSearchParams
  {:doc
     "The search parameters to use for SIMPLE_SEARCH spec. This data type is not supported in Gemini\nAPI."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ExternalApiSimpleSearchParams"
   :gcp.dev/certification
     {:base-seed 1798637219688
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637219688 :standard 1798637219689 :stress 1798637219690}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:59.690303603Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ExternalApiSimpleSearchParams
            ExternalApiSimpleSearchParams$Builder]))

(declare from-edn to-edn)

(defn ^ExternalApiSimpleSearchParams from-edn
  [arg]
  (global/strict! :gcp.genai.types/ExternalApiSimpleSearchParams arg :from-edn)
  (let [builder (ExternalApiSimpleSearchParams/builder)] (.build builder)))

(defn to-edn
  [^ExternalApiSimpleSearchParams arg]
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.genai.types/ExternalApiSimpleSearchParams
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The search parameters to use for SIMPLE_SEARCH spec. This data type is not supported in Gemini\nAPI.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ExternalApiSimpleSearchParams}])

(global/include-registry! "gcp.genai.types.ExternalApiSimpleSearchParams"
                          {:gcp.genai.types/ExternalApiSimpleSearchParams
                             schema})