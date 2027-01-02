;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.PolicyRule
  {:doc "A single rule in a `Policy`.\n\nProtobuf type `google.iam.v2.PolicyRule`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.PolicyRule"
   :gcp.dev/certification
     {:base-seed 1798842874403
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842874403 :standard 1798842874404 :stress 1798842874405}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:34.435529967Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   some->> some? when])
  (:require [gcp.global :as global]
            [gcp.iam-policy.v2.DenyRule :as DenyRule])
  (:import [com.google.iam.v2 PolicyRule PolicyRule$Builder
            PolicyRule$KindCase]))

(declare from-edn to-edn KindCase-from-edn KindCase-to-edn)

(def KindCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.iam-policy.v2/PolicyRule.KindCase} "DENY_RULE"
   "KIND_NOT_SET"])

(defn ^PolicyRule from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v2/PolicyRule arg :from-edn)
  (let [builder (PolicyRule/newBuilder)]
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (cond (contains? arg :denyRule)
            (.setDenyRule builder (DenyRule/from-edn (get arg :denyRule))))
    (.build builder)))

(defn to-edn
  [^PolicyRule arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (some->> (.getDescription arg)
                                   (not= ""))
                            (assoc :description (.getDescription arg)))
                    res (case (.name (.getKindCase arg))
                          "DENY_RULE" (assoc res
                                        :denyRule (DenyRule/to-edn (.getDenyRule
                                                                     arg)))
                          res)]
                res)]
      (global/strict! :gcp.iam-policy.v2/PolicyRule res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "A single rule in a `Policy`.\n\nProtobuf type `google.iam.v2.PolicyRule`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.iam-policy.v2/PolicyRule}
   [:map {:closed true}
    [:denyRule
     {:optional true,
      :doc
        "A rule for a deny policy.\n\n`.google.iam.v2.DenyRule deny_rule = 2;`"}
     :gcp.iam-policy.v2/DenyRule]
    [:description
     {:optional true,
      :doc
        "A user-specified description of the rule. This value can be up to 256\ncharacters.\n\n`string description = 1;`"}
     [:string {:min 1, :gen/max 1}]]]
   [:fn {:error/message "Only one of these keys may be present: #{:denyRule}"}
    (quote (fn [m] (<= (count (filter (set (keys m)) #{:denyRule})) 1)))]])

(global/include-registry! "gcp.iam-policy.v2.PolicyRule"
                          {:gcp.iam-policy.v2/PolicyRule schema,
                           :gcp.iam-policy.v2/PolicyRule.KindCase
                             KindCase-schema})