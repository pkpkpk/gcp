;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.NFSVolumeSource
  {:doc
     "Represents an NFS mount.\n\nProtobuf type `google.cloud.run.v2.NFSVolumeSource`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.NFSVolumeSource"
   :gcp.dev/certification
     {:base-seed 1798842881964
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842881964 :standard 1798842881965 :stress 1798842881966}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:41.967619592Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 NFSVolumeSource NFSVolumeSource$Builder]))

(declare from-edn to-edn)

(defn ^NFSVolumeSource from-edn
  [arg]
  (global/strict! :gcp.run.v2/NFSVolumeSource arg :from-edn)
  (let [builder (NFSVolumeSource/newBuilder)]
    (when (some? (get arg :path)) (.setPath builder (get arg :path)))
    (when (some? (get arg :readOnly))
      (.setReadOnly builder (get arg :readOnly)))
    (when (some? (get arg :server)) (.setServer builder (get arg :server)))
    (.build builder)))

(defn to-edn
  [^NFSVolumeSource arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getPath arg)
                         (not= ""))
                  (assoc :path (.getPath arg))
                (.getReadOnly arg) (assoc :readOnly (.getReadOnly arg))
                (some->> (.getServer arg)
                         (not= ""))
                  (assoc :server (.getServer arg)))]
      (global/strict! :gcp.run.v2/NFSVolumeSource res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents an NFS mount.\n\nProtobuf type `google.cloud.run.v2.NFSVolumeSource`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/NFSVolumeSource}
   [:path
    {:optional true,
     :doc "Path that is exported by the NFS server.\n\n`string path = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:readOnly
    {:optional true,
     :doc
       "If true, the volume will be mounted as read only for all mounts.\n\n`bool read_only = 3;`"}
    :boolean]
   [:server
    {:optional true,
     :doc "Hostname or IP address of the NFS server\n\n`string server = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.NFSVolumeSource"
                          {:gcp.run.v2/NFSVolumeSource schema})