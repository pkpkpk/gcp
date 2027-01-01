;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.HttpRequest
  {:doc
     "<pre>\nHTTP request.\n\nThe task will be pushed to the worker as an HTTP request. If the worker\nor the redirected worker acknowledges the task by returning a successful HTTP\nresponse code ([`200` - `299`]), the task will be removed from the queue. If\nany other HTTP response code is returned or no response is received, the\ntask will be retried according to the following:\n\n* User-specified throttling: [retry\nconfiguration][google.cloud.tasks.v2.Queue.retry_config],\n[rate limits][google.cloud.tasks.v2.Queue.rate_limits], and the [queue's\nstate][google.cloud.tasks.v2.Queue.state].\n\n* System throttling: To prevent the worker from overloading, Cloud Tasks may\ntemporarily reduce the queue's effective rate. User-specified settings\nwill not be changed.\n\nSystem throttling happens because:\n\n* Cloud Tasks backs off on all errors. Normally the backoff specified in\n[rate limits][google.cloud.tasks.v2.Queue.rate_limits] will be used. But\nif the worker returns `429` (Too Many Requests), `503` (Service\nUnavailable), or the rate of errors is high, Cloud Tasks will use a\nhigher backoff rate. The retry specified in the `Retry-After` HTTP\nresponse header is considered.\n\n* To prevent traffic spikes and to smooth sudden increases in traffic,\ndispatches ramp up slowly when the queue is newly created or idle and\nif large numbers of tasks suddenly become available to dispatch (due to\nspikes in create task rates, the queue being unpaused, or many tasks\nthat are scheduled at the same time).\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.HttpRequest}"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.HttpRequest"
   :gcp.dev/certification
     {:base-seed 1798637272940
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637272940 :standard 1798637272941 :stress 1798637272942}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:52.983726289Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let seq
                   simple-keyword? some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.tasks.v2.OAuthToken :as OAuthToken]
            [gcp.tasks.v2.OidcToken :as OidcToken])
  (:import [com.google.cloud.tasks.v2 HttpMethod HttpRequest
            HttpRequest$AuthorizationHeaderCase HttpRequest$Builder]
           [com.google.protobuf ByteString]))

(declare from-edn
         to-edn
         AuthorizationHeaderCase-from-edn
         AuthorizationHeaderCase-to-edn)

(def AuthorizationHeaderCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.tasks.v2/HttpRequest.AuthorizationHeaderCase} "OAUTH_TOKEN"
   "OIDC_TOKEN" "AUTHORIZATIONHEADER_NOT_SET"])

(defn ^HttpRequest from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/HttpRequest arg :from-edn)
  (let [builder (HttpRequest/newBuilder)]
    (when (some? (get arg :body))
      (.setBody builder (protobuf/ByteString-from-edn (get arg :body))))
    (when (seq (get arg :headers))
      (.putAllHeaders builder (global/stringify-keys (get arg :headers))))
    (when (some? (get arg :httpMethod))
      (.setHttpMethod builder (HttpMethod/valueOf (get arg :httpMethod))))
    (when (some? (get arg :url)) (.setUrl builder (get arg :url)))
    (cond (contains? arg :oauthToken)
            (.setOauthToken builder (OAuthToken/from-edn (get arg :oauthToken)))
          (contains? arg :oidcToken)
            (.setOidcToken builder (OidcToken/from-edn (get arg :oidcToken))))
    (.build builder)))

