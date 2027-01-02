;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.SandboxEnvironmentTemplateResourceRequirements
  {:doc
     "Message to define resource requests and limits (mirroring Kubernetes) for each sandbox instance\ncreated from this template."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.SandboxEnvironmentTemplateResourceRequirements"
   :gcp.dev/certification
     {:base-seed 1798888670500
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888670500 :standard 1798888670501 :stress 1798888670502}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:50.510225957Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            SandboxEnvironmentTemplateResourceRequirements
            SandboxEnvironmentTemplateResourceRequirements$Builder]))

(declare from-edn to-edn)

(defn ^SandboxEnvironmentTemplateResourceRequirements from-edn
  [arg]
  (global/strict!
    :gcp.agentplatform.types/SandboxEnvironmentTemplateResourceRequirements
    arg
    :from-edn)
  (let [builder (SandboxEnvironmentTemplateResourceRequirements/builder)]
    (when (seq (get arg :limits))
      (.limits builder (global/stringify-keys (get arg :limits))))
    (when (seq (get arg :requests))
      (.requests builder (global/stringify-keys (get arg :requests))))
    (.build builder)))

(defn to-edn
  [^SandboxEnvironmentTemplateResourceRequirements arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.limits arg)) (assoc :limits
                                             (when (.isPresent (.limits arg))
                                               (global/keywordize-keys
                                                 (.get (.limits arg)))))
                (.isPresent (.requests arg))
                  (assoc :requests
                    (when (.isPresent (.requests arg))
                      (global/keywordize-keys (.get (.requests arg))))))]
      (global/strict!
        :gcp.agentplatform.types/SandboxEnvironmentTemplateResourceRequirements
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Message to define resource requests and limits (mirroring Kubernetes) for each sandbox instance\ncreated from this template.",
    :gcp/category :accessor-with-builder,
    :gcp/key
      :gcp.agentplatform.types/SandboxEnvironmentTemplateResourceRequirements}
   [:limits
    {:optional true,
     :doc
       "Setter for limits.\n\nlimits: Optional. The maximum amounts of compute resources allowed. Keys are resource\nnames (e.g., \"cpu\", \"memory\"). Values are quantities (e.g., \"500m\", \"1Gi\")."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:requests
    {:optional true,
     :doc
       "Setter for requests.\n\nrequests: Optional. The requested amounts of compute resources. Keys are resource names\n(e.g., \"cpu\", \"memory\"). Values are quantities (e.g., \"250m\", \"512Mi\")."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]])

(global/include-registry!
  "gcp.agentplatform.types.SandboxEnvironmentTemplateResourceRequirements"
  {:gcp.agentplatform.types/SandboxEnvironmentTemplateResourceRequirements
     schema})