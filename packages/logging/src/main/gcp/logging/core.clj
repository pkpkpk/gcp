(ns gcp.logging.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.foreign.com.google.cloud :as cloud]
   [gcp.global :as g]
   [gcp.logging.Exclusion :as Exclusion]
   [gcp.logging.Logging :as L]
   [gcp.logging.MetricInfo :as MetricInfo]
   [gcp.logging.custom.LogDestinationName :as LogDestinationName]
   [gcp.logging.custom.LogEntry :as LogEntry]
   [gcp.logging.custom.LoggingOptions :as LO]
   [gcp.logging.custom.SinkInfo :as SinkInfo])
  (:import
   (com.google.cloud.logging Logging Severity Synchronicity)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn ^Logging client
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? Logging arg)
         arg
         (or (get @*clients arg)
             (let [client (LO/get-service arg)]
               (swap! *clients assoc arg client)
               client))))))

(def registry
  {:gcp.logging/client
   [:or
    {:gcp/key       :gcp.logging/client
     :doc           "A Logging client instance, LoggingOptions map/instance, or nil for the default client."
     :error/message "a Logging client, options map, or nil for default"}
    (g/instance-schema com.google.cloud.logging.Logging)
    :gcp.logging/LoggingOptions]

   :gcp.logging/Severity
   [:enum {:gcp/key :gcp.logging/Severity}
    "NONE" "DEFAULT" "DEBUG" "INFO" "NOTICE" "WARNING" "ERROR" "CRITICAL" "ALERT" "EMERGENCY"]

   :gcp.logging/Synchronicity
   [:enum {:gcp/key :gcp.logging/Synchronicity}
    "SYNC" "ASYNC"]

   :gcp.logging/ExclusionCreate
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/ExclusionCreate]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:exclusion :gcp.logging/Exclusion]]

   :gcp.logging/ExclusionGet
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/ExclusionGet]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:name :non-empty-string]]

   :gcp.logging/ExclusionUpdate
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/ExclusionUpdate]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:exclusion :gcp.logging/Exclusion]]

   :gcp.logging/ExclusionDelete
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/ExclusionDelete]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:name :non-empty-string]]

   :gcp.logging/ExclusionList
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/ExclusionList]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:opts {:optional true} :gcp.logging/Logging.ListOption]]

   :gcp.logging/MetricCreate
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/MetricCreate]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:metric :gcp.logging/MetricInfo]]

   :gcp.logging/MetricGet
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/MetricGet]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:name :non-empty-string]]

   :gcp.logging/MetricUpdate
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/MetricUpdate]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:metric :gcp.logging/MetricInfo]]

   :gcp.logging/MetricDelete
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/MetricDelete]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:name :non-empty-string]]

   :gcp.logging/MetricList
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/MetricList]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:opts {:optional true} :gcp.logging/Logging.ListOption]]

   :gcp.logging/SinkCreate
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/SinkCreate]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:sink :gcp.logging/SinkInfo]]

   :gcp.logging/SinkGet
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/SinkGet]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:name :non-empty-string]]

   :gcp.logging/SinkUpdate
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/SinkUpdate]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:sink :gcp.logging/SinkInfo]]

   :gcp.logging/SinkDelete
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/SinkDelete]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:name :non-empty-string]]

   :gcp.logging/SinkList
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/SinkList]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:opts {:optional true} :gcp.logging/Logging.ListOption]]

   :gcp.logging/LogDelete
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/LogDelete]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:log :non-empty-string]
    [:destination {:optional true} :gcp.logging/LogDestinationName]]

   :gcp.logging/LogList
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/LogList]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:opts {:optional true} :gcp.logging/Logging.ListOption]]

   :gcp.logging/LogEntryList
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/LogEntryList]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:opts {:optional true} :gcp.logging/Logging.EntryListOption]]

   :gcp.logging/LogEntryWrite
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/LogEntryWrite]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:entries [:sequential :gcp.logging/LogEntry]]
    [:opts {:optional true} :gcp.logging/Logging.WriteOption]]

   :gcp.logging/LogEntryTail
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/LogEntryTail]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:opts {:optional true} :gcp.logging/Logging.TailOption]]

   :gcp.logging/MonitoredResourceDescriptorList
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/MonitoredResourceDescriptorList]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:opts {:optional true} :gcp.logging/Logging.ListOption]]

   :gcp.logging/PopulateMetadata
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/PopulateMetadata]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:entries [:sequential :gcp.logging/LogEntry]]
    [:resource :gcp.foreign.com.google.cloud/MonitoredResource]
    [:exclusionPaths [:sequential :string]]]

   :gcp.logging/Flush
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/Flush]]
    [:logging {:optional true} [:ref :gcp.logging/client]]]

   :gcp.logging/FlushSeverityGet
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/FlushSeverityGet]]
    [:logging {:optional true} [:ref :gcp.logging/client]]]

   :gcp.logging/FlushSeveritySet
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/FlushSeveritySet]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:severity [:ref :gcp.logging/Severity]]]

   :gcp.logging/WriteSynchronicityGet
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/WriteSynchronicityGet]]
    [:logging {:optional true} [:ref :gcp.logging/client]]]

   :gcp.logging/WriteSynchronicitySet
   [:map {:closed true}
    [:op {:optional true} [:= :gcp.logging/WriteSynchronicitySet]]
    [:logging {:optional true} [:ref :gcp.logging/client]]
    [:synchronicity [:ref :gcp.logging/Synchronicity]]]})

