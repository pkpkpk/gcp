;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionResponseBlob
  {:doc
     "Raw media bytes for function response. Text should not be sent as raw bytes, use the 'text'\nfield."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.FunctionResponseBlob"
   :gcp.dev/certification
     {:base-seed 1797534291647
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534291647 :standard 1797534291648 :stress 1797534291649}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:52.533685414Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types FunctionResponseBlob
            FunctionResponseBlob$Builder]))

(declare from-edn to-edn)

(defn ^FunctionResponseBlob from-edn
  [arg]
  (global/strict! :gcp.genai.types/FunctionResponseBlob arg :from-edn)
  (let [builder (FunctionResponseBlob/builder)]
    (when (some? (get arg :data)) (.data builder (byte-array (get arg :data))))
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :mimeType)) (.mimeType builder (get arg :mimeType)))
    (.build builder)))

(defn to-edn
  [^FunctionResponseBlob arg]
  {:post [(global/strict! :gcp.genai.types/FunctionResponseBlob % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.data arg))
        (assoc :data (when (.isPresent (.data arg)) (seq (.get (.data arg)))))
      (.isPresent (.displayName arg)) (assoc :displayName
                                        (when (.isPresent (.displayName arg))
                                          (.get (.displayName arg))))
      (.isPresent (.mimeType arg)) (assoc :mimeType
                                     (when (.isPresent (.mimeType arg))
                                       (.get (.mimeType arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Raw media bytes for function response. Text should not be sent as raw bytes, use the 'text'\nfield.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/FunctionResponseBlob}
   [:data
    {:optional true,
     :getter-doc "Required. Raw bytes.",
     :setter-doc "Setter for data.\n\n<p>data: Required. Raw bytes."}
    [:sequential {:min 1, :gen/max 2} :byte]]
   [:displayName
    {:optional true,
     :getter-doc
       "Optional. Display name of the blob. Used to provide a label or filename to distinguish blobs,\nand to reference the blob from `FunctionResponse.response` (for example, via `{\"$ref\": \"\"}`).",
     :setter-doc
       "Setter for displayName.\n\n<p>displayName: Optional. Display name of the blob. Used to provide a label or filename to\ndistinguish blobs, and to reference the blob from `FunctionResponse.response` (for example,\nvia `{\"$ref\": \"\"}`)."}
    [:string {:min 1, :gen/max 1}]]
   [:mimeType
    {:optional true,
     :getter-doc "Required. The IANA standard MIME type of the source data.",
     :setter-doc
       "Setter for mimeType.\n\n<p>mimeType: Required. The IANA standard MIME type of the source data."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.FunctionResponseBlob"
                          {:gcp.genai.types/FunctionResponseBlob schema})