;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Blob
  {:doc
     "A content blob. A Blob contains data of a specific media type. It is used to represent images,\naudio, and video."
   :file-git-sha "7af0777878476d8b84442583446c65d4c4ab1b57"
   :fqcn "com.google.genai.types.Blob"
   :gcp.dev/certification
     {:base-seed 1797534278328
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534278328 :standard 1797534278329 :stress 1797534278330}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:39.204358346Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Blob Blob$Builder]))

(declare from-edn to-edn)

(defn ^Blob from-edn
  [arg]
  (global/strict! :gcp.genai.types/Blob arg :from-edn)
  (let [builder (Blob/builder)]
    (when (some? (get arg :data)) (.data builder (byte-array (get arg :data))))
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :mimeType)) (.mimeType builder (get arg :mimeType)))
    (.build builder)))

(defn to-edn
  [^Blob arg]
  {:post [(global/strict! :gcp.genai.types/Blob % :to-edn)]}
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
      "A content blob. A Blob contains data of a specific media type. It is used to represent images,\naudio, and video.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Blob}
   [:data
    {:optional true,
     :getter-doc "Required. The raw bytes of the data.",
     :setter-doc
       "Setter for data.\n\n<p>data: Required. The raw bytes of the data."}
    [:sequential {:min 1, :gen/max 2} :byte]]
   [:displayName
    {:optional true,
     :getter-doc
       "Optional. The display name of the blob. Used to provide a label or filename to distinguish\nblobs. This field is only returned in `PromptMessage` for prompt management. It is used in the\nGemini calls only when server-side tools (`code_execution`, `google_search`, and `url_context`)\nare enabled.",
     :setter-doc
       "Setter for displayName.\n\n<p>displayName: Optional. The display name of the blob. Used to provide a label or filename\nto distinguish blobs. This field is only returned in `PromptMessage` for prompt management.\nIt is used in the Gemini calls only when server-side tools (`code_execution`,\n`google_search`, and `url_context`) are enabled."}
    [:string {:min 1, :gen/max 1}]]
   [:mimeType
    {:optional true,
     :getter-doc "Required. The IANA standard MIME type of the source data.",
     :setter-doc
       "Setter for mimeType.\n\n<p>mimeType: Required. The IANA standard MIME type of the source data."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.Blob" {:gcp.genai.types/Blob schema})