;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.ListPolicyBindingsRequest
  {:doc
     "Request message for ListPolicyBindings method.\n\nProtobuf type `google.iam.v3.ListPolicyBindingsRequest`"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.ListPolicyBindingsRequest"
   :gcp.dev/certification
     {:base-seed 1798842875684
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842875684 :standard 1798842875685 :stress 1798842875686}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:35.688101177Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 ListPolicyBindingsRequest
            ListPolicyBindingsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListPolicyBindingsRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/ListPolicyBindingsRequest arg :from-edn)
  (let [builder (ListPolicyBindingsRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListPolicyBindingsRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (some->> (.getFilter arg)
                         (not= ""))
                  (assoc :filter (.getFilter arg))
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.iam-policy.v3/ListPolicyBindingsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for ListPolicyBindings method.\n\nProtobuf type `google.iam.v3.ListPolicyBindingsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/ListPolicyBindingsRequest}
   [:filter
    {:optional true,
     :doc
       "Optional. An expression for filtering the results of the request. Filter\nrules are case insensitive. Some eligible fields for filtering are the\nfollowing:\n\n+ `target`\n+ `policy`\n\nSome examples of filter queries:\n\n* `target:ex*`: The binding target's name starts with \"ex\".\n* `target:example`: The binding target's name is `example`.\n* `policy:example`: The binding policy's name is `example`.\n\n`string filter = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :doc
       "Optional. The maximum number of policy bindings to return. The service may\nreturn fewer than this value.\n\nThe default value is 50. The maximum value is 1000.\n\n`int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "Optional. A page token, received from a previous `ListPolicyBindings` call.\nProvide this to retrieve the subsequent page.\n\nWhen paginating, all other parameters provided to `ListPolicyBindings` must\nmatch the call that provided the page token.\n\n`string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The parent resource, which owns the collection of policy\nbindings.\n\nFormat:\n\n* `projects/{project_id}/locations/{location}`\n* `projects/{project_number}/locations/{location}`\n* `folders/{folder_id}/locations/{location}`\n* `organizations/{organization_id}/locations/{location}`\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.ListPolicyBindingsRequest"
                          {:gcp.iam-policy.v3/ListPolicyBindingsRequest schema})