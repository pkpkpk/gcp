;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.PSCAutomationConfig
  {:doc
     "PSC config that is used to automatically create PSC endpoints in the user projects."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.PSCAutomationConfig"
   :gcp.dev/certification
     {:base-seed 1798888670270
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888670270 :standard 1798888670271 :stress 1798888670272}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:50.277169616Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.agentplatform.types.PscAutomationState :as PscAutomationState]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types PSCAutomationConfig
            PSCAutomationConfig$Builder]))

(declare from-edn to-edn)

(defn ^PSCAutomationConfig from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/PSCAutomationConfig arg :from-edn)
  (let [builder (PSCAutomationConfig/builder)]
    (when (some? (get arg :errorMessage))
      (.errorMessage builder (get arg :errorMessage)))
    (when (some? (get arg :forwardingRule))
      (.forwardingRule builder (get arg :forwardingRule)))
    (when (some? (get arg :ipAddress))
      (.ipAddress builder (get arg :ipAddress)))
    (when (some? (get arg :network)) (.network builder (get arg :network)))
    (when (some? (get arg :projectId))
      (.projectId builder (get arg :projectId)))
    (when (some? (get arg :state))
      (.state builder (PscAutomationState/from-edn (get arg :state))))
    (.build builder)))

(defn to-edn
  [^PSCAutomationConfig arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.errorMessage arg)) (assoc :errorMessage
                                                 (when (.isPresent
                                                         (.errorMessage arg))
                                                   (.get (.errorMessage arg))))
              (.isPresent (.forwardingRule arg))
                (assoc :forwardingRule
                  (when (.isPresent (.forwardingRule arg))
                    (.get (.forwardingRule arg))))
              (.isPresent (.ipAddress arg))
                (assoc :ipAddress
                  (when (.isPresent (.ipAddress arg)) (.get (.ipAddress arg))))
              (.isPresent (.network arg)) (assoc :network
                                            (when (.isPresent (.network arg))
                                              (.get (.network arg))))
              (.isPresent (.projectId arg))
                (assoc :projectId
                  (when (.isPresent (.projectId arg)) (.get (.projectId arg))))
              (.isPresent (.state arg)) (assoc :state
                                          (when (.isPresent (.state arg))
                                            (PscAutomationState/to-edn
                                              (.get (.state arg))))))]
      (global/strict! :gcp.agentplatform.types/PSCAutomationConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "PSC config that is used to automatically create PSC endpoints in the user projects.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/PSCAutomationConfig}
   [:errorMessage
    {:optional true,
     :doc
       "Setter for errorMessage.\n\nerrorMessage: Output only. Error message if the PSC service automation failed."}
    [:string {:min 1, :gen/max 1}]]
   [:forwardingRule
    {:optional true,
     :doc
       "Setter for forwardingRule.\n\nforwardingRule: Output only. Forwarding rule created by the PSC service automation."}
    [:string {:min 1, :gen/max 1}]]
   [:ipAddress
    {:optional true,
     :doc
       "Setter for ipAddress.\n\nipAddress: Output only. IP address rule created by the PSC service automation."}
    [:string {:min 1, :gen/max 1}]]
   [:network
    {:optional true,
     :doc
       "Setter for network.\n\nnetwork: Required. The full name of the Google Compute Engine\n[network](https://cloud.google.com/compute/docs/networks-and-firewalls#networks).\n[Format](https://cloud.google.com/compute/docs/reference/rest/v1/networks/get):\n`projects/{project}/global/networks/{network}`."}
    [:string {:min 1, :gen/max 1}]]
   [:projectId
    {:optional true,
     :doc
       "Setter for projectId.\n\nprojectId: Required. Project id used to create forwarding rule."}
    [:string {:min 1, :gen/max 1}]]
   [:state
    {:optional true,
     :doc
       "Setter for state.\n\nstate: Output only. The state of the PSC service automation."}
    :gcp.agentplatform.types/PscAutomationState]])

(global/include-registry! "gcp.agentplatform.types.PSCAutomationConfig"
                          {:gcp.agentplatform.types/PSCAutomationConfig schema})