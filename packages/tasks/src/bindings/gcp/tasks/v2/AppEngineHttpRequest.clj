;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.AppEngineHttpRequest
  {:doc
     "<pre>\nApp Engine HTTP request.\n\nThe message defines the HTTP request that is sent to an App Engine app when\nthe task is dispatched.\n\nUsing [AppEngineHttpRequest][google.cloud.tasks.v2.AppEngineHttpRequest]\nrequires\n[`appengine.applications.get`](https://cloud.google.com/appengine/docs/admin-api/access-control)\nGoogle IAM permission for the project\nand the following scope:\n\n`https://www.googleapis.com/auth/cloud-platform`\n\nThe task will be delivered to the App Engine app which belongs to the same\nproject as the queue. For more information, see\n[How Requests are\nRouted](https://cloud.google.com/appengine/docs/standard/python/how-requests-are-routed)\nand how routing is affected by\n[dispatch\nfiles](https://cloud.google.com/appengine/docs/python/config/dispatchref).\nTraffic is encrypted during transport and never leaves Google datacenters.\nBecause this traffic is carried over a communication mechanism internal to\nGoogle, you cannot explicitly set the protocol (for example, HTTP or HTTPS).\nThe request to the handler, however, will appear to have used the HTTP\nprotocol.\n\nThe [AppEngineRouting][google.cloud.tasks.v2.AppEngineRouting] used to\nconstruct the URL that the task is delivered to can be set at the queue-level\nor task-level:\n\n* If [app_engine_routing_override is set on the\nqueue][google.cloud.tasks.v2.Queue.app_engine_routing_override], this value\nis used for all tasks in the queue, no matter what the setting is for the\n[task-level\napp_engine_routing][google.cloud.tasks.v2.AppEngineHttpRequest.app_engine_routing].\n\n\nThe `url` that the task will be sent to is:\n\n* `url =` [host][google.cloud.tasks.v2.AppEngineRouting.host] `+`\n[relative_uri][google.cloud.tasks.v2.AppEngineHttpRequest.relative_uri]\n\nTasks can be dispatched to secure app handlers, unsecure app handlers, and\nURIs restricted with\n[`login:\nadmin`](https://cloud.google.com/appengine/docs/standard/python/config/appref).\nBecause tasks are not run as any user, they cannot be dispatched to URIs\nrestricted with\n[`login:\nrequired`](https://cloud.google.com/appengine/docs/standard/python/config/appref)\nTask dispatches also do not follow redirects.\n\nThe task attempt has succeeded if the app's request handler returns an HTTP\nresponse code in the range [`200` - `299`]. The task attempt has failed if\nthe app's handler returns a non-2xx response code or Cloud Tasks does\nnot receive response before the\n[deadline][google.cloud.tasks.v2.Task.dispatch_deadline]. Failed tasks will\nbe retried according to the [retry\nconfiguration][google.cloud.tasks.v2.Queue.retry_config]. `503` (Service\nUnavailable) is considered an App Engine system error instead of an\napplication error and will cause Cloud Tasks' traffic congestion control to\ntemporarily throttle the queue's dispatches. Unlike other types of task\ntargets, a `429` (Too Many Requests) response from an app handler does not\ncause traffic congestion control to throttle the queue.\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.AppEngineHttpRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.AppEngineHttpRequest"
   :gcp.dev/certification
     {:base-seed 1798637272774
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637272774 :standard 1798637272775 :stress 1798637272776}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:52.802469720Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.tasks.v2.AppEngineRouting :as AppEngineRouting])
  (:import [com.google.cloud.tasks.v2 AppEngineHttpRequest
            AppEngineHttpRequest$Builder HttpMethod]
           [com.google.protobuf ByteString]))

(declare from-edn to-edn)

