;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.ListPoliciesResponse
  {:doc
     "Response message for `ListPolicies`.\n\nProtobuf type `google.iam.v2.ListPoliciesResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.ListPoliciesResponse"
   :gcp.dev/certification
     {:base-seed 1798842874558
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842874558 :standard 1798842874559 :stress 1798842874560}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:34.595034363Z"}}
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
      "Response message for `ListPolicies`.\n\nProtobuf type `google.iam.v2.ListPoliciesResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v2/ListPoliciesResponse}
   [:nextPageToken
    {:optional true,
     :doc
       "A page token that you can use in a [ListPoliciesRequest][google.iam.v2.ListPoliciesRequest] to retrieve the\nnext page. If this field is omitted, there are no additional pages.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:policies
    {:optional true,
     :doc
       "Metadata for the policies that are attached to the resource.\n\n`repeated .google.iam.v2.Policy policies = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.iam-policy.v2/Policy]]])

(global/include-registry! "gcp.iam-policy.v2.ListPoliciesResponse"
                          {:gcp.iam-policy.v2/ListPoliciesResponse schema})