;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ContainerPort
  {:doc
     "<pre>\nContainerPort represents a network port in a single container.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ContainerPort}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ContainerPort"
   :gcp.dev/certification
     {:base-seed 1798408261689
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408261689 :standard 1798408261690 :stress 1798408261691}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:51:04.272602560Z"}}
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
  {:post [(global/strict! :gcp.run.v2/ContainerPort % :to-edn)]}
  (when arg
    (cond-> {}
      (.getContainerPort arg) (assoc :containerPort (.getContainerPort arg))
      (some->> (.getName arg)
               (not= ""))
        (assoc :name (.getName arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nContainerPort represents a network port in a single container.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ContainerPort}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ContainerPort}
   [:containerPort
    {:optional true,
     :getter-doc
       "<pre>\nPort number the container listens on.\nThis must be a valid TCP port number, 0 &lt; container_port &lt; 65536.\n</pre>\n\n<code>int32 container_port = 3;</code>\n\n@return The containerPort.",
     :setter-doc
       "<pre>\nPort number the container listens on.\nThis must be a valid TCP port number, 0 &lt; container_port &lt; 65536.\n</pre>\n\n<code>int32 container_port = 3;</code>\n\n@param value The containerPort to set.\n@return This builder for chaining."}
    :i32]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nIf specified, used to specify which protocol to use.\nAllowed values are \"http1\" and \"h2c\".\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nIf specified, used to specify which protocol to use.\nAllowed values are \"http1\" and \"h2c\".\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.ContainerPort"
                          {:gcp.run.v2/ContainerPort schema})