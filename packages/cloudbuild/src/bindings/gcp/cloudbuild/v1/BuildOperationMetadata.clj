;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BuildOperationMetadata
  {:doc
     "Metadata for build operations.\n\nProtobuf type `google.devtools.cloudbuild.v1.BuildOperationMetadata`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.BuildOperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798854187591
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854187591 :standard 1798854187592 :stress 1798854187593}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:07.953485062Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.cloudbuild.v1.Build :as Build]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 BuildOperationMetadata
            BuildOperationMetadata$Builder]))

(declare from-edn to-edn)

(defn ^BuildOperationMetadata from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/BuildOperationMetadata arg :from-edn)
  (let [builder (BuildOperationMetadata/newBuilder)]
    (when (some? (get arg :build))
      (.setBuild builder (Build/from-edn (get arg :build))))
    (.build builder)))

(defn to-edn
  [^BuildOperationMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.hasBuild arg) (assoc :build (Build/to-edn (.getBuild arg))))]
      (global/strict! :gcp.cloudbuild.v1/BuildOperationMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Metadata for build operations.\n\nProtobuf type `google.devtools.cloudbuild.v1.BuildOperationMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/BuildOperationMetadata}
   [:build
    {:optional true,
     :doc
       "The build that the operation is tracking.\n\n`.google.devtools.cloudbuild.v1.Build build = 1;`"}
    :gcp.cloudbuild.v1/Build]])

(global/include-registry! "gcp.cloudbuild.v1.BuildOperationMetadata"
                          {:gcp.cloudbuild.v1/BuildOperationMetadata schema})