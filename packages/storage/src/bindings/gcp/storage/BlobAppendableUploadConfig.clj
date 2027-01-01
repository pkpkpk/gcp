;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.BlobAppendableUploadConfig
  {:doc
     "Configuration parameters for an appendable uploads channel.\n\n<p>Instances of this class are immutable and thread safe.\n\n@see Storage#blobAppendableUpload(BlobInfo, BlobAppendableUploadConfig, BlobWriteOption...)\n@since 2.51.0 This new api is in preview and is subject to breaking changes."
   :file-git-sha "b14f81385c9cf9aadd7e94c8478ae3a2dad1e65b"
   :fqcn "com.google.cloud.storage.BlobAppendableUploadConfig"
   :gcp.dev/certification
     {:base-seed 1798637120621
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :passed-stages
        {:smoke 1798637120621 :standard 1798637120622 :stress 1798637120623}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:25:20.625997436Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global]
            [gcp.storage.FlushPolicy :as FlushPolicy])
  (:import [com.google.cloud.storage BlobAppendableUploadConfig
            BlobAppendableUploadConfig$CloseAction]))

(declare from-edn to-edn CloseAction-from-edn CloseAction-to-edn)

(def CloseAction-schema
  [:enum
   {:closed true,
    :doc
      "Enum providing the possible actions which can be taken during the {@link\nAppendableUploadWriteableByteChannel#close()} call.\n\n@see AppendableUploadWriteableByteChannel#close()\n@see BlobAppendableUploadConfig#withCloseAction(CloseAction)\n@see BlobAppendableUploadConfig#getCloseAction()\n@since 2.51.0 This new api is in preview and is subject to breaking changes.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.storage/BlobAppendableUploadConfig.CloseAction}
   "FINALIZE_WHEN_CLOSING" "CLOSE_WITHOUT_FINALIZING"])

(defn ^BlobAppendableUploadConfig from-edn
  [arg]
  (global/strict! :gcp.storage/BlobAppendableUploadConfig arg :from-edn)
  (cond-> (BlobAppendableUploadConfig/of)
    (some? (get arg :closeAction))
      (.withCloseAction (BlobAppendableUploadConfig$CloseAction/valueOf
                          (get arg :closeAction)))
    (some? (get arg :flushPolicy))
      (.withFlushPolicy (FlushPolicy/from-edn (get arg :flushPolicy)))))

(defn to-edn
  [^BlobAppendableUploadConfig arg]
  (when arg
    (let [res (cond-> {}
                (.getCloseAction arg) (assoc :closeAction
                                        (.name (.getCloseAction arg)))
                (.getFlushPolicy arg) (assoc :flushPolicy
                                        (FlushPolicy/to-edn (.getFlushPolicy
                                                              arg))))]
      (global/strict! :gcp.storage/BlobAppendableUploadConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration parameters for an appendable uploads channel.\n\n<p>Instances of this class are immutable and thread safe.\n\n@see Storage#blobAppendableUpload(BlobInfo, BlobAppendableUploadConfig, BlobWriteOption...)\n@since 2.51.0 This new api is in preview and is subject to breaking changes.",
    :gcp/category :static-factory,
    :gcp/key :gcp.storage/BlobAppendableUploadConfig}
   [:closeAction
    {:optional true,
     :getter-doc
       "The {@link CloseAction} which will dictate the behavior of {@link\nAppendableUploadWriteableByteChannel#close()}.\n\n<p><i>Default:</i> {@link CloseAction#CLOSE_WITHOUT_FINALIZING}\n\n@see #withCloseAction(CloseAction)\n@since 2.51.0 This new api is in preview and is subject to breaking changes.",
     :setter-doc
       "Return an instance with the {@code CloseAction} set to be the specified value.\n\n<p><i>Default:</i> {@link CloseAction#CLOSE_WITHOUT_FINALIZING}\n\n@see #getCloseAction()\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}
    [:enum {:closed true} "FINALIZE_WHEN_CLOSING" "CLOSE_WITHOUT_FINALIZING"]]
   [:flushPolicy
    {:optional true,
     :getter-doc
       "The {@link FlushPolicy} which will be used to determine when and how many bytes to flush to\nGCS.\n\n<p><i>Default:</i> {@link FlushPolicy#minFlushSize()}\n\n@see #withFlushPolicy(FlushPolicy)\n@since 2.51.0 This new api is in preview and is subject to breaking changes.",
     :setter-doc
       "Return an instance with the {@code FlushPolicy} set to be the specified value.\n\n<p><i>Default:</i> {@link FlushPolicy#minFlushSize()}\n\n@see #getFlushPolicy()\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}
    :gcp.storage/FlushPolicy]])

(global/include-registry! "gcp.storage.BlobAppendableUploadConfig"
                          {:gcp.storage/BlobAppendableUploadConfig schema,
                           :gcp.storage/BlobAppendableUploadConfig.CloseAction
                             CloseAction-schema})