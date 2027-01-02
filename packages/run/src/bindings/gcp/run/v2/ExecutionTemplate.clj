;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ExecutionTemplate
  {:doc
     "ExecutionTemplate describes the data an execution should have when created\nfrom a template.\n\nProtobuf type `google.cloud.run.v2.ExecutionTemplate`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.ExecutionTemplate"
   :gcp.dev/certification
     {:base-seed 1798842883918
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842883918 :standard 1798842883919 :stress 1798842883920}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:44.121058515Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.global :as global]
            [gcp.run.v2.TaskTemplate :as TaskTemplate])
  (:import [com.google.cloud.run.v2 ExecutionTemplate
            ExecutionTemplate$Builder]))

(declare from-edn to-edn)

(defn ^ExecutionTemplate from-edn
  [arg]
  (global/strict! :gcp.run.v2/ExecutionTemplate arg :from-edn)
  (let [builder (ExecutionTemplate/newBuilder)]
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :client)) (.setClient builder (get arg :client)))
    (when (some? (get arg :clientVersion))
      (.setClientVersion builder (get arg :clientVersion)))
    (when (some? (get arg :delayExecution))
      (.setDelayExecution builder (get arg :delayExecution)))
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :parallelism))
      (.setParallelism builder (int (get arg :parallelism))))
    (when (some? (get arg :taskCount))
      (.setTaskCount builder (int (get arg :taskCount))))
    (when (some? (get arg :template))
      (.setTemplate builder (TaskTemplate/from-edn (get arg :template))))
    (.build builder)))

(defn to-edn
  [^ExecutionTemplate arg]
  (when arg
    (let [res (cond-> {:template (TaskTemplate/to-edn (.getTemplate arg))}
                (seq (.getAnnotationsMap arg)) (assoc :annotations
                                                 (global/keywordize-keys
                                                   (.getAnnotationsMap arg)))
                (some->> (.getClient arg)
                         (not= ""))
                  (assoc :client (.getClient arg))
                (some->> (.getClientVersion arg)
                         (not= ""))
                  (assoc :clientVersion (.getClientVersion arg))
                (.hasDelayExecution arg) (assoc :delayExecution
                                           (.getDelayExecution arg))
                (seq (.getLabelsMap arg))
                  (assoc :labels (global/keywordize-keys (.getLabelsMap arg)))
                (.getParallelism arg) (assoc :parallelism (.getParallelism arg))
                (.getTaskCount arg) (assoc :taskCount (.getTaskCount arg)))]
      (global/strict! :gcp.run.v2/ExecutionTemplate res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "ExecutionTemplate describes the data an execution should have when created\nfrom a template.\n\nProtobuf type `google.cloud.run.v2.ExecutionTemplate`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ExecutionTemplate}
   [:annotations
    {:optional true,
     :doc
       "Unstructured key value map that may be set by external tools to store and\narbitrary metadata. They are not queryable and should be preserved\nwhen modifying objects.\n\n<p>Cloud Run API v2 does not support annotations with `run.googleapis.com`,\n`cloud.googleapis.com`, `serving.knative.dev`, or `autoscaling.knative.dev`\nnamespaces, and they will be rejected. All system annotations in v1 now\nhave a corresponding field in v2 ExecutionTemplate.\n\n<p>This field follows Kubernetes annotations' namespacing, limits, and\nrules.\n\n`map<string, string> annotations = 2;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:client
    {:optional true,
     :doc
       "Optional. Arbitrary identifier for the API client.\n\n`string client = 9 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:clientVersion
    {:optional true,
     :doc
       "Optional. Arbitrary version identifier for the API client.\n\n`string client_version = 10 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:delayExecution
    {:optional true,
     :doc
       "Optional. If true, the system will start the execution within the next 12\nhours depending on available capacity.\n\n`optional bool delay_execution = 8 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:labels
    {:optional true,
     :doc
       "Unstructured key value map that can be used to organize and categorize\nobjects.\nUser-provided labels are shared with Google's billing system, so they can\nbe used to filter, or break down billing charges by team, component,\nenvironment, state, etc. For more information, visit\nhttps://cloud.google.com/resource-manager/docs/creating-managing-labels or\nhttps://cloud.google.com/run/docs/configuring/labels.\n\n<p>Cloud Run API v2 does not support labels with `run.googleapis.com`,\n`cloud.googleapis.com`, `serving.knative.dev`, or `autoscaling.knative.dev`\nnamespaces, and they will be rejected. All system labels in v1 now have a\ncorresponding field in v2 ExecutionTemplate.\n\n`map<string, string> labels = 1;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:parallelism
    {:optional true,
     :doc
       "Optional. Specifies the maximum desired number of tasks the execution\nshould run at given time. When the job is run, if this field is 0 or unset,\nthe maximum possible value will be used for that execution. The actual\nnumber of tasks running in steady state will be less than this number when\nthere are fewer tasks waiting to be completed remaining, i.e. when the work\nleft to do is less than max parallelism.\n\n`int32 parallelism = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i32]
   [:taskCount
    {:optional true,
     :doc
       "Specifies the desired number of tasks the execution should run.\nSetting to 1 means that parallelism is limited to 1 and the success of\nthat task signals the success of the execution. Defaults to 1.\n\n`int32 task_count = 4;`"}
    :i32]
   [:template
    {:doc
       "Required. Describes the task(s) that will be created when executing an\nexecution.\n\n`.google.cloud.run.v2.TaskTemplate template = 5 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.run.v2/TaskTemplate]])

(global/include-registry! "gcp.run.v2.ExecutionTemplate"
                          {:gcp.run.v2/ExecutionTemplate schema})