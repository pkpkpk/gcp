;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstanceParams
  {:doc
     "Additional instance params.\n\nProtobuf type `google.cloud.compute.v1.InstanceParams`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstanceParams"
   :gcp.dev/certification
     {:base-seed 1798842826614
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842826614 :standard 1798842826615 :stress 1798842826616}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:46.621291602Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.compute.v1.Duration :as Duration]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstanceParams InstanceParams$Builder]))

(declare from-edn to-edn)

(defn ^InstanceParams from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstanceParams arg :from-edn)
  (let [builder (InstanceParams/newBuilder)]
    (when (some? (get arg :requestValidForDuration))
      (.setRequestValidForDuration builder
                                   (Duration/from-edn
                                     (get arg :requestValidForDuration))))
    (when (seq (get arg :resourceManagerTags))
      (.putAllResourceManagerTags builder
                                  (global/stringify-keys
                                    (get arg :resourceManagerTags))))
    (.build builder)))

(defn to-edn
  [^InstanceParams arg]
  (when arg
    (let [res (cond-> {}
                (.hasRequestValidForDuration arg)
                  (assoc :requestValidForDuration
                    (Duration/to-edn (.getRequestValidForDuration arg)))
                (seq (.getResourceManagerTagsMap arg))
                  (assoc :resourceManagerTags
                    (global/keywordize-keys (.getResourceManagerTagsMap arg))))]
      (global/strict! :gcp.compute.v1/InstanceParams res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Additional instance params.\n\nProtobuf type `google.cloud.compute.v1.InstanceParams`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstanceParams}
   [:requestValidForDuration
    {:optional true,
     :doc
       "Relative deadline for waiting for capacity. Relevant only for\nInstances.Insert API.\n\n`optional .google.cloud.compute.v1.Duration request_valid_for_duration = 116247389;`"}
    :gcp.compute.v1/Duration]
   [:resourceManagerTags
    {:optional true,
     :doc
       "Input only. Resource manager tags to be bound to the instance. Tag keys and values\nhave the same definition as resource\nmanager tags. Keys and values can be either in numeric format,\nsuch as `tagKeys/{tag_key_id}` and `tagValues/{tag_value_id}` or in\nnamespaced format such as `{org_id|project_id}/{tag_key_short_name}` and\n`{tag_value_short_name}`. The field is ignored (both PUT &\nPATCH) when empty.\n\n`map<string, string> resource_manager_tags = 377671164;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.compute.v1.InstanceParams"
                          {:gcp.compute.v1/InstanceParams schema})