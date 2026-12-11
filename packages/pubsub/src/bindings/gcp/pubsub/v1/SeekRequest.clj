;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.SeekRequest
  {:doc
     "<pre>\nRequest for the `Seek` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.SeekRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.SeekRequest"
   :gcp.dev/certification
     {:base-seed 1797003904731
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003904731 :standard 1797003904732 :stress 1797003904733}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:45:05.835936713Z"}}
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf Timestamp]
           [com.google.pubsub.v1 SeekRequest SeekRequest$Builder
            SeekRequest$TargetCase]))

(declare from-edn to-edn TargetCase-from-edn TargetCase-to-edn)

(def TargetCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.pubsub.v1/SeekRequest.TargetCase} "TIME" "SNAPSHOT"
   "TARGET_NOT_SET"])

(defn ^SeekRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/SeekRequest arg :from-edn)
  (let [builder (SeekRequest/newBuilder)]
    (when (some? (get arg :subscription))
      (.setSubscription builder (get arg :subscription)))
    (cond (contains? arg :snapshot) (.setSnapshot builder (get arg :snapshot))
          (contains? arg :time)
            (.setTime builder (protobuf/Timestamp-from-edn (get arg :time))))
    (.build builder)))

(defn to-edn
  [^SeekRequest arg]
  {:post [(global/strict! :gcp.pubsub.v1/SeekRequest % :to-edn)]}
  (when arg
    (let [res (cond-> {:subscription (.getSubscription arg)})
          res (case (.name (.getTargetCase arg))
                "SNAPSHOT" (assoc res :snapshot (.getSnapshot arg))
                "TIME" (assoc res
                         :time (protobuf/Timestamp-to-edn (.getTime arg)))
                res)]
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nRequest for the `Seek` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.SeekRequest}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.pubsub.v1/SeekRequest}
   [:map {:closed true}
    [:snapshot
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The snapshot to seek to. The snapshot's topic must be the same\nas that of the provided subscription. Format is\n`projects/{project}/snapshots/{snap}`.\n</pre>\n\n<code>\nstring snapshot = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The snapshot.",
      :setter-doc
        "<pre>\nOptional. The snapshot to seek to. The snapshot's topic must be the same\nas that of the provided subscription. Format is\n`projects/{project}/snapshots/{snap}`.\n</pre>\n\n<code>\nstring snapshot = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The snapshot to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:subscription
     {:getter-doc
        "<pre>\nRequired. The subscription to affect.\n</pre>\n\n<code>\nstring subscription = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The subscription.",
      :setter-doc
        "<pre>\nRequired. The subscription to affect.\n</pre>\n\n<code>\nstring subscription = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The subscription to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:time
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The time to seek to.\nMessages retained in the subscription that were published before this\ntime are marked as acknowledged, and messages retained in the\nsubscription that were published after this time are marked as\nunacknowledged. Note that this operation affects only those messages\nretained in the subscription (configured by the combination of\n`message_retention_duration` and `retain_acked_messages`). For example,\nif `time` corresponds to a point before the message retention\nwindow (or to a point before the system's notion of the subscription\ncreation time), only retained messages will be marked as unacknowledged,\nand already-expunged messages will not be restored.\n</pre>\n\n<code>.google.protobuf.Timestamp time = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The time.",
      :setter-doc
        "<pre>\nOptional. The time to seek to.\nMessages retained in the subscription that were published before this\ntime are marked as acknowledged, and messages retained in the\nsubscription that were published after this time are marked as\nunacknowledged. Note that this operation affects only those messages\nretained in the subscription (configured by the combination of\n`message_retention_duration` and `retain_acked_messages`). For example,\nif `time` corresponds to a point before the message retention\nwindow (or to a point before the system's notion of the subscription\ncreation time), only retained messages will be marked as unacknowledged,\nand already-expunged messages will not be restored.\n</pre>\n\n<code>.google.protobuf.Timestamp time = 2 [(.google.api.field_behavior) = OPTIONAL];</code>"}
     :gcp.foreign.com.google.protobuf/Timestamp]]
   [:fn
    {:error/message "Only one of these keys may be present: #{:time :snapshot}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:time :snapshot})) 1)))]])

(global/include-registry! "gcp.pubsub.v1.SeekRequest"
                          {:gcp.pubsub.v1/SeekRequest schema,
                           :gcp.pubsub.v1/SeekRequest.TargetCase
                             TargetCase-schema})