(ns gcp.storage.custom.ParallelDownloadConfig
  {:fqcn "com.google.cloud.storage.transfermanager.ParallelDownloadConfig"}
  (:require
   [gcp.global :as g]
   [gcp.storage.Storage :as Storage])
  (:import
   (com.google.cloud.storage.transfermanager ParallelDownloadConfig)
   (java.io File)
   (java.nio.file Path Paths)))

(def path-schema
  [:or
   (g/instance-schema java.nio.file.Path)
   (g/instance-schema java.io.File)
   [:string {:min 1}]])

(def schema
  [:or
   {:closed       true
    :doc          "Configuration for performing Parallel Downloads with TransferManager."
    :gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.transfermanager/ParallelDownloadConfig}
   (g/instance-schema com.google.cloud.storage.transfermanager.ParallelDownloadConfig)
   [:map {:closed true}
    [:bucketName [:string {:min 1}]]
    [:downloadDirectory path-schema]
    [:stripPrefix {:optional true} :string]
    [:optionsPerRequest {:optional true} [:ref :gcp.storage/Storage.BlobSourceOption]]]])

(defn ^Path ->path
  [x]
  (cond
    (instance? Path x) x
    (instance? File x) (.toPath ^File x)
    (string? x) (Paths/get ^String x (make-array String 0))
    :else (throw (ex-info "Expected Path, File, or String" {:value x}))))

(defn ^ParallelDownloadConfig from-edn
  [arg]
  (g/strict! :gcp.storage.transfermanager/ParallelDownloadConfig arg :from-edn)
  (if (instance? ParallelDownloadConfig arg)
    arg
    (let [builder (doto (ParallelDownloadConfig/newBuilder)
                    (.setBucketName (:bucketName arg))
                    (.setDownloadDirectory (->path (:downloadDirectory arg))))]
      (when (some? (:stripPrefix arg))
        (.setStripPrefix builder (:stripPrefix arg)))
      (when (seq (:optionsPerRequest arg))
        (.setOptionsPerRequest builder (vec (Storage/BlobSourceOption-Array-from-edn (:optionsPerRequest arg)))))
      (.build builder))))

(defn to-edn
  [^ParallelDownloadConfig arg]
  (when arg
    (cond-> {:bucketName        (.getBucketName arg)
             :downloadDirectory (.getDownloadDirectory arg)}
      (seq (.getStripPrefix arg))
      (assoc :stripPrefix (.getStripPrefix arg)))))

(g/include-registry! "gcp.storage.custom.ParallelDownloadConfig"
  {:gcp.storage.transfermanager/ParallelDownloadConfig schema})