(g/include-registry! "gcp.logging.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
;; Exclusions

(def ExclusionCreate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/ExclusionCreate]]]
      [:exclusion [:catn [:exclusion :gcp.logging/Exclusion]]]]
   2 [:catn [:client :gcp.logging/client] [:exclusion :gcp.logging/Exclusion]]})

(dwim/defdwim ->ExclusionCreate
  {:facade    gcp.logging/create-exclusion
   :cmd       :gcp.logging/ExclusionCreate
   :returns   {:schema :gcp.logging/Exclusion}
   :arities   ExclusionCreate-arities
   :normalize (fn [{:keys [cmd client exclusion]}]
                (or (some-> cmd (assoc :op :gcp.logging/ExclusionCreate))
                    (cond-> {:op        :gcp.logging/ExclusionCreate
                             :exclusion exclusion}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/ExclusionCreate [{:keys [logging exclusion]}]
  (Exclusion/to-edn (.create (client logging) (Exclusion/from-edn exclusion))))

(def ExclusionGet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/ExclusionGet]]]
      [:name [:catn [:name :non-empty-string]]]]
   2 [:catn [:client :gcp.logging/client] [:name :non-empty-string]]})

(dwim/defdwim ->ExclusionGet
  {:facade    gcp.logging/get-exclusion
   :cmd       :gcp.logging/ExclusionGet
   :returns   {:schema :gcp.logging/Exclusion, :nullable? true}
   :arities   ExclusionGet-arities
   :normalize (fn [{:keys [cmd client name]}]
                (or (some-> cmd (assoc :op :gcp.logging/ExclusionGet))
                    (cond-> {:op   :gcp.logging/ExclusionGet
                             :name name}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/ExclusionGet [{:keys [logging name]}]
  (Exclusion/to-edn (.getExclusion (client logging) name)))

(def ExclusionUpdate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/ExclusionUpdate]]]
      [:exclusion [:catn [:exclusion :gcp.logging/Exclusion]]]]
   2 [:catn [:client :gcp.logging/client] [:exclusion :gcp.logging/Exclusion]]})

