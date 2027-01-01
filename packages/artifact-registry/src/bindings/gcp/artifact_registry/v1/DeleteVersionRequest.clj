;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.DeleteVersionRequest
  {:doc
     "<pre>\nThe request to delete a version.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.DeleteVersionRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.DeleteVersionRequest"
   :gcp.dev/certification
     {:base-seed 1798637251121
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637251121 :standard 1798637251122 :stress 1798637251123}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:31.125609486Z"}}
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
      "<pre>\nThe request to delete a version.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.DeleteVersionRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/DeleteVersionRequest}
   [:force
    {:optional true,
     :getter-doc
       "<pre>\nBy default, a version that is tagged may not be deleted. If force=true, the\nversion and any tags pointing to the version are deleted.\n</pre>\n\n<code>bool force = 2;</code>\n\n@return The force.",
     :setter-doc
       "<pre>\nBy default, a version that is tagged may not be deleted. If force=true, the\nversion and any tags pointing to the version are deleted.\n</pre>\n\n<code>bool force = 2;</code>\n\n@param value The force to set.\n@return This builder for chaining."}
    :boolean]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the version to delete.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe name of the version to delete.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.DeleteVersionRequest"
                          {:gcp.artifact-registry.v1/DeleteVersionRequest
                             schema})