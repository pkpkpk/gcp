;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.SandboxEnvironmentTemplateNetworkPort
  {:doc "Represents a network port in a container."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.SandboxEnvironmentTemplateNetworkPort"
   :gcp.dev/certification
     {:base-seed 1798888670452
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888670452 :standard 1798888670453 :stress 1798888670454}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:50.457740849Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.agentplatform.types.Protocol :as Protocol]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            SandboxEnvironmentTemplateNetworkPort
            SandboxEnvironmentTemplateNetworkPort$Builder]))

(declare from-edn to-edn)

(defn ^SandboxEnvironmentTemplateNetworkPort from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/SandboxEnvironmentTemplateNetworkPort
                  arg
                  :from-edn)
  (let [builder (SandboxEnvironmentTemplateNetworkPort/builder)]
    (when (some? (get arg :port)) (.port builder (int (get arg :port))))
    (when (some? (get arg :protocol))
      (.protocol builder (Protocol/from-edn (get arg :protocol))))
    (.build builder)))

(defn to-edn
  [^SandboxEnvironmentTemplateNetworkPort arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.port arg)) (assoc :port
                                           (when (.isPresent (.port arg))
                                             (.get (.port arg))))
                (.isPresent (.protocol arg))
                  (assoc :protocol
                    (when (.isPresent (.protocol arg))
                      (Protocol/to-edn (.get (.protocol arg))))))]
      (global/strict!
        :gcp.agentplatform.types/SandboxEnvironmentTemplateNetworkPort
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Represents a network port in a container.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/SandboxEnvironmentTemplateNetworkPort}
   [:port
    {:optional true,
     :doc
       "Setter for port.\n\nport: Optional. Port number to expose. This must be a valid port number, between 1 and\n65535."}
    :i32]
   [:protocol
    {:optional true,
     :doc
       "Setter for protocol.\n\nprotocol: Optional. Protocol for port. Defaults to TCP if not specified."}
    :gcp.agentplatform.types/Protocol]])

(global/include-registry!
  "gcp.agentplatform.types.SandboxEnvironmentTemplateNetworkPort"
  {:gcp.agentplatform.types/SandboxEnvironmentTemplateNetworkPort schema})