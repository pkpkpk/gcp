;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.SetShieldedInstanceIntegrityPolicyInstanceRequest
  {:doc
     "A request message for Instances.SetShieldedInstanceIntegrityPolicy. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.SetShieldedInstanceIntegrityPolicyInstanceRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn
     "com.google.cloud.compute.v1.SetShieldedInstanceIntegrityPolicyInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798842835610
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842835610 :standard 1798842835611 :stress 1798842835612}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:55.616129962Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.ShieldedInstanceIntegrityPolicy :as
             ShieldedInstanceIntegrityPolicy]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1
            SetShieldedInstanceIntegrityPolicyInstanceRequest
            SetShieldedInstanceIntegrityPolicyInstanceRequest$Builder]))

(declare from-edn to-edn)

(defn ^SetShieldedInstanceIntegrityPolicyInstanceRequest from-edn
  [arg]
  (global/strict!
    :gcp.compute.v1/SetShieldedInstanceIntegrityPolicyInstanceRequest
    arg
    :from-edn)
  (let [builder (SetShieldedInstanceIntegrityPolicyInstanceRequest/newBuilder)]
    (when (some? (get arg :instance))
      (.setInstance builder (get arg :instance)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (when (some? (get arg :shieldedInstanceIntegrityPolicyResource))
      (.setShieldedInstanceIntegrityPolicyResource
        builder
        (ShieldedInstanceIntegrityPolicy/from-edn
          (get arg :shieldedInstanceIntegrityPolicyResource))))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^SetShieldedInstanceIntegrityPolicyInstanceRequest arg]
  (when arg
    (let [res (cond-> {:instance (.getInstance arg),
                       :project (.getProject arg),
                       :shieldedInstanceIntegrityPolicyResource
                         (ShieldedInstanceIntegrityPolicy/to-edn
                           (.getShieldedInstanceIntegrityPolicyResource arg)),
                       :zone (.getZone arg)}
                (.hasRequestId arg) (assoc :requestId (.getRequestId arg)))]
      (global/strict!
        :gcp.compute.v1/SetShieldedInstanceIntegrityPolicyInstanceRequest
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for Instances.SetShieldedInstanceIntegrityPolicy. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.SetShieldedInstanceIntegrityPolicyInstanceRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/SetShieldedInstanceIntegrityPolicyInstanceRequest}
   [:instance
    {:doc
       "Name or id of the instance scoping this request.\n\n`string instance = 18257045 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:project
    {:doc
       "Project ID for this request.\n\n`string project = 227560217 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"project\"];`"}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :doc
       "An optional request ID to identify requests. Specify a unique request ID so\nthat if you must retry your request, the server will know to ignore the\nrequest if it has already been completed.\n\nFor example, consider a situation where you make an initial request and\nthe request times out. If you make the request again with the same\nrequest ID, the server can check if original operation with the same\nrequest ID was received, and if so, will ignore the second request. This\nprevents clients from accidentally creating duplicate commitments.\n\nThe request ID must be\na valid UUID with the exception that zero UUID is not supported\n(00000000-0000-0000-0000-000000000000).\n\n`optional string request_id = 37109963;`"}
    [:string {:gen/max 1}]]
   [:shieldedInstanceIntegrityPolicyResource
    {:doc
       "The body resource for this request\n\n`.google.cloud.compute.v1.ShieldedInstanceIntegrityPolicy shielded_instance_integrity_policy_resource = 409169462 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.compute.v1/ShieldedInstanceIntegrityPolicy]
   [:zone
    {:doc
       "The name of the zone for this request.\n\n`string zone = 3744684 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"zone\"];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.SetShieldedInstanceIntegrityPolicyInstanceRequest"
  {:gcp.compute.v1/SetShieldedInstanceIntegrityPolicyInstanceRequest schema})