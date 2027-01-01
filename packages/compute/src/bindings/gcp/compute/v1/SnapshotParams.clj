;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.SnapshotParams
  {:doc
     "<pre>\nAdditional snapshot params.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SnapshotParams}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.SnapshotParams"
   :gcp.dev/certification
     {:base-seed 1798810105071
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810105071 :standard 1798810105072 :stress 1798810105073}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:25.077147733Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 SnapshotParams SnapshotParams$Builder]))

(declare from-edn to-edn)

(defn ^SnapshotParams from-edn
  [arg]
  (global/strict! :gcp.compute.v1/SnapshotParams arg :from-edn)
  (let [builder (SnapshotParams/newBuilder)]
    (when (seq (get arg :resourceManagerTags))
      (.putAllResourceManagerTags builder
                                  (global/stringify-keys
                                    (get arg :resourceManagerTags))))
    (.build builder)))

(defn to-edn
  [^SnapshotParams arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getResourceManagerTagsMap arg))
                  (assoc :resourceManagerTags
                    (global/keywordize-keys (.getResourceManagerTagsMap arg))))]
      (global/strict! :gcp.compute.v1/SnapshotParams res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nAdditional snapshot params.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SnapshotParams}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/SnapshotParams}
   [:resourceManagerTags
    {:optional true,
     :getter-doc
       "<pre>\nInput only. Resource manager tags to be bound to the snapshot. Tag keys and values have\nthe same definition as resource\nmanager tags. Keys and values can be either in numeric format,\nsuch as `tagKeys/{tag_key_id}` and `tagValues/{tag_value_id}` or in\nnamespaced format such as `{org_id|project_id}/{tag_key_short_name}` and\n`{tag_value_short_name}`. The field is ignored (both PUT &amp;\nPATCH) when empty.\n</pre>\n\n<code>map&lt;string, string&gt; resource_manager_tags = 377671164;</code>",
     :setter-doc
       "<pre>\nInput only. Resource manager tags to be bound to the snapshot. Tag keys and values have\nthe same definition as resource\nmanager tags. Keys and values can be either in numeric format,\nsuch as `tagKeys/{tag_key_id}` and `tagValues/{tag_value_id}` or in\nnamespaced format such as `{org_id|project_id}/{tag_key_short_name}` and\n`{tag_value_short_name}`. The field is ignored (both PUT &amp;\nPATCH) when empty.\n</pre>\n\n<code>map&lt;string, string&gt; resource_manager_tags = 377671164;</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.compute.v1.SnapshotParams"
                          {:gcp.compute.v1/SnapshotParams schema})