(dwim/defdwim ->ExclusionUpdate
  {:facade    gcp.logging/update-exclusion
   :cmd       :gcp.logging/ExclusionUpdate
   :returns   {:schema :gcp.logging/Exclusion}
   :arities   ExclusionUpdate-arities
   :normalize (fn [{:keys [cmd client exclusion]}]
                (or (some-> cmd (assoc :op :gcp.logging/ExclusionUpdate))
                    (cond-> {:op        :gcp.logging/ExclusionUpdate
                             :exclusion exclusion}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/ExclusionUpdate [{:keys [logging exclusion]}]
  (Exclusion/to-edn (.update (client logging) (Exclusion/from-edn exclusion))))

(def ExclusionDelete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/ExclusionDelete]]]
      [:name [:catn [:name :non-empty-string]]]]
   2 [:catn [:client :gcp.logging/client] [:name :non-empty-string]]})

(dwim/defdwim ->ExclusionDelete
  {:facade    gcp.logging/delete-exclusion
   :cmd       :gcp.logging/ExclusionDelete
   :returns   {:schema :boolean}
   :arities   ExclusionDelete-arities
   :normalize (fn [{:keys [cmd client name]}]
                (or (some-> cmd (assoc :op :gcp.logging/ExclusionDelete))
                    (cond-> {:op   :gcp.logging/ExclusionDelete
                             :name name}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/ExclusionDelete [{:keys [logging name]}]
  (.deleteExclusion (client logging) name))

(def ExclusionList-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/ExclusionList]]]
      [:client [:catn [:client :gcp.logging/client]]]
      [:opts [:catn [:opts :gcp.logging/Logging.ListOption]]]]
   2 [:catn [:client :gcp.logging/client] [:opts :gcp.logging/Logging.ListOption]]})

(dwim/defdwim ->ExclusionList
  {:facade    gcp.logging/list-exclusions
   :cmd       :gcp.logging/ExclusionList
   :returns   {:collection :lazy-seq, :schema :gcp.logging/Exclusion}
   :arities   ExclusionList-arities
   :normalize (fn [{:keys [cmd client opts]}]
                (or (some-> cmd (assoc :op :gcp.logging/ExclusionList))
                    (cond-> {:op :gcp.logging/ExclusionList}
                      client (assoc :logging client)
                      opts   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.logging/ExclusionList [{:keys [logging opts]}]
  (let [res (.listExclusions (client logging) (L/ListOption-Array-from-edn opts))]
    (map Exclusion/to-edn (.iterateAll res))))

#!----------------------------------------------------------------------------------------------------------------------
;; Metrics

(def MetricCreate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/MetricCreate]]]
      [:metric [:catn [:metric :gcp.logging/MetricInfo]]]]
   2 [:catn [:client :gcp.logging/client] [:metric :gcp.logging/MetricInfo]]})

(dwim/defdwim ->MetricCreate
  {:facade    gcp.logging/create-metric
   :cmd       :gcp.logging/MetricCreate
   :returns   {:schema :gcp.logging/MetricInfo}
   :arities   MetricCreate-arities
   :normalize (fn [{:keys [cmd client metric]}]
                (or (some-> cmd (assoc :op :gcp.logging/MetricCreate))
                    (cond-> {:op     :gcp.logging/MetricCreate
                             :metric metric}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/MetricCreate [{:keys [logging metric]}]
  (MetricInfo/to-edn (.create (client logging) (MetricInfo/from-edn metric))))

(def MetricGet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/MetricGet]]]
      [:name [:catn [:name :non-empty-string]]]]
   2 [:catn [:client :gcp.logging/client] [:name :non-empty-string]]})

(dwim/defdwim ->MetricGet
  {:facade    gcp.logging/get-metric
   :cmd       :gcp.logging/MetricGet
   :returns   {:schema :gcp.logging/MetricInfo, :nullable? true}
   :arities   MetricGet-arities
   :normalize (fn [{:keys [cmd client name]}]
                (or (some-> cmd (assoc :op :gcp.logging/MetricGet))
                    (cond-> {:op   :gcp.logging/MetricGet
                             :name name}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/MetricGet [{:keys [logging name]}]
  (MetricInfo/to-edn (.getMetric (client logging) name)))

(def MetricUpdate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/MetricUpdate]]]
      [:metric [:catn [:metric :gcp.logging/MetricInfo]]]]
   2 [:catn [:client :gcp.logging/client] [:metric :gcp.logging/MetricInfo]]})

