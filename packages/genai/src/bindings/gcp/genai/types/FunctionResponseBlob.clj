;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionResponseBlob
  {:doc
     "Raw media bytes for function response. Text should not be sent as raw bytes, use the 'text'\nfield."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.FunctionResponseBlob"
   :gcp.dev/certification
     {:base-seed 1798637221066
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637221066 :standard 1798637221067 :stress 1798637221068}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:01.095267695Z"}}
  (:refer-clojure :only
                  [assoc byte-array cond-> declare defn get let seq some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.data arg)) (assoc :data
                                           (when (.isPresent (.data arg))
                                             (seq (.get (.data arg)))))
                (.isPresent (.displayName arg)) (assoc :displayName
                                                  (when (.isPresent
                                                          (.displayName arg))
                                                    (.get (.displayName arg))))
                (.isPresent (.mimeType arg)) (assoc :mimeType
                                               (when (.isPresent (.mimeType
                                                                   arg))
                                                 (.get (.mimeType arg)))))]
      (global/strict! :gcp.genai.types/FunctionResponseBlob res :to-edn)
      res)))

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