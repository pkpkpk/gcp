;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.Probe
  {:doc
     "<pre>\nProbe describes a health check to be performed against a container to\ndetermine whether it is alive or ready to receive traffic.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Probe}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.Probe"
   :gcp.dev/certification
     {:base-seed 1798637206671
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637206671 :standard 1798637206672 :stress 1798637206673}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:46.718467711Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get int let
                   some? when])
  (:require [gcp.global :as global]
            [gcp.run.v2.GRPCAction :as GRPCAction]
            [gcp.run.v2.HTTPGetAction :as HTTPGetAction]
            [gcp.run.v2.TCPSocketAction :as TCPSocketAction])
  (:import [com.google.cloud.run.v2 Probe Probe$Builder Probe$ProbeTypeCase]))

(declare from-edn to-edn ProbeTypeCase-from-edn ProbeTypeCase-to-edn)

(def ProbeTypeCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/Probe.ProbeTypeCase} "HTTP_GET" "TCP_SOCKET" "GRPC"
   "PROBETYPE_NOT_SET"])

(defn ^Probe from-edn
  [arg]
  (global/strict! :gcp.run.v2/Probe arg :from-edn)
  (let [builder (Probe/newBuilder)]
    (when (some? (get arg :failureThreshold))
      (.setFailureThreshold builder (int (get arg :failureThreshold))))
    (when (some? (get arg :initialDelaySeconds))
      (.setInitialDelaySeconds builder (int (get arg :initialDelaySeconds))))
    (when (some? (get arg :periodSeconds))
      (.setPeriodSeconds builder (int (get arg :periodSeconds))))
    (when (some? (get arg :timeoutSeconds))
      (.setTimeoutSeconds builder (int (get arg :timeoutSeconds))))
    (cond (contains? arg :grpc) (.setGrpc builder
                                          (GRPCAction/from-edn (get arg :grpc)))
          (contains? arg :httpGet)
            (.setHttpGet builder (HTTPGetAction/from-edn (get arg :httpGet)))
          (contains? arg :tcpSocket) (.setTcpSocket builder
                                                    (TCPSocketAction/from-edn
                                                      (get arg :tcpSocket))))
    (.build builder)))