(dwim/defdwim ->MetricUpdate
  {:facade    gcp.logging/update-metric
   :cmd       :gcp.logging/MetricUpdate
   :returns   {:schema :gcp.logging/MetricInfo}
   :arities   MetricUpdate-arities
   :normalize (fn [{:keys [cmd client metric]}]
                (or (some-> cmd (assoc :op :gcp.logging/MetricUpdate))
                    (cond-> {:op     :gcp.logging/MetricUpdate
                             :metric metric}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/MetricUpdate [{:keys [logging metric]}]
  (MetricInfo/to-edn (.update (client logging) (MetricInfo/from-edn metric))))

(def MetricDelete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/MetricDelete]]]
      [:name [:catn [:name :non-empty-string]]]]
   2 [:catn [:client :gcp.logging/client] [:name :non-empty-string]]})

(dwim/defdwim ->MetricDelete
  {:facade    gcp.logging/delete-metric
   :cmd       :gcp.logging/MetricDelete
   :returns   {:schema :boolean}
   :arities   MetricDelete-arities
   :normalize (fn [{:keys [cmd client name]}]
                (or (some-> cmd (assoc :op :gcp.logging/MetricDelete))
                    (cond-> {:op   :gcp.logging/MetricDelete
                             :name name}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/MetricDelete [{:keys [logging name]}]
  (.deleteMetric (client logging) name))

(def MetricList-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/MetricList]]]
      [:client [:catn [:client :gcp.logging/client]]]
      [:opts [:catn [:opts :gcp.logging/Logging.ListOption]]]]
   2 [:catn [:client :gcp.logging/client] [:opts :gcp.logging/Logging.ListOption]]})

(dwim/defdwim ->MetricList
  {:facade    gcp.logging/list-metrics
   :cmd       :gcp.logging/MetricList
   :returns   {:collection :lazy-seq, :schema :gcp.logging/MetricInfo}
   :arities   MetricList-arities
   :normalize (fn [{:keys [cmd client opts]}]
                (or (some-> cmd (assoc :op :gcp.logging/MetricList))
                    (cond-> {:op :gcp.logging/MetricList}
                      client (assoc :logging client)
                      opts   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.logging/MetricList [{:keys [logging opts]}]
  (let [res (.listMetrics (client logging) (L/ListOption-Array-from-edn opts))]
    (map MetricInfo/to-edn (.iterateAll res))))

#!----------------------------------------------------------------------------------------------------------------------
;; Sinks

(def SinkCreate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/SinkCreate]]]
      [:sink [:catn [:sink :gcp.logging/SinkInfo]]]]
   2 [:catn [:client :gcp.logging/client] [:sink :gcp.logging/SinkInfo]]})

(dwim/defdwim ->SinkCreate
  {:facade    gcp.logging/create-sink
   :cmd       :gcp.logging/SinkCreate
   :returns   {:schema :gcp.logging/SinkInfo}
   :arities   SinkCreate-arities
   :normalize (fn [{:keys [cmd client sink]}]
                (or (some-> cmd (assoc :op :gcp.logging/SinkCreate))
                    (cond-> {:op   :gcp.logging/SinkCreate
                             :sink sink}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/SinkCreate [{:keys [logging sink]}]
  (SinkInfo/to-edn (.create (client logging) (SinkInfo/from-edn sink))))

(def SinkGet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/SinkGet]]]
      [:name [:catn [:name :non-empty-string]]]]
   2 [:catn [:client :gcp.logging/client] [:name :non-empty-string]]})

