;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.DeleteVersionRequest
  {:doc
     "The request to delete a version.\n\nProtobuf type `google.devtools.artifactregistry.v1.DeleteVersionRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.DeleteVersionRequest"
   :gcp.dev/certification
     {:base-seed 1798842799694
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842799694 :standard 1798842799695 :stress 1798842799696}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:19.698103210Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 DeleteVersionRequest
            DeleteVersionRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteVersionRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/DeleteVersionRequest arg :from-edn)
  (let [builder (DeleteVersionRequest/newBuilder)]
    (when (some? (get arg :force)) (.setForce builder (get arg :force)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^DeleteVersionRequest arg]
  (when arg
    (let [res (cond-> {}
                (.getForce arg) (assoc :force (.getForce arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg)))]
      (global/strict! :gcp.artifact-registry.v1/DeleteVersionRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The request to delete a version.\n\nProtobuf type `google.devtools.artifactregistry.v1.DeleteVersionRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/DeleteVersionRequest}
   [:force
    {:optional true,
     :doc
       "By default, a version that is tagged may not be deleted. If force=true, the\nversion and any tags pointing to the version are deleted.\n\n`bool force = 2;`"}
    :boolean]
   [:name
    {:optional true,
     :doc "The name of the version to delete.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.DeleteVersionRequest"
                          {:gcp.artifact-registry.v1/DeleteVersionRequest
                             schema})