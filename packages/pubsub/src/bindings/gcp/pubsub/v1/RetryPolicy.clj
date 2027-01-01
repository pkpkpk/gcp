;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.RetryPolicy
  {:doc
     "<pre>\nA policy that specifies how Pub/Sub retries message delivery.\n\nRetry delay will be exponential based on provided minimum and maximum\nbackoffs. https://en.wikipedia.org/wiki/Exponential_backoff.\n\nRetryPolicy will be triggered on NACKs or acknowledgment deadline exceeded\nevents for a given message.\n\nRetry Policy is implemented on a best effort basis. At times, the delay\nbetween consecutive deliveries may not match the configuration. That is,\ndelay can be more or less than configured backoff.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.RetryPolicy}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.RetryPolicy"
   :gcp.dev/certification
     {:base-seed 1798637203330
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637203330 :standard 1798637203331 :stress 1798637203332}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:43.335784060Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf Duration]
           [com.google.pubsub.v1 RetryPolicy RetryPolicy$Builder]))

(declare from-edn to-edn)

(defn ^RetryPolicy from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/RetryPolicy arg :from-edn)
  (let [builder (RetryPolicy/newBuilder)]
    (when (some? (get arg :maximumBackoff))
      (.setMaximumBackoff builder
                          (protobuf/Duration-from-edn (get arg
                                                           :maximumBackoff))))
    (when (some? (get arg :minimumBackoff))
      (.setMinimumBackoff builder
                          (protobuf/Duration-from-edn (get arg
                                                           :minimumBackoff))))
    (.build builder)))

(defn to-edn
  [^RetryPolicy arg]
  (when arg
    (let [res (cond-> {}
                (.hasMaximumBackoff arg) (assoc :maximumBackoff
                                           (protobuf/Duration-to-edn
                                             (.getMaximumBackoff arg)))
                (.hasMinimumBackoff arg) (assoc :minimumBackoff
                                           (protobuf/Duration-to-edn
                                             (.getMinimumBackoff arg))))]
      (global/strict! :gcp.pubsub.v1/RetryPolicy res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA policy that specifies how Pub/Sub retries message delivery.\n\nRetry delay will be exponential based on provided minimum and maximum\nbackoffs. https://en.wikipedia.org/wiki/Exponential_backoff.\n\nRetryPolicy will be triggered on NACKs or acknowledgment deadline exceeded\nevents for a given message.\n\nRetry Policy is implemented on a best effort basis. At times, the delay\nbetween consecutive deliveries may not match the configuration. That is,\ndelay can be more or less than configured backoff.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.RetryPolicy}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/RetryPolicy}
   [:maximumBackoff
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The maximum delay between consecutive deliveries of a given\nmessage. Value should be between 0 and 600 seconds. Defaults to 600\nseconds.\n</pre>\n\n<code>.google.protobuf.Duration maximum_backoff = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The maximumBackoff.",
     :setter-doc
       "<pre>\nOptional. The maximum delay between consecutive deliveries of a given\nmessage. Value should be between 0 and 600 seconds. Defaults to 600\nseconds.\n</pre>\n\n<code>\n.google.protobuf.Duration maximum_backoff = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:minimumBackoff
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The minimum delay between consecutive deliveries of a given\nmessage. Value should be between 0 and 600 seconds. Defaults to 10 seconds.\n</pre>\n\n<code>.google.protobuf.Duration minimum_backoff = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The minimumBackoff.",
     :setter-doc
       "<pre>\nOptional. The minimum delay between consecutive deliveries of a given\nmessage. Value should be between 0 and 600 seconds. Defaults to 10 seconds.\n</pre>\n\n<code>\n.google.protobuf.Duration minimum_backoff = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.foreign.com.google.protobuf/Duration]])

(global/include-registry! "gcp.pubsub.v1.RetryPolicy"
                          {:gcp.pubsub.v1/RetryPolicy schema})