(dwim/defdwim ->SinkGet
  {:facade    gcp.logging/get-sink
   :cmd       :gcp.logging/SinkGet
   :returns   {:schema :gcp.logging/SinkInfo, :nullable? true}
   :arities   SinkGet-arities
   :normalize (fn [{:keys [cmd client name]}]
                (or (some-> cmd (assoc :op :gcp.logging/SinkGet))
                    (cond-> {:op   :gcp.logging/SinkGet
                             :name name}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/SinkGet [{:keys [logging name]}]
  (SinkInfo/to-edn (.getSink (client logging) name)))

(def SinkUpdate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/SinkUpdate]]]
      [:sink [:catn [:sink :gcp.logging/SinkInfo]]]]
   2 [:catn [:client :gcp.logging/client] [:sink :gcp.logging/SinkInfo]]})

(dwim/defdwim ->SinkUpdate
  {:facade    gcp.logging/update-sink
   :cmd       :gcp.logging/SinkUpdate
   :returns   {:schema :gcp.logging/SinkInfo}
   :arities   SinkUpdate-arities
   :normalize (fn [{:keys [cmd client sink]}]
                (or (some-> cmd (assoc :op :gcp.logging/SinkUpdate))
                    (cond-> {:op   :gcp.logging/SinkUpdate
                             :sink sink}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/SinkUpdate [{:keys [logging sink]}]
  (SinkInfo/to-edn (.update (client logging) (SinkInfo/from-edn sink))))

(def SinkDelete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/SinkDelete]]]
      [:name [:catn [:name :non-empty-string]]]]
   2 [:catn [:client :gcp.logging/client] [:name :non-empty-string]]})

(dwim/defdwim ->SinkDelete
  {:facade    gcp.logging/delete-sink
   :cmd       :gcp.logging/SinkDelete
   :returns   {:schema :boolean}
   :arities   SinkDelete-arities
   :normalize (fn [{:keys [cmd client name]}]
                (or (some-> cmd (assoc :op :gcp.logging/SinkDelete))
                    (cond-> {:op   :gcp.logging/SinkDelete
                             :name name}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/SinkDelete [{:keys [logging name]}]
  (.deleteSink (client logging) name))

(def SinkList-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/SinkList]]]
      [:client [:catn [:client :gcp.logging/client]]]
      [:opts [:catn [:opts :gcp.logging/Logging.ListOption]]]]
   2 [:catn [:client :gcp.logging/client] [:opts :gcp.logging/Logging.ListOption]]})

(dwim/defdwim ->SinkList
  {:facade    gcp.logging/list-sinks
   :cmd       :gcp.logging/SinkList
   :returns   {:collection :lazy-seq, :schema :gcp.logging/SinkInfo}
   :arities   SinkList-arities
   :normalize (fn [{:keys [cmd client opts]}]
                (or (some-> cmd (assoc :op :gcp.logging/SinkList))
                    (cond-> {:op :gcp.logging/SinkList}
                      client (assoc :logging client)
                      opts   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.logging/SinkList [{:keys [logging opts]}]
  (let [res (.listSinks (client logging) (L/ListOption-Array-from-edn opts))]
    (map SinkInfo/to-edn (.iterateAll res))))

#!----------------------------------------------------------------------------------------------------------------------
;; Logs & Entries

(def LogDelete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/LogDelete]]]
      [:log [:catn [:log :non-empty-string]]]]
   2 [:altn
      [:client-log [:catn [:client :gcp.logging/client] [:log :non-empty-string]]]
      [:log-dest [:catn [:log :non-empty-string] [:destination :gcp.logging/LogDestinationName]]]]
   3 [:catn [:client :gcp.logging/client] [:log :non-empty-string] [:destination :gcp.logging/LogDestinationName]]})

(dwim/defdwim ->LogDelete
  {:facade    gcp.logging/delete-log
   :cmd       :gcp.logging/LogDelete
   :returns   {:schema :boolean}
   :arities   LogDelete-arities
   :normalize (fn [{:keys [cmd client log destination]}]
                (or (some-> cmd (assoc :op :gcp.logging/LogDelete))
                    (cond-> {:op  :gcp.logging/LogDelete
                             :log log}
                      client      (assoc :logging client)
                      destination (assoc :destination destination))))})

