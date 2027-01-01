;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.CreateTagRequest
  {:doc
     "<pre>\nThe request to create a new tag.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.CreateTagRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.CreateTagRequest"
   :gcp.dev/certification
     {:base-seed 1798637252273
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637252273 :standard 1798637252274 :stress 1798637252275}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:32.278099453Z"}}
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
      "<pre>\nThe request to create a new tag.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.CreateTagRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/CreateTagRequest}
   [:parent
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the parent resource where the tag will be created.\n</pre>\n\n<code>string parent = 1;</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nThe name of the parent resource where the tag will be created.\n</pre>\n\n<code>string parent = 1;</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:tag
    {:optional true,
     :getter-doc
       "<pre>\nThe tag to be created.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.Tag tag = 3;</code>\n\n@return The tag.",
     :setter-doc
       "<pre>\nThe tag to be created.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.Tag tag = 3;</code>"}
    :gcp.artifact-registry.v1/Tag]
   [:tagId
    {:optional true,
     :getter-doc
       "<pre>\nThe tag id to use for this repository.\n</pre>\n\n<code>string tag_id = 2;</code>\n\n@return The tagId.",
     :setter-doc
       "<pre>\nThe tag id to use for this repository.\n</pre>\n\n<code>string tag_id = 2;</code>\n\n@param value The tagId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.CreateTagRequest"
                          {:gcp.artifact-registry.v1/CreateTagRequest schema})