(defn to-edn
  [^HttpRequest arg]
  (when arg
    (let [res (let [res (cond-> {:url (.getUrl arg)}
                          (.getBody arg) (assoc :body
                                           (protobuf/ByteString-to-edn (.getBody
                                                                         arg)))
                          (seq (.getHeadersMap arg)) (assoc :headers
                                                       (global/keywordize-keys
                                                         (.getHeadersMap arg)))
                          (.getHttpMethod arg) (assoc :httpMethod
                                                 (.name (.getHttpMethod arg))))
                    res (case (.name (.getAuthorizationHeaderCase arg))
                          "OAUTH_TOKEN" (assoc res
                                          :oauthToken (OAuthToken/to-edn
                                                        (.getOauthToken arg)))
                          "OIDC_TOKEN" (assoc res
                                         :oidcToken (OidcToken/to-edn
                                                      (.getOidcToken arg)))
                          res)]
                res)]
      (global/strict! :gcp.tasks.v2/HttpRequest res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nHTTP request.\n\nThe task will be pushed to the worker as an HTTP request. If the worker\nor the redirected worker acknowledges the task by returning a successful HTTP\nresponse code ([`200` - `299`]), the task will be removed from the queue. If\nany other HTTP response code is returned or no response is received, the\ntask will be retried according to the following:\n\n* User-specified throttling: [retry\nconfiguration][google.cloud.tasks.v2.Queue.retry_config],\n[rate limits][google.cloud.tasks.v2.Queue.rate_limits], and the [queue's\nstate][google.cloud.tasks.v2.Queue.state].\n\n* System throttling: To prevent the worker from overloading, Cloud Tasks may\ntemporarily reduce the queue's effective rate. User-specified settings\nwill not be changed.\n\nSystem throttling happens because:\n\n* Cloud Tasks backs off on all errors. Normally the backoff specified in\n[rate limits][google.cloud.tasks.v2.Queue.rate_limits] will be used. But\nif the worker returns `429` (Too Many Requests), `503` (Service\nUnavailable), or the rate of errors is high, Cloud Tasks will use a\nhigher backoff rate. The retry specified in the `Retry-After` HTTP\nresponse header is considered.\n\n* To prevent traffic spikes and to smooth sudden increases in traffic,\ndispatches ramp up slowly when the queue is newly created or idle and\nif large numbers of tasks suddenly become available to dispatch (due to\nspikes in create task rates, the queue being unpaused, or many tasks\nthat are scheduled at the same time).\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.HttpRequest}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.tasks.v2/HttpRequest}
   [:map {:closed true}
    [:body
     {:optional true,
      :getter-doc
        "<pre>\nHTTP request body.\n\nA request body is allowed only if the\n[HTTP method][google.cloud.tasks.v2.HttpRequest.http_method] is POST, PUT,\nor PATCH. It is an error to set body on a task with an incompatible\n[HttpMethod][google.cloud.tasks.v2.HttpMethod].\n</pre>\n\n<code>bytes body = 4;</code>\n\n@return The body.",
      :setter-doc
        "<pre>\nHTTP request body.\n\nA request body is allowed only if the\n[HTTP method][google.cloud.tasks.v2.HttpRequest.http_method] is POST, PUT,\nor PATCH. It is an error to set body on a task with an incompatible\n[HttpMethod][google.cloud.tasks.v2.HttpMethod].\n</pre>\n\n<code>bytes body = 4;</code>\n\n@param value The body to set.\n@return This builder for chaining."}
     :gcp.foreign.com.google.protobuf/ByteString]
    [:headers
     {:optional true,
      :getter-doc
        "<pre>\nHTTP request headers.\n\nThis map contains the header field names and values.\nHeaders can be set when the\n[task is created][google.cloud.tasks.v2.CloudTasks.CreateTask].\n\nThese headers represent a subset of the headers that will accompany the\ntask's HTTP request. Some HTTP request headers will be ignored or replaced.\n\nA partial list of headers that will be ignored or replaced is:\n\n* Host: This will be computed by Cloud Tasks and derived from\n[HttpRequest.url][google.cloud.tasks.v2.HttpRequest.url].\n* Content-Length: This will be computed by Cloud Tasks.\n* User-Agent: This will be set to `\"Google-Cloud-Tasks\"`.\n* `X-Google-*`: Google use only.\n* `X-AppEngine-*`: Google use only.\n\n`Content-Type` won't be set by Cloud Tasks. You can explicitly set\n`Content-Type` to a media type when the\n[task is created][google.cloud.tasks.v2.CloudTasks.CreateTask].\nFor example, `Content-Type` can be set to `\"application/octet-stream\"` or\n`\"application/json\"`.\n\nHeaders which can have multiple values (according to RFC2616) can be\nspecified using comma-separated values.\n\nThe size of the headers must be less than 80KB.\n</pre>\n\n<code>map&lt;string, string&gt; headers = 3;</code>",
      :setter-doc
        "<pre>\nHTTP request headers.\n\nThis map contains the header field names and values.\nHeaders can be set when the\n[task is created][google.cloud.tasks.v2.CloudTasks.CreateTask].\n\nThese headers represent a subset of the headers that will accompany the\ntask's HTTP request. Some HTTP request headers will be ignored or replaced.\n\nA partial list of headers that will be ignored or replaced is:\n\n* Host: This will be computed by Cloud Tasks and derived from\n[HttpRequest.url][google.cloud.tasks.v2.HttpRequest.url].\n* Content-Length: This will be computed by Cloud Tasks.\n* User-Agent: This will be set to `\"Google-Cloud-Tasks\"`.\n* `X-Google-*`: Google use only.\n* `X-AppEngine-*`: Google use only.\n\n`Content-Type` won't be set by Cloud Tasks. You can explicitly set\n`Content-Type` to a media type when the\n[task is created][google.cloud.tasks.v2.CloudTasks.CreateTask].\nFor example, `Content-Type` can be set to `\"application/octet-stream\"` or\n`\"application/json\"`.\n\nHeaders which can have multiple values (according to RFC2616) can be\nspecified using comma-separated values.\n\nThe size of the headers must be less than 80KB.\n</pre>\n\n<code>map&lt;string, string&gt; headers = 3;</code>"}
     [:map-of [:or simple-keyword? [:string {:min 1}]]
      [:string {:min 1, :gen/max 1}]]]
    [:httpMethod
     {:optional true,
      :getter-doc
        "<pre>\nThe HTTP method to use for the request. The default is POST.\n</pre>\n\n<code>.google.cloud.tasks.v2.HttpMethod http_method = 2;</code>\n\n@return The httpMethod.",
      :setter-doc
        "<pre>\nThe HTTP method to use for the request. The default is POST.\n</pre>\n\n<code>.google.cloud.tasks.v2.HttpMethod http_method = 2;</code>\n\n@param value The httpMethod to set.\n@return This builder for chaining."}
     [:enum {:closed true} "HTTP_METHOD_UNSPECIFIED" "POST" "GET" "HEAD" "PUT"
      "DELETE" "PATCH" "OPTIONS"]]
    [:oauthToken
     {:optional true,
      :getter-doc
        "<pre>\nIf specified, an\n[OAuth token](https://developers.google.com/identity/protocols/OAuth2)\nwill be generated and attached as an `Authorization` header in the HTTP\nrequest.\n\nThis type of authorization should generally only be used when calling\nGoogle APIs hosted on *.googleapis.com.\n</pre>\n\n<code>.google.cloud.tasks.v2.OAuthToken oauth_token = 5;</code>\n\n@return The oauthToken.",
      :setter-doc
        "<pre>\nIf specified, an\n[OAuth token](https://developers.google.com/identity/protocols/OAuth2)\nwill be generated and attached as an `Authorization` header in the HTTP\nrequest.\n\nThis type of authorization should generally only be used when calling\nGoogle APIs hosted on *.googleapis.com.\n</pre>\n\n<code>.google.cloud.tasks.v2.OAuthToken oauth_token = 5;</code>"}
     :gcp.tasks.v2/OAuthToken]
    [:oidcToken
     {:optional true,
      :getter-doc
        "<pre>\nIf specified, an\n[OIDC](https://developers.google.com/identity/protocols/OpenIDConnect)\ntoken will be generated and attached as an `Authorization` header in the\nHTTP request.\n\nThis type of authorization can be used for many scenarios, including\ncalling Cloud Run, or endpoints where you intend to validate the token\nyourself.\n</pre>\n\n<code>.google.cloud.tasks.v2.OidcToken oidc_token = 6;</code>\n\n@return The oidcToken.",
      :setter-doc
        "<pre>\nIf specified, an\n[OIDC](https://developers.google.com/identity/protocols/OpenIDConnect)\ntoken will be generated and attached as an `Authorization` header in the\nHTTP request.\n\nThis type of authorization can be used for many scenarios, including\ncalling Cloud Run, or endpoints where you intend to validate the token\nyourself.\n</pre>\n\n<code>.google.cloud.tasks.v2.OidcToken oidc_token = 6;</code>"}
     :gcp.tasks.v2/OidcToken]
    [:url
     {:getter-doc
        "<pre>\nRequired. The full url path that the request will be sent to.\n\nThis string must begin with either \"http://\" or \"https://\". Some examples\nare: `http://acme.com` and `https://acme.com/sales:8080`. Cloud Tasks will\nencode some characters for safety and compatibility. The maximum allowed\nURL length is 2083 characters after encoding.\n\nThe `Location` header response from a redirect response [`300` - `399`]\nmay be followed. The redirect is not counted as a separate attempt.\n</pre>\n\n<code>string url = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The url.",
      :setter-doc
        "<pre>\nRequired. The full url path that the request will be sent to.\n\nThis string must begin with either \"http://\" or \"https://\". Some examples\nare: `http://acme.com` and `https://acme.com/sales:8080`. Cloud Tasks will\nencode some characters for safety and compatibility. The maximum allowed\nURL length is 2083 characters after encoding.\n\nThe `Location` header response from a redirect response [`300` - `399`]\nmay be followed. The redirect is not counted as a separate attempt.\n</pre>\n\n<code>string url = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The url to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:oauthToken :oidcToken}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:oauthToken :oidcToken}))
                 1)))]])

(global/include-registry! "gcp.tasks.v2.HttpRequest"
                          {:gcp.tasks.v2/HttpRequest schema,
                           :gcp.tasks.v2/HttpRequest.AuthorizationHeaderCase
                             AuthorizationHeaderCase-schema})