(defn ^AppEngineHttpRequest from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/AppEngineHttpRequest arg :from-edn)
  (let [builder (AppEngineHttpRequest/newBuilder)]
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
  [^AppEngineHttpRequest arg]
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
      (global/strict! :gcp.tasks.v2/AppEngineHttpRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nApp Engine HTTP request.\n\nThe message defines the HTTP request that is sent to an App Engine app when\nthe task is dispatched.\n\nUsing [AppEngineHttpRequest][google.cloud.tasks.v2.AppEngineHttpRequest]\nrequires\n[`appengine.applications.get`](https://cloud.google.com/appengine/docs/admin-api/access-control)\nGoogle IAM permission for the project\nand the following scope:\n\n`https://www.googleapis.com/auth/cloud-platform`\n\nThe task will be delivered to the App Engine app which belongs to the same\nproject as the queue. For more information, see\n[How Requests are\nRouted](https://cloud.google.com/appengine/docs/standard/python/how-requests-are-routed)\nand how routing is affected by\n[dispatch\nfiles](https://cloud.google.com/appengine/docs/python/config/dispatchref).\nTraffic is encrypted during transport and never leaves Google datacenters.\nBecause this traffic is carried over a communication mechanism internal to\nGoogle, you cannot explicitly set the protocol (for example, HTTP or HTTPS).\nThe request to the handler, however, will appear to have used the HTTP\nprotocol.\n\nThe [AppEngineRouting][google.cloud.tasks.v2.AppEngineRouting] used to\nconstruct the URL that the task is delivered to can be set at the queue-level\nor task-level:\n\n* If [app_engine_routing_override is set on the\nqueue][google.cloud.tasks.v2.Queue.app_engine_routing_override], this value\nis used for all tasks in the queue, no matter what the setting is for the\n[task-level\napp_engine_routing][google.cloud.tasks.v2.AppEngineHttpRequest.app_engine_routing].\n\n\nThe `url` that the task will be sent to is:\n\n* `url =` [host][google.cloud.tasks.v2.AppEngineRouting.host] `+`\n[relative_uri][google.cloud.tasks.v2.AppEngineHttpRequest.relative_uri]\n\nTasks can be dispatched to secure app handlers, unsecure app handlers, and\nURIs restricted with\n[`login:\nadmin`](https://cloud.google.com/appengine/docs/standard/python/config/appref).\nBecause tasks are not run as any user, they cannot be dispatched to URIs\nrestricted with\n[`login:\nrequired`](https://cloud.google.com/appengine/docs/standard/python/config/appref)\nTask dispatches also do not follow redirects.\n\nThe task attempt has succeeded if the app's request handler returns an HTTP\nresponse code in the range [`200` - `299`]. The task attempt has failed if\nthe app's handler returns a non-2xx response code or Cloud Tasks does\nnot receive response before the\n[deadline][google.cloud.tasks.v2.Task.dispatch_deadline]. Failed tasks will\nbe retried according to the [retry\nconfiguration][google.cloud.tasks.v2.Queue.retry_config]. `503` (Service\nUnavailable) is considered an App Engine system error instead of an\napplication error and will cause Cloud Tasks' traffic congestion control to\ntemporarily throttle the queue's dispatches. Unlike other types of task\ntargets, a `429` (Too Many Requests) response from an app handler does not\ncause traffic congestion control to throttle the queue.\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.AppEngineHttpRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/AppEngineHttpRequest}
   [:appEngineRouting
    {:optional true,
     :getter-doc
       "<pre>\nTask-level setting for App Engine routing.\n\n* If [app_engine_routing_override is set on the\nqueue][google.cloud.tasks.v2.Queue.app_engine_routing_override], this\nvalue is used for all tasks in the queue, no matter what the setting is\nfor the [task-level\napp_engine_routing][google.cloud.tasks.v2.AppEngineHttpRequest.app_engine_routing].\n</pre>\n\n<code>.google.cloud.tasks.v2.AppEngineRouting app_engine_routing = 2;</code>\n\n@return The appEngineRouting.",
     :setter-doc
       "<pre>\nTask-level setting for App Engine routing.\n\n* If [app_engine_routing_override is set on the\nqueue][google.cloud.tasks.v2.Queue.app_engine_routing_override], this\nvalue is used for all tasks in the queue, no matter what the setting is\nfor the [task-level\napp_engine_routing][google.cloud.tasks.v2.AppEngineHttpRequest.app_engine_routing].\n</pre>\n\n<code>.google.cloud.tasks.v2.AppEngineRouting app_engine_routing = 2;</code>"}
    :gcp.tasks.v2/AppEngineRouting]
   [:body
    {:optional true,
     :getter-doc
       "<pre>\nHTTP request body.\n\nA request body is allowed only if the HTTP method is POST or PUT. It is\nan error to set a body on a task with an incompatible\n[HttpMethod][google.cloud.tasks.v2.HttpMethod].\n</pre>\n\n<code>bytes body = 5;</code>\n\n@return The body.",
     :setter-doc
       "<pre>\nHTTP request body.\n\nA request body is allowed only if the HTTP method is POST or PUT. It is\nan error to set a body on a task with an incompatible\n[HttpMethod][google.cloud.tasks.v2.HttpMethod].\n</pre>\n\n<code>bytes body = 5;</code>\n\n@param value The body to set.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ByteString]
   [:headers
    {:optional true,
     :getter-doc
       "<pre>\nHTTP request headers.\n\nThis map contains the header field names and values.\nHeaders can be set when the\n[task is created][google.cloud.tasks.v2.CloudTasks.CreateTask].\nRepeated headers are not supported but a header value can contain commas.\n\nCloud Tasks sets some headers to default values:\n\n* `User-Agent`: By default, this header is\n`\"AppEngine-Google; (+http://code.google.com/appengine)\"`.\nThis header can be modified, but Cloud Tasks will append\n`\"AppEngine-Google; (+http://code.google.com/appengine)\"` to the\nmodified `User-Agent`.\n\nIf the task has a [body][google.cloud.tasks.v2.AppEngineHttpRequest.body],\nCloud Tasks sets the following headers:\n\n* `Content-Type`: By default, the `Content-Type` header is set to\n`\"application/octet-stream\"`. The default can be overridden by explicitly\nsetting `Content-Type` to a particular media type when the\n[task is created][google.cloud.tasks.v2.CloudTasks.CreateTask].\nFor example, `Content-Type` can be set to `\"application/json\"`.\n* `Content-Length`: This is computed by Cloud Tasks. This value is\noutput only.   It cannot be changed.\n\nThe headers below cannot be set or overridden:\n\n* `Host`\n* `X-Google-*`\n* `X-AppEngine-*`\n\nIn addition, Cloud Tasks sets some headers when the task is dispatched,\nsuch as headers containing information about the task; see\n[request\nheaders](https://cloud.google.com/tasks/docs/creating-appengine-handlers#reading_request_headers).\nThese headers are set only when the task is dispatched, so they are not\nvisible when the task is returned in a Cloud Tasks response.\n\nAlthough there is no specific limit for the maximum number of headers or\nthe size, there is a limit on the maximum size of the\n[Task][google.cloud.tasks.v2.Task]. For more information, see the\n[CreateTask][google.cloud.tasks.v2.CloudTasks.CreateTask] documentation.\n</pre>\n\n<code>map&lt;string, string&gt; headers = 4;</code>",
     :setter-doc
       "<pre>\nHTTP request headers.\n\nThis map contains the header field names and values.\nHeaders can be set when the\n[task is created][google.cloud.tasks.v2.CloudTasks.CreateTask].\nRepeated headers are not supported but a header value can contain commas.\n\nCloud Tasks sets some headers to default values:\n\n* `User-Agent`: By default, this header is\n`\"AppEngine-Google; (+http://code.google.com/appengine)\"`.\nThis header can be modified, but Cloud Tasks will append\n`\"AppEngine-Google; (+http://code.google.com/appengine)\"` to the\nmodified `User-Agent`.\n\nIf the task has a [body][google.cloud.tasks.v2.AppEngineHttpRequest.body],\nCloud Tasks sets the following headers:\n\n* `Content-Type`: By default, the `Content-Type` header is set to\n`\"application/octet-stream\"`. The default can be overridden by explicitly\nsetting `Content-Type` to a particular media type when the\n[task is created][google.cloud.tasks.v2.CloudTasks.CreateTask].\nFor example, `Content-Type` can be set to `\"application/json\"`.\n* `Content-Length`: This is computed by Cloud Tasks. This value is\noutput only.   It cannot be changed.\n\nThe headers below cannot be set or overridden:\n\n* `Host`\n* `X-Google-*`\n* `X-AppEngine-*`\n\nIn addition, Cloud Tasks sets some headers when the task is dispatched,\nsuch as headers containing information about the task; see\n[request\nheaders](https://cloud.google.com/tasks/docs/creating-appengine-handlers#reading_request_headers).\nThese headers are set only when the task is dispatched, so they are not\nvisible when the task is returned in a Cloud Tasks response.\n\nAlthough there is no specific limit for the maximum number of headers or\nthe size, there is a limit on the maximum size of the\n[Task][google.cloud.tasks.v2.Task]. For more information, see the\n[CreateTask][google.cloud.tasks.v2.CloudTasks.CreateTask] documentation.\n</pre>\n\n<code>map&lt;string, string&gt; headers = 4;</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:httpMethod
    {:optional true,
     :getter-doc
       "<pre>\nThe HTTP method to use for the request. The default is POST.\n\nThe app's request handler for the task's target URL must be able to handle\nHTTP requests with this http_method, otherwise the task attempt fails with\nerror code 405 (Method Not Allowed). See [Writing a push task request\nhandler](https://cloud.google.com/appengine/docs/java/taskqueue/push/creating-handlers#writing_a_push_task_request_handler)\nand the App Engine documentation for your runtime on [How Requests are\nHandled](https://cloud.google.com/appengine/docs/standard/python3/how-requests-are-handled).\n</pre>\n\n<code>.google.cloud.tasks.v2.HttpMethod http_method = 1;</code>\n\n@return The httpMethod.",
     :setter-doc
       "<pre>\nThe HTTP method to use for the request. The default is POST.\n\nThe app's request handler for the task's target URL must be able to handle\nHTTP requests with this http_method, otherwise the task attempt fails with\nerror code 405 (Method Not Allowed). See [Writing a push task request\nhandler](https://cloud.google.com/appengine/docs/java/taskqueue/push/creating-handlers#writing_a_push_task_request_handler)\nand the App Engine documentation for your runtime on [How Requests are\nHandled](https://cloud.google.com/appengine/docs/standard/python3/how-requests-are-handled).\n</pre>\n\n<code>.google.cloud.tasks.v2.HttpMethod http_method = 1;</code>\n\n@param value The httpMethod to set.\n@return This builder for chaining."}
    [:enum {:closed true} "HTTP_METHOD_UNSPECIFIED" "POST" "GET" "HEAD" "PUT"
     "DELETE" "PATCH" "OPTIONS"]]
   [:relativeUri
    {:optional true,
     :getter-doc
       "<pre>\nThe relative URI.\n\nThe relative URI must begin with \"/\" and must be a valid HTTP relative URI.\nIt can contain a path and query string arguments.\nIf the relative URI is empty, then the root path \"/\" will be used.\nNo spaces are allowed, and the maximum length allowed is 2083 characters.\n</pre>\n\n<code>string relative_uri = 3;</code>\n\n@return The relativeUri.",
     :setter-doc
       "<pre>\nThe relative URI.\n\nThe relative URI must begin with \"/\" and must be a valid HTTP relative URI.\nIt can contain a path and query string arguments.\nIf the relative URI is empty, then the root path \"/\" will be used.\nNo spaces are allowed, and the maximum length allowed is 2083 characters.\n</pre>\n\n<code>string relative_uri = 3;</code>\n\n@param value The relativeUri to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.AppEngineHttpRequest"
                          {:gcp.tasks.v2/AppEngineHttpRequest schema})