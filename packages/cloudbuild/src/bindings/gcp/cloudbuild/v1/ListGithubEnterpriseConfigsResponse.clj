;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.ListGithubEnterpriseConfigsResponse
  {:doc
     "RPC response object returned by ListGithubEnterpriseConfigs RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.ListGithubEnterpriseConfigsResponse`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.ListGithubEnterpriseConfigsResponse"
   :gcp.dev/certification
     {:base-seed 1798854187528
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854187528 :standard 1798854187529 :stress 1798854187530}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:07.537926957Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.cloudbuild.v1.GitHubEnterpriseConfig :as
             GitHubEnterpriseConfig]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 ListGithubEnterpriseConfigsResponse
            ListGithubEnterpriseConfigsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListGithubEnterpriseConfigsResponse from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/ListGithubEnterpriseConfigsResponse
                  arg
                  :from-edn)
  (let [builder (ListGithubEnterpriseConfigsResponse/newBuilder)]
    (when (seq (get arg :configs))
      (.addAllConfigs builder
                      (mapv GitHubEnterpriseConfig/from-edn
                        (get arg :configs))))
    (.build builder)))

(defn to-edn
  [^ListGithubEnterpriseConfigsResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getConfigsList arg)) (assoc :configs
                                              (mapv
                                                GitHubEnterpriseConfig/to-edn
                                                (.getConfigsList arg))))]
      (global/strict! :gcp.cloudbuild.v1/ListGithubEnterpriseConfigsResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "RPC response object returned by ListGithubEnterpriseConfigs RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.ListGithubEnterpriseConfigsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/ListGithubEnterpriseConfigsResponse}
   [:configs
    {:optional true,
     :doc
       "A list of GitHubEnterpriseConfigs\n\n`repeated .google.devtools.cloudbuild.v1.GitHubEnterpriseConfig configs = 1;`"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.cloudbuild.v1/GitHubEnterpriseConfig]]])

(global/include-registry!
  "gcp.cloudbuild.v1.ListGithubEnterpriseConfigsResponse"
  {:gcp.cloudbuild.v1/ListGithubEnterpriseConfigsResponse schema})