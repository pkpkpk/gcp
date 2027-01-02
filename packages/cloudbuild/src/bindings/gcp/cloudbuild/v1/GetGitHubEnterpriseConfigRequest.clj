;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.GetGitHubEnterpriseConfigRequest
  {:doc
     "RPC request object accepted by GetGitHubEnterpriseConfig RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.GetGitHubEnterpriseConfigRequest`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.GetGitHubEnterpriseConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798854183068
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854183068 :standard 1798854183069 :stress 1798854183070}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:03.072371662Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 GetGitHubEnterpriseConfigRequest
            GetGitHubEnterpriseConfigRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetGitHubEnterpriseConfigRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/GetGitHubEnterpriseConfigRequest
                  arg
                  :from-edn)
  (let [builder (GetGitHubEnterpriseConfigRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetGitHubEnterpriseConfigRequest arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg)))]
      (global/strict! :gcp.cloudbuild.v1/GetGitHubEnterpriseConfigRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "RPC request object accepted by GetGitHubEnterpriseConfig RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.GetGitHubEnterpriseConfigRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/GetGitHubEnterpriseConfigRequest}
   [:name
    {:optional true,
     :doc
       "This field should contain the name of the enterprise config resource.\nFor example:\n\"projects/{$project_id}/locations/{$location_id}/githubEnterpriseConfigs/{$config_id}\"\n\n`string name = 3;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.GetGitHubEnterpriseConfigRequest"
                          {:gcp.cloudbuild.v1/GetGitHubEnterpriseConfigRequest
                             schema})