;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.DeleteGitHubEnterpriseConfigRequest
  {:doc
     "RPC request object accepted by DeleteGitHubEnterpriseConfig RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.DeleteGitHubEnterpriseConfigRequest`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.DeleteGitHubEnterpriseConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798854188639
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854188639 :standard 1798854188640 :stress 1798854188641}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:08.643435238Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 DeleteGitHubEnterpriseConfigRequest
            DeleteGitHubEnterpriseConfigRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteGitHubEnterpriseConfigRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/DeleteGitHubEnterpriseConfigRequest
                  arg
                  :from-edn)
  (let [builder (DeleteGitHubEnterpriseConfigRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^DeleteGitHubEnterpriseConfigRequest arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg)))]
      (global/strict! :gcp.cloudbuild.v1/DeleteGitHubEnterpriseConfigRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "RPC request object accepted by DeleteGitHubEnterpriseConfig RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.DeleteGitHubEnterpriseConfigRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/DeleteGitHubEnterpriseConfigRequest}
   [:name
    {:optional true,
     :doc
       "This field should contain the name of the enterprise config resource.\nFor example:\n\"projects/{$project_id}/locations/{$location_id}/githubEnterpriseConfigs/{$config_id}\"\n\n`string name = 3;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.cloudbuild.v1.DeleteGitHubEnterpriseConfigRequest"
  {:gcp.cloudbuild.v1/DeleteGitHubEnterpriseConfigRequest schema})