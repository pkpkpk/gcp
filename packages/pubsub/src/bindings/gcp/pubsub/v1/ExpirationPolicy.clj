;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ExpirationPolicy
  {:doc
     "<pre>\nA policy that specifies the conditions for resource expiration (i.e.,\nautomatic resource deletion).\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ExpirationPolicy}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ExpirationPolicy"
   :gcp.dev/certification
     {:base-seed 1797003945528
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003945528 :standard 1797003945529 :stress 1797003945530}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:45:46.505838299Z"}}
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
  {:post [(global/strict! :gcp.pubsub.v1/ExpirationPolicy % :to-edn)]}
  (when arg
    (cond-> {}
      (.hasTtl arg) (assoc :ttl (protobuf/Duration-to-edn (.getTtl arg))))))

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