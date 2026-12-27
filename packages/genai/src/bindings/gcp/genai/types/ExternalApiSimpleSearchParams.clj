;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ExternalApiSimpleSearchParams
  {:doc
     "The search parameters to use for SIMPLE_SEARCH spec. This data type is not supported in Gemini\nAPI."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ExternalApiSimpleSearchParams"
   :gcp.dev/certification
     {:base-seed 1798405273780
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405273780 :standard 1798405273781 :stress 1798405273782}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:01:15.898408648Z"}}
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
  {:post [(global/strict! :gcp.genai.types/ExternalApiSimpleSearchParams
                          %
                          :to-edn)]}
  (when arg (cond-> {})))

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