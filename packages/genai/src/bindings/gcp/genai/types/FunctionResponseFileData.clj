;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionResponseFileData
  {:doc "URI based data for function response."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.FunctionResponseFileData"
   :gcp.dev/certification
     {:base-seed 1797534293120
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534293120 :standard 1797534293121 :stress 1797534293122}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:54.011623310Z"}}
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
  {:post [(global/strict! :gcp.genai.types/FunctionResponseFileData % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.displayName arg)) (assoc :displayName
                                        (when (.isPresent (.displayName arg))
                                          (.get (.displayName arg))))
      (.isPresent (.fileUri arg)) (assoc :fileUri
                                    (when (.isPresent (.fileUri arg))
                                      (.get (.fileUri arg))))
      (.isPresent (.mimeType arg)) (assoc :mimeType
                                     (when (.isPresent (.mimeType arg))
                                       (.get (.mimeType arg)))))))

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