;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.SandboxEnvironmentTemplateCustomContainerSpec
  {:doc "Specification for deploying from a custom container image."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.SandboxEnvironmentTemplateCustomContainerSpec"
   :gcp.dev/certification
     {:base-seed 1798888670381
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888670381 :standard 1798888670382 :stress 1798888670383}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:50.385826015Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            SandboxEnvironmentTemplateCustomContainerSpec
            SandboxEnvironmentTemplateCustomContainerSpec$Builder]))

(declare from-edn to-edn)

(defn ^SandboxEnvironmentTemplateCustomContainerSpec from-edn
  [arg]
  (global/strict!
    :gcp.agentplatform.types/SandboxEnvironmentTemplateCustomContainerSpec
    arg
    :from-edn)
  (let [builder (SandboxEnvironmentTemplateCustomContainerSpec/builder)]
    (when (some? (get arg :imageUri)) (.imageUri builder (get arg :imageUri)))
    (.build builder)))

(defn to-edn
  [^SandboxEnvironmentTemplateCustomContainerSpec arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.imageUri arg)) (assoc :imageUri
                                               (when (.isPresent (.imageUri
                                                                   arg))
                                                 (.get (.imageUri arg)))))]
      (global/strict!
        :gcp.agentplatform.types/SandboxEnvironmentTemplateCustomContainerSpec
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Specification for deploying from a custom container image.",
    :gcp/category :accessor-with-builder,
    :gcp/key
      :gcp.agentplatform.types/SandboxEnvironmentTemplateCustomContainerSpec}
   [:imageUri
    {:optional true,
     :doc
       "Setter for imageUri.\n\nimageUri: Required. The Artifact Registry Docker image URI (e.g.,\nus-central1-docker.pkg.dev/my-project/my-repo/my-image:tag) of the container image that is to\nbe run on each worker replica."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.agentplatform.types.SandboxEnvironmentTemplateCustomContainerSpec"
  {:gcp.agentplatform.types/SandboxEnvironmentTemplateCustomContainerSpec
     schema})