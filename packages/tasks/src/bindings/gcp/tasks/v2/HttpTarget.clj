;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.HttpTarget
  {:doc
     "<pre>\nHTTP target.\n\nWhen specified at the [Queue][google.cloud.tasks.v2.Queue] level, all tasks\nwith [HttpRequest][google.cloud.tasks.v2.HttpRequest] are overridden\naccording to the target.\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.HttpTarget}"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.HttpTarget"
   :gcp.dev/certification
     {:base-seed 1798637273922
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637273922 :standard 1798637273923 :stress 1798637273924}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:53.957499846Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let mapv
                   not= seq some->> some? when])
  (:require [gcp.global :as global]
            [gcp.tasks.v2.OAuthToken :as OAuthToken]
            [gcp.tasks.v2.OidcToken :as OidcToken]
            [gcp.tasks.v2.UriOverride :as UriOverride])
  (:import [com.google.cloud.tasks.v2 HttpMethod HttpTarget
            HttpTarget$AuthorizationHeaderCase HttpTarget$Builder
            HttpTarget$Header HttpTarget$Header$Builder
            HttpTarget$HeaderOverride HttpTarget$HeaderOverride$Builder]))

(declare from-edn
         to-edn
         Header-from-edn
         Header-to-edn
         HeaderOverride-from-edn
         HeaderOverride-to-edn
         AuthorizationHeaderCase-from-edn
         AuthorizationHeaderCase-to-edn)

(defn ^HttpTarget$Header Header-from-edn
  [arg]
  (let [builder (HttpTarget$Header/newBuilder)]
    (when (some? (get arg :key)) (.setKey builder (get arg :key)))
    (when (some? (get arg :value)) (.setValue builder (get arg :value)))
    (.build builder)))

(defn Header-to-edn
  [^HttpTarget$Header arg]
  (when arg
    (cond-> {}
      (some->> (.getKey arg)
               (not= ""))
        (assoc :key (.getKey arg))
      (some->> (.getValue arg)
               (not= ""))
        (assoc :value (.getValue arg)))))

(def Header-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDefines a header message. A header can have a key and a value.\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.HttpTarget.Header}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.tasks.v2/HttpTarget.Header}
   [:key
    {:optional true,
     :getter-doc
       "<pre>\nThe Key of the header.\n</pre>\n\n<code>string key = 1;</code>\n\n@return The key.",
     :setter-doc
       "<pre>\nThe Key of the header.\n</pre>\n\n<code>string key = 1;</code>\n\n@param value The key to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:value
    {:optional true,
     :getter-doc
       "<pre>\nThe Value of the header.\n</pre>\n\n<code>string value = 2;</code>\n\n@return The value.",
     :setter-doc
       "<pre>\nThe Value of the header.\n</pre>\n\n<code>string value = 2;</code>\n\n@param value The value to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(defn ^HttpTarget$HeaderOverride HeaderOverride-from-edn
  [arg]
  (let [builder (HttpTarget$HeaderOverride/newBuilder)]
    (when (some? (get arg :header))
      (.setHeader builder (Header-from-edn (get arg :header))))
    (.build builder)))

(defn HeaderOverride-to-edn
  [^HttpTarget$HeaderOverride arg]
  (when arg
    (cond-> {}
      (.hasHeader arg) (assoc :header (Header-to-edn (.getHeader arg))))))

(def HeaderOverride-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nWraps the Header object.\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.HttpTarget.HeaderOverride}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.tasks.v2/HttpTarget.HeaderOverride}
   [:header
    {:optional true,
     :getter-doc
       "<pre>\nHeader embodying a key and a value.\n\nDo not put business sensitive or personally identifying data in the HTTP\nHeader Override Configuration or other similar fields in accordance with\nSection 12 (Resource Fields) of the\n[Service Specific Terms](https://cloud.google.com/terms/service-terms).\n</pre>\n\n<code>.google.cloud.tasks.v2.HttpTarget.Header header = 1;</code>\n\n@return The header.",
     :setter-doc
       "<pre>\nHeader embodying a key and a value.\n\nDo not put business sensitive or personally identifying data in the HTTP\nHeader Override Configuration or other similar fields in accordance with\nSection 12 (Resource Fields) of the\n[Service Specific Terms](https://cloud.google.com/terms/service-terms).\n</pre>\n\n<code>.google.cloud.tasks.v2.HttpTarget.Header header = 1;</code>"}
    [:ref :gcp.tasks.v2/HttpTarget.Header]]])

