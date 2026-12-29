(ns gcp.storage.transfer-manager.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.storage.BlobInfo :as BlobInfo]
   [gcp.storage.custom.DownloadJob :as DownloadJob]
   [gcp.storage.custom.ParallelDownloadConfig :as ParallelDownloadConfig]
   [gcp.storage.custom.ParallelUploadConfig :as ParallelUploadConfig]
   [gcp.storage.custom.TransferManagerConfig :as TransferManagerConfig]
   [gcp.storage.custom.UploadJob :as UploadJob])
  (:import
   (com.google.cloud.storage.transfermanager TransferManager)
   (java.io File)
   (java.nio.file Path Paths)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a TransferManager instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? TransferManager arg)
         arg
         (or (get @*clients arg)
             (let [c (TransferManagerConfig/get-service arg)]
               (swap! *clients assoc arg c)
               c))))))

(defn- ^Path ->path
  [x]
  (cond
    (instance? Path x) x
    (instance? File x) (.toPath ^File x)
    (string? x) (Paths/get ^String x (make-array String 0))
    :else (throw (ex-info "Expected Path, File, or String" {:value x}))))

(def registry
  {:gcp.storage.transfer-manager.core/client
   [:or
    {:gcp/key       :gcp.storage.transfer-manager.core/client
     :doc           "A TransferManager instance, TransferManagerConfig map/instance, or nil for the default client."
     :error/message "a TransferManager, TransferManagerConfig, or nil for default"}
    (g/instance-schema com.google.cloud.storage.transfermanager.TransferManager)
    :gcp.storage.transfermanager/TransferManagerConfig]

   :gcp.storage.transfer-manager.core/file-path
   [:or
    {:doc "A file path as a java.nio.file.Path, java.io.File, or non-empty String."}
    (g/instance-schema java.nio.file.Path)
    (g/instance-schema java.io.File)
    [:string {:min 1}]]

   :gcp.storage.transfer-manager.core/DownloadBlobs
   [:map {:closed true :doc "cmd definition for TransferManager.downloadBlobs"}
    [:op {:optional true} [:= :gcp.storage.transfer-manager.core/DownloadBlobs]]
    [:client {:optional true} [:ref :gcp.storage.transfer-manager.core/client]]
    [:blobs [:sequential :gcp.storage/BlobInfo]]
    [:config :gcp.storage.transfermanager/ParallelDownloadConfig]]

   :gcp.storage.transfer-manager.core/UploadFiles
   [:map {:closed true :doc "cmd definition for TransferManager.uploadFiles"}
    [:op {:optional true} [:= :gcp.storage.transfer-manager.core/UploadFiles]]
    [:client {:optional true} [:ref :gcp.storage.transfer-manager.core/client]]
    [:files [:sequential [:ref :gcp.storage.transfer-manager.core/file-path]]]
    [:config :gcp.storage.transfermanager/ParallelUploadConfig]]})

(g/include-registry! "gcp.storage.transfer-manager.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! DownloadBlobs

(def ^:private DownloadBlobs-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage.transfer-manager.core/DownloadBlobs]]]]
   2 [:altn
      [:params [:catn [:blobs [:sequential :gcp.storage/BlobInfo]] [:config :gcp.storage.transfermanager/ParallelDownloadConfig]]]]
   3 [:altn
      [:client-params [:catn [:client :gcp.storage.transfer-manager.core/client] [:blobs [:sequential :gcp.storage/BlobInfo]] [:config :gcp.storage.transfermanager/ParallelDownloadConfig]]]]})

(dwim/defdwim ->DownloadBlobs
  {:facade    gcp.storage.transfer-manager/download-blobs
   :cmd       :gcp.storage.transfer-manager.core/DownloadBlobs
   :returns   {:schema :gcp.storage.transfermanager/DownloadJob}
   :arities   DownloadBlobs-arities
   :normalize (fn [{:keys [cmd client blobs config]}]
                (or (some-> cmd (assoc :op :gcp.storage.transfer-manager.core/DownloadBlobs))
                    (cond-> {:op     :gcp.storage.transfer-manager.core/DownloadBlobs
                             :blobs  blobs
                             :config config}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.storage.transfer-manager.core/DownloadBlobs [{c :client :keys [blobs config]}]
  (let [cli      (client c)
        response (.downloadBlobs cli
                                 (mapv BlobInfo/from-edn blobs)
                                 (ParallelDownloadConfig/from-edn config))]
    (DownloadJob/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UploadFiles

(def ^:private UploadFiles-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage.transfer-manager.core/UploadFiles]]]]
   2 [:altn
      [:params [:catn [:files [:sequential [:ref :gcp.storage.transfer-manager.core/file-path]]] [:config :gcp.storage.transfermanager/ParallelUploadConfig]]]]
   3 [:altn
      [:client-params [:catn [:client :gcp.storage.transfer-manager.core/client] [:files [:sequential [:ref :gcp.storage.transfer-manager.core/file-path]]] [:config :gcp.storage.transfermanager/ParallelUploadConfig]]]]})

(dwim/defdwim ->UploadFiles
  {:facade    gcp.storage.transfer-manager/upload-files
   :cmd       :gcp.storage.transfer-manager.core/UploadFiles
   :returns   {:schema :gcp.storage.transfermanager/UploadJob}
   :arities   UploadFiles-arities
   :normalize (fn [{:keys [cmd client files config]}]
                (or (some-> cmd (assoc :op :gcp.storage.transfer-manager.core/UploadFiles))
                    (cond-> {:op     :gcp.storage.transfer-manager.core/UploadFiles
                             :files  files
                             :config config}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.storage.transfer-manager.core/UploadFiles [{c :client :keys [files config]}]
  (let [cli      (client c)
        response (.uploadFiles cli
                               (mapv ->path files)
                               (ParallelUploadConfig/from-edn config))]
    (UploadJob/to-edn response)))
