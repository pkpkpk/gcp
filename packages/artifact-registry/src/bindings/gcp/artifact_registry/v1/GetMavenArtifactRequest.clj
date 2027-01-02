;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.GetMavenArtifactRequest
  {:doc
     "The request to get maven artifacts.\n\nProtobuf type `google.devtools.artifactregistry.v1.GetMavenArtifactRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.GetMavenArtifactRequest"
   :gcp.dev/certification
     {:base-seed 1798842799230
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842799230 :standard 1798842799231 :stress 1798842799232}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:19.234010076Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 GetMavenArtifactRequest
            GetMavenArtifactRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetMavenArtifactRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/GetMavenArtifactRequest
                  arg
                  :from-edn)
  (let [builder (GetMavenArtifactRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetMavenArtifactRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.artifact-registry.v1/GetMavenArtifactRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The request to get maven artifacts.\n\nProtobuf type `google.devtools.artifactregistry.v1.GetMavenArtifactRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/GetMavenArtifactRequest}
   [:name
    {:doc
       "Required. The name of the maven artifact.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.GetMavenArtifactRequest"
                          {:gcp.artifact-registry.v1/GetMavenArtifactRequest
                             schema})