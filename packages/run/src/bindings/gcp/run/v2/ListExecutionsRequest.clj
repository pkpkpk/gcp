;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ListExecutionsRequest
  {:doc
     "Request message for retrieving a list of Executions.\n\nProtobuf type `google.cloud.run.v2.ListExecutionsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ListExecutionsRequest"
   :gcp.dev/certification
     {:base-seed 1798842888831
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842888831 :standard 1798842888832 :stress 1798842888833}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:48.835078849Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 ListExecutionsRequest
            ListExecutionsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListExecutionsRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/ListExecutionsRequest arg :from-edn)
  (let [builder (ListExecutionsRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :showDeleted))
      (.setShowDeleted builder (get arg :showDeleted)))
    (.build builder)))

(defn to-edn
  [^ListExecutionsRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg))
                (.getShowDeleted arg) (assoc :showDeleted
                                        (.getShowDeleted arg)))]
      (global/strict! :gcp.run.v2/ListExecutionsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for retrieving a list of Executions.\n\nProtobuf type `google.cloud.run.v2.ListExecutionsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ListExecutionsRequest}
   [:pageSize
    {:optional true,
     :doc
       "Maximum number of Executions to return in this call.\n\n`int32 page_size = 2;`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "A page token received from a previous call to ListExecutions.\nAll other parameters must match.\n\n`string page_token = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The Execution from which the Executions should be listed.\nTo list all Executions across Jobs, use \"-\" instead of Job name.\nFormat: `projects/{project}/locations/{location}/jobs/{job}`, where\n`{project}` can be project id or number.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:showDeleted
    {:optional true,
     :doc
       "If true, returns deleted (but unexpired) resources along with active ones.\n\n`bool show_deleted = 4;`"}
    :boolean]])

(global/include-registry! "gcp.run.v2.ListExecutionsRequest"
                          {:gcp.run.v2/ListExecutionsRequest schema})