(defmethod g/-execute! :gcp.logging/LogDelete [{:keys [logging log destination]}]
  (if destination
    (.deleteLog (client logging) (g/coerce :string log) (LogDestinationName/from-edn destination))
    (.deleteLog (client logging) log)))

(def LogList-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/LogList]]]
      [:client [:catn [:client :gcp.logging/client]]]
      [:opts [:catn [:opts :gcp.logging/Logging.ListOption]]]]
   2 [:catn [:client :gcp.logging/client] [:opts :gcp.logging/Logging.ListOption]]})

(dwim/defdwim ->LogList
  {:facade    gcp.logging/list-logs
   :cmd       :gcp.logging/LogList
   :returns   {:collection :lazy-seq, :schema :string, :nullable? true}
   :arities   LogList-arities
   :normalize (fn [{:keys [cmd client opts]}]
                (or (some-> cmd (assoc :op :gcp.logging/LogList))
                    (cond-> {:op :gcp.logging/LogList}
                      client (assoc :logging client)
                      opts   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.logging/LogList [{:keys [logging opts]}]
  (let [res (.listLogs (client logging) (L/ListOption-Array-from-edn opts))]
    (seq (.iterateAll res))))

(def LogEntryList-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/LogEntryList]]]
      [:client [:catn [:client :gcp.logging/client]]]
      [:opts [:catn [:opts :gcp.logging/Logging.EntryListOption]]]]
   2 [:catn [:client :gcp.logging/client] [:opts :gcp.logging/Logging.EntryListOption]]})

(dwim/defdwim ->LogEntryList
  {:facade    gcp.logging/list-log-entries
   :cmd       :gcp.logging/LogEntryList
   :returns   {:collection :lazy-seq, :schema :gcp.logging/LogEntry}
   :arities   LogEntryList-arities
   :normalize (fn [{:keys [cmd client opts]}]
                (or (some-> cmd (assoc :op :gcp.logging/LogEntryList))
                    (cond-> {:op :gcp.logging/LogEntryList}
                      client (assoc :logging client)
                      opts   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.logging/LogEntryList [{:keys [logging opts]}]
  (let [res (.listLogEntries (client logging) (L/EntryListOption-Array-from-edn opts))]
    (map LogEntry/to-edn (.iterateAll res))))

(def LogEntryWrite-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/LogEntryWrite]]]
      [:entries [:catn [:entries [:sequential :gcp.logging/LogEntry]]]]]
   2 [:altn
      [:client-entries [:catn [:client :gcp.logging/client] [:entries [:sequential :gcp.logging/LogEntry]]]]
      [:entries-opts [:catn [:entries [:sequential :gcp.logging/LogEntry]] [:opts :gcp.logging/Logging.WriteOption]]]]
   3 [:catn [:client :gcp.logging/client] [:entries [:sequential :gcp.logging/LogEntry]] [:opts :gcp.logging/Logging.WriteOption]]})

(dwim/defdwim ->LogEntryWrite
  {:facade    gcp.logging/write
   :cmd       :gcp.logging/LogEntryWrite
   :returns   {:schema :nil}
   :arities   LogEntryWrite-arities
   :normalize (fn [{:keys [cmd client entries opts]}]
                (or (some-> cmd (assoc :op :gcp.logging/LogEntryWrite))
                    (cond-> {:op      :gcp.logging/LogEntryWrite
                             :entries entries}
                      client (assoc :logging client)
                      opts   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.logging/LogEntryWrite [{:keys [logging entries opts]}]
  (.write (client logging)
          (map LogEntry/from-edn entries)
          (L/WriteOption-Array-from-edn opts)))

(def LogEntryTail-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/LogEntryTail]]]
      [:client [:catn [:client :gcp.logging/client]]]
      [:opts [:catn [:opts :gcp.logging/Logging.TailOption]]]]
   2 [:catn [:client :gcp.logging/client] [:opts :gcp.logging/Logging.TailOption]]})

