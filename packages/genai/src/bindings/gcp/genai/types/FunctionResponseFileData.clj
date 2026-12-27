;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionResponseFileData
  {:doc "URI based data for function response."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.FunctionResponseFileData"
   :gcp.dev/certification
     {:base-seed 1798405404581
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405404581 :standard 1798405404582 :stress 1798405404583}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:03:26.832353621Z"}}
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