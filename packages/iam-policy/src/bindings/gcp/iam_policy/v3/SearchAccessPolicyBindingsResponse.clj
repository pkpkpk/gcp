;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.SearchAccessPolicyBindingsResponse
  {:doc
     "Response message for SearchAccessPolicyBindings rpc.\n\nProtobuf type `google.iam.v3.SearchAccessPolicyBindingsResponse`"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.SearchAccessPolicyBindingsResponse"
   :gcp.dev/certification
     {:base-seed 1798842875127
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842875127 :standard 1798842875128 :stress 1798842875129}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:35.151853070Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.iam-policy.v3.PolicyBinding :as PolicyBinding])
  (:import [com.google.iam.v3 SearchAccessPolicyBindingsResponse
            SearchAccessPolicyBindingsResponse$Builder]))

(declare from-edn to-edn)

(defn ^SearchAccessPolicyBindingsResponse from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/SearchAccessPolicyBindingsResponse
                  arg
                  :from-edn)
  (let [builder (SearchAccessPolicyBindingsResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :policyBindings))
      (.addAllPolicyBindings builder
                             (mapv PolicyBinding/from-edn
                               (get arg :policyBindings))))
    (.build builder)))

(defn to-edn
  [^SearchAccessPolicyBindingsResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getPolicyBindingsList arg))
                  (assoc :policyBindings
                    (mapv PolicyBinding/to-edn (.getPolicyBindingsList arg))))]
      (global/strict! :gcp.iam-policy.v3/SearchAccessPolicyBindingsResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response message for SearchAccessPolicyBindings rpc.\n\nProtobuf type `google.iam.v3.SearchAccessPolicyBindingsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/SearchAccessPolicyBindingsResponse}
   [:nextPageToken
    {:optional true,
     :doc
       "Optional. A token, which can be sent as `page_token` to retrieve the next\npage. If this field is omitted, there are no subsequent pages.\n\n`string next_page_token = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:policyBindings
    {:optional true,
     :doc
       "The policy bindings that reference the specified policy.\n\n`repeated .google.iam.v3.PolicyBinding policy_bindings = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.iam-policy.v3/PolicyBinding]]])

(global/include-registry! "gcp.iam-policy.v3.SearchAccessPolicyBindingsResponse"
                          {:gcp.iam-policy.v3/SearchAccessPolicyBindingsResponse
                             schema})