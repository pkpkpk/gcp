;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.FlushPolicy
  {:doc
     "Base class used for flush policies which are responsible for configuring an upload channel's\nbehavior with regard to flushes.\n\n<p>Instances of this class and all its subclasses are immutable and thread safe.\n\n@since 2.51.0 This new api is in preview and is subject to breaking changes."
   :file-git-sha "c7058c73624d25e6963fe5f08aa53aa6160085a1"
   :fqcn "com.google.cloud.storage.FlushPolicy"
   :gcp.dev/certification
     {:base-seed 1798637120432
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :passed-stages
        {:smoke 1798637120432 :standard 1798637120433 :stress 1798637120434}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:25:20.436809559Z"}}
  (:refer-clojure :only
                  [assoc cond cond-> contains? declare defn ex-info get
                   instance? int let long some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.storage FlushPolicy
            FlushPolicy$MaxFlushSizeFlushPolicy
            FlushPolicy$MinFlushSizeFlushPolicy]))

(declare from-edn
         to-edn
         MaxFlushSizeFlushPolicy-from-edn
         MaxFlushSizeFlushPolicy-to-edn
         MinFlushSizeFlushPolicy-from-edn
         MinFlushSizeFlushPolicy-to-edn)

(defn ^FlushPolicy$MaxFlushSizeFlushPolicy MaxFlushSizeFlushPolicy-from-edn
  [arg]
  (throw
    (Exception.
      "Class com.google.cloud.storage.FlushPolicy.MaxFlushSizeFlushPolicy is read-only")))

(defn
  MaxFlushSizeFlushPolicy-to-edn
  [^FlushPolicy$MaxFlushSizeFlushPolicy arg]
  (when arg
    (cond-> {}
      (.getMaxFlushSize arg) (assoc :maxFlushSize (.getMaxFlushSize arg)))))

(def MaxFlushSizeFlushPolicy-schema
  [:map
   {:closed true,
    :doc
      "Define a {@link FlushPolicy} where a max number of bytes will be flushed to GCS per flush.\n\n<p>If there are not enough bytes to trigger a flush, they will be held in memory until there\nare enough bytes, or an explicit flush is performed by closing the channel. If more bytes are\nprovided than the configured {@code maxFlushSize}, multiple flushes will be performed.\n\n<p>Instances of this class are immutable and thread safe.\n\n<p>Instead of this, strategy use {@link FlushPolicy#minFlushSize()}{@code .}{@link\nMinFlushSizeFlushPolicy#withMaxPendingBytes(long) withMaxPendingBytes(long)}\n\n@since 2.51.0 This new api is in preview and is subject to breaking changes.",
    :gcp/category :nested/read-only,
    :gcp/key :gcp.storage/FlushPolicy.MaxFlushSizeFlushPolicy}
   [:maxFlushSize
    {:read-only? true,
     :optional true,
     :doc
       "The maximum number of bytes to include in each automatic flush\n\n<p><i>Default:</i> {@code 2097152 (2 MiB)}\n\n@see #withMaxFlushSize(int)"}
    :i32]])

(defn ^FlushPolicy$MinFlushSizeFlushPolicy MinFlushSizeFlushPolicy-from-edn
  [arg]
  (throw
    (Exception.
      "Class com.google.cloud.storage.FlushPolicy.MinFlushSizeFlushPolicy is read-only")))

(defn
  MinFlushSizeFlushPolicy-to-edn
  [^FlushPolicy$MinFlushSizeFlushPolicy arg]
  (when arg
    (cond-> {}
      (.getMaxPendingBytes arg) (assoc :maxPendingBytes
                                  (.getMaxPendingBytes arg))
      (.getMinFlushSize arg) (assoc :minFlushSize (.getMinFlushSize arg)))))

(def MinFlushSizeFlushPolicy-schema
  [:map
   {:closed true,
    :doc
      "Define a {@link FlushPolicy} where a min number of bytes will be required before a flush GCS\nhappens.\n\n<p>If there are not enough bytes to trigger a flush, they will be held in memory until there\nare enough bytes, or an explicit flush is performed by closing the channel.\n\n<p>Instances of this class are immutable and thread safe.\n\n@since 2.51.0 This new api is in preview and is subject to breaking changes.",
    :gcp/category :nested/read-only,
    :gcp/key :gcp.storage/FlushPolicy.MinFlushSizeFlushPolicy}
   [:maxPendingBytes {:read-only? true, :optional true} :i64]
   [:minFlushSize
    {:read-only? true,
     :optional true,
     :doc
       "The minimum number of bytes to include in each automatic flush\n\n<p><i>Default:</i> {@code 4194304 (4 MiB)}\n\n@see #withMinFlushSize(int)"}
    :i32]])

(defn ^FlushPolicy from-edn
  [arg]
  (global/strict! :gcp.storage/FlushPolicy arg :from-edn)
  (cond (contains? arg :maxFlushSize) (FlushPolicy/maxFlushSize
                                        (int (get arg :maxFlushSize)))
        (contains? arg :minFlushSize)
          (cond-> (FlushPolicy/minFlushSize (int (get arg :minFlushSize)))
            (some? (get arg :maxPendingBytes))
              (.withMaxPendingBytes (long (get arg :maxPendingBytes))))
        :else (throw
                (ex-info
                  "failed to match edn for com.google.cloud.storage.FlushPolicy"
                  {:key :gcp.storage/FlushPolicy, :arg arg}))))

(defn to-edn
  [^FlushPolicy arg]
  (when arg
    (let
      [res
         (cond
           (instance? FlushPolicy$MaxFlushSizeFlushPolicy arg)
             (MaxFlushSizeFlushPolicy-to-edn arg)
           (instance? FlushPolicy$MinFlushSizeFlushPolicy arg)
             (MinFlushSizeFlushPolicy-to-edn arg)
           :else
             (throw
               (ex-info
                 "failed to match subclass for com.google.cloud.storage.FlushPolicy"
                 {:key :gcp.storage/FlushPolicy, :arg arg})))]
      (global/strict! :gcp.storage/FlushPolicy res :to-edn)
      res)))

(def schema
  [:or
   {:closed true,
    :doc
      "Base class used for flush policies which are responsible for configuring an upload channel's\nbehavior with regard to flushes.\n\n<p>Instances of this class and all its subclasses are immutable and thread safe.\n\n@since 2.51.0 This new api is in preview and is subject to breaking changes.",
    :gcp/category :static-factory,
    :gcp/key :gcp.storage/FlushPolicy}
   [:map
    {:closed true,
     :doc
       "Define a {@link FlushPolicy} where a max number of bytes will be flushed to GCS per flush.\n\n<p>If there are not enough bytes to trigger a flush, they will be held in memory until there\nare enough bytes, or an explicit flush is performed by closing the channel. If more bytes are\nprovided than the configured {@code maxFlushSize}, multiple flushes will be performed.\n\n<p>Instances of this class are immutable and thread safe.\n\n<p>Instead of this, strategy use {@link FlushPolicy#minFlushSize()}{@code .}{@link\nMinFlushSizeFlushPolicy#withMaxPendingBytes(long) withMaxPendingBytes(long)}\n\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}
    [:maxFlushSize
     {:getter-doc
        "The maximum number of bytes to include in each automatic flush\n\n<p><i>Default:</i> {@code 2097152 (2 MiB)}\n\n@see #withMaxFlushSize(int)",
      :setter-doc
        "Return an instance with the {@code maxFlushSize} set to the specified value.\n\n<p><i>Default:</i> {@code 2097152 (2 MiB)}\n\n@param maxFlushSize The number of bytes to buffer before flushing.\n@return The new instance\n@see #getMaxFlushSize()"}
     :i32]]
   [:map
    {:closed true,
     :doc
       "Define a {@link FlushPolicy} where a min number of bytes will be required before a flush GCS\nhappens.\n\n<p>If there are not enough bytes to trigger a flush, they will be held in memory until there\nare enough bytes, or an explicit flush is performed by closing the channel.\n\n<p>Instances of this class are immutable and thread safe.\n\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}
    [:maxPendingBytes {:optional true} :i64]
    [:minFlushSize
     {:getter-doc
        "The minimum number of bytes to include in each automatic flush\n\n<p><i>Default:</i> {@code 4194304 (4 MiB)}\n\n@see #withMinFlushSize(int)",
      :setter-doc
        "Return an instance with the {@code minFlushSize} set to the specified value.\n\n<p><i>Default:</i> {@code 4194304 (4 MiB)}\n\n@param minFlushSize The number of bytes to buffer before flushing.\n@return The new instance\n@see #getMinFlushSize()"}
     :i32]]])

(global/include-registry! "gcp.storage.FlushPolicy"
                          {:gcp.storage/FlushPolicy schema,
                           :gcp.storage/FlushPolicy.MaxFlushSizeFlushPolicy
                             MaxFlushSizeFlushPolicy-schema,
                           :gcp.storage/FlushPolicy.MinFlushSizeFlushPolicy
                             MinFlushSizeFlushPolicy-schema})