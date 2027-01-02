;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DynamicRetrievalConfigMode
  {:doc "The mode of the predictor to be used in dynamic retrieval."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.DynamicRetrievalConfigMode"
   :gcp.dev/certification
     {:base-seed 1798842842254
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842842254 :standard 1798842842255 :stress 1798842842256}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:02.256848634Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types DynamicRetrievalConfigMode
            DynamicRetrievalConfigMode$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for DynamicRetrievalConfigMode.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/DynamicRetrievalConfigMode.Known}
   "MODE_UNSPECIFIED" "MODE_DYNAMIC"
   "DYNAMIC_RETRIEVAL_CONFIG_MODE_UNSPECIFIED"])

(defn ^DynamicRetrievalConfigMode from-edn
  [arg]
  (global/strict! :gcp.genai.types/DynamicRetrievalConfigMode arg :from-edn)
  (DynamicRetrievalConfigMode. arg))

(defn to-edn
  [^DynamicRetrievalConfigMode arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/DynamicRetrievalConfigMode res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "The mode of the predictor to be used in dynamic retrieval.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/DynamicRetrievalConfigMode} "MODE_UNSPECIFIED"
   "MODE_DYNAMIC" "DYNAMIC_RETRIEVAL_CONFIG_MODE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.DynamicRetrievalConfigMode"
                          {:gcp.genai.types/DynamicRetrievalConfigMode schema,
                           :gcp.genai.types/DynamicRetrievalConfigMode.Known
                             Known-schema})