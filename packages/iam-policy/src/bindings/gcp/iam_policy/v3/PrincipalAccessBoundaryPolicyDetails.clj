;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.PrincipalAccessBoundaryPolicyDetails
  {:doc
     "Principal access boundary policy details\n\nProtobuf type `google.iam.v3.PrincipalAccessBoundaryPolicyDetails`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.PrincipalAccessBoundaryPolicyDetails"
   :gcp.dev/certification
     {:base-seed 1798842873240
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842873240 :standard 1798842873241 :stress 1798842873242}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:33.259989003Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.iam-policy.v3.PrincipalAccessBoundaryPolicyRule :as
             PrincipalAccessBoundaryPolicyRule])
  (:import [com.google.iam.v3 PrincipalAccessBoundaryPolicyDetails
            PrincipalAccessBoundaryPolicyDetails$Builder]))

(declare from-edn to-edn)

(defn ^PrincipalAccessBoundaryPolicyDetails from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyDetails
                  arg
                  :from-edn)
  (let [builder (PrincipalAccessBoundaryPolicyDetails/newBuilder)]
    (when (some? (get arg :enforcementVersion))
      (.setEnforcementVersion builder (get arg :enforcementVersion)))
    (when (seq (get arg :rules))
      (.addAllRules builder
                    (mapv PrincipalAccessBoundaryPolicyRule/from-edn
                      (get arg :rules))))
    (.build builder)))

(defn to-edn
  [^PrincipalAccessBoundaryPolicyDetails arg]
  (when arg
    (let [res (cond-> {:rules (mapv PrincipalAccessBoundaryPolicyRule/to-edn
                                (.getRulesList arg))}
                (some->> (.getEnforcementVersion arg)
                         (not= ""))
                  (assoc :enforcementVersion (.getEnforcementVersion arg)))]
      (global/strict! :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyDetails
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Principal access boundary policy details\n\nProtobuf type `google.iam.v3.PrincipalAccessBoundaryPolicyDetails`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyDetails}
   [:enforcementVersion
    {:optional true,
     :doc
       "Optional.\nThe version number (for example, `1` or `latest`) that indicates which\npermissions are able to be blocked by the policy. If empty, the PAB policy\nversion will be set to the most recent version number at the time of the\npolicy's creation.\n\n`string enforcement_version = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:rules
    {:doc
       "Required. A list of principal access boundary policy rules. The number of\nrules in a policy is limited to 500.\n\n`repeated .google.iam.v3.PrincipalAccessBoundaryPolicyRule rules = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyRule]]])

(global/include-registry!
  "gcp.iam-policy.v3.PrincipalAccessBoundaryPolicyDetails"
  {:gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyDetails schema})