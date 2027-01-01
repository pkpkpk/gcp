;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RagChunkPageSpan
  {:doc
     "Represents where the chunk starts and ends in the document. This data type is not supported in\nGemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RagChunkPageSpan"
   :gcp.dev/certification
     {:base-seed 1798637228181
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637228181 :standard 1798637228182 :stress 1798637228183}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:08.184705995Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types RagChunkPageSpan RagChunkPageSpan$Builder]))

(declare from-edn to-edn)

(defn ^RagChunkPageSpan from-edn
  [arg]
  (global/strict! :gcp.genai.types/RagChunkPageSpan arg :from-edn)
  (let [builder (RagChunkPageSpan/builder)]
    (when (some? (get arg :firstPage))
      (.firstPage builder (int (get arg :firstPage))))
    (when (some? (get arg :lastPage))
      (.lastPage builder (int (get arg :lastPage))))
    (.build builder)))

(defn to-edn
  [^RagChunkPageSpan arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.firstPage arg))
                (assoc :firstPage
                  (when (.isPresent (.firstPage arg)) (.get (.firstPage arg))))
              (.isPresent (.lastPage arg)) (assoc :lastPage
                                             (when (.isPresent (.lastPage arg))
                                               (.get (.lastPage arg)))))]
      (global/strict! :gcp.genai.types/RagChunkPageSpan res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents where the chunk starts and ends in the document. This data type is not supported in\nGemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RagChunkPageSpan}
   [:firstPage
    {:optional true,
     :getter-doc
       "Page where chunk starts in the document. Inclusive. 1-indexed.",
     :setter-doc
       "Setter for firstPage.\n\n<p>firstPage: Page where chunk starts in the document. Inclusive. 1-indexed."}
    :i32]
   [:lastPage
    {:optional true,
     :getter-doc "Page where chunk ends in the document. Inclusive. 1-indexed.",
     :setter-doc
       "Setter for lastPage.\n\n<p>lastPage: Page where chunk ends in the document. Inclusive. 1-indexed."}
    :i32]])

(global/include-registry! "gcp.genai.types.RagChunkPageSpan"
                          {:gcp.genai.types/RagChunkPageSpan schema})