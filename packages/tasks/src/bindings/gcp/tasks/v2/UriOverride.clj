;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.UriOverride
  {:doc
     "URI Override.\n\nWhen specified, all the HTTP tasks inside the queue will be partially or\nfully overridden depending on the configured values.\n\nProtobuf type `google.cloud.tasks.v2.UriOverride`"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.UriOverride"
   :gcp.dev/certification
     {:base-seed 1798842904176
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842904176 :standard 1798842904177 :stress 1798842904178}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:04.184320784Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let long some? when])
  (:require [gcp.global :as global]
            [gcp.tasks.v2.PathOverride :as PathOverride]
            [gcp.tasks.v2.QueryOverride :as QueryOverride])
  (:import [com.google.cloud.tasks.v2 UriOverride UriOverride$Builder
            UriOverride$Scheme UriOverride$UriOverrideEnforceMode]))

(declare from-edn
         to-edn
         Scheme-from-edn
         Scheme-to-edn
         UriOverrideEnforceMode-from-edn
         UriOverrideEnforceMode-to-edn)

(def Scheme-schema
  [:enum
   {:closed true,
    :doc
      "The Scheme for an HTTP request. By default, it is HTTPS.\n\nProtobuf enum `google.cloud.tasks.v2.UriOverride.Scheme`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.tasks.v2/UriOverride.Scheme} "SCHEME_UNSPECIFIED" "HTTP"
   "HTTPS"])

(def UriOverrideEnforceMode-schema
  [:enum
   {:closed true,
    :doc
      "UriOverrideEnforceMode defines when the URI override is enforced.\n\nProtobuf enum `google.cloud.tasks.v2.UriOverride.UriOverrideEnforceMode`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.tasks.v2/UriOverride.UriOverrideEnforceMode}
   "URI_OVERRIDE_ENFORCE_MODE_UNSPECIFIED" "IF_NOT_EXISTS" "ALWAYS"])

(defn ^UriOverride from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/UriOverride arg :from-edn)
  (let [builder (UriOverride/newBuilder)]
    (when (some? (get arg :host)) (.setHost builder (get arg :host)))
    (when (some? (get arg :pathOverride))
      (.setPathOverride builder
                        (PathOverride/from-edn (get arg :pathOverride))))
    (when (some? (get arg :port)) (.setPort builder (long (get arg :port))))
    (when (some? (get arg :queryOverride))
      (.setQueryOverride builder
                         (QueryOverride/from-edn (get arg :queryOverride))))
    (when (some? (get arg :scheme))
      (.setScheme builder (UriOverride$Scheme/valueOf (get arg :scheme))))
    (when (some? (get arg :uriOverrideEnforceMode))
      (.setUriOverrideEnforceMode builder
                                  (UriOverride$UriOverrideEnforceMode/valueOf
                                    (get arg :uriOverrideEnforceMode))))
    (.build builder)))

(defn to-edn
  [^UriOverride arg]
  (when arg
    (let [res (cond-> {}
                (.hasHost arg) (assoc :host (.getHost arg))
                (.hasPathOverride arg) (assoc :pathOverride
                                         (PathOverride/to-edn (.getPathOverride
                                                                arg)))
                (.hasPort arg) (assoc :port (.getPort arg))
                (.hasQueryOverride arg) (assoc :queryOverride
                                          (QueryOverride/to-edn
                                            (.getQueryOverride arg)))
                (.hasScheme arg) (assoc :scheme (.name (.getScheme arg)))
                (.getUriOverrideEnforceMode arg)
                  (assoc :uriOverrideEnforceMode
                    (.name (.getUriOverrideEnforceMode arg))))]
      (global/strict! :gcp.tasks.v2/UriOverride res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "URI Override.\n\nWhen specified, all the HTTP tasks inside the queue will be partially or\nfully overridden depending on the configured values.\n\nProtobuf type `google.cloud.tasks.v2.UriOverride`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/UriOverride}
   [:host
    {:optional true,
     :doc
       "Host override.\n\nWhen specified, replaces the host part of the task URL. For example,\nif the task URL is \"https://www.google.com,\" and host value is set to\n\"example.net\", the overridden URI will be changed to \"https://example.net.\"\nHost value cannot be an empty string (INVALID_ARGUMENT).\n\n`optional string host = 2;`"}
    [:string {:gen/max 1}]]
   [:pathOverride
    {:optional true,
     :doc
       "URI path.\n\nWhen specified, replaces the existing path of the task URL. Setting the\npath value to an empty string clears the URI path segment.\n\n`.google.cloud.tasks.v2.PathOverride path_override = 4;`"}
    :gcp.tasks.v2/PathOverride]
   [:port
    {:optional true,
     :doc
       "Port override.\n\nWhen specified, replaces the port part of the task URI. For instance,\nfor a URI \"https://www.example.com/example\" and port=123, the overridden\nURI becomes \"https://www.example.com:123/example\". Note that the port value\nmust be a positive integer. Setting the port to 0 (Zero) clears the URI\nport.\n\n`optional int64 port = 3;`"}
    :i64]
   [:queryOverride
    {:optional true,
     :doc
       "URI query.\n\nWhen specified, replaces the query part of the task URI. Setting the\nquery value to an empty string clears the URI query segment.\n\n`.google.cloud.tasks.v2.QueryOverride query_override = 5;`"}
    :gcp.tasks.v2/QueryOverride]
   [:scheme
    {:optional true,
     :doc
       "Scheme override.\n\nWhen specified, the task URI scheme is replaced by the provided value (HTTP\nor HTTPS).\n\n`optional .google.cloud.tasks.v2.UriOverride.Scheme scheme = 1;`"}
    [:enum {:closed true} "SCHEME_UNSPECIFIED" "HTTP" "HTTPS"]]
   [:uriOverrideEnforceMode
    {:optional true,
     :doc
       "URI Override Enforce Mode\n\nWhen specified, determines the Target UriOverride mode. If not specified,\nit defaults to ALWAYS.\n\n`.google.cloud.tasks.v2.UriOverride.UriOverrideEnforceMode uri_override_enforce_mode = 6;`"}
    [:enum {:closed true} "URI_OVERRIDE_ENFORCE_MODE_UNSPECIFIED"
     "IF_NOT_EXISTS" "ALWAYS"]]])

(global/include-registry! "gcp.tasks.v2.UriOverride"
                          {:gcp.tasks.v2/UriOverride schema,
                           :gcp.tasks.v2/UriOverride.Scheme Scheme-schema,
                           :gcp.tasks.v2/UriOverride.UriOverrideEnforceMode
                             UriOverrideEnforceMode-schema})