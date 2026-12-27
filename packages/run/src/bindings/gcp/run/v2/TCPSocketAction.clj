;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.TCPSocketAction
  {:doc
     "<pre>\nTCPSocketAction describes an action based on opening a socket\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.TCPSocketAction}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.TCPSocketAction"
   :gcp.dev/certification
     {:base-seed 1798408284001
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408284001 :standard 1798408284002 :stress 1798408284003}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:51:26.471314871Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 TCPSocketAction TCPSocketAction$Builder]))

(declare from-edn to-edn)

(defn ^TCPSocketAction from-edn
  [arg]
  (global/strict! :gcp.run.v2/TCPSocketAction arg :from-edn)
  (let [builder (TCPSocketAction/newBuilder)]
    (when (some? (get arg :port)) (.setPort builder (int (get arg :port))))
    (.build builder)))

(defn to-edn
  [^TCPSocketAction arg]
  {:post [(global/strict! :gcp.run.v2/TCPSocketAction % :to-edn)]}
  (when arg (cond-> {} (.getPort arg) (assoc :port (.getPort arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nTCPSocketAction describes an action based on opening a socket\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.TCPSocketAction}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/TCPSocketAction}
   [:port
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Port number to access on the container. Must be in the range 1 to\n65535. If not specified, defaults to the exposed port of the container,\nwhich is the value of container.ports[0].containerPort.\n</pre>\n\n<code>int32 port = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The port.",
     :setter-doc
       "<pre>\nOptional. Port number to access on the container. Must be in the range 1 to\n65535. If not specified, defaults to the exposed port of the container,\nwhich is the value of container.ports[0].containerPort.\n</pre>\n\n<code>int32 port = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The port to set.\n@return This builder for chaining."}
    :i32]])

(global/include-registry! "gcp.run.v2.TCPSocketAction"
                          {:gcp.run.v2/TCPSocketAction schema})