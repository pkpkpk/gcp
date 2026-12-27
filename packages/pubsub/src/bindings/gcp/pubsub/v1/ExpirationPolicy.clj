;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ExpirationPolicy
  {:doc
     "<pre>\nA policy that specifies the conditions for resource expiration (i.e.,\nautomatic resource deletion).\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ExpirationPolicy}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ExpirationPolicy"
   :gcp.dev/certification
     {:base-seed 1798407727398
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798407727398 :standard 1798407727399 :stress 1798407727400}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:42:16.481220352Z"}}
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