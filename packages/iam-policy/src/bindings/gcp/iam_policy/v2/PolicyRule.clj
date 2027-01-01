;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.PolicyRule
  {:doc
     "<pre>\nA single rule in a `Policy`.\n</pre>\n\nProtobuf type {@code google.iam.v2.PolicyRule}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.PolicyRule"
   :gcp.dev/certification
     {:base-seed 1798637261474
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637261474 :standard 1798637261475 :stress 1798637261476}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:41.506507521Z"}}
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
    :doc nil,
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
      "<pre>\nA single rule in a `Policy`.\n</pre>\n\nProtobuf type {@code google.iam.v2.PolicyRule}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.iam-policy.v2/PolicyRule}
   [:map {:closed true}
    [:denyRule
     {:optional true,
      :getter-doc
        "<pre>\nA rule for a deny policy.\n</pre>\n\n<code>.google.iam.v2.DenyRule deny_rule = 2;</code>\n\n@return The denyRule.",
      :setter-doc
        "<pre>\nA rule for a deny policy.\n</pre>\n\n<code>.google.iam.v2.DenyRule deny_rule = 2;</code>"}
     :gcp.iam-policy.v2/DenyRule]
    [:description
     {:optional true,
      :getter-doc
        "<pre>\nA user-specified description of the rule. This value can be up to 256\ncharacters.\n</pre>\n\n<code>string description = 1;</code>\n\n@return The description.",
      :setter-doc
        "<pre>\nA user-specified description of the rule. This value can be up to 256\ncharacters.\n</pre>\n\n<code>string description = 1;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]]
   [:fn {:error/message "Only one of these keys may be present: #{:denyRule}"}
    (quote (fn [m] (<= (count (filter (set (keys m)) #{:denyRule})) 1)))]])

(global/include-registry! "gcp.iam-policy.v2.PolicyRule"
                          {:gcp.iam-policy.v2/PolicyRule schema,
                           :gcp.iam-policy.v2/PolicyRule.KindCase
                             KindCase-schema})