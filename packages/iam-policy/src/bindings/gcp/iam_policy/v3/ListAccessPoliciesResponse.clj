;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.ListAccessPoliciesResponse
  {:doc
     "<pre>\nResponse message for ListAccessPolicies method.\n</pre>\n\nProtobuf type {@code google.iam.v3.ListAccessPoliciesResponse}"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.ListAccessPoliciesResponse"
   :gcp.dev/certification
     {:base-seed 1798637261905
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637261905 :standard 1798637261906 :stress 1798637261907}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:41.935483486Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.iam-policy.v3.AccessPolicy :as AccessPolicy])
  (:import [com.google.iam.v3 ListAccessPoliciesResponse
            ListAccessPoliciesResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListAccessPoliciesResponse from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/ListAccessPoliciesResponse arg :from-edn)
  (let [builder (ListAccessPoliciesResponse/newBuilder)]
    (when (seq (get arg :accessPolicies))
      (.addAllAccessPolicies builder
                             (mapv AccessPolicy/from-edn
                               (get arg :accessPolicies))))
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (.build builder)))

(defn to-edn
  [^ListAccessPoliciesResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAccessPoliciesList arg))
                  (assoc :accessPolicies
                    (mapv AccessPolicy/to-edn (.getAccessPoliciesList arg)))
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg)))]
      (global/strict! :gcp.iam-policy.v3/ListAccessPoliciesResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for ListAccessPolicies method.\n</pre>\n\nProtobuf type {@code google.iam.v3.ListAccessPoliciesResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/ListAccessPoliciesResponse}
   [:accessPolicies
    {:optional true,
     :getter-doc
       "<pre>\nThe access policies from the specified parent.\n</pre>\n\n<code>repeated .google.iam.v3.AccessPolicy access_policies = 1;</code>",
     :setter-doc
       "<pre>\nThe access policies from the specified parent.\n</pre>\n\n<code>repeated .google.iam.v3.AccessPolicy access_policies = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.iam-policy.v3/AccessPolicy]]
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A token, which can be sent as `page_token` to retrieve the next\npage. If this field is omitted, there are no subsequent pages.\n</pre>\n\n<code>string next_page_token = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nOptional. A token, which can be sent as `page_token` to retrieve the next\npage. If this field is omitted, there are no subsequent pages.\n</pre>\n\n<code>string next_page_token = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.ListAccessPoliciesResponse"
                          {:gcp.iam-policy.v3/ListAccessPoliciesResponse
                             schema})