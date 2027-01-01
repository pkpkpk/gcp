;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.HttpTarget
  {:doc
     "<pre>\nHttp target. The job will be pushed to the job handler by means of\nan HTTP request via an\n[http_method][google.cloud.scheduler.v1.HttpTarget.http_method] such as HTTP\nPOST, HTTP GET, etc. The job is acknowledged by means of an HTTP\nresponse code in the range [200 - 299]. A failure to receive a response\nconstitutes a failed execution. For a redirected request, the response\nreturned by the redirected request is considered.\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.HttpTarget}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.scheduler.v1.HttpTarget"
   :gcp.dev/certification
     {:base-seed 1798637263868
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798637263868 :standard 1798637263869 :stress 1798637263870}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:43.911785193Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let seq
                   simple-keyword? some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.scheduler.v1.OAuthToken :as OAuthToken]
            [gcp.scheduler.v1.OidcToken :as OidcToken])
  (:import [com.google.cloud.scheduler.v1 HttpMethod HttpTarget
            HttpTarget$AuthorizationHeaderCase HttpTarget$Builder]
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
    :gcp/key :gcp.scheduler.v1/HttpTarget.AuthorizationHeaderCase} "OAUTH_TOKEN"
   "OIDC_TOKEN" "AUTHORIZATIONHEADER_NOT_SET"])

(defn ^HttpTarget from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/HttpTarget arg :from-edn)
  (let [builder (HttpTarget/newBuilder)]
    (when (some? (get arg :body))
      (.setBody builder (protobuf/ByteString-from-edn (get arg :body))))
    (when (seq (get arg :headers))
      (.putAllHeaders builder (global/stringify-keys (get arg :headers))))
    (when (some? (get arg :httpMethod))
      (.setHttpMethod builder (HttpMethod/valueOf (get arg :httpMethod))))
    (when (some? (get arg :uri)) (.setUri builder (get arg :uri)))
    (cond (contains? arg :oauthToken)
            (.setOauthToken builder (OAuthToken/from-edn (get arg :oauthToken)))
          (contains? arg :oidcToken)
            (.setOidcToken builder (OidcToken/from-edn (get arg :oidcToken))))
    (.build builder)))

