;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Blob
  {:doc
     "A content blob. A Blob contains data of a specific media type. It is used to represent images,\naudio, and video."
   :file-git-sha "7af0777878476d8b84442583446c65d4c4ab1b57"
   :fqcn "com.google.genai.types.Blob"
   :gcp.dev/certification
     {:base-seed 1798637220779
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637220779 :standard 1798637220780 :stress 1798637220781}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.796199456Z"}}
  (:refer-clojure :only
                  [assoc byte-array cond-> declare defn get let seq some? when])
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
      (global/strict! :gcp.genai.types/Blob res :to-edn)
      res)))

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