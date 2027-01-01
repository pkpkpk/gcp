;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ExpirationPolicy
  {:doc
     "<pre>\nA policy that specifies the conditions for resource expiration (i.e.,\nautomatic resource deletion).\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ExpirationPolicy}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ExpirationPolicy"
   :gcp.dev/certification
     {:base-seed 1798637203303
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637203303 :standard 1798637203304 :stress 1798637203305}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:43.306160350Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf Duration]
           [com.google.pubsub.v1 ExpirationPolicy ExpirationPolicy$Builder]))

(declare from-edn to-edn)

(defn ^ExpirationPolicy from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/ExpirationPolicy arg :from-edn)
  (let [builder (ExpirationPolicy/newBuilder)]
    (when (some? (get arg :ttl))
      (.setTtl builder (protobuf/Duration-from-edn (get arg :ttl))))
    (.build builder)))

(defn to-edn
  [^ExpirationPolicy arg]
  (when arg
    (let [res (cond-> {}
                (.hasTtl arg) (assoc :ttl
                                (protobuf/Duration-to-edn (.getTtl arg))))]
      (global/strict! :gcp.pubsub.v1/ExpirationPolicy res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA policy that specifies the conditions for resource expiration (i.e.,\nautomatic resource deletion).\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ExpirationPolicy}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/ExpirationPolicy}
   [:ttl
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Specifies the \"time-to-live\" duration for an associated resource.\nThe resource expires if it is not active for a period of `ttl`. The\ndefinition of \"activity\" depends on the type of the associated resource.\nThe minimum and maximum allowed values for `ttl` depend on the type of the\nassociated resource, as well. If `ttl` is not set, the associated resource\nnever expires.\n</pre>\n\n<code>.google.protobuf.Duration ttl = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The ttl.",
     :setter-doc
       "<pre>\nOptional. Specifies the \"time-to-live\" duration for an associated resource.\nThe resource expires if it is not active for a period of `ttl`. The\ndefinition of \"activity\" depends on the type of the associated resource.\nThe minimum and maximum allowed values for `ttl` depend on the type of the\nassociated resource, as well. If `ttl` is not set, the associated resource\nnever expires.\n</pre>\n\n<code>.google.protobuf.Duration ttl = 1 [(.google.api.field_behavior) = OPTIONAL];</code>"}
    :gcp.foreign.com.google.protobuf/Duration]])

(global/include-registry! "gcp.pubsub.v1.ExpirationPolicy"
                          {:gcp.pubsub.v1/ExpirationPolicy schema})