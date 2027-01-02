;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.CreateRepositoryRequest
  {:doc
     "Message for creating a Repository.\n\nProtobuf type `google.devtools.cloudbuild.v2.CreateRepositoryRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.CreateRepositoryRequest"
   :gcp.dev/certification
     {:base-seed 1798854188671
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854188671 :standard 1798854188672 :stress 1798854188673}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:08.683923798Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.cloudbuild.v2.Repository :as Repository]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 CreateRepositoryRequest
            CreateRepositoryRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateRepositoryRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/CreateRepositoryRequest arg :from-edn)
  (let [builder (CreateRepositoryRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :repository))
      (.setRepository builder (Repository/from-edn (get arg :repository))))
    (when (some? (get arg :repositoryId))
      (.setRepositoryId builder (get arg :repositoryId)))
    (.build builder)))

(defn to-edn
  [^CreateRepositoryRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg),
                       :repository (Repository/to-edn (.getRepository arg)),
                       :repositoryId (.getRepositoryId arg)})]
      (global/strict! :gcp.cloudbuild.v2/CreateRepositoryRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Message for creating a Repository.\n\nProtobuf type `google.devtools.cloudbuild.v2.CreateRepositoryRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/CreateRepositoryRequest}
   [:parent
    {:doc
       "Required. The connection to contain the repository. If the request is part\nof a BatchCreateRepositoriesRequest, this field should be empty or match\nthe parent specified there.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:repository
    {:doc
       "Required. The repository to create.\n\n`.google.devtools.cloudbuild.v2.Repository repository = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v2/Repository]
   [:repositoryId
    {:doc
       "Required. The ID to use for the repository, which will become the final\ncomponent of the repository's resource name. This ID should be unique in\nthe connection. Allows alphanumeric characters and any of\n-._~%!$&'()*+,;=&#64;.\n\n`string repository_id = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.CreateRepositoryRequest"
                          {:gcp.cloudbuild.v2/CreateRepositoryRequest schema})