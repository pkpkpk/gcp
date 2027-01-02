;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.ListBuildsRequest
  {:doc
     "Request to list builds.\n\nProtobuf type `google.devtools.cloudbuild.v1.ListBuildsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.ListBuildsRequest"
   :gcp.dev/certification
     {:base-seed 1798854193244
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854193244 :standard 1798854193245 :stress 1798854193246}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:13.250888049Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 ListBuildsRequest
            ListBuildsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListBuildsRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/ListBuildsRequest arg :from-edn)
  (let [builder (ListBuildsRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :projectId))
      (.setProjectId builder (get arg :projectId)))
    (.build builder)))

(defn to-edn
  [^ListBuildsRequest arg]
  (when arg
    (let [res (cond-> {:projectId (.getProjectId arg)}
                (some->> (.getFilter arg)
                         (not= ""))
                  (assoc :filter (.getFilter arg))
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg))
                (some->> (.getParent arg)
                         (not= ""))
                  (assoc :parent (.getParent arg)))]
      (global/strict! :gcp.cloudbuild.v1/ListBuildsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request to list builds.\n\nProtobuf type `google.devtools.cloudbuild.v1.ListBuildsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/ListBuildsRequest}
   [:filter
    {:optional true,
     :doc
       "The raw filter text to constrain the results.\n\n`string filter = 8;`"}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :doc "Number of results to return in the list.\n\n`int32 page_size = 2;`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "The page token for the next page of Builds.\n\nIf unspecified, the first page of results is returned.\n\nIf the token is rejected for any reason, INVALID_ARGUMENT will be thrown.\nIn this case, the token should be discarded, and pagination should be\nrestarted from the first page of results.\n\nSee https://google.aip.dev/158 for more.\n\n`string page_token = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:optional true,
     :doc
       "The parent of the collection of `Builds`.\nFormat: `projects/{project}/locations/{location}`\n\n`string parent = 9 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:projectId
    {:doc
       "Required. ID of the project.\n\n`string project_id = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.ListBuildsRequest"
                          {:gcp.cloudbuild.v1/ListBuildsRequest schema})