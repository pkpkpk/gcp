;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.QueryTestablePermissionsRequest
  {:doc
     "A request to get permissions which can be tested on a resource.\n\nProtobuf type `google.iam.admin.v1.QueryTestablePermissionsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.QueryTestablePermissionsRequest"
   :gcp.dev/certification
     {:base-seed 1798842872380
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842872380 :standard 1798842872381 :stress 1798842872382}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:32.383896184Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 QueryTestablePermissionsRequest
            QueryTestablePermissionsRequest$Builder]))

(declare from-edn to-edn)

(defn ^QueryTestablePermissionsRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/QueryTestablePermissionsRequest
                  arg
                  :from-edn)
  (let [builder (QueryTestablePermissionsRequest/newBuilder)]
    (when (some? (get arg :fullResourceName))
      (.setFullResourceName builder (get arg :fullResourceName)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (.build builder)))

(defn to-edn
  [^QueryTestablePermissionsRequest arg]
  (when arg
    (let [res (cond-> {:fullResourceName (.getFullResourceName arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.iam-admin.v1/QueryTestablePermissionsRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request to get permissions which can be tested on a resource.\n\nProtobuf type `google.iam.admin.v1.QueryTestablePermissionsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/QueryTestablePermissionsRequest}
   [:fullResourceName
    {:doc
       "Required. The full resource name to query from the list of testable\npermissions.\n\nThe name follows the Google Cloud Platform resource format.\nFor example, a Cloud Platform project with id `my-project` will be named\n`//cloudresourcemanager.googleapis.com/projects/my-project`.\n\n`string full_resource_name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :doc
       "Optional limit on the number of permissions to include in the response.\n\nThe default is 100, and the maximum is 1,000.\n\n`int32 page_size = 2;`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "Optional pagination token returned in an earlier\nQueryTestablePermissionsRequest.\n\n`string page_token = 3;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.QueryTestablePermissionsRequest"
                          {:gcp.iam-admin.v1/QueryTestablePermissionsRequest
                             schema})