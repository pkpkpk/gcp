;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.Topic
  {:doc
     "<pre>\nA Pub/Sub topic which Secret Manager will publish to when control plane\nevents occur on this secret.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.Topic}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.Topic"
   :gcp.dev/certification
     {:base-seed 1798637265873
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637265873 :standard 1798637265874 :stress 1798637265875}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:45.875675040Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 Topic Topic$Builder]))

(declare from-edn to-edn)

(defn ^Topic from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/Topic arg :from-edn)
  (let [builder (Topic/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^Topic arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg)))]
      (global/strict! :gcp.secretmanager.v1/Topic res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA Pub/Sub topic which Secret Manager will publish to when control plane\nevents occur on this secret.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.Topic}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/Topic}
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nIdentifier. The resource name of the Pub/Sub topic that will be published\nto, in the following format: `projects/&#42;&#47;topics/&#42;`. For publication to\nsucceed, the Secret Manager service agent must have the\n`pubsub.topic.publish` permission on the topic. The Pub/Sub Publisher role\n(`roles/pubsub.publisher`) includes this permission.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = IDENTIFIER];</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nIdentifier. The resource name of the Pub/Sub topic that will be published\nto, in the following format: `projects/&#42;&#47;topics/&#42;`. For publication to\nsucceed, the Secret Manager service agent must have the\n`pubsub.topic.publish` permission on the topic. The Pub/Sub Publisher role\n(`roles/pubsub.publisher`) includes this permission.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = IDENTIFIER];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.Topic"
                          {:gcp.secretmanager.v1/Topic schema})