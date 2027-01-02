;; THIS FILE IS GENERATED; DO NOT EDIT
(ns
  gcp.agentplatform.types.SandboxEnvironmentTemplateEgressControlConfigDnsPeeringConfig
  {:doc
     "Configuration for peering a customer's private DNS zone so that sandbox egress can resolve\ncustomer-internal domains via the customer VPC."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.SandboxEnvironmentTemplateEgressControlConfigDnsPeeringConfig"
   :gcp.dev/certification
     {:base-seed 1798888670680
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888670680 :standard 1798888670681 :stress 1798888670682}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:50.684960156Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import
    [com.google.cloud.agentplatform.types
     SandboxEnvironmentTemplateEgressControlConfigDnsPeeringConfig
     SandboxEnvironmentTemplateEgressControlConfigDnsPeeringConfig$Builder]))

(declare from-edn to-edn)

(defn
  ^SandboxEnvironmentTemplateEgressControlConfigDnsPeeringConfig from-edn
  [arg]
  (global/strict!
    :gcp.agentplatform.types/SandboxEnvironmentTemplateEgressControlConfigDnsPeeringConfig
    arg
    :from-edn)
  (let
    [builder
       (SandboxEnvironmentTemplateEgressControlConfigDnsPeeringConfig/builder)]
    (when (some? (get arg :domain)) (.domain builder (get arg :domain)))
    (when (some? (get arg :targetNetwork))
      (.targetNetwork builder (get arg :targetNetwork)))
    (when (some? (get arg :targetProject))
      (.targetProject builder (get arg :targetProject)))
    (.build builder)))

(defn
  to-edn
  [^SandboxEnvironmentTemplateEgressControlConfigDnsPeeringConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.domain arg)) (assoc :domain
                                             (when (.isPresent (.domain arg))
                                               (.get (.domain arg))))
                (.isPresent (.targetNetwork arg))
                  (assoc :targetNetwork
                    (when (.isPresent (.targetNetwork arg))
                      (.get (.targetNetwork arg))))
                (.isPresent (.targetProject arg))
                  (assoc :targetProject
                    (when (.isPresent (.targetProject arg))
                      (.get (.targetProject arg)))))]
      (global/strict!
        :gcp.agentplatform.types/SandboxEnvironmentTemplateEgressControlConfigDnsPeeringConfig
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration for peering a customer's private DNS zone so that sandbox egress can resolve\ncustomer-internal domains via the customer VPC.",
    :gcp/category :accessor-with-builder,
    :gcp/key
      :gcp.agentplatform.types/SandboxEnvironmentTemplateEgressControlConfigDnsPeeringConfig}
   [:domain
    {:optional true,
     :doc
       "Setter for domain.\n\ndomain: Required. The DNS name suffix of the zone being peered to, e.g.,\n\"my-internal-domain.corp.\". Must end with a dot."}
    [:string {:min 1, :gen/max 1}]]
   [:targetNetwork
    {:optional true,
     :doc
       "Setter for targetNetwork.\n\ntargetNetwork: Required. The VPC network name in the target_project where the DNS zone\nspecified by `domain` is visible."}
    [:string {:min 1, :gen/max 1}]]
   [:targetProject
    {:optional true,
     :doc
       "Setter for targetProject.\n\ntargetProject: Required. The project ID hosting the Cloud DNS managed zone that contains\nthe `domain`. The Vertex AI Service Agent requires the dns.peer role on this project."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.agentplatform.types.SandboxEnvironmentTemplateEgressControlConfigDnsPeeringConfig"
  {:gcp.agentplatform.types/SandboxEnvironmentTemplateEgressControlConfigDnsPeeringConfig
     schema})