;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.GetTagRequest
  {:doc
     "The request to retrieve a tag.\n\nProtobuf type `google.devtools.artifactregistry.v1.GetTagRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.GetTagRequest"
   :gcp.dev/certification
     {:base-seed 1798842798361
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842798361 :standard 1798842798362 :stress 1798842798363}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:18.365836623Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 GetTagRequest
            GetTagRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetTagRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/GetTagRequest arg :from-edn)
  (let [builder (GetTagRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetTagRequest arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg)))]
      (global/strict! :gcp.artifact-registry.v1/GetTagRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The request to retrieve a tag.\n\nProtobuf type `google.devtools.artifactregistry.v1.GetTagRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/GetTagRequest}
   [:name
    {:optional true,
     :doc "The name of the tag to retrieve.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.GetTagRequest"
                          {:gcp.artifact-registry.v1/GetTagRequest schema})