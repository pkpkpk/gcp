;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.ListPrincipalAccessBoundaryPoliciesResponse
  {:doc
     "Response message for ListPrincipalAccessBoundaryPolicies method.\n\nProtobuf type `google.iam.v3.ListPrincipalAccessBoundaryPoliciesResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.ListPrincipalAccessBoundaryPoliciesResponse"
   :gcp.dev/certification
     {:base-seed 1798842875256
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842875256 :standard 1798842875257 :stress 1798842875258}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:35.274569080Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.iam-policy.v3.PrincipalAccessBoundaryPolicy :as
             PrincipalAccessBoundaryPolicy])
  (:import [com.google.iam.v3 ListPrincipalAccessBoundaryPoliciesResponse
            ListPrincipalAccessBoundaryPoliciesResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListPrincipalAccessBoundaryPoliciesResponse from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesResponse
                  arg
                  :from-edn)
  (let [builder (ListPrincipalAccessBoundaryPoliciesResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :principalAccessBoundaryPolicies))
      (.addAllPrincipalAccessBoundaryPolicies
        builder
        (mapv PrincipalAccessBoundaryPolicy/from-edn
          (get arg :principalAccessBoundaryPolicies))))
    (.build builder)))

(defn to-edn
  [^ListPrincipalAccessBoundaryPoliciesResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getPrincipalAccessBoundaryPoliciesList arg))
                  (assoc :principalAccessBoundaryPolicies
                    (mapv PrincipalAccessBoundaryPolicy/to-edn
                      (.getPrincipalAccessBoundaryPoliciesList arg))))]
      (global/strict!
        :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesResponse
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response message for ListPrincipalAccessBoundaryPolicies method.\n\nProtobuf type `google.iam.v3.ListPrincipalAccessBoundaryPoliciesResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesResponse}
   [:nextPageToken
    {:optional true,
     :doc
       "Optional. A token, which can be sent as `page_token` to retrieve the next\npage. If this field is omitted, there are no subsequent pages.\n\n`string next_page_token = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:principalAccessBoundaryPolicies
    {:optional true,
     :doc
       "The principal access boundary policies from the specified parent.\n\n`repeated .google.iam.v3.PrincipalAccessBoundaryPolicy principal_access_boundary_policies = 1;`"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy]]])

(global/include-registry!
  "gcp.iam-policy.v3.ListPrincipalAccessBoundaryPoliciesResponse"
  {:gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesResponse schema})