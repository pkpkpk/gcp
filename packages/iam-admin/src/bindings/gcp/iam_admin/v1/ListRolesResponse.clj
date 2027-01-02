;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.ListRolesResponse
  {:doc
     "The response containing the roles defined under a resource.\n\nProtobuf type `google.iam.admin.v1.ListRolesResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.ListRolesResponse"
   :gcp.dev/certification
     {:base-seed 1798842872183
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842872183 :standard 1798842872184 :stress 1798842872185}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:32.212931625Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.iam-admin.v1.Role :as Role])
  (:import [com.google.iam.admin.v1 ListRolesResponse
            ListRolesResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListRolesResponse from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/ListRolesResponse arg :from-edn)
  (let [builder (ListRolesResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :roles))
      (.addAllRoles builder (mapv Role/from-edn (get arg :roles))))
    (.build builder)))

(defn to-edn
  [^ListRolesResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getRolesList arg))
                  (assoc :roles (mapv Role/to-edn (.getRolesList arg))))]
      (global/strict! :gcp.iam-admin.v1/ListRolesResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The response containing the roles defined under a resource.\n\nProtobuf type `google.iam.admin.v1.ListRolesResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/ListRolesResponse}
   [:nextPageToken
    {:optional true,
     :doc
       "To retrieve the next page of results, set\n`ListRolesRequest.page_token` to this value.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:roles
    {:optional true,
     :doc
       "The Roles defined on this resource.\n\n`repeated .google.iam.admin.v1.Role roles = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.iam-admin.v1/Role]]])

(global/include-registry! "gcp.iam-admin.v1.ListRolesResponse"
                          {:gcp.iam-admin.v1/ListRolesResponse schema})