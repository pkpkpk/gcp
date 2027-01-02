;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.CreateTagRequest
  {:doc
     "The request to create a new tag.\n\nProtobuf type `google.devtools.artifactregistry.v1.CreateTagRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.CreateTagRequest"
   :gcp.dev/certification
     {:base-seed 1798842801346
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842801346 :standard 1798842801347 :stress 1798842801348}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:21.352470127Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.artifact-registry.v1.Tag :as Tag]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 CreateTagRequest
            CreateTagRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateTagRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/CreateTagRequest arg :from-edn)
  (let [builder (CreateTagRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :tag))
      (.setTag builder (Tag/from-edn (get arg :tag))))
    (when (some? (get arg :tagId)) (.setTagId builder (get arg :tagId)))
    (.build builder)))

(defn to-edn
  [^CreateTagRequest arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getParent arg)
                         (not= ""))
                  (assoc :parent (.getParent arg))
                (.hasTag arg) (assoc :tag (Tag/to-edn (.getTag arg)))
                (some->> (.getTagId arg)
                         (not= ""))
                  (assoc :tagId (.getTagId arg)))]
      (global/strict! :gcp.artifact-registry.v1/CreateTagRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The request to create a new tag.\n\nProtobuf type `google.devtools.artifactregistry.v1.CreateTagRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/CreateTagRequest}
   [:parent
    {:optional true,
     :doc
       "The name of the parent resource where the tag will be created.\n\n`string parent = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:tag
    {:optional true,
     :doc
       "The tag to be created.\n\n`.google.devtools.artifactregistry.v1.Tag tag = 3;`"}
    :gcp.artifact-registry.v1/Tag]
   [:tagId
    {:optional true,
     :doc "The tag id to use for this repository.\n\n`string tag_id = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.CreateTagRequest"
                          {:gcp.artifact-registry.v1/CreateTagRequest schema})