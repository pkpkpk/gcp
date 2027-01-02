;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.SearchTargetPolicyBindingsResponse
  {:doc
     "Response message for SearchTargetPolicyBindings method.\n\nProtobuf type `google.iam.v3.SearchTargetPolicyBindingsResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.SearchTargetPolicyBindingsResponse"
   :gcp.dev/certification
     {:base-seed 1798842873523
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842873523 :standard 1798842873524 :stress 1798842873525}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:33.555959736Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.iam-policy.v3.PolicyBinding :as PolicyBinding])
  (:import [com.google.iam.v3 SearchTargetPolicyBindingsResponse
            SearchTargetPolicyBindingsResponse$Builder]))

(declare from-edn to-edn)

(defn ^SearchTargetPolicyBindingsResponse from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/SearchTargetPolicyBindingsResponse
                  arg
                  :from-edn)
  (let [builder (SearchTargetPolicyBindingsResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :policyBindings))
      (.addAllPolicyBindings builder
                             (mapv PolicyBinding/from-edn
                               (get arg :policyBindings))))
    (.build builder)))

(defn to-edn
  [^SearchTargetPolicyBindingsResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getPolicyBindingsList arg))
                  (assoc :policyBindings
                    (mapv PolicyBinding/to-edn (.getPolicyBindingsList arg))))]
      (global/strict! :gcp.iam-policy.v3/SearchTargetPolicyBindingsResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response message for SearchTargetPolicyBindings method.\n\nProtobuf type `google.iam.v3.SearchTargetPolicyBindingsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/SearchTargetPolicyBindingsResponse}
   [:nextPageToken
    {:optional true,
     :doc
       "Optional. A token, which can be sent as `page_token` to retrieve the next\npage. If this field is omitted, there are no subsequent pages.\n\n`string next_page_token = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:policyBindings
    {:optional true,
     :doc
       "The policy bindings bound to the specified target.\n\n`repeated .google.iam.v3.PolicyBinding policy_bindings = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.iam-policy.v3/PolicyBinding]]])

(global/include-registry! "gcp.iam-policy.v3.SearchTargetPolicyBindingsResponse"
                          {:gcp.iam-policy.v3/SearchTargetPolicyBindingsResponse
                             schema})