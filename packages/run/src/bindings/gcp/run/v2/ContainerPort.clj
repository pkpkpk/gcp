;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ContainerPort
  {:doc
     "ContainerPort represents a network port in a single container.\n\nProtobuf type `google.cloud.run.v2.ContainerPort`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ContainerPort"
   :gcp.dev/certification
     {:base-seed 1798842880835
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842880835 :standard 1798842880836 :stress 1798842880837}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:40.838574536Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 ContainerPort ContainerPort$Builder]))

(declare from-edn to-edn)

(defn ^ContainerPort from-edn
  [arg]
  (global/strict! :gcp.run.v2/ContainerPort arg :from-edn)
  (let [builder (ContainerPort/newBuilder)]
    (when (some? (get arg :containerPort))
      (.setContainerPort builder (int (get arg :containerPort))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^ContainerPort arg]
  (when arg
    (let [res (cond-> {}
                (.getContainerPort arg) (assoc :containerPort
                                          (.getContainerPort arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg)))]
      (global/strict! :gcp.run.v2/ContainerPort res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "ContainerPort represents a network port in a single container.\n\nProtobuf type `google.cloud.run.v2.ContainerPort`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ContainerPort}
   [:containerPort
    {:optional true,
     :doc
       "Port number the container listens on.\nThis must be a valid TCP port number, 0 < container_port < 65536.\n\n`int32 container_port = 3;`"}
    :i32]
   [:name
    {:optional true,
     :doc
       "If specified, used to specify which protocol to use.\nAllowed values are \"http1\" and \"h2c\".\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.ContainerPort"
                          {:gcp.run.v2/ContainerPort schema})