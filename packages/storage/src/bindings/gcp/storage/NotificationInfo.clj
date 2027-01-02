;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.NotificationInfo
  {:doc "The class representing Pub/Sub Notification metadata for the Storage."
   :file-git-sha "12cc1b0390726cf6b29c4caa4af6d6c133e0901e"
   :fqcn "com.google.cloud.storage.NotificationInfo"
   :gcp.dev/certification
     {:base-seed 1798842899186
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :passed-stages
        {:smoke 1798842899186 :standard 1798842899187 :stress 1798842899188}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:59.207878178Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn fn get let mapv not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.storage NotificationInfo NotificationInfo$Builder
            NotificationInfo$EventType NotificationInfo$PayloadFormat]))

(declare from-edn
         to-edn
         PayloadFormat-from-edn
         PayloadFormat-to-edn
         EventType-from-edn
         EventType-to-edn)

(def PayloadFormat-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.storage/NotificationInfo.PayloadFormat} "JSON_API_V1" "NONE"])

(def EventType-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.storage/NotificationInfo.EventType} "OBJECT_FINALIZE"
   "OBJECT_METADATA_UPDATE" "OBJECT_DELETE" "OBJECT_ARCHIVE"])

(defn ^NotificationInfo from-edn
  [arg]
  (global/strict! :gcp.storage/NotificationInfo arg :from-edn)
  (let [builder (NotificationInfo/newBuilder (get arg :topic))]
    (when (seq (get arg :customAttributes))
      (.setCustomAttributes builder
                            (global/stringify-keys (get arg
                                                        :customAttributes))))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :objectNamePrefix))
      (.setObjectNamePrefix builder (get arg :objectNamePrefix)))
    (when (some? (get arg :payloadFormat))
      (.setPayloadFormat builder
                         (NotificationInfo$PayloadFormat/valueOf
                           (get arg :payloadFormat))))
    (when (some? (get arg :selfLink))
      (.setSelfLink builder (get arg :selfLink)))
    (.build builder)))

(defn to-edn
  [^NotificationInfo arg]
  (when arg
    (let [res (cond-> {:topic (.getTopic arg)}
                (seq (.getCustomAttributes arg))
                  (assoc :customAttributes
                    (global/keywordize-keys (.getCustomAttributes arg)))
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (seq (.getEventTypes arg)) (assoc :eventTypes
                                             (mapv
                                               NotificationInfo$EventType/.name
                                               (.getEventTypes arg)))
                (some->> (.getNotificationId arg)
                         (not= ""))
                  (assoc :notificationId (.getNotificationId arg))
                (some->> (.getObjectNamePrefix arg)
                         (not= ""))
                  (assoc :objectNamePrefix (.getObjectNamePrefix arg))
                (.getPayloadFormat arg) (assoc :payloadFormat
                                          (.name (.getPayloadFormat arg)))
                (some->> (.getSelfLink arg)
                         (not= ""))
                  (assoc :selfLink (.getSelfLink arg)))]
      (global/strict! :gcp.storage/NotificationInfo res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The class representing Pub/Sub Notification metadata for the Storage.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.storage/NotificationInfo}
   [:customAttributes
    {:optional true,
     :doc
       "Returns the list of additional attributes to attach to each Cloud PubSub message published for\nthis notification subscription."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:etag
    {:optional true,
     :doc
       "Returns HTTP 1.1 Entity tag for the notification. See Entity Tags (http://tools.ietf.org/html/rfc2616#section-3.11)"}
    [:string {:min 1, :gen/max 1}]]
   [:eventTypes
    {:optional true,
     :read-only? true,
     :doc
       "Returns the events that trigger a notification to be sent. If empty, notifications are\ntriggered by any event. See Event types (https://cloud.google.com/storage/docs/pubsub-notifications#events) to get\nlist of available events."}
    [:sequential {:min 1, :gen/max 2}
     [:enum {:closed true} "OBJECT_FINALIZE" "OBJECT_METADATA_UPDATE"
      "OBJECT_DELETE" "OBJECT_ARCHIVE"]]]
   [:notificationId
    {:optional true,
     :read-only? true,
     :doc "Returns the service-generated id for the notification."}
    [:string {:min 1, :gen/max 1}]]
   [:objectNamePrefix
    {:optional true,
     :doc
       "Returns the object name prefix for which this notification configuration applies."}
    [:string {:min 1, :gen/max 1}]]
   [:payloadFormat
    {:optional true, :doc "Returns the desired content of the Payload."}
    [:enum {:closed true} "JSON_API_V1" "NONE"]]
   [:selfLink
    {:optional true,
     :doc "Returns the canonical URI of this topic as a string."}
    [:string {:min 1, :gen/max 1}]]
   [:topic {:doc "Returns the topic in Pub/Sub that receives notifications."}
    [:re #"^projects/[^/]+/topics/[^/]+$"]]])

(global/include-registry!
  "gcp.storage.NotificationInfo"
  {:gcp.storage/NotificationInfo schema,
   :gcp.storage/NotificationInfo.EventType EventType-schema,
   :gcp.storage/NotificationInfo.PayloadFormat PayloadFormat-schema})