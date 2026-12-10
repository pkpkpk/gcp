;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.ReadProjectionConfigs
  {:doc
     "Factory class to select {@link ReadProjectionConfig}s.\n\n<p>There are multiple projections which can be used to access the content of a {@link BlobInfo}\nin Google Cloud Storage.\n\n@see Storage#blobReadSession(BlobId, BlobSourceOption...)\n@see BlobReadSession\n@see ReadProjectionConfig\n@since 2.51.0 This new api is in preview and is subject to breaking changes."
   :file-git-sha "ac657bba8d58f786b67bbbf8d3bab5be57c441aa"
   :fqcn "com.google.cloud.storage.ReadProjectionConfigs"
   :gcp.dev/certification
     {:base-seed 0
      :manifest "327e08ee-f348-581a-a49a-afb43d061c07"
      :protocol-hash
        "c203bb5ad506eb800543d93449aefbce48ad92d722593b8c473bc25d97842772"
      :reason :write-only
      :skipped true
      :timestamp "2026-12-10T15:57:23.189133994Z"}}
  (:require [gcp.global :as global]
            [gcp.storage.RangeSpec :as RangeSpec]
            [gcp.storage.custom.RangeSpecFunction :as RangeSpecFunction])
  (:import [com.google.cloud.storage ReadProjectionConfigs
            ReadProjectionConfigs$BaseConfig]))

(declare from-edn to-edn BaseConfig-from-edn BaseConfig-to-edn)

(defn ^ReadProjectionConfigs$BaseConfig BaseConfig-from-edn
  [arg]
  (throw
    (Exception.
      "Class com.google.cloud.storage.ReadProjectionConfigs.BaseConfig is read-only")))

(defn BaseConfig-to-edn
  [^ReadProjectionConfigs$BaseConfig arg]
  (when arg (cond-> {})))

(def BaseConfig-schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :nested/read-only,
    :gcp/key :gcp.storage/ReadProjectionConfigs.BaseConfig}])

(defn ^ReadProjectionConfigs from-edn
  [arg]
  (global/strict! :gcp.storage/ReadProjectionConfigs arg :from-edn)
  (case (first (keys arg))
    :asChannel (let [cfg172459 (:asChannel arg)]
                 (cond-> (ReadProjectionConfigs/asChannel)
                   (some? (:range cfg172459))
                     (.withRangeSpec (RangeSpec/from-edn (:range cfg172459)))))
    :asFutureBytes (let [cfg172460 (:asFutureBytes arg)]
                     (cond-> (ReadProjectionConfigs/asFutureBytes)
                       (some? (:range cfg172460)) (.withRangeSpec
                                                    (RangeSpec/from-edn
                                                      (:range cfg172460)))))
    :asFutureByteString (let [cfg172461 (:asFutureByteString arg)]
                          (cond-> (ReadProjectionConfigs/asFutureByteString)
                            (some? (:range cfg172461))
                              (.withRangeSpec (RangeSpec/from-edn
                                                (:range cfg172461)))))
    :asSeekableChannel (let [cfg172462 (:asSeekableChannel arg)]
                         (cond-> (ReadProjectionConfigs/asSeekableChannel)
                           (some? (:rangeSpecFunction cfg172462))
                             (.withRangeSpecFunction (RangeSpecFunction/from-edn
                                                       (:rangeSpecFunction
                                                         cfg172462)))))))

(def schema
  [:or
   {:closed true,
    :doc
      "Factory class to select {@link ReadProjectionConfig}s.\n\n<p>There are multiple projections which can be used to access the content of a {@link BlobInfo}\nin Google Cloud Storage.\n\n@see Storage#blobReadSession(BlobId, BlobSourceOption...)\n@see BlobReadSession\n@see ReadProjectionConfig\n@since 2.51.0 This new api is in preview and is subject to breaking changes.",
    :gcp/category :fluent-config-factory,
    :gcp/key :gcp.storage/ReadProjectionConfigs}
   [:map
    {:closed true,
     :doc
       "Read a range as a non-blocking {@link ScatteringByteChannel}.\n\n<p>The returned channel will be non-blocking for all read calls. If bytes have not yet\nasynchronously been delivered from Google Cloud Storage the method will return rather than\nwaiting for the bytes to arrive.\n\n<p>The resulting {@link ScatteringByteChannel} MUST be {@link ScatteringByteChannel#close()\nclose()}ed to avoid leaking memory\n\n@see ReadAsChannel\n@see ScatteringByteChannel\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}
    [:asChannel
     [:maybe
      [:map {:closed true} [:range {:optional true} :gcp.storage/RangeSpec]]]]]
   [:map
    {:closed true,
     :doc
       "Read a range of {@code byte}s as an {@link ApiFuture}{@code <byte[]>}\n\n<p>The entire range will be accumulated in memory before the future will resolve.\n\n<p>If you do not want the entire range accumulated in memory, please use one of the other\n{@link ReadProjectionConfig}s available.\n\n@see ApiFuture\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}
    [:asFutureBytes
     [:maybe
      [:map {:closed true} [:range {:optional true} :gcp.storage/RangeSpec]]]]]
   [:map
    {:closed true,
     :doc
       "Read a range of {@code byte}s as an {@link ApiFuture}{@code <}{@link\nDisposableByteString}{@code >}\n\n<p>The resulting {@link DisposableByteString} MUST be {@link DisposableByteString#close()\nclose()}ed to avoid leaking memory\n\n<p>The entire range will be accumulated in memory before the future will resolve.\n\n<p>If you do not want the entire range accumulated in memory, please use one of the other\n{@link ReadProjectionConfig}s available.\n\n@see ApiFuture\n@see com.google.protobuf.ByteString\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}
    [:asFutureByteString
     [:maybe
      [:map {:closed true} [:range {:optional true} :gcp.storage/RangeSpec]]]]]
   [:map
    {:closed true,
     :doc
       "Read from the object as a {@link SeekableByteChannel}\n\n<p>The returned channel will be non-blocking for all read calls. If bytes have not yet\nasynchronously been delivered from Google Cloud Storage the method will return rather than\nwaiting for the bytes to arrive.\n\n<p>The resulting {@link SeekableByteChannel} MUST be {@link SeekableByteChannel#close()\nclose()}ed to avoid leaking memory\n\n@see SeekableByteChannel\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}
    [:asSeekableChannel
     [:maybe
      [:map {:closed true}
       [:rangeSpecFunction {:optional true}
        :gcp.storage/RangeSpecFunction]]]]]])

(global/include-registry! "gcp.storage.ReadProjectionConfigs"
                          {:gcp.storage/ReadProjectionConfigs schema,
                           :gcp.storage/ReadProjectionConfigs.BaseConfig
                             BaseConfig-schema})