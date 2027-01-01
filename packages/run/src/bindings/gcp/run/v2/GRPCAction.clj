;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.GRPCAction
  {:doc
     "<pre>\nGRPCAction describes an action involving a GRPC port.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.GRPCAction}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.GRPCAction"
   :gcp.dev/certification
     {:base-seed 1798637206550
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637206550 :standard 1798637206551 :stress 1798637206552}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:46.553307603Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 GRPCAction GRPCAction$Builder]))

(declare from-edn to-edn)

(defn ^GRPCAction from-edn
  [arg]
  (global/strict! :gcp.run.v2/GRPCAction arg :from-edn)
  (let [builder (GRPCAction/newBuilder)]
    (when (some? (get arg :port)) (.setPort builder (int (get arg :port))))
    (when (some? (get arg :service)) (.setService builder (get arg :service)))
    (.build builder)))

(defn to-edn
  [^GRPCAction arg]
  (when arg
    (let [res (cond-> {}
                (.getPort arg) (assoc :port (.getPort arg))
                (some->> (.getService arg)
                         (not= ""))
                  (assoc :service (.getService arg)))]
      (global/strict! :gcp.run.v2/GRPCAction res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nGRPCAction describes an action involving a GRPC port.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.GRPCAction}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/GRPCAction}
   [:port
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Port number of the gRPC service. Number must be in the range 1 to\n65535. If not specified, defaults to the exposed port of the container,\nwhich is the value of container.ports[0].containerPort.\n</pre>\n\n<code>int32 port = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The port.",
     :setter-doc
       "<pre>\nOptional. Port number of the gRPC service. Number must be in the range 1 to\n65535. If not specified, defaults to the exposed port of the container,\nwhich is the value of container.ports[0].containerPort.\n</pre>\n\n<code>int32 port = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The port to set.\n@return This builder for chaining."}
    :i32]
   [:service
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Service is the name of the service to place in the gRPC\nHealthCheckRequest (see\nhttps://github.com/grpc/grpc/blob/master/doc/health-checking.md ). If this\nis not specified, the default behavior is defined by gRPC.\n</pre>\n\n<code>string service = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The service.",
     :setter-doc
       "<pre>\nOptional. Service is the name of the service to place in the gRPC\nHealthCheckRequest (see\nhttps://github.com/grpc/grpc/blob/master/doc/health-checking.md ). If this\nis not specified, the default behavior is defined by gRPC.\n</pre>\n\n<code>string service = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The service to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.GRPCAction"
                          {:gcp.run.v2/GRPCAction schema})