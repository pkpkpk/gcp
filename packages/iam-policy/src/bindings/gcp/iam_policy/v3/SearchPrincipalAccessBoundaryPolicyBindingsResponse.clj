;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.SearchPrincipalAccessBoundaryPolicyBindingsResponse
  {:doc
     "<pre>\nResponse message for SearchPrincipalAccessBoundaryPolicyBindings rpc.\n</pre>\n\nProtobuf type {@code google.iam.v3.SearchPrincipalAccessBoundaryPolicyBindingsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.SearchPrincipalAccessBoundaryPolicyBindingsResponse"
   :gcp.dev/certification
     {:base-seed 1798637262078
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637262078 :standard 1798637262079 :stress 1798637262080}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:42.103301431Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.iam-policy.v3.PolicyBinding :as PolicyBinding])
  (:import [com.google.iam.v3
            SearchPrincipalAccessBoundaryPolicyBindingsResponse
            SearchPrincipalAccessBoundaryPolicyBindingsResponse$Builder]))

(declare from-edn to-edn)

(defn ^SearchPrincipalAccessBoundaryPolicyBindingsResponse from-edn
  [arg]
  (global/strict!
    :gcp.iam-policy.v3/SearchPrincipalAccessBoundaryPolicyBindingsResponse
    arg
    :from-edn)
  (let [builder
          (SearchPrincipalAccessBoundaryPolicyBindingsResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :policyBindings))
      (.addAllPolicyBindings builder
                             (mapv PolicyBinding/from-edn
                               (get arg :policyBindings))))
    (.build builder)))

(defn to-edn
  [^SearchPrincipalAccessBoundaryPolicyBindingsResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getPolicyBindingsList arg))
                  (assoc :policyBindings
                    (mapv PolicyBinding/to-edn (.getPolicyBindingsList arg))))]
      (global/strict!
        :gcp.iam-policy.v3/SearchPrincipalAccessBoundaryPolicyBindingsResponse
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for SearchPrincipalAccessBoundaryPolicyBindings rpc.\n</pre>\n\nProtobuf type {@code google.iam.v3.SearchPrincipalAccessBoundaryPolicyBindingsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key
      :gcp.iam-policy.v3/SearchPrincipalAccessBoundaryPolicyBindingsResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A token, which can be sent as `page_token` to retrieve the next\npage. If this field is omitted, there are no subsequent pages.\n</pre>\n\n<code>string next_page_token = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nOptional. A token, which can be sent as `page_token` to retrieve the next\npage. If this field is omitted, there are no subsequent pages.\n</pre>\n\n<code>string next_page_token = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:policyBindings
    {:optional true,
     :getter-doc
       "<pre>\nThe policy bindings that reference the specified policy.\n</pre>\n\n<code>repeated .google.iam.v3.PolicyBinding policy_bindings = 1;</code>",
     :setter-doc
       "<pre>\nThe policy bindings that reference the specified policy.\n</pre>\n\n<code>repeated .google.iam.v3.PolicyBinding policy_bindings = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.iam-policy.v3/PolicyBinding]]])

(global/include-registry!
  "gcp.iam-policy.v3.SearchPrincipalAccessBoundaryPolicyBindingsResponse"
  {:gcp.iam-policy.v3/SearchPrincipalAccessBoundaryPolicyBindingsResponse
     schema})