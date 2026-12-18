;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UploadFileConfig
  {:doc "Used to override the default configuration."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.UploadFileConfig"
   :gcp.dev/certification
     {:base-seed 1797534733219
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534733219 :standard 1797534733220 :stress 1797534733221}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:12:14.167685651Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types UploadFileConfig UploadFileConfig$Builder]))

(declare from-edn to-edn)

(defn ^UploadFileConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/UploadFileConfig arg :from-edn)
  (let [builder (UploadFileConfig/builder)]
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :mimeType)) (.mimeType builder (get arg :mimeType)))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^UploadFileConfig arg]
  {:post [(global/strict! :gcp.genai.types/UploadFileConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.displayName arg)) (assoc :displayName
                                        (when (.isPresent (.displayName arg))
                                          (.get (.displayName arg))))
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg)))))
      (.isPresent (.mimeType arg)) (assoc :mimeType
                                     (when (.isPresent (.mimeType arg))
                                       (.get (.mimeType arg))))
      (.isPresent (.name arg))
        (assoc :name (when (.isPresent (.name arg)) (.get (.name arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Used to override the default configuration.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/UploadFileConfig}
   [:displayName
    {:optional true,
     :getter-doc "Optional display name of the file.",
     :setter-doc
       "Setter for displayName.\n\n<p>displayName: Optional display name of the file."}
    [:string {:min 1, :gen/max 1}]]
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:mimeType
    {:optional true,
     :getter-doc
       "mime_type: The MIME type of the file. If not provided, it will be inferred from the file\nextension.",
     :setter-doc
       "Setter for mimeType.\n\n<p>mimeType: mime_type: The MIME type of the file. If not provided, it will be inferred from\nthe file extension."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc
       "The name of the file in the destination (e.g., 'files/sample-image'. If not provided one will\nbe generated.",
     :setter-doc
       "Setter for name.\n\n<p>name: The name of the file in the destination (e.g., 'files/sample-image'. If not provided\none will be generated."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.UploadFileConfig"
                          {:gcp.genai.types/UploadFileConfig schema})