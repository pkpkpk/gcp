;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.UpdateRepositoryRequest
  {:doc
     "The request to update a repository.\n\nProtobuf type `google.devtools.artifactregistry.v1.UpdateRepositoryRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.UpdateRepositoryRequest"
   :gcp.dev/certification
     {:base-seed 1798842799057
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842799057 :standard 1798842799058 :stress 1798842799059}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:19.162733365Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.artifact-registry.v1.Repository :as Repository]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 UpdateRepositoryRequest
            UpdateRepositoryRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateRepositoryRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/UpdateRepositoryRequest
                  arg
                  :from-edn)
  (let [builder (UpdateRepositoryRequest/newBuilder)]
    (when (some? (get arg :repository))
      (.setRepository builder (Repository/from-edn (get arg :repository))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateRepositoryRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasRepository arg) (assoc :repository
                                       (Repository/to-edn (.getRepository arg)))
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg))))]
      (global/strict! :gcp.artifact-registry.v1/UpdateRepositoryRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The request to update a repository.\n\nProtobuf type `google.devtools.artifactregistry.v1.UpdateRepositoryRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/UpdateRepositoryRequest}
   [:repository
    {:optional true,
     :doc
       "The repository that replaces the resource on the server.\n\n`.google.devtools.artifactregistry.v1.Repository repository = 1;`"}
    :gcp.artifact-registry.v1/Repository]
   [:updateMask
    {:optional true,
     :doc
       "The update mask applies to the resource. For the `FieldMask` definition,\nsee\nhttps://developers.google.com/protocol-buffers/docs/reference/google.protobuf#fieldmask\n\n`.google.protobuf.FieldMask update_mask = 2;`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.artifact-registry.v1.UpdateRepositoryRequest"
                          {:gcp.artifact-registry.v1/UpdateRepositoryRequest
                             schema})