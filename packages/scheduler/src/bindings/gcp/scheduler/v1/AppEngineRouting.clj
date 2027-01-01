;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.AppEngineRouting
  {:doc
     "<pre>\nApp Engine Routing.\n\nFor more information about services, versions, and instances see\n[An Overview of App\nEngine](https://cloud.google.com/appengine/docs/python/an-overview-of-app-engine),\n[Microservices Architecture on Google App\nEngine](https://cloud.google.com/appengine/docs/python/microservices-on-app-engine),\n[App Engine Standard request\nrouting](https://cloud.google.com/appengine/docs/standard/python/how-requests-are-routed),\nand [App Engine Flex request\nrouting](https://cloud.google.com/appengine/docs/flexible/python/how-requests-are-routed).\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.AppEngineRouting}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.scheduler.v1.AppEngineRouting"
   :gcp.dev/certification
     {:base-seed 1798637263707
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798637263707 :standard 1798637263708 :stress 1798637263709}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:43.711382598Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.scheduler.v1 AppEngineRouting
            AppEngineRouting$Builder]))

(declare from-edn to-edn)

(defn ^AppEngineRouting from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/AppEngineRouting arg :from-edn)
  (let [builder (AppEngineRouting/newBuilder)]
    (when (some? (get arg :host)) (.setHost builder (get arg :host)))
    (when (some? (get arg :instance))
      (.setInstance builder (get arg :instance)))
    (when (some? (get arg :service)) (.setService builder (get arg :service)))
    (when (some? (get arg :version)) (.setVersion builder (get arg :version)))
    (.build builder)))

