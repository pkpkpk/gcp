;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RagRetrievalConfigHybridSearch
  {:doc "Config for Hybrid Search. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RagRetrievalConfigHybridSearch"
   :gcp.dev/certification
     {:base-seed 1798842837489
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842837489 :standard 1798842837490 :stress 1798842837491}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:57.505268845Z"}}
  (:refer-clojure :only [assoc cond-> declare defn float get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types RagRetrievalConfigHybridSearch
            RagRetrievalConfigHybridSearch$Builder]))

(declare from-edn to-edn)

(defn ^RagRetrievalConfigHybridSearch from-edn
  [arg]
  (global/strict! :gcp.genai.types/RagRetrievalConfigHybridSearch arg :from-edn)
  (let [builder (RagRetrievalConfigHybridSearch/builder)]
    (when (some? (get arg :alpha)) (.alpha builder (float (get arg :alpha))))
    (.build builder)))

(defn to-edn
  [^RagRetrievalConfigHybridSearch arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.alpha arg)) (assoc :alpha
                                            (when (.isPresent (.alpha arg))
                                              (.get (.alpha arg)))))]
      (global/strict! :gcp.genai.types/RagRetrievalConfigHybridSearch
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Config for Hybrid Search. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RagRetrievalConfigHybridSearch}
   [:alpha
    {:optional true,
     :doc
       "Setter for alpha.\n\nalpha: Optional. Alpha value controls the weight between dense and sparse vector search\nresults. The range is [0, 1], while 0 means sparse vector search only and 1 means dense\nvector search only. The default value is 0.5 which balances sparse and dense vector search\nequally."}
    :f32]])

(global/include-registry! "gcp.genai.types.RagRetrievalConfigHybridSearch"
                          {:gcp.genai.types/RagRetrievalConfigHybridSearch
                             schema})