;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.NFSVolumeSource
  {:doc
     "<pre>\nRepresents an NFS mount.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.NFSVolumeSource}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.NFSVolumeSource"
   :gcp.dev/certification
     {:base-seed 1798408330411
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408330411 :standard 1798408330412 :stress 1798408330413}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:52:13.053999428Z"}}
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
  {:post [(global/strict! :gcp.run.v2/NFSVolumeSource % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getPath arg)
               (not= ""))
        (assoc :path (.getPath arg))
      (.getReadOnly arg) (assoc :readOnly (.getReadOnly arg))
      (some->> (.getServer arg)
               (not= ""))
        (assoc :server (.getServer arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents an NFS mount.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.NFSVolumeSource}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/NFSVolumeSource}
   [:path
    {:optional true,
     :getter-doc
       "<pre>\nPath that is exported by the NFS server.\n</pre>\n\n<code>string path = 2;</code>\n\n@return The path.",
     :setter-doc
       "<pre>\nPath that is exported by the NFS server.\n</pre>\n\n<code>string path = 2;</code>\n\n@param value The path to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:readOnly
    {:optional true,
     :getter-doc
       "<pre>\nIf true, the volume will be mounted as read only for all mounts.\n</pre>\n\n<code>bool read_only = 3;</code>\n\n@return The readOnly.",
     :setter-doc
       "<pre>\nIf true, the volume will be mounted as read only for all mounts.\n</pre>\n\n<code>bool read_only = 3;</code>\n\n@param value The readOnly to set.\n@return This builder for chaining."}
    :boolean]
   [:server
    {:optional true,
     :getter-doc
       "<pre>\nHostname or IP address of the NFS server\n</pre>\n\n<code>string server = 1;</code>\n\n@return The server.",
     :setter-doc
       "<pre>\nHostname or IP address of the NFS server\n</pre>\n\n<code>string server = 1;</code>\n\n@param value The server to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.NFSVolumeSource"
                          {:gcp.run.v2/NFSVolumeSource schema})