;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FileData
  {:doc
     "URI-based data. A FileData message contains a URI pointing to data of a specific media type. It\nis used to represent images, audio, and video stored in Google Cloud Storage."
   :file-git-sha "7af0777878476d8b84442583446c65d4c4ab1b57"
   :fqcn "com.google.genai.types.FileData"
   :gcp.dev/certification
     {:base-seed 1798637220926
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637220926 :standard 1798637220927 :stress 1798637220928}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.930454874Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types FileData FileData$Builder]))

(declare from-edn to-edn)

(defn ^FileData from-edn
  [arg]
  (global/strict! :gcp.genai.types/FileData arg :from-edn)
  (let [builder (FileData/builder)]
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :fileUri)) (.fileUri builder (get arg :fileUri)))
    (when (some? (get arg :mimeType)) (.mimeType builder (get arg :mimeType)))
    (.build builder)))

(defn to-edn
  [^FileData arg]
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
      (global/strict! :gcp.genai.types/FileData res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "URI-based data. A FileData message contains a URI pointing to data of a specific media type. It\nis used to represent images, audio, and video stored in Google Cloud Storage.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/FileData}
   [:displayName
    {:optional true,
     :getter-doc
       "Optional. The display name of the file. Used to provide a label or filename to distinguish\nfiles. This field is only returned in `PromptMessage` for prompt management. It is used in the\nGemini calls only when server side tools (`code_execution`, `google_search`, and `url_context`)\nare enabled.",
     :setter-doc
       "Setter for displayName.\n\n<p>displayName: Optional. The display name of the file. Used to provide a label or filename\nto distinguish files. This field is only returned in `PromptMessage` for prompt management.\nIt is used in the Gemini calls only when server side tools (`code_execution`,\n`google_search`, and `url_context`) are enabled."}
    [:string {:min 1, :gen/max 1}]]
   [:fileUri
    {:optional true,
     :getter-doc "Required. The URI of the file in Google Cloud Storage.",
     :setter-doc
       "Setter for fileUri.\n\n<p>fileUri: Required. The URI of the file in Google Cloud Storage."}
    [:string {:min 1, :gen/max 1}]]
   [:mimeType
    {:optional true,
     :getter-doc "Required. The IANA standard MIME type of the source data.",
     :setter-doc
       "Setter for mimeType.\n\n<p>mimeType: Required. The IANA standard MIME type of the source data."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.FileData"
                          {:gcp.genai.types/FileData schema})