(defn to-edn
  [^HttpTarget arg]
  (when arg
    (let [res (let [res (cond-> {:uri (.getUri arg)}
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
      (global/strict! :gcp.scheduler.v1/HttpTarget res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nHttp target. The job will be pushed to the job handler by means of\nan HTTP request via an\n[http_method][google.cloud.scheduler.v1.HttpTarget.http_method] such as HTTP\nPOST, HTTP GET, etc. The job is acknowledged by means of an HTTP\nresponse code in the range [200 - 299]. A failure to receive a response\nconstitutes a failed execution. For a redirected request, the response\nreturned by the redirected request is considered.\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.HttpTarget}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.scheduler.v1/HttpTarget}
   [:map {:closed true}
    [:body
     {:optional true,
      :getter-doc
        "<pre>\nHTTP request body. A request body is allowed only if the HTTP\nmethod is POST, PUT, or PATCH. It is an error to set body on a job with an\nincompatible [HttpMethod][google.cloud.scheduler.v1.HttpMethod].\n</pre>\n\n<code>bytes body = 4;</code>\n\n@return The body.",
      :setter-doc
        "<pre>\nHTTP request body. A request body is allowed only if the HTTP\nmethod is POST, PUT, or PATCH. It is an error to set body on a job with an\nincompatible [HttpMethod][google.cloud.scheduler.v1.HttpMethod].\n</pre>\n\n<code>bytes body = 4;</code>\n\n@param value The body to set.\n@return This builder for chaining."}
     :gcp.foreign.com.google.protobuf/ByteString]
    [:headers
     {:optional true,
      :getter-doc
        "<pre>\nHTTP request headers.\n\nThis map contains the header field names and values.\n\nThe user can specify HTTP request headers to send with the job's\nHTTP request. Repeated headers are not supported, but a header value can\ncontain commas.\n\nThe following headers represent a subset of the headers\nthat accompany the job's HTTP request. Some HTTP request\nheaders are ignored or replaced. A partial list of headers that\nare ignored or replaced is below:\n\n* Host: This will be computed by Cloud Scheduler and derived from\n[uri][google.cloud.scheduler.v1.HttpTarget.uri].\n* `Content-Length`: This will be computed by Cloud Scheduler.\n* `User-Agent`: This will be set to `\"Google-Cloud-Scheduler\"`.\n* `X-Google-*`: Google internal use only.\n* `X-AppEngine-*`: Google internal use only.\n* `X-CloudScheduler`: This header will be set to true.\n* `X-CloudScheduler-JobName`: This header will contain the job name.\n* `X-CloudScheduler-ScheduleTime`: For Cloud Scheduler jobs specified in\nthe unix-cron format, this header will contain the job schedule as an\noffset of UTC parsed according to RFC3339.\n\nIf the job has a [body][google.cloud.scheduler.v1.HttpTarget.body] and the\nfollowing headers are not set by the user, Cloud Scheduler sets default\nvalues:\n\n* `Content-Type`: This will be set to `\"application/octet-stream\"`. You\ncan override this default by explicitly setting `Content-Type` to a\nparticular media type when creating the job. For example, you can set\n`Content-Type` to `\"application/json\"`.\n\nThe total size of headers must be less than 80KB.\n</pre>\n\n<code>map&lt;string, string&gt; headers = 3;</code>",
      :setter-doc
        "<pre>\nHTTP request headers.\n\nThis map contains the header field names and values.\n\nThe user can specify HTTP request headers to send with the job's\nHTTP request. Repeated headers are not supported, but a header value can\ncontain commas.\n\nThe following headers represent a subset of the headers\nthat accompany the job's HTTP request. Some HTTP request\nheaders are ignored or replaced. A partial list of headers that\nare ignored or replaced is below:\n\n* Host: This will be computed by Cloud Scheduler and derived from\n[uri][google.cloud.scheduler.v1.HttpTarget.uri].\n* `Content-Length`: This will be computed by Cloud Scheduler.\n* `User-Agent`: This will be set to `\"Google-Cloud-Scheduler\"`.\n* `X-Google-*`: Google internal use only.\n* `X-AppEngine-*`: Google internal use only.\n* `X-CloudScheduler`: This header will be set to true.\n* `X-CloudScheduler-JobName`: This header will contain the job name.\n* `X-CloudScheduler-ScheduleTime`: For Cloud Scheduler jobs specified in\nthe unix-cron format, this header will contain the job schedule as an\noffset of UTC parsed according to RFC3339.\n\nIf the job has a [body][google.cloud.scheduler.v1.HttpTarget.body] and the\nfollowing headers are not set by the user, Cloud Scheduler sets default\nvalues:\n\n* `Content-Type`: This will be set to `\"application/octet-stream\"`. You\ncan override this default by explicitly setting `Content-Type` to a\nparticular media type when creating the job. For example, you can set\n`Content-Type` to `\"application/json\"`.\n\nThe total size of headers must be less than 80KB.\n</pre>\n\n<code>map&lt;string, string&gt; headers = 3;</code>"}
     [:map-of [:or simple-keyword? [:string {:min 1}]]
      [:string {:min 1, :gen/max 1}]]]
    [:httpMethod
     {:optional true,
      :getter-doc
        "<pre>\nWhich HTTP method to use for the request.\n</pre>\n\n<code>.google.cloud.scheduler.v1.HttpMethod http_method = 2;</code>\n\n@return The httpMethod.",
      :setter-doc
        "<pre>\nWhich HTTP method to use for the request.\n</pre>\n\n<code>.google.cloud.scheduler.v1.HttpMethod http_method = 2;</code>\n\n@param value The httpMethod to set.\n@return This builder for chaining."}
     [:enum {:closed true} "HTTP_METHOD_UNSPECIFIED" "POST" "GET" "HEAD" "PUT"
      "DELETE" "PATCH" "OPTIONS"]]
    [:oauthToken
     {:optional true,
      :getter-doc
        "<pre>\nIf specified, an\n[OAuth token](https://developers.google.com/identity/protocols/OAuth2)\nwill be generated and attached as an `Authorization` header in the HTTP\nrequest.\n\nThis type of authorization should generally only be used when calling\nGoogle APIs hosted on *.googleapis.com.\n</pre>\n\n<code>.google.cloud.scheduler.v1.OAuthToken oauth_token = 5;</code>\n\n@return The oauthToken.",
      :setter-doc
        "<pre>\nIf specified, an\n[OAuth token](https://developers.google.com/identity/protocols/OAuth2)\nwill be generated and attached as an `Authorization` header in the HTTP\nrequest.\n\nThis type of authorization should generally only be used when calling\nGoogle APIs hosted on *.googleapis.com.\n</pre>\n\n<code>.google.cloud.scheduler.v1.OAuthToken oauth_token = 5;</code>"}
     :gcp.scheduler.v1/OAuthToken]
    [:oidcToken
     {:optional true,
      :getter-doc
        "<pre>\nIf specified, an\n[OIDC](https://developers.google.com/identity/protocols/OpenIDConnect)\ntoken will be generated and attached as an `Authorization` header in the\nHTTP request.\n\nThis type of authorization can be used for many scenarios, including\ncalling Cloud Run, or endpoints where you intend to validate the token\nyourself.\n</pre>\n\n<code>.google.cloud.scheduler.v1.OidcToken oidc_token = 6;</code>\n\n@return The oidcToken.",
      :setter-doc
        "<pre>\nIf specified, an\n[OIDC](https://developers.google.com/identity/protocols/OpenIDConnect)\ntoken will be generated and attached as an `Authorization` header in the\nHTTP request.\n\nThis type of authorization can be used for many scenarios, including\ncalling Cloud Run, or endpoints where you intend to validate the token\nyourself.\n</pre>\n\n<code>.google.cloud.scheduler.v1.OidcToken oidc_token = 6;</code>"}
     :gcp.scheduler.v1/OidcToken]
    [:uri
     {:getter-doc
        "<pre>\nRequired. The full URI path that the request will be sent to. This string\nmust begin with either \"http://\" or \"https://\". Some examples of\nvalid values for [uri][google.cloud.scheduler.v1.HttpTarget.uri] are:\n`http://acme.com` and `https://acme.com/sales:8080`. Cloud Scheduler will\nencode some characters for safety and compatibility. The maximum allowed\nURL length is 2083 characters after encoding.\n</pre>\n\n<code>string uri = 1;</code>\n\n@return The uri.",
      :setter-doc
        "<pre>\nRequired. The full URI path that the request will be sent to. This string\nmust begin with either \"http://\" or \"https://\". Some examples of\nvalid values for [uri][google.cloud.scheduler.v1.HttpTarget.uri] are:\n`http://acme.com` and `https://acme.com/sales:8080`. Cloud Scheduler will\nencode some characters for safety and compatibility. The maximum allowed\nURL length is 2083 characters after encoding.\n</pre>\n\n<code>string uri = 1;</code>\n\n@param value The uri to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:oauthToken :oidcToken}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:oauthToken :oidcToken}))
                 1)))]])

(global/include-registry! "gcp.scheduler.v1.HttpTarget"
                          {:gcp.scheduler.v1/HttpTarget schema,
                           :gcp.scheduler.v1/HttpTarget.AuthorizationHeaderCase
                             AuthorizationHeaderCase-schema})