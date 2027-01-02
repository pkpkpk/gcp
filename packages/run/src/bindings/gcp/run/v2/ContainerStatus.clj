;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ContainerStatus
  {:doc
     "ContainerStatus holds the information of container name and image digest\nvalue.\n\nProtobuf type `google.cloud.run.v2.ContainerStatus`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ContainerStatus"
   :gcp.dev/certification
     {:base-seed 1798842884220
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842884220 :standard 1798842884221 :stress 1798842884222}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:44.223304523Z"}}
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
      "ContainerStatus holds the information of container name and image digest\nvalue.\n\nProtobuf type `google.cloud.run.v2.ContainerStatus`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ContainerStatus}
   [:imageDigest
    {:optional true,
     :doc
       "ImageDigest holds the resolved digest for the image specified and resolved\nduring the creation of Revision. This field holds the digest value\nregardless of whether a tag or digest was originally specified in the\nContainer object.\n\n`string image_digest = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc "The name of the container, if specified.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.ContainerStatus"
                          {:gcp.run.v2/ContainerStatus schema})