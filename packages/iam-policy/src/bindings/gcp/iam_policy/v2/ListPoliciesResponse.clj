;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.ListPoliciesResponse
  {:doc
     "<pre>\nResponse message for `ListPolicies`.\n</pre>\n\nProtobuf type {@code google.iam.v2.ListPoliciesResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.ListPoliciesResponse"
   :gcp.dev/certification
     {:base-seed 1798637261619
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637261619 :standard 1798637261620 :stress 1798637261621}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:41.656589766Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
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
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getPoliciesList arg)) (assoc :policies
                                               (mapv Policy/to-edn
                                                 (.getPoliciesList arg))))]
      (global/strict! :gcp.iam-policy.v2/ListPoliciesResponse res :to-edn)
      res)))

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