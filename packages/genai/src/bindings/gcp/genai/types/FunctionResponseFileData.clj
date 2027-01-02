;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionResponseFileData
  {:doc "URI based data for function response."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.FunctionResponseFileData"
   :gcp.dev/certification
     {:base-seed 1798842839279
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842839279 :standard 1798842839280 :stress 1798842839281}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:59.284404227Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types FunctionResponseFileData
            FunctionResponseFileData$Builder]))

(declare from-edn to-edn)

(defn ^FunctionResponseFileData from-edn
  [arg]
  (global/strict! :gcp.genai.types/FunctionResponseFileData arg :from-edn)
  (let [builder (FunctionResponseFileData/builder)]
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :fileUri)) (.fileUri builder (get arg :fileUri)))
    (when (some? (get arg :mimeType)) (.mimeType builder (get arg :mimeType)))
    (.build builder)))

(defn to-edn
  [^FunctionResponseFileData arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.displayName arg)) (assoc :displayName
                                                  (when (.isPresent
                                                          (.displayName arg))
                                                    (.get (.displayName arg))))
                (.isPresent (.fileUri arg)) (assoc :fileUri
                                              (when (.isPresent (.fileUri arg))
                                                (.get (.fileUri arg))))
                (.isPresent (.mimeType arg)) (assoc :mimeType
                                               (when (.isPresent (.mimeType
                                                                   arg))
                                                 (.get (.mimeType arg)))))]
      (global/strict! :gcp.genai.types/FunctionResponseFileData res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "URI based data for function response.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/FunctionResponseFileData}
   [:displayName
    {:optional true,
     :doc
       "Setter for displayName.\n\ndisplayName: Optional. Display name of the file. Used to provide a label or filename to\ndistinguish file data, and to reference the file from `FunctionResponse.response` (for\nexample, via `{\"$ref\": \"\"}`)."}
    [:string {:min 1, :gen/max 1}]]
   [:fileUri
    {:optional true, :doc "Setter for fileUri.\n\nfileUri: Required. URI."}
    [:string {:min 1, :gen/max 1}]]
   [:mimeType
    {:optional true,
     :doc
       "Setter for mimeType.\n\nmimeType: Required. The IANA standard MIME type of the source data."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.FunctionResponseFileData"
                          {:gcp.genai.types/FunctionResponseFileData schema})