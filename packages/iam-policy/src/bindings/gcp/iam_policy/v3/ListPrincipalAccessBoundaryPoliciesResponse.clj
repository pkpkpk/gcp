;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.ListPrincipalAccessBoundaryPoliciesResponse
  {:doc
     "<pre>\nResponse message for ListPrincipalAccessBoundaryPolicies method.\n</pre>\n\nProtobuf type {@code google.iam.v3.ListPrincipalAccessBoundaryPoliciesResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.ListPrincipalAccessBoundaryPoliciesResponse"
   :gcp.dev/certification
     {:base-seed 1798145947586
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798145947586 :standard 1798145947587 :stress 1798145947588}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T20:59:08.697741293Z"}}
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
  {:post [(global/strict!
            :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesResponse
            %
            :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getNextPageToken arg)
               (not= ""))
        (assoc :nextPageToken (.getNextPageToken arg))
      (seq (.getPrincipalAccessBoundaryPoliciesList arg))
        (assoc :principalAccessBoundaryPolicies
          (mapv PrincipalAccessBoundaryPolicy/to-edn
            (.getPrincipalAccessBoundaryPoliciesList arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for ListPrincipalAccessBoundaryPolicies method.\n</pre>\n\nProtobuf type {@code google.iam.v3.ListPrincipalAccessBoundaryPoliciesResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A token, which can be sent as `page_token` to retrieve the next\npage. If this field is omitted, there are no subsequent pages.\n</pre>\n\n<code>string next_page_token = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nOptional. A token, which can be sent as `page_token` to retrieve the next\npage. If this field is omitted, there are no subsequent pages.\n</pre>\n\n<code>string next_page_token = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:principalAccessBoundaryPolicies
    {:optional true,
     :getter-doc
       "<pre>\nThe principal access boundary policies from the specified parent.\n</pre>\n\n<code>\nrepeated .google.iam.v3.PrincipalAccessBoundaryPolicy principal_access_boundary_policies = 1;\n</code>",
     :setter-doc
       "<pre>\nThe principal access boundary policies from the specified parent.\n</pre>\n\n<code>\nrepeated .google.iam.v3.PrincipalAccessBoundaryPolicy principal_access_boundary_policies = 1;\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy]]])

(global/include-registry!
  "gcp.iam-policy.v3.ListPrincipalAccessBoundaryPoliciesResponse"
  {:gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesResponse schema})