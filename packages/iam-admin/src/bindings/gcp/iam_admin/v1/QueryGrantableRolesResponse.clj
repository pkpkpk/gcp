;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.QueryGrantableRolesResponse
  {:doc
     "<pre>\nThe grantable role query response.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.QueryGrantableRolesResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.QueryGrantableRolesResponse"
   :gcp.dev/certification
     {:base-seed 1798637257310
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637257310 :standard 1798637257311 :stress 1798637257312}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:37.335943206Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.iam-admin.v1.Role :as Role])
  (:import [com.google.iam.admin.v1 QueryGrantableRolesResponse
            QueryGrantableRolesResponse$Builder]))

(declare from-edn to-edn)

(defn ^QueryGrantableRolesResponse from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/QueryGrantableRolesResponse arg :from-edn)
  (let [builder (QueryGrantableRolesResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :roles))
      (.addAllRoles builder (mapv Role/from-edn (get arg :roles))))
    (.build builder)))

(defn to-edn
  [^QueryGrantableRolesResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getRolesList arg))
                  (assoc :roles (mapv Role/to-edn (.getRolesList arg))))]
      (global/strict! :gcp.iam-admin.v1/QueryGrantableRolesResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe grantable role query response.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.QueryGrantableRolesResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/QueryGrantableRolesResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nTo retrieve the next page of results, set\n`QueryGrantableRolesRequest.page_token` to this value.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nTo retrieve the next page of results, set\n`QueryGrantableRolesRequest.page_token` to this value.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:roles
    {:optional true,
     :getter-doc
       "<pre>\nThe list of matching roles.\n</pre>\n\n<code>repeated .google.iam.admin.v1.Role roles = 1;</code>",
     :setter-doc
       "<pre>\nThe list of matching roles.\n</pre>\n\n<code>repeated .google.iam.admin.v1.Role roles = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.iam-admin.v1/Role]]])

(global/include-registry! "gcp.iam-admin.v1.QueryGrantableRolesResponse"
                          {:gcp.iam-admin.v1/QueryGrantableRolesResponse
                             schema})