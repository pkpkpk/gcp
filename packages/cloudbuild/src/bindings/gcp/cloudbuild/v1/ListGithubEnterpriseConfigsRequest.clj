;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.ListGithubEnterpriseConfigsRequest
  {:doc
     "RPC request object accepted by ListGithubEnterpriseConfigs RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.ListGithubEnterpriseConfigsRequest`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.ListGithubEnterpriseConfigsRequest"
   :gcp.dev/certification
     {:base-seed 1798854186645
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854186645 :standard 1798854186646 :stress 1798854186647}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:06.649329994Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 ListGithubEnterpriseConfigsRequest
            ListGithubEnterpriseConfigsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListGithubEnterpriseConfigsRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/ListGithubEnterpriseConfigsRequest
                  arg
                  :from-edn)
  (let [builder (ListGithubEnterpriseConfigsRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListGithubEnterpriseConfigsRequest arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getParent arg)
                         (not= ""))
                  (assoc :parent (.getParent arg)))]
      (global/strict! :gcp.cloudbuild.v1/ListGithubEnterpriseConfigsRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "RPC request object accepted by ListGithubEnterpriseConfigs RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.ListGithubEnterpriseConfigsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/ListGithubEnterpriseConfigsRequest}
   [:parent
    {:optional true,
     :doc
       "Name of the parent project.\nFor example: projects/{$project_number} or projects/{$project_id}\n\n`string parent = 3;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.ListGithubEnterpriseConfigsRequest"
                          {:gcp.cloudbuild.v1/ListGithubEnterpriseConfigsRequest
                             schema})