(defn to-edn
  [^AppEngineRouting arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getHost arg)
                         (not= ""))
                  (assoc :host (.getHost arg))
                (some->> (.getInstance arg)
                         (not= ""))
                  (assoc :instance (.getInstance arg))
                (some->> (.getService arg)
                         (not= ""))
                  (assoc :service (.getService arg))
                (some->> (.getVersion arg)
                         (not= ""))
                  (assoc :version (.getVersion arg)))]
      (global/strict! :gcp.scheduler.v1/AppEngineRouting res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nApp Engine Routing.\n\nFor more information about services, versions, and instances see\n[An Overview of App\nEngine](https://cloud.google.com/appengine/docs/python/an-overview-of-app-engine),\n[Microservices Architecture on Google App\nEngine](https://cloud.google.com/appengine/docs/python/microservices-on-app-engine),\n[App Engine Standard request\nrouting](https://cloud.google.com/appengine/docs/standard/python/how-requests-are-routed),\nand [App Engine Flex request\nrouting](https://cloud.google.com/appengine/docs/flexible/python/how-requests-are-routed).\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.AppEngineRouting}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.scheduler.v1/AppEngineRouting}
   [:host
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The host that the job is sent to.\n\nFor more information about how App Engine requests are routed, see\n[here](https://cloud.google.com/appengine/docs/standard/python/how-requests-are-routed).\n\nThe host is constructed as:\n\n\n* `host = [application_domain_name]`&lt;/br&gt;\n`| [service] + '.' + [application_domain_name]`&lt;/br&gt;\n`| [version] + '.' + [application_domain_name]`&lt;/br&gt;\n`| [version_dot_service]+ '.' + [application_domain_name]`&lt;/br&gt;\n`| [instance] + '.' + [application_domain_name]`&lt;/br&gt;\n`| [instance_dot_service] + '.' + [application_domain_name]`&lt;/br&gt;\n`| [instance_dot_version] + '.' + [application_domain_name]`&lt;/br&gt;\n`| [instance_dot_version_dot_service] + '.' + [application_domain_name]`\n\n* `application_domain_name` = The domain name of the app, for\nexample &lt;app-id&gt;.appspot.com, which is associated with the\njob's project ID.\n\n* `service =` [service][google.cloud.scheduler.v1.AppEngineRouting.service]\n\n* `version =` [version][google.cloud.scheduler.v1.AppEngineRouting.version]\n\n* `version_dot_service =`\n[version][google.cloud.scheduler.v1.AppEngineRouting.version] `+ '.' +`\n[service][google.cloud.scheduler.v1.AppEngineRouting.service]\n\n* `instance =`\n[instance][google.cloud.scheduler.v1.AppEngineRouting.instance]\n\n* `instance_dot_service =`\n[instance][google.cloud.scheduler.v1.AppEngineRouting.instance] `+ '.' +`\n[service][google.cloud.scheduler.v1.AppEngineRouting.service]\n\n* `instance_dot_version =`\n[instance][google.cloud.scheduler.v1.AppEngineRouting.instance] `+ '.' +`\n[version][google.cloud.scheduler.v1.AppEngineRouting.version]\n\n* `instance_dot_version_dot_service =`\n[instance][google.cloud.scheduler.v1.AppEngineRouting.instance] `+ '.' +`\n[version][google.cloud.scheduler.v1.AppEngineRouting.version] `+ '.' +`\n[service][google.cloud.scheduler.v1.AppEngineRouting.service]\n\n\nIf [service][google.cloud.scheduler.v1.AppEngineRouting.service] is empty,\nthen the job will be sent to the service which is the default service when\nthe job is attempted.\n\nIf [version][google.cloud.scheduler.v1.AppEngineRouting.version] is empty,\nthen the job will be sent to the version which is the default version when\nthe job is attempted.\n\nIf [instance][google.cloud.scheduler.v1.AppEngineRouting.instance] is\nempty, then the job will be sent to an instance which is available when the\njob is attempted.\n\nIf [service][google.cloud.scheduler.v1.AppEngineRouting.service],\n[version][google.cloud.scheduler.v1.AppEngineRouting.version], or\n[instance][google.cloud.scheduler.v1.AppEngineRouting.instance] is invalid,\nthen the job will be sent to the default version of the default service\nwhen the job is attempted.\n</pre>\n\n<code>string host = 4;</code>\n\n@return The host."}
    [:string {:min 1, :gen/max 1}]]
   [:instance
    {:optional true,
     :getter-doc
       "<pre>\nApp instance.\n\nBy default, the job is sent to an instance which is available when\nthe job is attempted.\n\nRequests can only be sent to a specific instance if\n[manual scaling is used in App Engine\nStandard](https://cloud.google.com/appengine/docs/python/an-overview-of-app-engine?#scaling_types_and_instance_classes).\nApp Engine Flex does not support instances. For more information, see\n[App Engine Standard request\nrouting](https://cloud.google.com/appengine/docs/standard/python/how-requests-are-routed)\nand [App Engine Flex request\nrouting](https://cloud.google.com/appengine/docs/flexible/python/how-requests-are-routed).\n</pre>\n\n<code>string instance = 3;</code>\n\n@return The instance.",
     :setter-doc
       "<pre>\nApp instance.\n\nBy default, the job is sent to an instance which is available when\nthe job is attempted.\n\nRequests can only be sent to a specific instance if\n[manual scaling is used in App Engine\nStandard](https://cloud.google.com/appengine/docs/python/an-overview-of-app-engine?#scaling_types_and_instance_classes).\nApp Engine Flex does not support instances. For more information, see\n[App Engine Standard request\nrouting](https://cloud.google.com/appengine/docs/standard/python/how-requests-are-routed)\nand [App Engine Flex request\nrouting](https://cloud.google.com/appengine/docs/flexible/python/how-requests-are-routed).\n</pre>\n\n<code>string instance = 3;</code>\n\n@param value The instance to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:service
    {:optional true,
     :getter-doc
       "<pre>\nApp service.\n\nBy default, the job is sent to the service which is the default\nservice when the job is attempted.\n</pre>\n\n<code>string service = 1;</code>\n\n@return The service.",
     :setter-doc
       "<pre>\nApp service.\n\nBy default, the job is sent to the service which is the default\nservice when the job is attempted.\n</pre>\n\n<code>string service = 1;</code>\n\n@param value The service to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:version
    {:optional true,
     :getter-doc
       "<pre>\nApp version.\n\nBy default, the job is sent to the version which is the default\nversion when the job is attempted.\n</pre>\n\n<code>string version = 2;</code>\n\n@return The version.",
     :setter-doc
       "<pre>\nApp version.\n\nBy default, the job is sent to the version which is the default\nversion when the job is attempted.\n</pre>\n\n<code>string version = 2;</code>\n\n@param value The version to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.scheduler.v1.AppEngineRouting"
                          {:gcp.scheduler.v1/AppEngineRouting schema})