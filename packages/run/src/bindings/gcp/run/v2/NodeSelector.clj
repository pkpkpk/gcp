;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.NodeSelector
  {:doc
     "Hardware constraints configuration.\n\nProtobuf type `google.cloud.run.v2.NodeSelector`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.NodeSelector"
   :gcp.dev/certification
     {:base-seed 1798842881559
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842881559 :standard 1798842881560 :stress 1798842881561}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:41.562195449Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 NodeSelector NodeSelector$Builder]))

(declare from-edn to-edn)

(defn ^NodeSelector from-edn
  [arg]
  (global/strict! :gcp.run.v2/NodeSelector arg :from-edn)
  (let [builder (NodeSelector/newBuilder)]
    (when (some? (get arg :accelerator))
      (.setAccelerator builder (get arg :accelerator)))
    (.build builder)))

(defn to-edn
  [^NodeSelector arg]
  (when arg
    (let [res (cond-> {:accelerator (.getAccelerator arg)})]
      (global/strict! :gcp.run.v2/NodeSelector res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Hardware constraints configuration.\n\nProtobuf type `google.cloud.run.v2.NodeSelector`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/NodeSelector}
   [:accelerator
    {:doc
       "Required. GPU accelerator type to attach to an instance.\n\n`string accelerator = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.NodeSelector"
                          {:gcp.run.v2/NodeSelector schema})