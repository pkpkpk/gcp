;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.AppEngineHttpTarget
  {:doc
     "<pre>\nApp Engine target. The job will be pushed to a job handler by means\nof an HTTP request via an\n[http_method][google.cloud.scheduler.v1.AppEngineHttpTarget.http_method] such\nas HTTP POST, HTTP GET, etc. The job is acknowledged by means of an\nHTTP response code in the range [200 - 299]. Error 503 is\nconsidered an App Engine system error instead of an application\nerror. Requests returning error 503 will be retried regardless of\nretry configuration and not counted against retry counts. Any other\nresponse code, or a failure to receive a response before the\ndeadline, constitutes a failed attempt.\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.AppEngineHttpTarget}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.scheduler.v1.AppEngineHttpTarget"
   :gcp.dev/certification
     {:base-seed 1798637263741
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798637263741 :standard 1798637263742 :stress 1798637263743}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:43.768090824Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.scheduler.v1.AppEngineRouting :as AppEngineRouting])
  (:import [com.google.cloud.scheduler.v1 AppEngineHttpTarget
            AppEngineHttpTarget$Builder HttpMethod]
           [com.google.protobuf ByteString]))

(declare from-edn to-edn)

(defn ^AppEngineHttpTarget from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/AppEngineHttpTarget arg :from-edn)
  (let [builder (AppEngineHttpTarget/newBuilder)]
    (when (some? (get arg :appEngineRouting))
      (.setAppEngineRouting builder
                            (AppEngineRouting/from-edn
                              (get arg :appEngineRouting))))
    (when (some? (get arg :body))
      (.setBody builder (protobuf/ByteString-from-edn (get arg :body))))
    (when (seq (get arg :headers))
      (.putAllHeaders builder (global/stringify-keys (get arg :headers))))
    (when (some? (get arg :httpMethod))
      (.setHttpMethod builder (HttpMethod/valueOf (get arg :httpMethod))))
    (when (some? (get arg :relativeUri))
      (.setRelativeUri builder (get arg :relativeUri)))
    (.build builder)))

