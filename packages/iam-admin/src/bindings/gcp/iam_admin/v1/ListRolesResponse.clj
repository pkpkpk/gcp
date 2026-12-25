;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.ListRolesResponse
  {:doc
     "<pre>\nThe response containing the roles defined under a resource.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.ListRolesResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.ListRolesResponse"
   :gcp.dev/certification
     {:base-seed 1798145868853
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798145868853 :standard 1798145868854 :stress 1798145868855}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T20:57:50.123232646Z"}}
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
  {:post [(global/strict! :gcp.iam-admin.v1/ListRolesResponse % :to-edn)]}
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
      "<pre>\nThe response containing the roles defined under a resource.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.ListRolesResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/ListRolesResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nTo retrieve the next page of results, set\n`ListRolesRequest.page_token` to this value.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nTo retrieve the next page of results, set\n`ListRolesRequest.page_token` to this value.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:roles
    {:optional true,
     :getter-doc
       "<pre>\nThe Roles defined on this resource.\n</pre>\n\n<code>repeated .google.iam.admin.v1.Role roles = 1;</code>",
     :setter-doc
       "<pre>\nThe Roles defined on this resource.\n</pre>\n\n<code>repeated .google.iam.admin.v1.Role roles = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.iam-admin.v1/Role]]])

(global/include-registry! "gcp.iam-admin.v1.ListRolesResponse"
                          {:gcp.iam-admin.v1/ListRolesResponse schema})