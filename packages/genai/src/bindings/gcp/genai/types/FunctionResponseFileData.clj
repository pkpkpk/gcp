;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionResponseFileData
  {:doc "URI based data for function response."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.FunctionResponseFileData"
   :gcp.dev/certification
     {:base-seed 1798637221125
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637221125 :standard 1798637221126 :stress 1798637221127}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:01.129250517Z"}}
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
     :getter-doc
       "Optional. Display name of the file. Used to provide a label or filename to distinguish file\ndata, and to reference the file from `FunctionResponse.response` (for example, via `{\"$ref\":\n\"\"}`).",
     :setter-doc
       "Setter for displayName.\n\n<p>displayName: Optional. Display name of the file. Used to provide a label or filename to\ndistinguish file data, and to reference the file from `FunctionResponse.response` (for\nexample, via `{\"$ref\": \"\"}`)."}
    [:string {:min 1, :gen/max 1}]]
   [:fileUri
    {:optional true,
     :getter-doc "Required. URI.",
     :setter-doc "Setter for fileUri.\n\n<p>fileUri: Required. URI."}
    [:string {:min 1, :gen/max 1}]]
   [:mimeType
    {:optional true,
     :getter-doc "Required. The IANA standard MIME type of the source data.",
     :setter-doc
       "Setter for mimeType.\n\n<p>mimeType: Required. The IANA standard MIME type of the source data."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.FunctionResponseFileData"
                          {:gcp.genai.types/FunctionResponseFileData schema})