(defn to-edn
  [^AppEngineHttpTarget arg]
  (when arg
    (let [res (cond-> {}
                (.hasAppEngineRouting arg) (assoc :appEngineRouting
                                             (AppEngineRouting/to-edn
                                               (.getAppEngineRouting arg)))
                (.getBody arg) (assoc :body
                                 (protobuf/ByteString-to-edn (.getBody arg)))
                (seq (.getHeadersMap arg))
                  (assoc :headers (global/keywordize-keys (.getHeadersMap arg)))
                (.getHttpMethod arg) (assoc :httpMethod
                                       (.name (.getHttpMethod arg)))
                (some->> (.getRelativeUri arg)
                         (not= ""))
                  (assoc :relativeUri (.getRelativeUri arg)))]
      (global/strict! :gcp.scheduler.v1/AppEngineHttpTarget res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nApp Engine target. The job will be pushed to a job handler by means\nof an HTTP request via an\n[http_method][google.cloud.scheduler.v1.AppEngineHttpTarget.http_method] such\nas HTTP POST, HTTP GET, etc. The job is acknowledged by means of an\nHTTP response code in the range [200 - 299]. Error 503 is\nconsidered an App Engine system error instead of an application\nerror. Requests returning error 503 will be retried regardless of\nretry configuration and not counted against retry counts. Any other\nresponse code, or a failure to receive a response before the\ndeadline, constitutes a failed attempt.\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.AppEngineHttpTarget}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.scheduler.v1/AppEngineHttpTarget}
   [:appEngineRouting
    {:optional true,
     :getter-doc
       "<pre>\nApp Engine Routing setting for the job.\n</pre>\n\n<code>.google.cloud.scheduler.v1.AppEngineRouting app_engine_routing = 2;</code>\n\n@return The appEngineRouting.",
     :setter-doc
       "<pre>\nApp Engine Routing setting for the job.\n</pre>\n\n<code>.google.cloud.scheduler.v1.AppEngineRouting app_engine_routing = 2;</code>"}
    :gcp.scheduler.v1/AppEngineRouting]
   [:body
    {:optional true,
     :getter-doc
       "<pre>\nBody.\n\nHTTP request body. A request body is allowed only if the HTTP method is\nPOST or PUT. It will result in invalid argument error to set a body on a\njob with an incompatible\n[HttpMethod][google.cloud.scheduler.v1.HttpMethod].\n</pre>\n\n<code>bytes body = 5;</code>\n\n@return The body.",
     :setter-doc
       "<pre>\nBody.\n\nHTTP request body. A request body is allowed only if the HTTP method is\nPOST or PUT. It will result in invalid argument error to set a body on a\njob with an incompatible\n[HttpMethod][google.cloud.scheduler.v1.HttpMethod].\n</pre>\n\n<code>bytes body = 5;</code>\n\n@param value The body to set.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ByteString]
   [:headers
    {:optional true,
     :getter-doc
       "<pre>\nHTTP request headers.\n\nThis map contains the header field names and values. Headers can be set\nwhen the job is created.\n\nCloud Scheduler sets some headers to default values:\n\n* `User-Agent`: By default, this header is\n`\"AppEngine-Google; (+http://code.google.com/appengine)\"`.\nThis header can be modified, but Cloud Scheduler will append\n`\"AppEngine-Google; (+http://code.google.com/appengine)\"` to the\nmodified `User-Agent`.\n* `X-CloudScheduler`: This header will be set to true.\n* `X-CloudScheduler-JobName`: This header will contain the job name.\n* `X-CloudScheduler-ScheduleTime`: For Cloud Scheduler jobs specified in\nthe unix-cron format, this header will contain the job schedule as an\noffset of UTC parsed according to RFC3339.\n\nIf the job has a [body][google.cloud.scheduler.v1.AppEngineHttpTarget.body]\nand the following headers are not set by the user, Cloud Scheduler sets\ndefault values:\n\n* `Content-Type`: This will be set to `\"application/octet-stream\"`. You\ncan override this default by explicitly setting `Content-Type` to a\nparticular media type when creating the job. For example, you can set\n`Content-Type` to `\"application/json\"`.\n\nThe headers below are output only. They cannot be set or overridden:\n\n* `Content-Length`: This is computed by Cloud Scheduler.\n* `X-Google-*`: For Google internal use only.\n* `X-AppEngine-*`: For Google internal use only.\n\nIn addition, some App Engine headers, which contain\njob-specific information, are also be sent to the job handler.\n</pre>\n\n<code>map&lt;string, string&gt; headers = 4;</code>",
     :setter-doc
       "<pre>\nHTTP request headers.\n\nThis map contains the header field names and values. Headers can be set\nwhen the job is created.\n\nCloud Scheduler sets some headers to default values:\n\n* `User-Agent`: By default, this header is\n`\"AppEngine-Google; (+http://code.google.com/appengine)\"`.\nThis header can be modified, but Cloud Scheduler will append\n`\"AppEngine-Google; (+http://code.google.com/appengine)\"` to the\nmodified `User-Agent`.\n* `X-CloudScheduler`: This header will be set to true.\n* `X-CloudScheduler-JobName`: This header will contain the job name.\n* `X-CloudScheduler-ScheduleTime`: For Cloud Scheduler jobs specified in\nthe unix-cron format, this header will contain the job schedule as an\noffset of UTC parsed according to RFC3339.\n\nIf the job has a [body][google.cloud.scheduler.v1.AppEngineHttpTarget.body]\nand the following headers are not set by the user, Cloud Scheduler sets\ndefault values:\n\n* `Content-Type`: This will be set to `\"application/octet-stream\"`. You\ncan override this default by explicitly setting `Content-Type` to a\nparticular media type when creating the job. For example, you can set\n`Content-Type` to `\"application/json\"`.\n\nThe headers below are output only. They cannot be set or overridden:\n\n* `Content-Length`: This is computed by Cloud Scheduler.\n* `X-Google-*`: For Google internal use only.\n* `X-AppEngine-*`: For Google internal use only.\n\nIn addition, some App Engine headers, which contain\njob-specific information, are also be sent to the job handler.\n</pre>\n\n<code>map&lt;string, string&gt; headers = 4;</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:httpMethod
    {:optional true,
     :getter-doc
       "<pre>\nThe HTTP method to use for the request. PATCH and OPTIONS are not\npermitted.\n</pre>\n\n<code>.google.cloud.scheduler.v1.HttpMethod http_method = 1;</code>\n\n@return The httpMethod.",
     :setter-doc
       "<pre>\nThe HTTP method to use for the request. PATCH and OPTIONS are not\npermitted.\n</pre>\n\n<code>.google.cloud.scheduler.v1.HttpMethod http_method = 1;</code>\n\n@param value The httpMethod to set.\n@return This builder for chaining."}
    [:enum {:closed true} "HTTP_METHOD_UNSPECIFIED" "POST" "GET" "HEAD" "PUT"
     "DELETE" "PATCH" "OPTIONS"]]
   [:relativeUri
    {:optional true,
     :getter-doc
       "<pre>\nThe relative URI.\n\nThe relative URL must begin with \"/\" and must be a valid HTTP relative URL.\nIt can contain a path, query string arguments, and `#` fragments.\nIf the relative URL is empty, then the root path \"/\" will be used.\nNo spaces are allowed, and the maximum length allowed is 2083 characters.\n</pre>\n\n<code>string relative_uri = 3;</code>\n\n@return The relativeUri.",
     :setter-doc
       "<pre>\nThe relative URI.\n\nThe relative URL must begin with \"/\" and must be a valid HTTP relative URL.\nIt can contain a path, query string arguments, and `#` fragments.\nIf the relative URL is empty, then the root path \"/\" will be used.\nNo spaces are allowed, and the maximum length allowed is 2083 characters.\n</pre>\n\n<code>string relative_uri = 3;</code>\n\n@param value The relativeUri to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.scheduler.v1.AppEngineHttpTarget"
                          {:gcp.scheduler.v1/AppEngineHttpTarget schema})