(dwim/defdwim ->LogEntryTail
  {:facade    gcp.logging/tail-log-entries
   :cmd       :gcp.logging/LogEntryTail
   :returns   {:handle true :class 'com.google.cloud.logging.LogEntryServerStream}
   :arities   LogEntryTail-arities
   :normalize (fn [{:keys [cmd client opts]}]
                (or (some-> cmd (assoc :op :gcp.logging/LogEntryTail))
                    (cond-> {:op :gcp.logging/LogEntryTail}
                      client (assoc :logging client)
                      opts   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.logging/LogEntryTail [{:keys [logging opts]}]
  (.tailLogEntries (client logging) (L/TailOption-Array-from-edn opts)))

(def MonitoredResourceDescriptorList-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/MonitoredResourceDescriptorList]]]
      [:client [:catn [:client :gcp.logging/client]]]
      [:opts [:catn [:opts :gcp.logging/Logging.ListOption]]]]
   2 [:catn [:client :gcp.logging/client] [:opts :gcp.logging/Logging.ListOption]]})

(dwim/defdwim ->MonitoredResourceDescriptorList
  {:facade    gcp.logging/list-MRDs
   :cmd       :gcp.logging/MonitoredResourceDescriptorList
   :returns   {:collection :lazy-seq, :schema :gcp.foreign.com.google.cloud/MonitoredResourceDescriptor}
   :arities   MonitoredResourceDescriptorList-arities
   :normalize (fn [{:keys [cmd client opts]}]
                (or (some-> cmd (assoc :op :gcp.logging/MonitoredResourceDescriptorList))
                    (cond-> {:op :gcp.logging/MonitoredResourceDescriptorList}
                      client (assoc :logging client)
                      opts   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.logging/MonitoredResourceDescriptorList [{:keys [logging opts]}]
  (let [res (.listMonitoredResourceDescriptors (client logging) (L/ListOption-Array-from-edn opts))]
    (map cloud/MonitoredResourceDescriptor-to-edn (.iterateAll res))))

(def PopulateMetadata-arities
  {1 [:catn [:cmd :gcp.logging/PopulateMetadata]]
   3 [:catn
      [:entries [:sequential :gcp.logging/LogEntry]]
      [:resource :gcp.foreign.com.google.cloud/MonitoredResource]
      [:exclusionPaths [:sequential :string]]]
   4 [:catn
      [:client :gcp.logging/client]
      [:entries [:sequential :gcp.logging/LogEntry]]
      [:resource :gcp.foreign.com.google.cloud/MonitoredResource]
      [:exclusionPaths [:sequential :string]]]})

(dwim/defdwim ->PopulateMetadata
  {:facade    gcp.logging/populate-metadata
   :cmd       :gcp.logging/PopulateMetadata
   :returns   {:collection :lazy-seq, :schema :gcp.logging/LogEntry}
   :arities   PopulateMetadata-arities
   :normalize (fn [{:keys [cmd client entries resource exclusionPaths]}]
                (or (some-> cmd (assoc :op :gcp.logging/PopulateMetadata))
                    (cond-> {:op             :gcp.logging/PopulateMetadata
                             :entries        entries
                             :resource       resource
                             :exclusionPaths exclusionPaths}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/PopulateMetadata [{:keys [logging entries resource exclusionPaths]}]
  (map LogEntry/to-edn
       (.populateMetadata (client logging)
                          (map LogEntry/from-edn entries)
                          (cloud/MonitoredResource-from-edn resource)
                          (into-array String exclusionPaths))))

#!----------------------------------------------------------------------------------------------------------------------
;; Client Control

(def Flush-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/Flush]]]
      [:client [:catn [:client :gcp.logging/client]]]]})

(dwim/defdwim ->Flush
  {:facade    gcp.logging/flush
   :cmd       :gcp.logging/Flush
   :returns   {:schema :nil}
   :arities   Flush-arities
   :normalize (fn [{:keys [cmd client]}]
                (or (some-> cmd (assoc :op :gcp.logging/Flush))
                    (cond-> {:op :gcp.logging/Flush}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/Flush [{:keys [logging]}]
  (.flush (client logging)))

(def FlushSeverityGet-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/FlushSeverityGet]]]
      [:client [:catn [:client :gcp.logging/client]]]]})

(dwim/defdwim ->FlushSeverityGet
  {:facade    gcp.logging/get-flush-severity
   :cmd       :gcp.logging/FlushSeverityGet
   :returns   {:schema :string}
   :arities   FlushSeverityGet-arities
   :normalize (fn [{:keys [cmd client]}]
                (or (some-> cmd (assoc :op :gcp.logging/FlushSeverityGet))
                    (cond-> {:op :gcp.logging/FlushSeverityGet}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/FlushSeverityGet [{:keys [logging]}]
  (.name (.getFlushSeverity (client logging))))

(def FlushSeveritySet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/FlushSeveritySet]]]
      [:severity [:catn [:severity :gcp.logging/Severity]]]]
   2 [:catn [:client :gcp.logging/client] [:severity :gcp.logging/Severity]]})

(dwim/defdwim ->FlushSeveritySet
  {:facade    gcp.logging/set-flush-severity
   :cmd       :gcp.logging/FlushSeveritySet
   :returns   {:schema :nil}
   :arities   FlushSeveritySet-arities
   :normalize (fn [{:keys [cmd client severity]}]
                (or (some-> cmd (assoc :op :gcp.logging/FlushSeveritySet))
                    (cond-> {:op       :gcp.logging/FlushSeveritySet
                             :severity severity}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/FlushSeveritySet [{:keys [logging severity]}]
  (.setFlushSeverity (client logging) (Severity/valueOf severity)))

(def WriteSynchronicityGet-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/WriteSynchronicityGet]]]
      [:client [:catn [:client :gcp.logging/client]]]]})

