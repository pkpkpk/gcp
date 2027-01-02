;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.CmekConfig
  {:doc
     "Describes the customer-managed encryption key (CMEK) configuration associated\nwith a project and location.\n\nProtobuf type `google.cloud.tasks.v2.CmekConfig`"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.CmekConfig"
   :gcp.dev/certification
     {:base-seed 1798842904216
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842904216 :standard 1798842904217 :stress 1798842904218}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:04.220269895Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 CmekConfig CmekConfig$Builder]))

(declare from-edn to-edn)

(defn ^CmekConfig from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/CmekConfig arg :from-edn)
  (let [builder (CmekConfig/newBuilder)]
    (when (some? (get arg :kmsKey)) (.setKmsKey builder (get arg :kmsKey)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^CmekConfig arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getKmsKey arg)
                         (not= ""))
                  (assoc :kmsKey (.getKmsKey arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg)))]
      (global/strict! :gcp.tasks.v2/CmekConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Describes the customer-managed encryption key (CMEK) configuration associated\nwith a project and location.\n\nProtobuf type `google.cloud.tasks.v2.CmekConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/CmekConfig}
   [:kmsKey
    {:optional true,
     :doc
       "Resource name of the Cloud KMS key, of the form\n`projects/PROJECT_ID/locations/LOCATION_ID/keyRings/KEY_RING_ID/cryptoKeys/KEY_ID`,\nthat will be used to encrypt the Queues & Tasks in the region. Setting\nthis as blank will turn off CMEK encryption.\n\n`string kms_key = 2 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :read-only true,
     :doc
       "Output only. The config resource name which includes the project and\nlocation and must end in 'cmekConfig', in the format\n`projects/PROJECT_ID/locations/LOCATION_ID/cmekConfig`\n\n`string name = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.CmekConfig"
                          {:gcp.tasks.v2/CmekConfig schema})