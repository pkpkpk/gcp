;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListRepositoriesResponse
  {:doc
     "The response from listing repositories.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListRepositoriesResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListRepositoriesResponse"
   :gcp.dev/certification
     {:base-seed 1798842802820
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842802820 :standard 1798842802821 :stress 1798842802822}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:22.922800699Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.artifact-registry.v1.Repository :as Repository]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListRepositoriesResponse
            ListRepositoriesResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListRepositoriesResponse from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListRepositoriesResponse
                  arg
                  :from-edn)
  (let [builder (ListRepositoriesResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :repositories))
      (.addAllRepositories builder
                           (mapv Repository/from-edn (get arg :repositories))))
    (.build builder)))

(defn to-edn
  [^ListRepositoriesResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getRepositoriesList arg))
                  (assoc :repositories
                    (mapv Repository/to-edn (.getRepositoriesList arg))))]
      (global/strict! :gcp.artifact-registry.v1/ListRepositoriesResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The response from listing repositories.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListRepositoriesResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListRepositoriesResponse}
   [:nextPageToken
    {:optional true,
     :doc
       "The token to retrieve the next page of repositories, or empty if there are\nno more repositories to return.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:repositories
    {:optional true,
     :doc
       "The repositories returned.\n\n`repeated .google.devtools.artifactregistry.v1.Repository repositories = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/Repository]]])

(global/include-registry! "gcp.artifact-registry.v1.ListRepositoriesResponse"
                          {:gcp.artifact-registry.v1/ListRepositoriesResponse
                             schema})