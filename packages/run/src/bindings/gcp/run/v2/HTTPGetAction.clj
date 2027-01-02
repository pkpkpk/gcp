;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.HTTPGetAction
  {:doc
     "HTTPGetAction describes an action based on HTTP Get requests.\n\nProtobuf type `google.cloud.run.v2.HTTPGetAction`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.HTTPGetAction"
   :gcp.dev/certification
     {:base-seed 1798842881052
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842881052 :standard 1798842881053 :stress 1798842881054}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:41.057553625Z"}}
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
      "HTTPGetAction describes an action based on HTTP Get requests.\n\nProtobuf type `google.cloud.run.v2.HTTPGetAction`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/HTTPGetAction}
   [:httpHeaders
    {:optional true,
     :doc
       "Optional. Custom headers to set in the request. HTTP allows repeated\nheaders.\n\n`repeated .google.cloud.run.v2.HTTPHeader http_headers = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/HTTPHeader]]
   [:path
    {:optional true,
     :doc
       "Optional. Path to access on the HTTP server. Defaults to '/'.\n\n`string path = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:port
    {:optional true,
     :doc
       "Optional. Port number to access on the container. Must be in the range 1 to\n65535. If not specified, defaults to the exposed port of the container,\nwhich is the value of container.ports[0].containerPort.\n\n`int32 port = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i32]])

(global/include-registry! "gcp.run.v2.HTTPGetAction"
                          {:gcp.run.v2/HTTPGetAction schema})