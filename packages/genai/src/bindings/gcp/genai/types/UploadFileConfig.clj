;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UploadFileConfig
  {:doc "Used to override the default configuration."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.UploadFileConfig"
   :gcp.dev/certification
     {:base-seed 1798842867545
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842867545 :standard 1798842867546 :stress 1798842867547}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:27.559951198Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.displayName arg)) (assoc :displayName
                                                  (when (.isPresent
                                                          (.displayName arg))
                                                    (.get (.displayName arg))))
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg)))))
                (.isPresent (.mimeType arg))
                  (assoc :mimeType
                    (when (.isPresent (.mimeType arg)) (.get (.mimeType arg))))
                (.isPresent (.name arg)) (assoc :name
                                           (when (.isPresent (.name arg))
                                             (.get (.name arg)))))]
      (global/strict! :gcp.genai.types/UploadFileConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Used to override the default configuration.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/UploadFileConfig}
   [:displayName
    {:optional true,
     :doc
       "Setter for displayName.\n\ndisplayName: Optional display name of the file."}
    [:string {:min 1, :gen/max 1}]]
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:mimeType
    {:optional true,
     :doc
       "Setter for mimeType.\n\nmimeType: mime_type: The MIME type of the file. If not provided, it will be inferred from\nthe file extension."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "Setter for name.\n\nname: The name of the file in the destination (e.g., 'files/sample-image'. If not provided\none will be generated."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.UploadFileConfig"
                          {:gcp.genai.types/UploadFileConfig schema})