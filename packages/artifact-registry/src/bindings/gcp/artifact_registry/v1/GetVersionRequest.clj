;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.GetVersionRequest
  {:doc
     "<pre>\nThe request to retrieve a version.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.GetVersionRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.GetVersionRequest"
   :gcp.dev/certification
     {:base-seed 1798637253408
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637253408 :standard 1798637253409 :stress 1798637253410}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:33.412341530Z"}}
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
      "<pre>\nThe request to retrieve a version.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.GetVersionRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/GetVersionRequest}
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the version to retrieve.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe name of the version to retrieve.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:view
    {:optional true,
     :getter-doc
       "<pre>\nThe view that should be returned in the response.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.VersionView view = 2;</code>\n\n@return The view.",
     :setter-doc
       "<pre>\nThe view that should be returned in the response.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.VersionView view = 2;</code>\n\n@param value The view to set.\n@return This builder for chaining."}
    [:enum {:closed true} "VERSION_VIEW_UNSPECIFIED" "BASIC" "FULL"]]])

(global/include-registry! "gcp.artifact-registry.v1.GetVersionRequest"
                          {:gcp.artifact-registry.v1/GetVersionRequest schema})