;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.GetVersionRequest
  {:doc
     "The request to retrieve a version.\n\nProtobuf type `google.devtools.artifactregistry.v1.GetVersionRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.GetVersionRequest"
   :gcp.dev/certification
     {:base-seed 1798842802721
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842802721 :standard 1798842802722 :stress 1798842802723}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:22.727336240Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 GetVersionRequest
            GetVersionRequest$Builder VersionView]))

(declare from-edn to-edn)

(defn ^GetVersionRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/GetVersionRequest arg :from-edn)
  (let [builder (GetVersionRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :view))
      (.setView builder (VersionView/valueOf (get arg :view))))
    (.build builder)))

(defn to-edn
  [^GetVersionRequest arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.getView arg) (assoc :view (.name (.getView arg))))]
      (global/strict! :gcp.artifact-registry.v1/GetVersionRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The request to retrieve a version.\n\nProtobuf type `google.devtools.artifactregistry.v1.GetVersionRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/GetVersionRequest}
   [:name
    {:optional true,
     :doc "The name of the version to retrieve.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:view
    {:optional true,
     :doc
       "The view that should be returned in the response.\n\n`.google.devtools.artifactregistry.v1.VersionView view = 2;`"}
    [:enum {:closed true} "VERSION_VIEW_UNSPECIFIED" "BASIC" "FULL"]]])

(global/include-registry! "gcp.artifact-registry.v1.GetVersionRequest"
                          {:gcp.artifact-registry.v1/GetVersionRequest schema})