;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ObjectFullContext
  {:doc
     "A full representation of an object context.\n\nProtobuf type `google.storage.control.v2.ObjectFullContext`"
   :file-git-sha "6bf696fa2b83da2d7e006876286632b9079920d7"
   :fqcn "com.google.storage.control.v2.ObjectFullContext"
   :gcp.dev/certification
     {:base-seed 1798842902280
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842902280 :standard 1798842902281 :stress 1798842902282}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:02.298095366Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf Timestamp]
           [com.google.storage.control.v2 ObjectFullContext
            ObjectFullContext$Builder ObjectFullContext$Type]))

(declare from-edn to-edn Type-from-edn Type-to-edn)

(def Type-schema
  [:enum
   {:closed true,
    :doc
      "Types of object contexts.\n\nProtobuf enum `google.storage.control.v2.ObjectFullContext.Type`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.storage.control.v2/ObjectFullContext.Type} "TYPE_UNSPECIFIED"
   "CUSTOM" "GOOGLE"])

(defn ^ObjectFullContext from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/ObjectFullContext arg :from-edn)
  (let [builder (ObjectFullContext/newBuilder)]
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :extendedData))
      (.setExtendedData builder
                        (protobuf/Any-from-edn (get arg :extendedData))))
    (when (some? (get arg :key)) (.setKey builder (get arg :key)))
    (when (some? (get arg :type))
      (.setType builder (ObjectFullContext$Type/valueOf (get arg :type))))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (when (some? (get arg :value)) (.setValue builder (get arg :value)))
    (.build builder)))

(defn to-edn
  [^ObjectFullContext arg]
  (when arg
    (let [res (cond-> {}
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (.hasExtendedData arg) (assoc :extendedData
                                         (protobuf/Any-to-edn (.getExtendedData
                                                                arg)))
                (some->> (.getKey arg)
                         (not= ""))
                  (assoc :key (.getKey arg))
                (.getType arg) (assoc :type (.name (.getType arg)))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg)))
                (some->> (.getValue arg)
                         (not= ""))
                  (assoc :value (.getValue arg)))]
      (global/strict! :gcp.storage.control.v2/ObjectFullContext res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A full representation of an object context.\n\nProtobuf type `google.storage.control.v2.ObjectFullContext`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ObjectFullContext}
   [:createTime
    {:optional true,
     :doc
       "The time at which the object context was created.\n\n`.google.protobuf.Timestamp create_time = 4;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:extendedData
    {:optional true,
     :doc
       "The extended data of the object context.\n\n`.google.protobuf.Any extended_data = 6;`"}
    :gcp.foreign.com.google.protobuf/Any]
   [:key
    {:optional true,
     :doc
       "The key of the object context, which is unique among contexts of an object.\n\n`string key = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:type
    {:optional true,
     :doc
       "The type of the object context.\n\n`.google.storage.control.v2.ObjectFullContext.Type type = 1;`"}
    [:enum {:closed true} "TYPE_UNSPECIFIED" "CUSTOM" "GOOGLE"]]
   [:updateTime
    {:optional true,
     :doc
       "The time at which the object context was updated.\n\n`.google.protobuf.Timestamp update_time = 5;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:value
    {:optional true,
     :doc "The value of the object context.\n\n`string value = 3;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.ObjectFullContext"
                          {:gcp.storage.control.v2/ObjectFullContext schema,
                           :gcp.storage.control.v2/ObjectFullContext.Type
                             Type-schema})