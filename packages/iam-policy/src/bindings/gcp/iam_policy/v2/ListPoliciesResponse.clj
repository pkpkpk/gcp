;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.ListPoliciesResponse
  {:doc
     "<pre>\nResponse message for `ListPolicies`.\n</pre>\n\nProtobuf type {@code google.iam.v2.ListPoliciesResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.ListPoliciesResponse"
   :gcp.dev/certification
     {:base-seed 1798113789846
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798113789846 :standard 1798113789847 :stress 1798113789848}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:03:10.795208748Z"}}
  (:require [gcp.global :as global]
            [gcp.iam-policy.v2.Policy :as Policy])
  (:import [com.google.iam.v2 ListPoliciesResponse
            ListPoliciesResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListPoliciesResponse from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v2/ListPoliciesResponse arg :from-edn)
  (let [builder (ListPoliciesResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :policies))
      (.addAllPolicies builder (mapv Policy/from-edn (get arg :policies))))
    (.build builder)))

(defn to-edn
  [^ListPoliciesResponse arg]
  {:post [(global/strict! :gcp.iam-policy.v2/ListPoliciesResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getNextPageToken arg)
               (not= ""))
        (assoc :nextPageToken (.getNextPageToken arg))
      (seq (.getPoliciesList arg))
        (assoc :policies (mapv Policy/to-edn (.getPoliciesList arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for `ListPolicies`.\n</pre>\n\nProtobuf type {@code google.iam.v2.ListPoliciesResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v2/ListPoliciesResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nA page token that you can use in a [ListPoliciesRequest][google.iam.v2.ListPoliciesRequest] to retrieve the\nnext page. If this field is omitted, there are no additional pages.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nA page token that you can use in a [ListPoliciesRequest][google.iam.v2.ListPoliciesRequest] to retrieve the\nnext page. If this field is omitted, there are no additional pages.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:policies
    {:optional true,
     :getter-doc
       "<pre>\nMetadata for the policies that are attached to the resource.\n</pre>\n\n<code>repeated .google.iam.v2.Policy policies = 1;</code>",
     :setter-doc
       "<pre>\nMetadata for the policies that are attached to the resource.\n</pre>\n\n<code>repeated .google.iam.v2.Policy policies = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.iam-policy.v2/Policy]]])

(global/include-registry! "gcp.iam-policy.v2.ListPoliciesResponse"
                          {:gcp.iam-policy.v2/ListPoliciesResponse schema})