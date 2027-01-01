;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.logging.HttpRequest
  {:doc
     "Objects of this class represent information about the (optional) HTTP request associated with a\nlog entry.\n\n@see <a href=\n    \"https://cloud.google.com/logging/docs/api/ref_v2beta1/rest/v2beta1/LogEntry#httprequest\">\n    Http Request</a>"
   :file-git-sha "fc7006b1e9e1325ebb21077c7e310bc31b1a9ba6"
   :fqcn "com.google.cloud.logging.HttpRequest"
   :gcp.dev/certification
     {:base-seed 1798636930900
      :manifest "1197a708-75f2-5541-8ac3-4fcaae3ae67f"
      :passed-stages
        {:smoke 1798636930900 :standard 1798636930901 :stress 1798636930902}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:22:10.926226577Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let long not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.logging HttpRequest HttpRequest$Builder
            HttpRequest$RequestMethod]))

(declare from-edn to-edn RequestMethod-from-edn RequestMethod-to-edn)

(def RequestMethod-schema
  [:enum
   {:closed true,
    :doc "The HTTP request method.",
    :gcp/category :nested/string-enum,
    :gcp/key :gcp.logging/HttpRequest.RequestMethod} "GET" "HEAD" "PUT" "POST"])

(defn ^HttpRequest from-edn
  [arg]
  (global/strict! :gcp.logging/HttpRequest arg :from-edn)
  (let [builder (HttpRequest/newBuilder)]
    (when (some? (get arg :cacheFillBytes))
      (.setCacheFillBytes builder (long (get arg :cacheFillBytes))))
    (when (some? (get arg :cacheHit))
      (.setCacheHit builder (get arg :cacheHit)))
    (when (some? (get arg :cacheLookup))
      (.setCacheLookup builder (get arg :cacheLookup)))
    (when (some? (get arg :cacheValidatedWithOriginServer))
      (.setCacheValidatedWithOriginServer
        builder
        (get arg :cacheValidatedWithOriginServer)))
    (when (some? (get arg :latency))
      (.setLatencyDuration builder (get arg :latency)))
    (when (some? (get arg :referer)) (.setReferer builder (get arg :referer)))
    (when (some? (get arg :remoteIp))
      (.setRemoteIp builder (get arg :remoteIp)))
    (when (some? (get arg :requestMethod))
      (.setRequestMethod builder
                         (HttpRequest$RequestMethod/valueOf
                           (get arg :requestMethod))))
    (when (some? (get arg :requestSize))
      (.setRequestSize builder (long (get arg :requestSize))))
    (when (some? (get arg :requestUrl))
      (.setRequestUrl builder (get arg :requestUrl)))
    (when (some? (get arg :responseSize))
      (.setResponseSize builder (long (get arg :responseSize))))
    (when (some? (get arg :serverIp))
      (.setServerIp builder (get arg :serverIp)))
    (when (some? (get arg :status))
      (.setStatus builder (int (get arg :status))))
    (when (some? (get arg :userAgent))
      (.setUserAgent builder (get arg :userAgent)))
    (.build builder)))

