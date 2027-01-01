;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.HTTPGetAction
  {:doc
     "<pre>\nHTTPGetAction describes an action based on HTTP Get requests.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.HTTPGetAction}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.HTTPGetAction"
   :gcp.dev/certification
     {:base-seed 1798637206602
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637206602 :standard 1798637206603 :stress 1798637206604}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:46.607359799Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv not= seq some->>
                   some? when])
  (:require [gcp.global :as global]
            [gcp.run.v2.HTTPHeader :as HTTPHeader])
  (:import [com.google.cloud.run.v2 HTTPGetAction HTTPGetAction$Builder]))

(declare from-edn to-edn)

(defn ^HTTPGetAction from-edn
  [arg]
  (global/strict! :gcp.run.v2/HTTPGetAction arg :from-edn)
  (let [builder (HTTPGetAction/newBuilder)]
    (when (seq (get arg :httpHeaders))
      (.addAllHttpHeaders builder
                          (mapv HTTPHeader/from-edn (get arg :httpHeaders))))
    (when (some? (get arg :path)) (.setPath builder (get arg :path)))
    (when (some? (get arg :port)) (.setPort builder (int (get arg :port))))
    (.build builder)))

(defn to-edn
  [^HTTPGetAction arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getHttpHeadersList arg)) (assoc :httpHeaders
                                                  (mapv HTTPHeader/to-edn
                                                    (.getHttpHeadersList arg)))
                (some->> (.getPath arg)
                         (not= ""))
                  (assoc :path (.getPath arg))
                (.getPort arg) (assoc :port (.getPort arg)))]
      (global/strict! :gcp.run.v2/HTTPGetAction res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nHTTPGetAction describes an action based on HTTP Get requests.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.HTTPGetAction}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/HTTPGetAction}
   [:httpHeaders
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Custom headers to set in the request. HTTP allows repeated\nheaders.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.HTTPHeader http_headers = 4 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
     :setter-doc
       "<pre>\nOptional. Custom headers to set in the request. HTTP allows repeated\nheaders.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.HTTPHeader http_headers = 4 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/HTTPHeader]]
   [:path
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Path to access on the HTTP server. Defaults to '/'.\n</pre>\n\n<code>string path = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The path.",
     :setter-doc
       "<pre>\nOptional. Path to access on the HTTP server. Defaults to '/'.\n</pre>\n\n<code>string path = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The path to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:port
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Port number to access on the container. Must be in the range 1 to\n65535. If not specified, defaults to the exposed port of the container,\nwhich is the value of container.ports[0].containerPort.\n</pre>\n\n<code>int32 port = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The port.",
     :setter-doc
       "<pre>\nOptional. Port number to access on the container. Must be in the range 1 to\n65535. If not specified, defaults to the exposed port of the container,\nwhich is the value of container.ports[0].containerPort.\n</pre>\n\n<code>int32 port = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The port to set.\n@return This builder for chaining."}
    :i32]])

(global/include-registry! "gcp.run.v2.HTTPGetAction"
                          {:gcp.run.v2/HTTPGetAction schema})