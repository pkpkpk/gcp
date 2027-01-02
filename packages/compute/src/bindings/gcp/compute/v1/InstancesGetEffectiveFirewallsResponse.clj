;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesGetEffectiveFirewallsResponse
  {:doc
     "Protobuf type `google.cloud.compute.v1.InstancesGetEffectiveFirewallsResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesGetEffectiveFirewallsResponse"
   :gcp.dev/certification
     {:base-seed 1798842835088
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842835088 :standard 1798842835089 :stress 1798842835090}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:55.197032171Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require
    [gcp.compute.v1.Firewall :as Firewall]
    [gcp.compute.v1.InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy
     :as InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy]
    [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstancesGetEffectiveFirewallsResponse
            InstancesGetEffectiveFirewallsResponse$Builder]))

(declare from-edn to-edn)

(defn ^InstancesGetEffectiveFirewallsResponse from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstancesGetEffectiveFirewallsResponse
                  arg
                  :from-edn)
  (let [builder (InstancesGetEffectiveFirewallsResponse/newBuilder)]
    (when (seq (get arg :firewallPolicys))
      (.addAllFirewallPolicys
        builder
        (mapv
          InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy/from-edn
          (get arg :firewallPolicys))))
    (when (seq (get arg :firewalls))
      (.addAllFirewalls builder (mapv Firewall/from-edn (get arg :firewalls))))
    (.build builder)))

(defn to-edn
  [^InstancesGetEffectiveFirewallsResponse arg]
  (when arg
    (let
      [res
         (cond-> {}
           (seq (.getFirewallPolicysList arg))
             (assoc :firewallPolicys
               (mapv
                 InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy/to-edn
                 (.getFirewallPolicysList arg)))
           (seq (.getFirewallsList arg))
             (assoc :firewalls (mapv Firewall/to-edn (.getFirewallsList arg))))]
      (global/strict! :gcp.compute.v1/InstancesGetEffectiveFirewallsResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type `google.cloud.compute.v1.InstancesGetEffectiveFirewallsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesGetEffectiveFirewallsResponse}
   [:firewallPolicys
    {:optional true,
     :doc
       "[Output Only] Effective firewalls from firewall policies.\n\n`repeated .google.cloud.compute.v1.InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy firewall_policys = 410985794;`"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.compute.v1/InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy]]
   [:firewalls
    {:optional true,
     :doc
       "Effective firewalls on the instance.\n\n`repeated .google.cloud.compute.v1.Firewall firewalls = 272245619;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Firewall]]])

(global/include-registry!
  "gcp.compute.v1.InstancesGetEffectiveFirewallsResponse"
  {:gcp.compute.v1/InstancesGetEffectiveFirewallsResponse schema})