;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.Volume
  {:doc
     "Volume describes a Docker container volume which is mounted into build steps\nin order to persist files across build step execution.\n\nProtobuf type `google.devtools.cloudbuild.v1.Volume`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.Volume"
   :gcp.dev/certification
     {:base-seed 1798854184079
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854184079 :standard 1798854184080 :stress 1798854184081}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:04.082780769Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 Volume Volume$Builder]))

(declare from-edn to-edn)

(defn ^Volume from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/Volume arg :from-edn)
  (let [builder (Volume/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :path)) (.setPath builder (get arg :path)))
    (.build builder)))

(defn to-edn
  [^Volume arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (some->> (.getPath arg)
                         (not= ""))
                  (assoc :path (.getPath arg)))]
      (global/strict! :gcp.cloudbuild.v1/Volume res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Volume describes a Docker container volume which is mounted into build steps\nin order to persist files across build step execution.\n\nProtobuf type `google.devtools.cloudbuild.v1.Volume`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/Volume}
   [:name
    {:optional true,
     :doc
       "Name of the volume to mount.\n\nVolume names must be unique per build step and must be valid names for\nDocker volumes. Each named volume must be used by at least two build steps.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:path
    {:optional true,
     :doc
       "Path at which to mount the volume.\n\nPaths must be absolute and cannot conflict with other volume paths on the\nsame build step or with certain reserved volume paths.\n\n`string path = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.Volume"
                          {:gcp.cloudbuild.v1/Volume schema})