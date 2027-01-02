;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetEffectiveFirewallsInstanceRequest
  {:doc
     "A request message for Instances.GetEffectiveFirewalls. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetEffectiveFirewallsInstanceRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GetEffectiveFirewallsInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798842833149
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842833149 :standard 1798842833150 :stress 1798842833151}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:53.154007207Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GetEffectiveFirewallsInstanceRequest
            GetEffectiveFirewallsInstanceRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetEffectiveFirewallsInstanceRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GetEffectiveFirewallsInstanceRequest
                  arg
                  :from-edn)
  (let [builder (GetEffectiveFirewallsInstanceRequest/newBuilder)]
    (when (some? (get arg :instance))
      (.setInstance builder (get arg :instance)))
    (when (some? (get arg :networkInterface))
      (.setNetworkInterface builder (get arg :networkInterface)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^GetEffectiveFirewallsInstanceRequest arg]
  (when arg
    (let [res (cond-> {:instance (.getInstance arg),
                       :networkInterface (.getNetworkInterface arg),
                       :project (.getProject arg),
                       :zone (.getZone arg)})]
      (global/strict! :gcp.compute.v1/GetEffectiveFirewallsInstanceRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for Instances.GetEffectiveFirewalls. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetEffectiveFirewallsInstanceRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetEffectiveFirewallsInstanceRequest}
   [:instance
    {:doc
       "Name of the instance scoping this request.\n\n`string instance = 18257045 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:networkInterface
    {:doc
       "The name of the network interface to get the effective firewalls.\n\n`string network_interface = 365387880 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:project
    {:doc
       "Project ID for this request.\n\n`string project = 227560217 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:zone
    {:doc
       "The name of the zone for this request.\n\n`string zone = 3744684 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.GetEffectiveFirewallsInstanceRequest"
                          {:gcp.compute.v1/GetEffectiveFirewallsInstanceRequest
                             schema})