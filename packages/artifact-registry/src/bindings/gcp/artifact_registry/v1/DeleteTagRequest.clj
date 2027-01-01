;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.DeleteTagRequest
  {:doc
     "<pre>\nThe request to delete a tag.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.DeleteTagRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.DeleteTagRequest"
   :gcp.dev/certification
     {:base-seed 1798637251998
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637251998 :standard 1798637251999 :stress 1798637252000}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:32.001678986Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 DeleteTagRequest
            DeleteTagRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteTagRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/DeleteTagRequest arg :from-edn)
  (let [builder (DeleteTagRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^DeleteTagRequest arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg)))]
      (global/strict! :gcp.artifact-registry.v1/DeleteTagRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to delete a tag.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.DeleteTagRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/DeleteTagRequest}
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the tag to delete.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe name of the tag to delete.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.DeleteTagRequest"
                          {:gcp.artifact-registry.v1/DeleteTagRequest schema})