(def AuthorizationHeaderCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.tasks.v2/HttpTarget.AuthorizationHeaderCase} "OAUTH_TOKEN"
   "OIDC_TOKEN" "AUTHORIZATIONHEADER_NOT_SET"])

(defn ^HttpTarget from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/HttpTarget arg :from-edn)
  (let [builder (HttpTarget/newBuilder)]
    (when (seq (get arg :headerOverrides))
      (.addAllHeaderOverrides builder
                              (mapv HeaderOverride-from-edn
                                (get arg :headerOverrides))))
    (when (some? (get arg :httpMethod))
      (.setHttpMethod builder (HttpMethod/valueOf (get arg :httpMethod))))
    (when (some? (get arg :uriOverride))
      (.setUriOverride builder (UriOverride/from-edn (get arg :uriOverride))))
    (cond (contains? arg :oauthToken)
            (.setOauthToken builder (OAuthToken/from-edn (get arg :oauthToken)))
          (contains? arg :oidcToken)
            (.setOidcToken builder (OidcToken/from-edn (get arg :oidcToken))))
    (.build builder)))

(defn to-edn
  [^HttpTarget arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (seq (.getHeaderOverridesList arg))
                            (assoc :headerOverrides
                              (mapv HeaderOverride-to-edn
                                (.getHeaderOverridesList arg)))
                          (.getHttpMethod arg) (assoc :httpMethod
                                                 (.name (.getHttpMethod arg)))
                          (.hasUriOverride arg) (assoc :uriOverride
                                                  (UriOverride/to-edn
                                                    (.getUriOverride arg))))
                    res (case (.name (.getAuthorizationHeaderCase arg))
                          "OAUTH_TOKEN" (assoc res
                                          :oauthToken (OAuthToken/to-edn
                                                        (.getOauthToken arg)))
                          "OIDC_TOKEN" (assoc res
                                         :oidcToken (OidcToken/to-edn
                                                      (.getOidcToken arg)))
                          res)]
                res)]
      (global/strict! :gcp.tasks.v2/HttpTarget res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nHTTP target.\n\nWhen specified at the [Queue][google.cloud.tasks.v2.Queue] level, all tasks\nwith [HttpRequest][google.cloud.tasks.v2.HttpRequest] are overridden\naccording to the target.\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.HttpTarget}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.tasks.v2/HttpTarget}
   [:map {:closed true}
    [:headerOverrides
     {:optional true,
      :getter-doc
        "<pre>\nHTTP target headers.\n\nThis map contains the header field names and values.\nHeaders will be set when running the\n[CreateTask][google.cloud.tasks.v2.CloudTasks.CreateTask] and/or\n[BufferTask][google.cloud.tasks.v2.CloudTasks.BufferTask].\n\nThese headers represent a subset of the headers that will be configured for\nthe task's HTTP request. Some HTTP request headers will be ignored or\nreplaced.\n\nA partial list of headers that will be ignored or replaced is:\n* Several predefined headers, prefixed with \"X-CloudTasks-\", can\nbe used to define properties of the task.\n* Host: This will be computed by Cloud Tasks and derived from\n[HttpRequest.url][google.cloud.tasks.v2.Target.HttpRequest.url].\n* Content-Length: This will be computed by Cloud Tasks.\n\n`Content-Type` won't be set by Cloud Tasks. You can explicitly set\n`Content-Type` to a media type when the\n[task is created][google.cloud.tasks.v2.CloudTasks.CreateTask].\nFor example, `Content-Type` can be set to `\"application/octet-stream\"` or\n`\"application/json\"`. The default value is set to `\"application/json\"`.\n\n* User-Agent: This will be set to `\"Google-Cloud-Tasks\"`.\n\nHeaders which can have multiple values (according to RFC2616) can be\nspecified using comma-separated values.\n\nThe size of the headers must be less than 80KB.\nQueue-level headers to override headers of all the tasks in the queue.\n\nDo not put business sensitive or personally identifying data in the HTTP\nHeader Override Configuration or other similar fields in accordance with\nSection 12 (Resource Fields) of the\n[Service Specific Terms](https://cloud.google.com/terms/service-terms).\n</pre>\n\n<code>repeated .google.cloud.tasks.v2.HttpTarget.HeaderOverride header_overrides = 3;</code>",
      :setter-doc
        "<pre>\nHTTP target headers.\n\nThis map contains the header field names and values.\nHeaders will be set when running the\n[CreateTask][google.cloud.tasks.v2.CloudTasks.CreateTask] and/or\n[BufferTask][google.cloud.tasks.v2.CloudTasks.BufferTask].\n\nThese headers represent a subset of the headers that will be configured for\nthe task's HTTP request. Some HTTP request headers will be ignored or\nreplaced.\n\nA partial list of headers that will be ignored or replaced is:\n* Several predefined headers, prefixed with \"X-CloudTasks-\", can\nbe used to define properties of the task.\n* Host: This will be computed by Cloud Tasks and derived from\n[HttpRequest.url][google.cloud.tasks.v2.Target.HttpRequest.url].\n* Content-Length: This will be computed by Cloud Tasks.\n\n`Content-Type` won't be set by Cloud Tasks. You can explicitly set\n`Content-Type` to a media type when the\n[task is created][google.cloud.tasks.v2.CloudTasks.CreateTask].\nFor example, `Content-Type` can be set to `\"application/octet-stream\"` or\n`\"application/json\"`. The default value is set to `\"application/json\"`.\n\n* User-Agent: This will be set to `\"Google-Cloud-Tasks\"`.\n\nHeaders which can have multiple values (according to RFC2616) can be\nspecified using comma-separated values.\n\nThe size of the headers must be less than 80KB.\nQueue-level headers to override headers of all the tasks in the queue.\n\nDo not put business sensitive or personally identifying data in the HTTP\nHeader Override Configuration or other similar fields in accordance with\nSection 12 (Resource Fields) of the\n[Service Specific Terms](https://cloud.google.com/terms/service-terms).\n</pre>\n\n<code>repeated .google.cloud.tasks.v2.HttpTarget.HeaderOverride header_overrides = 3;</code>"}
     [:sequential {:min 1, :gen/max 2}
      [:ref :gcp.tasks.v2/HttpTarget.HeaderOverride]]]
    [:httpMethod
     {:optional true,
      :getter-doc
        "<pre>\nThe HTTP method to use for the request.\n\nWhen specified, it overrides\n[HttpRequest][google.cloud.tasks.v2.HttpTarget.http_method] for the task.\nNote that if the value is set to [HttpMethod][GET] the [HttpRequest][body]\nof the task will be ignored at execution time.\n</pre>\n\n<code>.google.cloud.tasks.v2.HttpMethod http_method = 2;</code>\n\n@return The httpMethod.",
      :setter-doc
        "<pre>\nThe HTTP method to use for the request.\n\nWhen specified, it overrides\n[HttpRequest][google.cloud.tasks.v2.HttpTarget.http_method] for the task.\nNote that if the value is set to [HttpMethod][GET] the [HttpRequest][body]\nof the task will be ignored at execution time.\n</pre>\n\n<code>.google.cloud.tasks.v2.HttpMethod http_method = 2;</code>\n\n@param value The httpMethod to set.\n@return This builder for chaining."}
     [:enum {:closed true} "HTTP_METHOD_UNSPECIFIED" "POST" "GET" "HEAD" "PUT"
      "DELETE" "PATCH" "OPTIONS"]]
    [:oauthToken
     {:optional true,
      :getter-doc
        "<pre>\nIf specified, an\n[OAuth token](https://developers.google.com/identity/protocols/OAuth2)\nis generated and attached as the `Authorization` header in the HTTP\nrequest.\n\nThis type of authorization should generally be used only when calling\nGoogle APIs hosted on *.googleapis.com. Note that both the service\naccount email and the scope MUST be specified when using the queue-level\nauthorization override.\n</pre>\n\n<code>.google.cloud.tasks.v2.OAuthToken oauth_token = 5;</code>\n\n@return The oauthToken.",
      :setter-doc
        "<pre>\nIf specified, an\n[OAuth token](https://developers.google.com/identity/protocols/OAuth2)\nis generated and attached as the `Authorization` header in the HTTP\nrequest.\n\nThis type of authorization should generally be used only when calling\nGoogle APIs hosted on *.googleapis.com. Note that both the service\naccount email and the scope MUST be specified when using the queue-level\nauthorization override.\n</pre>\n\n<code>.google.cloud.tasks.v2.OAuthToken oauth_token = 5;</code>"}
     :gcp.tasks.v2/OAuthToken]
    [:oidcToken
     {:optional true,
      :getter-doc
        "<pre>\nIf specified, an\n[OIDC](https://developers.google.com/identity/protocols/OpenIDConnect)\ntoken is generated and attached as an `Authorization` header in the\nHTTP request.\n\nThis type of authorization can be used for many scenarios, including\ncalling Cloud Run, or endpoints where you intend to validate the token\nyourself. Note that both the service account email and the audience MUST\nbe specified when using the queue-level authorization override.\n</pre>\n\n<code>.google.cloud.tasks.v2.OidcToken oidc_token = 6;</code>\n\n@return The oidcToken.",
      :setter-doc
        "<pre>\nIf specified, an\n[OIDC](https://developers.google.com/identity/protocols/OpenIDConnect)\ntoken is generated and attached as an `Authorization` header in the\nHTTP request.\n\nThis type of authorization can be used for many scenarios, including\ncalling Cloud Run, or endpoints where you intend to validate the token\nyourself. Note that both the service account email and the audience MUST\nbe specified when using the queue-level authorization override.\n</pre>\n\n<code>.google.cloud.tasks.v2.OidcToken oidc_token = 6;</code>"}
     :gcp.tasks.v2/OidcToken]
    [:uriOverride
     {:optional true,
      :getter-doc
        "<pre>\nURI override.\n\nWhen specified, overrides the execution URI for all the tasks in the queue.\n</pre>\n\n<code>.google.cloud.tasks.v2.UriOverride uri_override = 1;</code>\n\n@return The uriOverride.",
      :setter-doc
        "<pre>\nURI override.\n\nWhen specified, overrides the execution URI for all the tasks in the queue.\n</pre>\n\n<code>.google.cloud.tasks.v2.UriOverride uri_override = 1;</code>"}
     :gcp.tasks.v2/UriOverride]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:oauthToken :oidcToken}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:oauthToken :oidcToken}))
                 1)))]])

(global/include-registry! "gcp.tasks.v2.HttpTarget"
                          {:gcp.tasks.v2/HttpTarget schema,
                           :gcp.tasks.v2/HttpTarget.AuthorizationHeaderCase
                             AuthorizationHeaderCase-schema,
                           :gcp.tasks.v2/HttpTarget.Header Header-schema,
                           :gcp.tasks.v2/HttpTarget.HeaderOverride
                             HeaderOverride-schema})