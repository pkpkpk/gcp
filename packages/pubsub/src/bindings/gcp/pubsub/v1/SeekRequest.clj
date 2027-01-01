;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.SeekRequest
  {:doc
     "<pre>\nRequest for the `Seek` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.SeekRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.SeekRequest"
   :gcp.dev/certification
     {:base-seed 1798637201663
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637201663 :standard 1798637201664 :stress 1798637201665}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:41.685124002Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let some?
                   when])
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
  (when arg
    (let [res (let [res (cond-> {:subscription (.getSubscription arg)})
                    res (case (.name (.getTargetCase arg))
                          "SNAPSHOT" (assoc res :snapshot (.getSnapshot arg))
                          "TIME" (assoc res
                                   :time (protobuf/Timestamp-to-edn (.getTime
                                                                      arg)))
                          res)]
                res)]
      (global/strict! :gcp.pubsub.v1/SeekRequest res :to-edn)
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