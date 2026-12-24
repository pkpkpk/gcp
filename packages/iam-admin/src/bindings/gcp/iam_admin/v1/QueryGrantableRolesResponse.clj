;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.QueryGrantableRolesResponse
  {:doc
     "<pre>\nThe grantable role query response.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.QueryGrantableRolesResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.QueryGrantableRolesResponse"
   :gcp.dev/certification
     {:base-seed 1798113653649
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798113653649 :standard 1798113653650 :stress 1798113653651}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:00:54.577192015Z"}}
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
  {:post
     [(global/strict! :gcp.iam-admin.v1/QueryGrantableRolesResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getNextPageToken arg)
               (not= ""))
        (assoc :nextPageToken (.getNextPageToken arg))
      (seq (.getRolesList arg)) (assoc :roles
                                  (mapv Role/to-edn (.getRolesList arg))))))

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