(dwim/defdwim ->WriteSynchronicityGet
  {:facade    gcp.logging/get-write-synchronicity
   :cmd       :gcp.logging/WriteSynchronicityGet
   :returns   {:schema :string}
   :arities   WriteSynchronicityGet-arities
   :normalize (fn [{:keys [cmd client]}]
                (or (some-> cmd (assoc :op :gcp.logging/WriteSynchronicityGet))
                    (cond-> {:op :gcp.logging/WriteSynchronicityGet}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/WriteSynchronicityGet [{:keys [logging]}]
  (.name (.getWriteSynchronicity (client logging))))

(def WriteSynchronicitySet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.logging/WriteSynchronicitySet]]]
      [:synchronicity [:catn [:synchronicity :gcp.logging/Synchronicity]]]]
   2 [:catn [:client :gcp.logging/client] [:synchronicity :gcp.logging/Synchronicity]]})

(dwim/defdwim ->WriteSynchronicitySet
  {:facade    gcp.logging/set-write-synchronicity
   :cmd       :gcp.logging/WriteSynchronicitySet
   :returns   {:schema :nil}
   :arities   WriteSynchronicitySet-arities
   :normalize (fn [{:keys [cmd client synchronicity]}]
                (or (some-> cmd (assoc :op :gcp.logging/WriteSynchronicitySet))
                    (cond-> {:op            :gcp.logging/WriteSynchronicitySet
                             :synchronicity synchronicity}
                      client (assoc :logging client))))})

(defmethod g/-execute! :gcp.logging/WriteSynchronicitySet [{:keys [logging synchronicity]}]
  (.setWriteSynchronicity (client logging) (Synchronicity/valueOf synchronicity)))