(defn to-edn
  [^Probe arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (.getFailureThreshold arg)
                            (assoc :failureThreshold (.getFailureThreshold arg))
                          (.getInitialDelaySeconds arg)
                            (assoc :initialDelaySeconds
                              (.getInitialDelaySeconds arg))
                          (.getPeriodSeconds arg) (assoc :periodSeconds
                                                    (.getPeriodSeconds arg))
                          (.getTimeoutSeconds arg) (assoc :timeoutSeconds
                                                     (.getTimeoutSeconds arg)))
                    res (case (.name (.getProbeTypeCase arg))
                          "GRPC" (assoc res
                                   :grpc (GRPCAction/to-edn (.getGrpc arg)))
                          "HTTP_GET" (assoc res
                                       :httpGet (HTTPGetAction/to-edn
                                                  (.getHttpGet arg)))
                          "TCP_SOCKET" (assoc res
                                         :tcpSocket (TCPSocketAction/to-edn
                                                      (.getTcpSocket arg)))
                          res)]
                res)]
      (global/strict! :gcp.run.v2/Probe res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nProbe describes a health check to be performed against a container to\ndetermine whether it is alive or ready to receive traffic.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Probe}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.run.v2/Probe}
   [:map {:closed true}
    [:failureThreshold
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Minimum consecutive failures for the probe to be considered\nfailed after having succeeded. Defaults to 3. Minimum value is 1.\n</pre>\n\n<code>int32 failure_threshold = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The failureThreshold.",
      :setter-doc
        "<pre>\nOptional. Minimum consecutive failures for the probe to be considered\nfailed after having succeeded. Defaults to 3. Minimum value is 1.\n</pre>\n\n<code>int32 failure_threshold = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The failureThreshold to set.\n@return This builder for chaining."}
     :i32]
    [:grpc
     {:optional true,
      :getter-doc
        "<pre>\nOptional. GRPC specifies an action involving a gRPC port.\nExactly one of httpGet, tcpSocket, or grpc must be specified.\n</pre>\n\n<code>.google.cloud.run.v2.GRPCAction grpc = 7 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The grpc.",
      :setter-doc
        "<pre>\nOptional. GRPC specifies an action involving a gRPC port.\nExactly one of httpGet, tcpSocket, or grpc must be specified.\n</pre>\n\n<code>.google.cloud.run.v2.GRPCAction grpc = 7 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     :gcp.run.v2/GRPCAction]
    [:httpGet
     {:optional true,
      :getter-doc
        "<pre>\nOptional. HTTPGet specifies the http request to perform.\nExactly one of httpGet, tcpSocket, or grpc must be specified.\n</pre>\n\n<code>\n.google.cloud.run.v2.HTTPGetAction http_get = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The httpGet.",
      :setter-doc
        "<pre>\nOptional. HTTPGet specifies the http request to perform.\nExactly one of httpGet, tcpSocket, or grpc must be specified.\n</pre>\n\n<code>\n.google.cloud.run.v2.HTTPGetAction http_get = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     :gcp.run.v2/HTTPGetAction]
    [:initialDelaySeconds
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Number of seconds after the container has started before the\nprobe is initiated. Defaults to 0 seconds. Minimum value is 0. Maximum\nvalue for liveness probe is 3600. Maximum value for startup probe is 240.\n</pre>\n\n<code>int32 initial_delay_seconds = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The initialDelaySeconds.",
      :setter-doc
        "<pre>\nOptional. Number of seconds after the container has started before the\nprobe is initiated. Defaults to 0 seconds. Minimum value is 0. Maximum\nvalue for liveness probe is 3600. Maximum value for startup probe is 240.\n</pre>\n\n<code>int32 initial_delay_seconds = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The initialDelaySeconds to set.\n@return This builder for chaining."}
     :i32]
    [:periodSeconds
     {:optional true,
      :getter-doc
        "<pre>\nOptional. How often (in seconds) to perform the probe.\nDefault to 10 seconds. Minimum value is 1. Maximum value for liveness probe\nis 3600. Maximum value for startup probe is 240.\nMust be greater or equal than timeout_seconds.\n</pre>\n\n<code>int32 period_seconds = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The periodSeconds.",
      :setter-doc
        "<pre>\nOptional. How often (in seconds) to perform the probe.\nDefault to 10 seconds. Minimum value is 1. Maximum value for liveness probe\nis 3600. Maximum value for startup probe is 240.\nMust be greater or equal than timeout_seconds.\n</pre>\n\n<code>int32 period_seconds = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The periodSeconds to set.\n@return This builder for chaining."}
     :i32]
    [:tcpSocket
     {:optional true,
      :getter-doc
        "<pre>\nOptional. TCPSocket specifies an action involving a TCP port.\nExactly one of httpGet, tcpSocket, or grpc must be specified.\n</pre>\n\n<code>\n.google.cloud.run.v2.TCPSocketAction tcp_socket = 6 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The tcpSocket.",
      :setter-doc
        "<pre>\nOptional. TCPSocket specifies an action involving a TCP port.\nExactly one of httpGet, tcpSocket, or grpc must be specified.\n</pre>\n\n<code>\n.google.cloud.run.v2.TCPSocketAction tcp_socket = 6 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     :gcp.run.v2/TCPSocketAction]
    [:timeoutSeconds
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Number of seconds after which the probe times out.\nDefaults to 1 second. Minimum value is 1. Maximum value is 3600.\nMust be smaller than period_seconds.\n</pre>\n\n<code>int32 timeout_seconds = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The timeoutSeconds.",
      :setter-doc
        "<pre>\nOptional. Number of seconds after which the probe times out.\nDefaults to 1 second. Minimum value is 1. Maximum value is 3600.\nMust be smaller than period_seconds.\n</pre>\n\n<code>int32 timeout_seconds = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The timeoutSeconds to set.\n@return This builder for chaining."}
     :i32]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:tcpSocket :httpGet :grpc}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:tcpSocket :httpGet :grpc}))
                 1)))]])

(global/include-registry! "gcp.run.v2.Probe"
                          {:gcp.run.v2/Probe schema,
                           :gcp.run.v2/Probe.ProbeTypeCase
                             ProbeTypeCase-schema})