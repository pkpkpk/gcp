;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Blob
  {:doc
     "A content blob. A Blob contains data of a specific media type. It is used to represent images,\naudio, and video.",
   :file-git-sha "7af0777878476d8b84442583446c65d4c4ab1b57",
   :fqcn "com.google.genai.types.Blob"}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Blob Blob$Builder]))

(declare from-edn to-edn)

(defn ^Blob from-edn
  [arg]
  (global/strict! :gcp.genai.types/Blob arg :from-edn)
  (let [builder (Blob/builder)]
    (when (some? (get arg :data)) (.data builder (get arg :data)))
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :mimeType)) (.mimeType builder (get arg :mimeType)))
    (.build builder)))

(defn to-edn
  [^Blob arg]
  {:post [(global/strict! :gcp.genai.types/Blob % :to-edn)]}
  (when arg
    (cond-> {:data (when (.isPresent (.data arg)) (seq (.get (.data arg)))),
             :displayName (when (.isPresent (.displayName arg))
                            (.get (.displayName arg))),
             :mimeType (when (.isPresent (.mimeType arg))
                         (.get (.mimeType arg)))})))

(def schema
  [:map
   {:closed true,
    :doc
      "A content blob. A Blob contains data of a specific media type. It is used to represent images,\naudio, and video.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Blob}
   [:data
    {:getter-doc "Required. The raw bytes of the data.",
     :setter-doc
       "Setter for data.\n\n<p>data: Required. The raw bytes of the data."}
    [:sequential {:min 1, :gen/max 2} :byte]]
   [:displayName
    {:getter-doc
       "Optional. The display name of the blob. Used to provide a label or filename to distinguish\nblobs. This field is only returned in `PromptMessage` for prompt management. It is used in the\nGemini calls only when server-side tools (`code_execution`, `google_search`, and `url_context`)\nare enabled.",
     :setter-doc
       "Setter for displayName.\n\n<p>displayName: Optional. The display name of the blob. Used to provide a label or filename\nto distinguish blobs. This field is only returned in `PromptMessage` for prompt management.\nIt is used in the Gemini calls only when server-side tools (`code_execution`,\n`google_search`, and `url_context`) are enabled."}
    [:string {:min 1, :gen/max 1}]]
   [:mimeType
    {:getter-doc "Required. The IANA standard MIME type of the source data.",
     :setter-doc
       "Setter for mimeType.\n\n<p>mimeType: Required. The IANA standard MIME type of the source data."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.Blob" {:gcp.genai.types/Blob schema})