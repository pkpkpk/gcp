;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ConfidentialInstanceConfig
  {:doc
     "A set of Confidential Instance options.\n\nProtobuf type `google.cloud.compute.v1.ConfidentialInstanceConfig`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.compute.v1.ConfidentialInstanceConfig"
   :gcp.dev/certification
     {:base-seed 1798842824475
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842824475 :standard 1798842824476 :stress 1798842824477}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:44.480538531Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.ConfidentialParavisorConfig :as
             ConfidentialParavisorConfig]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ConfidentialInstanceConfig
            ConfidentialInstanceConfig$Builder
            ConfidentialInstanceConfig$ConfidentialInstanceType]))

(declare from-edn
         to-edn
         ConfidentialInstanceType-from-edn
         ConfidentialInstanceType-to-edn)

(def ConfidentialInstanceType-schema
  [:enum
   {:closed true,
    :doc
      "Defines the type of technology used by the confidential instance.\n\nProtobuf enum `google.cloud.compute.v1.ConfidentialInstanceConfig.ConfidentialInstanceType`",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.compute.v1/ConfidentialInstanceConfig.ConfidentialInstanceType}
   "UNDEFINED_CONFIDENTIAL_INSTANCE_TYPE" "BMSAI" "CCA"
   "CONFIDENTIAL_INSTANCE_TYPE_UNSPECIFIED" "SEV" "SEV_SNP" "TDX"])

(defn ^ConfidentialInstanceConfig from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ConfidentialInstanceConfig arg :from-edn)
  (let [builder (ConfidentialInstanceConfig/newBuilder)]
    (when (some? (get arg :confidentialInstanceType))
      (.setConfidentialInstanceType builder
                                    (get arg :confidentialInstanceType)))
    (when (some? (get arg :confidentialParavisorConfig))
      (.setConfidentialParavisorConfig builder
                                       (ConfidentialParavisorConfig/from-edn
                                         (get arg
                                              :confidentialParavisorConfig))))
    (when (some? (get arg :enableConfidentialCompute))
      (.setEnableConfidentialCompute builder
                                     (get arg :enableConfidentialCompute)))
    (.build builder)))

(defn to-edn
  [^ConfidentialInstanceConfig arg]
  (when arg
    (let [res (cond-> {}
                (.hasConfidentialInstanceType arg)
                  (assoc :confidentialInstanceType
                    (.getConfidentialInstanceType arg))
                (.hasConfidentialParavisorConfig arg)
                  (assoc :confidentialParavisorConfig
                    (ConfidentialParavisorConfig/to-edn
                      (.getConfidentialParavisorConfig arg)))
                (.hasEnableConfidentialCompute arg)
                  (assoc :enableConfidentialCompute
                    (.getEnableConfidentialCompute arg)))]
      (global/strict! :gcp.compute.v1/ConfidentialInstanceConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A set of Confidential Instance options.\n\nProtobuf type `google.cloud.compute.v1.ConfidentialInstanceConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ConfidentialInstanceConfig}
   [:confidentialInstanceType
    {:optional true,
     :doc
       "Defines the type of technology used by the confidential instance.\nCheck the ConfidentialInstanceType enum for the list of possible values.\n\n`optional string confidential_instance_type = 43484717;`"}
    [:string {:gen/max 1}]]
   [:confidentialParavisorConfig
    {:optional true,
     :doc
       "Defines a set of Confidential Paravisor (SVSM) options.\n\n`optional .google.cloud.compute.v1.ConfidentialParavisorConfig confidential_paravisor_config = 99055285;`"}
    :gcp.compute.v1/ConfidentialParavisorConfig]
   [:enableConfidentialCompute
    {:optional true,
     :doc
       "Defines whether the instance should have confidential compute enabled.\nWhen enabled, the technology used defaults to\nAMD SEV unless confidentialInstanceType is specified.\n\n`optional bool enable_confidential_compute = 102135228;`"}
    :boolean]])

(global/include-registry!
  "gcp.compute.v1.ConfidentialInstanceConfig"
  {:gcp.compute.v1/ConfidentialInstanceConfig schema,
   :gcp.compute.v1/ConfidentialInstanceConfig.ConfidentialInstanceType
     ConfidentialInstanceType-schema})