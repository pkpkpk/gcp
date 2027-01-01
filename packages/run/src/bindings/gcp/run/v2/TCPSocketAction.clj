;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.TCPSocketAction
  {:doc
     "<pre>\nTCPSocketAction describes an action based on opening a socket\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.TCPSocketAction}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.TCPSocketAction"
   :gcp.dev/certification
     {:base-seed 1798637206627
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637206627 :standard 1798637206628 :stress 1798637206629}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:46.629988658Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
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
  (when arg
    (let [res (cond-> {} (.getPort arg) (assoc :port (.getPort arg)))]
      (global/strict! :gcp.run.v2/TCPSocketAction res :to-edn)
      res)))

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