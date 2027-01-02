;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.BatchCreateRepositoriesResponse
  {:doc
     "Message for response of creating repositories in batch.\n\nProtobuf type `google.devtools.cloudbuild.v2.BatchCreateRepositoriesResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.BatchCreateRepositoriesResponse"
   :gcp.dev/certification
     {:base-seed 1798854187200
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854187200 :standard 1798854187201 :stress 1798854187202}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:07.211795790Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.cloudbuild.v2.Repository :as Repository]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 BatchCreateRepositoriesResponse
            BatchCreateRepositoriesResponse$Builder]))

(declare from-edn to-edn)

(defn ^BatchCreateRepositoriesResponse from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/BatchCreateRepositoriesResponse
                  arg
                  :from-edn)
  (let [builder (BatchCreateRepositoriesResponse/newBuilder)]
    (when (seq (get arg :repositories))
      (.addAllRepositories builder
                           (mapv Repository/from-edn (get arg :repositories))))
    (.build builder)))

(defn to-edn
  [^BatchCreateRepositoriesResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getRepositoriesList arg))
                  (assoc :repositories
                    (mapv Repository/to-edn (.getRepositoriesList arg))))]
      (global/strict! :gcp.cloudbuild.v2/BatchCreateRepositoriesResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Message for response of creating repositories in batch.\n\nProtobuf type `google.devtools.cloudbuild.v2.BatchCreateRepositoriesResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/BatchCreateRepositoriesResponse}
   [:repositories
    {:optional true,
     :doc
       "Repository resources created.\n\n`repeated .google.devtools.cloudbuild.v2.Repository repositories = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.cloudbuild.v2/Repository]]])

(global/include-registry! "gcp.cloudbuild.v2.BatchCreateRepositoriesResponse"
                          {:gcp.cloudbuild.v2/BatchCreateRepositoriesResponse
                             schema})