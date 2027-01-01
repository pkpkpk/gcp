;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.QueryTestablePermissionsResponse
  {:doc
     "<pre>\nThe response containing permissions which can be tested on a resource.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.QueryTestablePermissionsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.QueryTestablePermissionsResponse"
   :gcp.dev/certification
     {:base-seed 1798637256833
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637256833 :standard 1798637256834 :stress 1798637256835}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:36.842029206Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.iam-admin.v1.Permission :as Permission])
  (:import [com.google.iam.admin.v1 QueryTestablePermissionsResponse
            QueryTestablePermissionsResponse$Builder]))

(declare from-edn to-edn)

(defn ^QueryTestablePermissionsResponse from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/QueryTestablePermissionsResponse
                  arg
                  :from-edn)
  (let [builder (QueryTestablePermissionsResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :permissions))
      (.addAllPermissions builder
                          (mapv Permission/from-edn (get arg :permissions))))
    (.build builder)))

(defn to-edn
  [^QueryTestablePermissionsResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getPermissionsList arg))
                  (assoc :permissions
                    (mapv Permission/to-edn (.getPermissionsList arg))))]
      (global/strict! :gcp.iam-admin.v1/QueryTestablePermissionsResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe response containing permissions which can be tested on a resource.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.QueryTestablePermissionsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/QueryTestablePermissionsResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nTo retrieve the next page of results, set\n`QueryTestableRolesRequest.page_token` to this value.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nTo retrieve the next page of results, set\n`QueryTestableRolesRequest.page_token` to this value.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:permissions
    {:optional true,
     :getter-doc
       "<pre>\nThe Permissions testable on the requested resource.\n</pre>\n\n<code>repeated .google.iam.admin.v1.Permission permissions = 1;</code>",
     :setter-doc
       "<pre>\nThe Permissions testable on the requested resource.\n</pre>\n\n<code>repeated .google.iam.admin.v1.Permission permissions = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.iam-admin.v1/Permission]]])

(global/include-registry! "gcp.iam-admin.v1.QueryTestablePermissionsResponse"
                          {:gcp.iam-admin.v1/QueryTestablePermissionsResponse
                             schema})