(defn to-edn
  [^HttpRequest arg]
  (when arg
    (let [res (cond-> {}
                (.getCacheFillBytes arg) (assoc :cacheFillBytes
                                           (.getCacheFillBytes arg))
                (.cacheHit arg) (assoc :cacheHit (.cacheHit arg))
                (.cacheLookup arg) (assoc :cacheLookup (.cacheLookup arg))
                (.cacheValidatedWithOriginServer arg)
                  (assoc :cacheValidatedWithOriginServer
                    (.cacheValidatedWithOriginServer arg))
                (.getLatencyDuration arg) (assoc :latency
                                            (.getLatencyDuration arg))
                (some->> (.getReferer arg)
                         (not= ""))
                  (assoc :referer (.getReferer arg))
                (some->> (.getRemoteIp arg)
                         (not= ""))
                  (assoc :remoteIp (.getRemoteIp arg))
                (.getRequestMethod arg) (assoc :requestMethod
                                          (.name (.getRequestMethod arg)))
                (.getRequestSize arg) (assoc :requestSize (.getRequestSize arg))
                (some->> (.getRequestUrl arg)
                         (not= ""))
                  (assoc :requestUrl (.getRequestUrl arg))
                (.getResponseSize arg) (assoc :responseSize
                                         (.getResponseSize arg))
                (some->> (.getServerIp arg)
                         (not= ""))
                  (assoc :serverIp (.getServerIp arg))
                (.getStatus arg) (assoc :status (.getStatus arg))
                (some->> (.getUserAgent arg)
                         (not= ""))
                  (assoc :userAgent (.getUserAgent arg)))]
      (global/strict! :gcp.logging/HttpRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Objects of this class represent information about the (optional) HTTP request associated with a\nlog entry.\n\n@see <a href=\n    \"https://cloud.google.com/logging/docs/api/ref_v2beta1/rest/v2beta1/LogEntry#httprequest\">\n    Http Request</a>",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.logging/HttpRequest}
   [:cacheFillBytes
    {:optional true,
     :getter-doc
       "Returns the number of HTTP response bytes inserted into cache. Set only when a cache fill was\nattempted.",
     :setter-doc
       "Sets the number of HTTP response bytes inserted into cache. Set only when a cache fill was\nattempted."}
    :i64]
   [:cacheHit
    {:optional true,
     :getter-doc
       "Returns whether or not an entity was served from cache (with or without validation). If not\nset, this method returns {@code false}.",
     :setter-doc
       "Sets whether or not an entity was served from cache (with or without validation). If not set,\n{@code false} is used."}
    :boolean]
   [:cacheLookup
    {:optional true,
     :getter-doc
       "Returns whether or not a cache lookup was attempted. If not set, this method returns {@code\nfalse}.",
     :setter-doc
       "Sets whether or not a cache lookup was attempted. If not set, {@code false} is used."}
    :boolean]
   [:cacheValidatedWithOriginServer
    {:optional true,
     :getter-doc
       "Returns whether or not the response was validated with the origin server before being served\nfrom cache. If not set, this method returns {@code false}. This field is only meaningful if\n{@link #cacheHit()} is set to {@code true}.",
     :setter-doc
       "Sets whether or not the response was validated with the origin server before being served\nfrom cache. This field is only meaningful if {@link #setCacheHit(boolean)} is set to {@code\ntrue}. If not set, {@code false} is used."}
    :boolean]
   [:latency
    {:optional true,
     :getter-doc
       "Returns the processing latency on the server, from the time the request was received until the\nresponse was sent.\n\n@return the latency, for null if not populated.",
     :setter-doc
       "Sets the latency on the server, from the time the request was received until the response was\nsent."}
    :Duration]
   [:referer
    {:optional true,
     :getter-doc
       "Returns the referer URL of the request, as defined in HTTP/1.1 Header Field Definitions.\n\n@see <a href=\"http://www.w3.org/Protocols/rfc2616/rfc2616-sec14.html\">HTTP/1.1 Header Field\n    Definitions</a>",
     :setter-doc
       "Sets the referer URL of the request, as defined in HTTP/1.1 Header Field Definitions.\n\n@see <a href=\"http://www.w3.org/Protocols/rfc2616/rfc2616-sec14.html\">HTTP/1.1 Header Field\n    Definitions</a>"}
    [:string {:min 1, :gen/max 1}]]
   [:remoteIp
    {:optional true,
     :getter-doc
       "Returns the IP address (IPv4 or IPv6) of the client that issued the HTTP request. Examples:\n{@code 192.168.1.1}, {@code FE80::0202:B3FF:FE1E:8329}.",
     :setter-doc
       "Sets the IP address (IPv4 or IPv6) of the client that issued the HTTP request. Examples:\n{@code 192.168.1.1}, {@code FE80::0202:B3FF:FE1E:8329}."}
    [:string {:min 1, :gen/max 1}]]
   [:requestMethod
    {:optional true,
     :getter-doc "Returns the HTTP request method.",
     :setter-doc "Sets the HTTP request method."}
    [:enum {:closed true} "GET" "HEAD" "PUT" "POST"]]
   [:requestSize
    {:optional true,
     :getter-doc
       "Returns the size of the HTTP request message in bytes, including the request headers and the\nrequest body.",
     :setter-doc
       "Sets the size of the HTTP request message in bytes, including the request headers and the\nrequest body."}
    :i64]
   [:requestUrl
    {:optional true,
     :getter-doc
       "Returns the requested URL. Request URL contains the scheme ({@code http}, {@code https}), the\nhost name, the path and the query portion of the URL that was requested. Example: {@code\nhttp://example.com/some/info?color=red}.",
     :setter-doc
       "Sets the requested URL. Request URL contains the scheme ({@code http}, {@code https}), the\nhost name, the path and the query portion of the URL that was requested. Example: {@code\nhttp://example.com/some/info?color=red}."}
    [:string {:min 1, :gen/max 1}]]
   [:responseSize
    {:optional true,
     :getter-doc
       "Returns the size of the HTTP response message sent back to the client, in bytes, including the\nresponse headers and the response body.",
     :setter-doc
       "Sets the size of the HTTP response message sent back to the client, in bytes, including the\nresponse headers and the response body."}
    :i64]
   [:serverIp
    {:optional true,
     :getter-doc
       "Returns the IP address (IPv4 or IPv6) of the origin server that the request was sent to.\nExamples: {@code 192.168.1.1}, {@code FE80::0202:B3FF:FE1E:8329}.",
     :setter-doc
       "Sets the IP address (IPv4 or IPv6) of the origin server that the request was sent to.\nExamples: {@code 192.168.1.1}, {@code FE80::0202:B3FF:FE1E:8329}."}
    [:string {:min 1, :gen/max 1}]]
   [:status
    {:optional true,
     :getter-doc "Returns the response code indicating the status of response.",
     :setter-doc "Sets the response code indicating the status of response."}
    :i32]
   [:userAgent
    {:optional true,
     :getter-doc
       "Returns the user agent sent by the client. Example: {@code Mozilla/4.0 (compatible; MSIE 6.0;\nWindows 98; Q312461; .NET CLR 1.0.3705)}.",
     :setter-doc
       "Sets the user agent sent by the client. Example: {@code Mozilla/4.0 (compatible; MSIE 6.0;\nWindows 98; Q312461; .NET CLR 1.0.3705)}."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.logging.HttpRequest"
                          {:gcp.logging/HttpRequest schema,
                           :gcp.logging/HttpRequest.RequestMethod
                             RequestMethod-schema})