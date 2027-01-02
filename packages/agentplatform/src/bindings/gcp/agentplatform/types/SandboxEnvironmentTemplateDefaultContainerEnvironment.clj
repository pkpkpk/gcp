;; THIS FILE IS GENERATED; DO NOT EDIT
(ns
  gcp.agentplatform.types.SandboxEnvironmentTemplateDefaultContainerEnvironment
  {:doc "The default sandbox runtime environment for default container workloads."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.SandboxEnvironmentTemplateDefaultContainerEnvironment"
   :gcp.dev/certification
     {:base-seed 1798888670631
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888670631 :standard 1798888670632 :stress 1798888670633}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:50.642192006Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require
    [gcp.agentplatform.types.DefaultContainerCategory :as
     DefaultContainerCategory]
    [gcp.agentplatform.types.SandboxEnvironmentTemplateResourceRequirements :as
     SandboxEnvironmentTemplateResourceRequirements]
    [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            SandboxEnvironmentTemplateDefaultContainerEnvironment
            SandboxEnvironmentTemplateDefaultContainerEnvironment$Builder]))

(declare from-edn to-edn)

(defn ^SandboxEnvironmentTemplateDefaultContainerEnvironment from-edn
  [arg]
  (global/strict!
    :gcp.agentplatform.types/SandboxEnvironmentTemplateDefaultContainerEnvironment
    arg
    :from-edn)
  (let [builder (SandboxEnvironmentTemplateDefaultContainerEnvironment/builder)]
    (when (some? (get arg :defaultContainerCategory))
      (.defaultContainerCategory builder
                                 (DefaultContainerCategory/from-edn
                                   (get arg :defaultContainerCategory))))
    (when (some? (get arg :resources))
      (.resources builder
                  (SandboxEnvironmentTemplateResourceRequirements/from-edn
                    (get arg :resources))))
    (.build builder)))

(defn to-edn
  [^SandboxEnvironmentTemplateDefaultContainerEnvironment arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.defaultContainerCategory arg))
                  (assoc :defaultContainerCategory
                    (when (.isPresent (.defaultContainerCategory arg))
                      (DefaultContainerCategory/to-edn
                        (.get (.defaultContainerCategory arg)))))
                (.isPresent (.resources arg))
                  (assoc :resources
                    (when (.isPresent (.resources arg))
                      (SandboxEnvironmentTemplateResourceRequirements/to-edn
                        (.get (.resources arg))))))]
      (global/strict!
        :gcp.agentplatform.types/SandboxEnvironmentTemplateDefaultContainerEnvironment
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The default sandbox runtime environment for default container workloads.",
    :gcp/category :accessor-with-builder,
    :gcp/key
      :gcp.agentplatform.types/SandboxEnvironmentTemplateDefaultContainerEnvironment}
   [:defaultContainerCategory
    {:optional true,
     :doc
       "Setter for defaultContainerCategory.\n\ndefaultContainerCategory: Required. The category of the default container image."}
    :gcp.agentplatform.types/DefaultContainerCategory]
   [:resources
    {:optional true,
     :doc
       "Setter for resources.\n\nresources: Optional. Resource requests and limits for the default container."}
    :gcp.agentplatform.types/SandboxEnvironmentTemplateResourceRequirements]])

(global/include-registry!
  "gcp.agentplatform.types.SandboxEnvironmentTemplateDefaultContainerEnvironment"
  {:gcp.agentplatform.types/SandboxEnvironmentTemplateDefaultContainerEnvironment
     schema})