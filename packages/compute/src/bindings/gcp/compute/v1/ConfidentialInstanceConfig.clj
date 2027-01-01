;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ConfidentialInstanceConfig
  {:doc
     "<pre>\nA set of Confidential Instance options.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ConfidentialInstanceConfig}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.compute.v1.ConfidentialInstanceConfig"
   :gcp.dev/certification
     {:base-seed 1798810098190
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810098190 :standard 1798810098191 :stress 1798810098192}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:18.194426250Z"}}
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
      "<pre>\nDefines the type of technology used by the confidential instance.\n</pre>\n\nProtobuf enum {@code\ngoogle.cloud.compute.v1.ConfidentialInstanceConfig.ConfidentialInstanceType}",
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
      "<pre>\nA set of Confidential Instance options.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ConfidentialInstanceConfig}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ConfidentialInstanceConfig}
   [:confidentialInstanceType
    {:optional true,
     :getter-doc
       "<pre>\nDefines the type of technology used by the confidential instance.\nCheck the ConfidentialInstanceType enum for the list of possible values.\n</pre>\n\n<code>optional string confidential_instance_type = 43484717;</code>\n\n@return The confidentialInstanceType.",
     :setter-doc
       "<pre>\nDefines the type of technology used by the confidential instance.\nCheck the ConfidentialInstanceType enum for the list of possible values.\n</pre>\n\n<code>optional string confidential_instance_type = 43484717;</code>\n\n@param value The confidentialInstanceType to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:confidentialParavisorConfig
    {:optional true,
     :getter-doc
       "<pre>\nDefines a set of Confidential Paravisor (SVSM) options.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.ConfidentialParavisorConfig confidential_paravisor_config = 99055285;\n</code>\n\n@return The confidentialParavisorConfig.",
     :setter-doc
       "<pre>\nDefines a set of Confidential Paravisor (SVSM) options.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.ConfidentialParavisorConfig confidential_paravisor_config = 99055285;\n</code>"}
    :gcp.compute.v1/ConfidentialParavisorConfig]
   [:enableConfidentialCompute
    {:optional true,
     :getter-doc
       "<pre>\nDefines whether the instance should have confidential compute enabled.\nWhen enabled, the technology used defaults to\nAMD SEV unless confidentialInstanceType is specified.\n</pre>\n\n<code>optional bool enable_confidential_compute = 102135228;</code>\n\n@return The enableConfidentialCompute.",
     :setter-doc
       "<pre>\nDefines whether the instance should have confidential compute enabled.\nWhen enabled, the technology used defaults to\nAMD SEV unless confidentialInstanceType is specified.\n</pre>\n\n<code>optional bool enable_confidential_compute = 102135228;</code>\n\n@param value The enableConfidentialCompute to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry!
  "gcp.compute.v1.ConfidentialInstanceConfig"
  {:gcp.compute.v1/ConfidentialInstanceConfig schema,
   :gcp.compute.v1/ConfidentialInstanceConfig.ConfidentialInstanceType
     ConfidentialInstanceType-schema})