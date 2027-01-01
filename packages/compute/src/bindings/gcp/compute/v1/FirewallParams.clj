;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.FirewallParams
  {:doc
     "<pre>\nAdditional firewall parameters.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.FirewallParams}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.FirewallParams"
   :gcp.dev/certification
     {:base-seed 1798810103412
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810103412 :standard 1798810103413 :stress 1798810103414}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:23.417690328Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 FirewallParams FirewallParams$Builder]))

(declare from-edn to-edn)

(defn ^FirewallParams from-edn
  [arg]
  (global/strict! :gcp.compute.v1/FirewallParams arg :from-edn)
  (let [builder (FirewallParams/newBuilder)]
    (when (seq (get arg :resourceManagerTags))
      (.putAllResourceManagerTags builder
                                  (global/stringify-keys
                                    (get arg :resourceManagerTags))))
    (.build builder)))

(defn to-edn
  [^FirewallParams arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getResourceManagerTagsMap arg))
                  (assoc :resourceManagerTags
                    (global/keywordize-keys (.getResourceManagerTagsMap arg))))]
      (global/strict! :gcp.compute.v1/FirewallParams res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nAdditional firewall parameters.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.FirewallParams}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/FirewallParams}
   [:resourceManagerTags
    {:optional true,
     :getter-doc
       "<pre>\nTag keys/values directly bound to this resource.\nTag keys and values have the same definition as resource\nmanager tags. The field is allowed for INSERT\nonly. The keys/values to set on the resource should be specified in\neither ID { : } or Namespaced format\n{ : }.\nFor example the following are valid inputs:\n* {\"tagKeys/333\" : \"tagValues/444\", \"tagKeys/123\" : \"tagValues/456\"}\n* {\"123/environment\" : \"production\", \"345/abc\" : \"xyz\"}\nNote:\n* Invalid combinations of ID &amp; namespaced format is not supported. For\ninstance: {\"123/environment\" : \"tagValues/444\"} is invalid.\n</pre>\n\n<code>map&lt;string, string&gt; resource_manager_tags = 377671164;</code>",
     :setter-doc
       "<pre>\nTag keys/values directly bound to this resource.\nTag keys and values have the same definition as resource\nmanager tags. The field is allowed for INSERT\nonly. The keys/values to set on the resource should be specified in\neither ID { : } or Namespaced format\n{ : }.\nFor example the following are valid inputs:\n* {\"tagKeys/333\" : \"tagValues/444\", \"tagKeys/123\" : \"tagValues/456\"}\n* {\"123/environment\" : \"production\", \"345/abc\" : \"xyz\"}\nNote:\n* Invalid combinations of ID &amp; namespaced format is not supported. For\ninstance: {\"123/environment\" : \"tagValues/444\"} is invalid.\n</pre>\n\n<code>map&lt;string, string&gt; resource_manager_tags = 377671164;</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.compute.v1.FirewallParams"
                          {:gcp.compute.v1/FirewallParams schema})