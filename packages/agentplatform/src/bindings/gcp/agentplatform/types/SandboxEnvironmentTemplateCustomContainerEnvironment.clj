;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.SandboxEnvironmentTemplateCustomContainerEnvironment
  {:doc "The customized sandbox runtime environment for BYOC."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.SandboxEnvironmentTemplateCustomContainerEnvironment"
   :gcp.dev/certification
     {:base-seed 1798888670553
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888670553 :standard 1798888670554 :stress 1798888670555}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:50.567042238Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require
    [gcp.agentplatform.types.SandboxEnvironmentTemplateCustomContainerSpec :as
     SandboxEnvironmentTemplateCustomContainerSpec]
    [gcp.agentplatform.types.SandboxEnvironmentTemplateNetworkPort :as
     SandboxEnvironmentTemplateNetworkPort]
    [gcp.agentplatform.types.SandboxEnvironmentTemplateResourceRequirements :as
     SandboxEnvironmentTemplateResourceRequirements]
    [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            SandboxEnvironmentTemplateCustomContainerEnvironment
            SandboxEnvironmentTemplateCustomContainerEnvironment$Builder]))

(declare from-edn to-edn)

(defn ^SandboxEnvironmentTemplateCustomContainerEnvironment from-edn
  [arg]
  (global/strict!
    :gcp.agentplatform.types/SandboxEnvironmentTemplateCustomContainerEnvironment
    arg
    :from-edn)
  (let [builder (SandboxEnvironmentTemplateCustomContainerEnvironment/builder)]
    (when (some? (get arg :customContainerSpec))
      (.customContainerSpec
        builder
        (SandboxEnvironmentTemplateCustomContainerSpec/from-edn
          (get arg :customContainerSpec))))
    (when (seq (get arg :ports))
      (.ports builder
              (mapv SandboxEnvironmentTemplateNetworkPort/from-edn
                (get arg :ports))))
    (when (some? (get arg :resources))
      (.resources builder
                  (SandboxEnvironmentTemplateResourceRequirements/from-edn
                    (get arg :resources))))
    (.build builder)))

(defn to-edn
  [^SandboxEnvironmentTemplateCustomContainerEnvironment arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.customContainerSpec arg))
                  (assoc :customContainerSpec
                    (when (.isPresent (.customContainerSpec arg))
                      (SandboxEnvironmentTemplateCustomContainerSpec/to-edn
                        (.get (.customContainerSpec arg)))))
                (.isPresent (.ports arg))
                  (assoc :ports
                    (when (.isPresent (.ports arg))
                      (mapv SandboxEnvironmentTemplateNetworkPort/to-edn
                        (.get (.ports arg)))))
                (.isPresent (.resources arg))
                  (assoc :resources
                    (when (.isPresent (.resources arg))
                      (SandboxEnvironmentTemplateResourceRequirements/to-edn
                        (.get (.resources arg))))))]
      (global/strict!
        :gcp.agentplatform.types/SandboxEnvironmentTemplateCustomContainerEnvironment
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "The customized sandbox runtime environment for BYOC.",
    :gcp/category :accessor-with-builder,
    :gcp/key
      :gcp.agentplatform.types/SandboxEnvironmentTemplateCustomContainerEnvironment}
   [:customContainerSpec
    {:optional true,
     :doc
       "Setter for customContainerSpec.\n\ncustomContainerSpec: The specification of the custom container environment."}
    :gcp.agentplatform.types/SandboxEnvironmentTemplateCustomContainerSpec]
   [:ports
    {:optional true,
     :doc "Setter for ports.\n\nports: Ports to expose from the container."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.agentplatform.types/SandboxEnvironmentTemplateNetworkPort]]
   [:resources
    {:optional true,
     :doc
       "Setter for resources.\n\nresources: Resource requests and limits for the container."}
    :gcp.agentplatform.types/SandboxEnvironmentTemplateResourceRequirements]])

(global/include-registry!
  "gcp.agentplatform.types.SandboxEnvironmentTemplateCustomContainerEnvironment"
  {:gcp.agentplatform.types/SandboxEnvironmentTemplateCustomContainerEnvironment
     schema})