;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.RetryPolicy
  {:doc
     "<pre>\nA policy that specifies how Pub/Sub retries message delivery.\n\nRetry delay will be exponential based on provided minimum and maximum\nbackoffs. https://en.wikipedia.org/wiki/Exponential_backoff.\n\nRetryPolicy will be triggered on NACKs or acknowledgment deadline exceeded\nevents for a given message.\n\nRetry Policy is implemented on a best effort basis. At times, the delay\nbetween consecutive deliveries may not match the configuration. That is,\ndelay can be more or less than configured backoff.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.RetryPolicy}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.RetryPolicy"
   :gcp.dev/certification
     {:base-seed 1797003946908
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003946908 :standard 1797003946909 :stress 1797003946910}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:45:47.889927030Z"}}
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
  {:post [(global/strict! :gcp.pubsub.v1/RetryPolicy % :to-edn)]}
  (when arg
    (cond-> {}
      (.hasMaximumBackoff arg) (assoc :maximumBackoff
                                 (protobuf/Duration-to-edn (.getMaximumBackoff
                                                             arg)))
      (.hasMinimumBackoff arg) (assoc :minimumBackoff
                                 (protobuf/Duration-to-edn (.getMinimumBackoff
                                                             arg))))))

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