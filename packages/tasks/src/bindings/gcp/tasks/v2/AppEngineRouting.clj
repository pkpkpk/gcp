;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.AppEngineRouting
  {:doc
     "App Engine Routing.\n\nDefines routing characteristics specific to App Engine - service, version,\nand instance.\n\nFor more information about services, versions, and instances see\n[An Overview of App\nEngine](https://cloud.google.com/appengine/docs/python/an-overview-of-app-engine),\n[Microservices Architecture on Google App\nEngine](https://cloud.google.com/appengine/docs/python/microservices-on-app-engine),\n[App Engine Standard request\nrouting](https://cloud.google.com/appengine/docs/standard/python/how-requests-are-routed),\nand [App Engine Flex request\nrouting](https://cloud.google.com/appengine/docs/flexible/python/how-requests-are-routed).\n\nUsing [AppEngineRouting][google.cloud.tasks.v2.AppEngineRouting] requires\n[`appengine.applications.get`](https://cloud.google.com/appengine/docs/admin-api/access-control)\nGoogle IAM permission for the project\nand the following scope:\n\n`https://www.googleapis.com/auth/cloud-platform`\n\nProtobuf type `google.cloud.tasks.v2.AppEngineRouting`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.AppEngineRouting"
   :gcp.dev/certification
     {:base-seed 1798842903392
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842903392 :standard 1798842903393 :stress 1798842903394}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:03.396409399Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 AppEngineRouting
            AppEngineRouting$Builder]))

(declare from-edn to-edn)

(defn ^AppEngineRouting from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/AppEngineRouting arg :from-edn)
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
      (global/strict! :gcp.tasks.v2/AppEngineRouting res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "App Engine Routing.\n\nDefines routing characteristics specific to App Engine - service, version,\nand instance.\n\nFor more information about services, versions, and instances see\n[An Overview of App\nEngine](https://cloud.google.com/appengine/docs/python/an-overview-of-app-engine),\n[Microservices Architecture on Google App\nEngine](https://cloud.google.com/appengine/docs/python/microservices-on-app-engine),\n[App Engine Standard request\nrouting](https://cloud.google.com/appengine/docs/standard/python/how-requests-are-routed),\nand [App Engine Flex request\nrouting](https://cloud.google.com/appengine/docs/flexible/python/how-requests-are-routed).\n\nUsing [AppEngineRouting][google.cloud.tasks.v2.AppEngineRouting] requires\n[`appengine.applications.get`](https://cloud.google.com/appengine/docs/admin-api/access-control)\nGoogle IAM permission for the project\nand the following scope:\n\n`https://www.googleapis.com/auth/cloud-platform`\n\nProtobuf type `google.cloud.tasks.v2.AppEngineRouting`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/AppEngineRouting}
   [:host
    {:optional true,
     :read-only true,
     :doc
       "Output only. The host that the task is sent to.\n\nThe host is constructed from the domain name of the app associated with\nthe queue's project ID (for example <app-id>.appspot.com), and the\n[service][google.cloud.tasks.v2.AppEngineRouting.service],\n[version][google.cloud.tasks.v2.AppEngineRouting.version], and\n[instance][google.cloud.tasks.v2.AppEngineRouting.instance]. Tasks which\nwere created using the App Engine SDK might have a custom domain name.\n\nFor more information, see\n[How Requests are\nRouted](https://cloud.google.com/appengine/docs/standard/python/how-requests-are-routed).\n\n`string host = 4;`"}
    [:string {:min 1, :gen/max 1}]]
   [:instance
    {:optional true,
     :doc
       "App instance.\n\nBy default, the task is sent to an instance which is available when\nthe task is attempted.\n\nRequests can only be sent to a specific instance if\n[manual scaling is used in App Engine\nStandard](https://cloud.google.com/appengine/docs/python/an-overview-of-app-engine?hl=en_US#scaling_types_and_instance_classes).\nApp Engine Flex does not support instances. For more information, see\n[App Engine Standard request\nrouting](https://cloud.google.com/appengine/docs/standard/python/how-requests-are-routed)\nand [App Engine Flex request\nrouting](https://cloud.google.com/appengine/docs/flexible/python/how-requests-are-routed).\n\n`string instance = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:service
    {:optional true,
     :doc
       "App service.\n\nBy default, the task is sent to the service which is the default\nservice when the task is attempted.\n\nFor some queues or tasks which were created using the App Engine\nTask Queue API, [host][google.cloud.tasks.v2.AppEngineRouting.host] is not\nparsable into [service][google.cloud.tasks.v2.AppEngineRouting.service],\n[version][google.cloud.tasks.v2.AppEngineRouting.version], and\n[instance][google.cloud.tasks.v2.AppEngineRouting.instance]. For example,\nsome tasks which were created using the App Engine SDK use a custom domain\nname; custom domains are not parsed by Cloud Tasks. If\n[host][google.cloud.tasks.v2.AppEngineRouting.host] is not parsable, then\n[service][google.cloud.tasks.v2.AppEngineRouting.service],\n[version][google.cloud.tasks.v2.AppEngineRouting.version], and\n[instance][google.cloud.tasks.v2.AppEngineRouting.instance] are the empty\nstring.\n\n`string service = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:version
    {:optional true,
     :doc
       "App version.\n\nBy default, the task is sent to the version which is the default\nversion when the task is attempted.\n\nFor some queues or tasks which were created using the App Engine\nTask Queue API, [host][google.cloud.tasks.v2.AppEngineRouting.host] is not\nparsable into [service][google.cloud.tasks.v2.AppEngineRouting.service],\n[version][google.cloud.tasks.v2.AppEngineRouting.version], and\n[instance][google.cloud.tasks.v2.AppEngineRouting.instance]. For example,\nsome tasks which were created using the App Engine SDK use a custom domain\nname; custom domains are not parsed by Cloud Tasks. If\n[host][google.cloud.tasks.v2.AppEngineRouting.host] is not parsable, then\n[service][google.cloud.tasks.v2.AppEngineRouting.service],\n[version][google.cloud.tasks.v2.AppEngineRouting.version], and\n[instance][google.cloud.tasks.v2.AppEngineRouting.instance] are the empty\nstring.\n\n`string version = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.AppEngineRouting"
                          {:gcp.tasks.v2/AppEngineRouting schema})