;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.ReadProjectionConfigs
  {:doc
     "Factory class to select `ReadProjectionConfig`s.\n\nThere are multiple projections which can be used to access the content of a `BlobInfo`\nin Google Cloud Storage.\n\n@since 2.51.0 This new api is in preview and is subject to breaking changes."
   :file-git-sha "ac657bba8d58f786b67bbbf8d3bab5be57c441aa"
   :fqcn "com.google.cloud.storage.ReadProjectionConfigs"
   :gcp.dev/certification
     {:base-seed 0
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :reason :write-only
      :skipped true
      :timestamp "2027-01-01T22:34:59.002537004Z"}}
  (:refer-clojure :only [case cond-> declare defn first keys let some? when])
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
    :gcp/category :nested/read-only,
    :gcp/key :gcp.storage/ReadProjectionConfigs.BaseConfig}])

(defn ^ReadProjectionConfigs from-edn
  [arg]
  (global/strict! :gcp.storage/ReadProjectionConfigs arg :from-edn)
  (case (first (keys arg))
    :asChannel (let [cfg2030560 (:asChannel arg)]
                 (cond-> (ReadProjectionConfigs/asChannel)
                   (some? (:range cfg2030560))
                     (.withRangeSpec (RangeSpec/from-edn (:range cfg2030560)))))
    :asFutureBytes (let [cfg2030561 (:asFutureBytes arg)]
                     (cond-> (ReadProjectionConfigs/asFutureBytes)
                       (some? (:range cfg2030561)) (.withRangeSpec
                                                     (RangeSpec/from-edn
                                                       (:range cfg2030561)))))
    :asFutureByteString (let [cfg2030562 (:asFutureByteString arg)]
                          (cond-> (ReadProjectionConfigs/asFutureByteString)
                            (some? (:range cfg2030562))
                              (.withRangeSpec (RangeSpec/from-edn
                                                (:range cfg2030562)))))
    :asSeekableChannel (let [cfg2030563 (:asSeekableChannel arg)]
                         (cond-> (ReadProjectionConfigs/asSeekableChannel)
                           (some? (:rangeSpecFunction cfg2030563))
                             (.withRangeSpecFunction (RangeSpecFunction/from-edn
                                                       (:rangeSpecFunction
                                                         cfg2030563)))))))

(def schema
  [:or
   {:closed true,
    :doc
      "Factory class to select `ReadProjectionConfig`s.\n\nThere are multiple projections which can be used to access the content of a `BlobInfo`\nin Google Cloud Storage.\n\n@since 2.51.0 This new api is in preview and is subject to breaking changes.",
    :gcp/category :fluent-config-factory,
    :gcp/key :gcp.storage/ReadProjectionConfigs}
   [:map
    {:closed true,
     :doc
       "Read a range as a non-blocking `ScatteringByteChannel`.\n\nThe returned channel will be non-blocking for all read calls. If bytes have not yet\nasynchronously been delivered from Google Cloud Storage the method will return rather than\nwaiting for the bytes to arrive.\n\nThe resulting `ScatteringByteChannel` MUST be `ScatteringByteChannel#close() close()`ed to avoid leaking memory\n\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}
    [:asChannel
     [:maybe
      [:map {:closed true} [:range {:optional true} :gcp.storage/RangeSpec]]]]]
   [:map
    {:closed true,
     :doc
       "Read a range of `byte`s as an `ApiFuture```\n\nThe entire range will be accumulated in memory before the future will resolve.\n\nIf you do not want the entire range accumulated in memory, please use one of the other\n`ReadProjectionConfig`s available.\n\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}
    [:asFutureBytes
     [:maybe
      [:map {:closed true} [:range {:optional true} :gcp.storage/RangeSpec]]]]]
   [:map
    {:closed true,
     :doc
       "Read a range of `byte`s as an `ApiFuture```\n\nThe resulting `DisposableByteString` MUST be `DisposableByteString#close() close()`ed to avoid leaking memory\n\nThe entire range will be accumulated in memory before the future will resolve.\n\nIf you do not want the entire range accumulated in memory, please use one of the other\n`ReadProjectionConfig`s available.\n\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}
    [:asFutureByteString
     [:maybe
      [:map {:closed true} [:range {:optional true} :gcp.storage/RangeSpec]]]]]
   [:map
    {:closed true,
     :doc
       "Read from the object as a `SeekableByteChannel`\n\nThe returned channel will be non-blocking for all read calls. If bytes have not yet\nasynchronously been delivered from Google Cloud Storage the method will return rather than\nwaiting for the bytes to arrive.\n\nThe resulting `SeekableByteChannel` MUST be `SeekableByteChannel#close() close()`ed to avoid leaking memory\n\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}
    [:asSeekableChannel
     [:maybe
      [:map {:closed true}
       [:rangeSpecFunction {:optional true}
        :gcp.storage/RangeSpecFunction]]]]]])

(global/include-registry! "gcp.storage.ReadProjectionConfigs"
                          {:gcp.storage/ReadProjectionConfigs schema,
                           :gcp.storage/ReadProjectionConfigs.BaseConfig
                             BaseConfig-schema})