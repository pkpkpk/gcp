;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ContainerStatus
  {:doc
     "<pre>\nContainerStatus holds the information of container name and image digest\nvalue.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ContainerStatus}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ContainerStatus"
   :gcp.dev/certification
     {:base-seed 1798637209687
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637209687 :standard 1798637209688 :stress 1798637209689}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:49.690768565Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 ContainerStatus ContainerStatus$Builder]))

(declare from-edn to-edn)

(defn ^ContainerStatus from-edn
  [arg]
  (global/strict! :gcp.run.v2/ContainerStatus arg :from-edn)
  (let [builder (ContainerStatus/newBuilder)]
    (when (some? (get arg :imageDigest))
      (.setImageDigest builder (get arg :imageDigest)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^ContainerStatus arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getImageDigest arg)
                         (not= ""))
                  (assoc :imageDigest (.getImageDigest arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg)))]
      (global/strict! :gcp.run.v2/ContainerStatus res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nContainerStatus holds the information of container name and image digest\nvalue.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ContainerStatus}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ContainerStatus}
   [:imageDigest
    {:optional true,
     :getter-doc
       "<pre>\nImageDigest holds the resolved digest for the image specified and resolved\nduring the creation of Revision. This field holds the digest value\nregardless of whether a tag or digest was originally specified in the\nContainer object.\n</pre>\n\n<code>string image_digest = 2;</code>\n\n@return The imageDigest.",
     :setter-doc
       "<pre>\nImageDigest holds the resolved digest for the image specified and resolved\nduring the creation of Revision. This field holds the digest value\nregardless of whether a tag or digest was originally specified in the\nContainer object.\n</pre>\n\n<code>string image_digest = 2;</code>\n\n@param value The imageDigest to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the container, if specified.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe name of the container, if specified.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.ContainerStatus"
                          {:gcp.run.v2/ContainerStatus schema})