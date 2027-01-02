;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListPythonPackagesRequest
  {:doc
     "The request to list python packages.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListPythonPackagesRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListPythonPackagesRequest"
   :gcp.dev/certification
     {:base-seed 1798842799197
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842799197 :standard 1798842799198 :stress 1798842799199}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:19.202007535Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListPythonPackagesRequest
            ListPythonPackagesRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListPythonPackagesRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListPythonPackagesRequest
                  arg
                  :from-edn)
  (let [builder (ListPythonPackagesRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListPythonPackagesRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.artifact-registry.v1/ListPythonPackagesRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The request to list python packages.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListPythonPackagesRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListPythonPackagesRequest}
   [:pageSize
    {:optional true,
     :doc
       "The maximum number of artifacts to return. Maximum page size is 1,000.\n\n`int32 page_size = 2;`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "The next_page_token value returned from a previous list request, if any.\n\n`string page_token = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The name of the parent resource whose python packages will be\nlisted.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListPythonPackagesRequest"
                          {:gcp.artifact-registry.v1/ListPythonPackagesRequest
                             schema})