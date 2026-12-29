(ns gcp.bigquery.core
  (:require
    [gcp.bigquery.BigQuery :as BQ]
    [gcp.bigquery.ConnectionSettings :as ConnectionSettings]
    [gcp.bigquery.DatasetId :as DatasetId]
    [gcp.bigquery.DatasetInfo :as DatasetInfo]
    [gcp.bigquery.InsertAllResponse :as InsertAllResponse]
    [gcp.bigquery.JobId :as JobId]
    [gcp.bigquery.JobInfo :as JobInfo]
    [gcp.bigquery.ModelId :as ModelId]
    [gcp.bigquery.ModelInfo :as ModelInfo]
    [gcp.bigquery.RoutineId :as RoutineId]
    [gcp.bigquery.RoutineInfo :as RoutineInfo]
    [gcp.bigquery.Schema :as Schema]
    [gcp.bigquery.TableId :as TableId]
    [gcp.bigquery.TableInfo :as TableInfo]
    [gcp.bigquery.WriteChannelConfiguration :as WriteChannelConfiguration]
    [gcp.bigquery.custom :as custom]
    [gcp.bigquery.custom.BigQueryException :as BigQueryException]
    [gcp.bigquery.custom.BigQueryOptions :as BQO]
    [gcp.bigquery.custom.BigQueryRetryConfig :as BigQueryRetryConfig]
    [gcp.bigquery.custom.QueryJobConfiguration :as QJC]
    [gcp.dwim :as dwim]
    [gcp.foreign.com.google.cloud :as cloud]
    [gcp.global :as g])
  (:import
    (com.google.cloud RetryOption)
    (com.google.cloud.bigquery BigQuery BigQuery$JobField BigQuery$JobOption JobStatus$State)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? BigQuery arg)
         arg
         (or (get @*clients arg)
             (let [client (BQO/get-service arg)]
               (swap! *clients assoc arg client)
               client))))))

(def registry
  {:gcp.bigquery/client
   [:or
    {:gcp/key       :gcp.bigquery/client
     :doc           "A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client."
     :error/message "a BigQuery client, options map, or nil for default"}
    (g/instance-schema com.google.cloud.bigquery.BigQuery)
    :gcp.bigquery/BigQueryOptions]

   :gcp.bigquery/dataset
   [:or {:doc "A DatasetId (map or instance), or a map containing :datasetId."}
    :gcp.bigquery/DatasetId
    [:map [:datasetId :gcp.bigquery/DatasetId]]]

   :gcp.bigquery/table
   [:or {:doc "A TableId (map or instance), or a map containing :tableId."}
    :gcp.bigquery/TableId
    [:map [:tableId :gcp.bigquery/TableId]]]

   :gcp.bigquery/job
   [:or {:doc "A job ID string, JobId (map or instance), or a map containing :jobId."}
    :non-empty-string
    :gcp.bigquery/JobId
    [:map [:jobId :gcp.bigquery/JobId]]]

   :gcp.bigquery/routine
   [:or {:doc "A RoutineId (map or instance), or a map containing :routineId."}
    :gcp.bigquery/RoutineId
    [:map [:routineId :gcp.bigquery/RoutineId]]]

   :gcp.bigquery/model
   [:or {:doc "A ModelId (map or instance), or a map containing :modelId."}
    :gcp.bigquery/ModelId
    [:map [:modelId :gcp.bigquery/ModelId]]]

   :gcp.bigquery/insert-rows
   [:sequential
    {:min     1
     :gen/max 1
     :doc     "Non-empty sequence of InsertAllRequest$RowToInsert maps or instances."}
    :gcp.bigquery/InsertAllRequest$RowToInsert]

   :gcp.bigquery/query-string
   [:string
    {:doc           "Non-empty BigQuery SQL query string."
     :error/example "SELECT * FROM project.dataset.table LIMIT 1"
     :error/message "non-empty string"
     :min           1
     :gen/max       1}]

   :gcp.bigquery/NamedParameters
   [:map-of {:gcp/key       :gcp.bigquery/NamedParameters
             :doc           "Map of parameter names (keyword or non-empty string) to QueryParameterValue, referenced in SQL via @key."
             :gen/max       3
             :error/message "Map<(kw|string), :gcp.bigquery/QueryParameterValue>; Referenced in query via `@key`"
             :error/example "{:foo \"bar\"}"}
    [:or 'simple-keyword? :non-empty-string]
    :gcp.bigquery/QueryParameterValue]

   :gcp.bigquery/PositionalParameters
   [:sequential {:gcp/key       :gcp.bigquery/PositionalParameters
                 :doc           "Sequence of QueryParameterValue entries, referenced in SQL in order via ?."
                 :gen/max       3
                 :error/message "Seq<:gcp.bigquery/QueryParameterValue>; Referenced in query in order via `?`"
                 :error/example "[\"val1\" \"val2\"]"}
    :gcp.bigquery/QueryParameterValue]

   :gcp.bigquery/DatasetList
   [:map {:doc "cmd definition for bq.listDatasets()"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:projectId {:optional true} [:maybe :string]]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.DatasetListOption]]]

   :gcp.bigquery/DatasetGet
   [:map {:doc "cmd definition for bq.getDataset()"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:datasetId :gcp.bigquery/DatasetId]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.DatasetOption]]]

   :gcp.bigquery/DatasetCreate
   [:map {:doc "cmd definition for bq.create(datasetInfo)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:datasetInfo :gcp.bigquery/DatasetInfo]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.DatasetOption]]]

   :gcp.bigquery/DatasetUpdate
   [:map {:doc "cmd definition for bq.update(datasetInfo)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:datasetInfo :gcp.bigquery/DatasetInfo]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.DatasetOption]]]

   :gcp.bigquery/DatasetDelete
   [:map {:doc "cmd definition for bq.delete(datasetId)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:datasetId :gcp.bigquery/DatasetId]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.DatasetDeleteOption]]]

   :gcp.bigquery/TableList
   [:map {:doc "cmd definition for bq.listTables(datasetId)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:datasetId :gcp.bigquery/DatasetId]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.TableListOption]]]

   :gcp.bigquery/TableListPartitions
   [:map {:doc "cmd definition for bq.listPartitions(tableId)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:tableId :gcp.bigquery/TableId]]

   :gcp.bigquery/TableGet
   [:map {:doc "cmd definition for bq.getTable()"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:tableId :gcp.bigquery/TableId]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.TableOption]]]

   :gcp.bigquery/TableCreate
   [:map {:doc "cmd definition for bq.create(tableInfo)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:tableInfo :gcp.bigquery/TableInfo]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.TableOption]]]

   :gcp.bigquery/TableUpdate
   [:map {:doc "cmd definition for bq.update(tableInfo)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:tableInfo :gcp.bigquery/TableInfo]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.TableOption]]]

   :gcp.bigquery/TableDelete
   [:map {:doc "cmd definition for bq.delete(tableId)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:tableId :gcp.bigquery/TableId]]

   :gcp.bigquery/TableListData
   [:map {:doc "cmd definition for bq.listTableData()"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:tableId :gcp.bigquery/TableId]
    [:schema {:optional true} [:maybe :gcp.bigquery/Schema]]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.TableDataListOption]]]

   :gcp.bigquery/RoutineList
   [:map {:doc "cmd definition for bq.listRoutines(datasetId)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:datasetId :gcp.bigquery/DatasetId]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.RoutineListOption]]]

   :gcp.bigquery/RoutineGet
   [:map {:doc "cmd definition for bq.getRoutine()"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:routineId :gcp.bigquery/RoutineId]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.RoutineOption]]]

   :gcp.bigquery/RoutineCreate
   [:map {:doc "cmd definition for bq.create(routineInfo)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:routineInfo :gcp.bigquery/RoutineInfo]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.RoutineOption]]]

   :gcp.bigquery/RoutineUpdate
   [:map {:doc "cmd definition for bq.update(routineInfo)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:routineInfo :gcp.bigquery/RoutineInfo]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.RoutineOption]]]

   :gcp.bigquery/RoutineDelete
   [:map {:doc "cmd definition for bq.delete(routineId)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:routineId :gcp.bigquery/RoutineId]]

   :gcp.bigquery/ModelList
   [:map {:doc "cmd definition for bq.listModels(datasetId)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:datasetId :gcp.bigquery/DatasetId]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.ModelListOption]]]

   :gcp.bigquery/ModelGet
   [:map {:doc "cmd definition for bq.getModel()"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:modelId :gcp.bigquery/ModelId]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.ModelOption]]]

   :gcp.bigquery/ModelUpdate
   [:map {:doc "cmd definition for bq.update(modelInfo)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:modelInfo :gcp.bigquery/ModelInfo]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.ModelOption]]]

   :gcp.bigquery/ModelDelete
   [:map {:doc "cmd definition for bq.delete(modelId)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:modelId :gcp.bigquery/ModelId]]

   :gcp.bigquery/JobList
   [:map {:doc "cmd definition for bq.listJobs()"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.JobListOption]]]

   :gcp.bigquery/JobCancel
   [:map {:doc "cmd definition for bq.cancel(jobId)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:jobId :gcp.bigquery/JobId]]

   :gcp.bigquery/JobCreate
   [:map {:doc "cmd definition for bq.create(jobInfo)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:jobInfo :gcp.bigquery/JobInfo]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.JobOption]]]

   :gcp.bigquery/JobGet
   [:map {:doc "cmd definition for bq.getJob(jobId)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:jobId :gcp.bigquery/JobId]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.JobOption]]]

   :gcp.bigquery/JobUpdate
   [:map {:doc "cmd definition for bq.update(jobInfo)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:jobInfo :gcp.bigquery/JobInfo]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.JobOption]]]

   :gcp.bigquery/JobDelete
   [:map {:doc "cmd definition for bq.delete(jobId)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:jobId :gcp.bigquery/JobId]]

   :gcp.bigquery/JobWaitFor
   [:map {:doc "cmd definition for job.waitFor()"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:jobId :gcp.bigquery/JobId]
    [:retryOptions {:optional true}
     [:maybe [:sequential :gcp.foreign.com.google.cloud/RetryOption]]]
    [:bigQueryRetryConfig {:optional true} [:maybe :gcp.bigquery/BigQueryRetryConfig]]]

   :gcp.bigquery/JobIsDone
   [:map {:doc "cmd definition for job.isDone()"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:jobId :gcp.bigquery/JobId]]

   :gcp.bigquery/IamPolicyGet
   [:map {:doc "cmd definition for bq.IamPolicyGet(tableId)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:tableId :gcp.bigquery/TableId]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.IAMOption]]]

   :gcp.bigquery/IamPolicySet
   [:map {:doc "cmd definition for bq.IamPolicySet(tableId, policy)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:tableId :gcp.bigquery/TableId]
    [:policy ::cloud/Policy]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.IAMOption]]]

   :gcp.bigquery/IamPermissionsTest
   [:map {:doc "cmd definition for bq.IamPermissionsTest(tableId, permissions)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:tableId :gcp.bigquery/TableId]
    [:permissions [:sequential :string]]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.IAMOption]]]

   :gcp.bigquery/InsertAll
   [:map {:doc "cmd definition for bq.insertAll(insertAllRequest)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:insertAllRequest :gcp.bigquery/InsertAllRequest]]

   :gcp.bigquery/Query
   [:map {:doc "cmd definition for bq.query(configuration)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:configuration :gcp.bigquery/QueryJobConfiguration]
    [:jobId {:optional true} [:maybe :gcp.bigquery/JobId]]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.JobOption]]]

   :gcp.bigquery/QueryWithTimeout
   [:map {:doc "cmd definition for bq.queryWithTimeout(configuration, timeoutMs)"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:configuration :gcp.bigquery/QueryJobConfiguration]
    [:timeoutMs :int]
    [:jobId {:optional true} [:maybe :gcp.bigquery/JobId]]
    [:opts {:optional true} [:maybe :gcp.bigquery/BigQuery.JobOption]]]

   :gcp.bigquery/ConnectionCreate
   [:map {:doc "cmd definition for bq.createConnection()"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:connectionSettings {:optional true} [:maybe :gcp.bigquery/ConnectionSettings]]]

   :gcp.bigquery/Writer
   [:map {:doc "cmd definition for bq.writer()"}
    [:bigquery {:optional true} [:maybe [:ref :gcp.bigquery/client]]]
    [:writeChannelConfiguration :gcp.bigquery/WriteChannelConfiguration]
    [:jobId {:optional true} [:maybe :gcp.bigquery/JobId]]]})

(g/include-registry! "gcp.bigquery.core" registry)

(def execute! g/execute!)

(defn- id-value
  [m id-key value-key]
  (if (map? m)
    (if-let [id (get m id-key)]
      (id-value id id-key value-key)
      (get m value-key))
    m))

(defn- resolve-id
  "Resolve map-or-string IDs to canonical map form."
  [m {:keys [project dataset table model routine] :as parsed}]
  (assert (nil? (:job parsed)))
  (if (map? m)
    m
    (cond-> {}
            project  (assoc :project (id-value project :projectId :project))
            dataset  (assoc :dataset (id-value dataset :datasetId :dataset))
            table    (assoc :table (id-value table :tableId :table))
            model    (assoc :model (id-value model :modelId :model))
            routine  (assoc :routine (id-value routine :routineId :routine)))))

;; TODO location?
(defn- resolve-job-id
  "Resolve a job value to canonical JobId map form."
  [job]
  (cond
    (string? job) {:job job}
    (and (map? job) (contains? job :jobId)) (:jobId job)
    :else job))


#!----------------------------------------------------------------------------------------------------------------------
#! DatasetList

(def DatasetList-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/DatasetList]]]
      [:project [:catn [:projectId :string]]]
      [:opts [:catn [:opts :gcp.bigquery/BigQuery.DatasetListOption]]]
      [:client [:catn [:client :gcp.bigquery/client]]]]
   2 [:altn
      [:project-opts [:catn [:projectId :string] [:opts :gcp.bigquery/BigQuery.DatasetListOption]]]
      [:client-project [:catn [:client :gcp.bigquery/client] [:projectId :string]]]
      [:client-opts [:catn [:client :gcp.bigquery/client] [:opts :gcp.bigquery/BigQuery.DatasetListOption]]]]
   3 [:catn
      [:client :gcp.bigquery/client]
      [:projectId :string]
      [:opts :gcp.bigquery/BigQuery.DatasetListOption]]})

(dwim/defdwim ->DatasetList
              {:facade      gcp.bigquery/list-datasets
               :cmd         :gcp.bigquery/DatasetList
               :group       :datasets
               :semantics   #{:lazy :read-only}
               :returns     {:schema :gcp.bigquery/DatasetInfo :collection :lazy-seq}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "listDatasets"}
               :arities     DatasetList-arities
               :normalize (fn [{:keys [client projectId opts cmd] :as _parsed}]
                            (if cmd
                              (assoc cmd :op :gcp.bigquery/DatasetList)
                              {:op        :gcp.bigquery/DatasetList
                               :bigquery  client
                               :projectId projectId
                               :opts      opts}))})

(defmethod g/-execute! :gcp.bigquery/DatasetList [{:keys [bigquery projectId opts]}]
  (let [client (client bigquery)
        opts (BQ/DatasetListOption-Array-from-edn opts)
        res (if projectId
              (.listDatasets client projectId opts)
              (.listDatasets client opts))]
    (map DatasetInfo/to-edn (seq (.iterateAll res)))))

#!----------------------------------------------------------------------------------------------------------------------

(def DatasetCreate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/DatasetCreate]]]
      [:dataset [:catn [:dataset :gcp.bigquery/dataset]]]]
   2 [:altn
      [:dataset-opts   [:catn [:dataset :gcp.bigquery/dataset]  [:opts :gcp.bigquery/BigQuery.DatasetOption]]]
      [:client-dataset [:catn [:client :gcp.bigquery/client]  [:dataset :gcp.bigquery/dataset]]]]
   3 [:catn
      [:client :gcp.bigquery/client]
      [:dataset :gcp.bigquery/dataset]
      [:opts :gcp.bigquery/BigQuery.DatasetOption]]})

(dwim/defdwim ->DatasetCreate
              {:facade      gcp.bigquery/create-dataset
               :cmd         :gcp.bigquery/DatasetCreate
               :group       :datasets
               :semantics   #{:sync :blocking :create}
               :returns     {:schema :gcp.bigquery/DatasetInfo}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "create"}
               :arities     DatasetCreate-arities
               :normalize (fn [{:keys [cmd client dataset opts]}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/DatasetCreate))
                                {:op          :gcp.bigquery/DatasetCreate
                                 :bigquery    client
                                 :datasetInfo (if (:datasetId dataset)
                                                dataset
                                                {:datasetId dataset})
                                 :opts        opts}))})

(defmethod g/-execute! :gcp.bigquery/DatasetCreate [{:keys [bigquery datasetInfo opts]}]
  (let [client (client bigquery)
        datasetInfo (DatasetInfo/from-edn datasetInfo)
        opts (BQ/DatasetOption-Array-from-edn opts)]
    (DatasetInfo/to-edn (.create client datasetInfo opts))))

#!----------------------------------------------------------------------------------------------------------------------
;; DatasetUpdate

(def DatasetUpdate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/DatasetUpdate]]]
      [:datasetInfo [:catn [:datasetInfo :gcp.bigquery/DatasetInfo]]]]
   2 [:altn
      [:datasetInfo-opts [:catn [:datasetInfo :gcp.bigquery/DatasetInfo] [:opts :gcp.bigquery/BigQuery.DatasetOption]]]
      [:client-datasetInfo [:catn [:client :gcp.bigquery/client] [:datasetInfo :gcp.bigquery/DatasetInfo]]]]
   3 [:catn
      [:client :gcp.bigquery/client]
      [:datasetInfo :gcp.bigquery/DatasetInfo]
      [:opts :gcp.bigquery/BigQuery.DatasetOption]]})

(dwim/defdwim ->DatasetUpdate
              {:facade      gcp.bigquery/update-dataset
               :cmd         :gcp.bigquery/DatasetUpdate
               :group       :datasets
               :semantics   #{:sync :blocking :update}
               :returns     {:schema :gcp.bigquery/DatasetInfo}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "update"}
               :arities     DatasetUpdate-arities
               :normalize (fn [{:keys [cmd client datasetInfo opts]}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/DatasetUpdate))
                                {:op          :gcp.bigquery/DatasetUpdate
                                 :bigquery    client
                                 :datasetInfo datasetInfo
                                 :opts        opts}))})

(defmethod g/-execute! :gcp.bigquery/DatasetUpdate [{:keys [bigquery datasetInfo opts]}]
  (let [client (client bigquery)
        datasetInfo (DatasetInfo/from-edn datasetInfo)
        opts (BQ/DatasetOption-Array-from-edn opts)]
    (DatasetInfo/to-edn (.update client datasetInfo opts))))

#!----------------------------------------------------------------------------------------------------------------------
;; DatasetGet

(def DatasetGet-arities
  {1 [:altn
      [:cmd       [:catn [:cmd :gcp.bigquery/DatasetGet]]]
      [:dataset   [:catn [:dataset :gcp.bigquery/dataset]]]]
   2 [:altn
      [:dataset-opts   [:catn [:dataset :gcp.bigquery/dataset] [:opts :gcp.bigquery/BigQuery.DatasetOption]]]
      [:client-dataset [:catn [:client :gcp.bigquery/client] [:dataset :gcp.bigquery/dataset]]]]
   3 [:catn
      [:client :gcp.bigquery/client]
      [:dataset :gcp.bigquery/dataset]
      [:opts :gcp.bigquery/BigQuery.DatasetOption]]})

(dwim/defdwim ->DatasetGet
              {:facade      gcp.bigquery/get-dataset
               :cmd         :gcp.bigquery/DatasetGet
               :group       :datasets
               :semantics   #{:sync :blocking :read-only}
               :returns     {:schema :gcp.bigquery/DatasetInfo :nullable? true}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "getDataset"}
               :arities     DatasetGet-arities
               :normalize (fn [{:keys [cmd client dataset opts] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/DatasetGet))
                                (let [resolved-id (get dataset :datasetId (resolve-id dataset parsed))]
                                  {:op        :gcp.bigquery/DatasetGet
                                   :bigquery  client
                                   :datasetId resolved-id
                                   :opts      opts})))})

(defmethod g/-execute! :gcp.bigquery/DatasetGet [{:keys [bigquery datasetId opts]}]
  (let [client (client bigquery)
        datasetId (DatasetId/from-edn datasetId)
        opts (BQ/DatasetOption-Array-from-edn opts)]
    (some-> (.getDataset client datasetId opts) DatasetInfo/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DatasetDelete

(def DatasetDelete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/DatasetDelete]]]
      [:dataset [:catn [:dataset :gcp.bigquery/dataset]]]]
   2 [:altn
      [:dataset-opts [:catn [:dataset :gcp.bigquery/dataset] [:opts :gcp.bigquery/BigQuery.DatasetDeleteOption]]]
      [:client-dataset [:catn [:client :gcp.bigquery/client] [:dataset :gcp.bigquery/dataset]]]]
   3 [:catn
      [:client :gcp.bigquery/client]
      [:dataset :gcp.bigquery/dataset]
      [:opts :gcp.bigquery/BigQuery.DatasetDeleteOption]]})

(dwim/defdwim ->DatasetDelete
              {:facade      gcp.bigquery/delete-dataset
               :cmd         :gcp.bigquery/DatasetDelete
               :group       :datasets
               :semantics   #{:sync :blocking :destructive}
               :returns     {:schema :boolean}
               :return-tag  'boolean
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "delete"}
               :arities     DatasetDelete-arities
               :normalize (fn [{:keys [cmd client dataset opts] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/DatasetDelete))
                                (let [resolved-id (get dataset :datasetId (resolve-id dataset parsed))]
                                  {:op        :gcp.bigquery/DatasetDelete
                                   :bigquery  client
                                   :datasetId resolved-id
                                   :opts      opts})))})

(defmethod g/-execute! :gcp.bigquery/DatasetDelete [{:keys [bigquery datasetId opts]}]
  (let [client (client bigquery)
        datasetId (DatasetId/from-edn datasetId)
        opts (BQ/DatasetDeleteOption-Array-from-edn opts)]
    (.delete client datasetId opts)))

#!----------------------------------------------------------------------------------------------------------------------
;; TableList

(def ^:private TableList-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/TableList]]]
      [:dataset [:catn [:dataset :gcp.bigquery/dataset]]]]
   2 [:altn
      [:project-dataset [:catn [:project :non-empty-string] [:dataset :non-empty-string]]]
      [:dataset-opts [:catn [:dataset :gcp.bigquery/dataset] [:opts :gcp.bigquery/BigQuery.TableListOption]]]
      [:client-dataset [:catn [:client :gcp.bigquery/client] [:dataset :gcp.bigquery/dataset]]]]
   3 [:altn
      [:project-dataset-opts [:catn
                              [:project :non-empty-string]
                              [:dataset :non-empty-string]
                              [:opts :gcp.bigquery/BigQuery.TableListOption]]]
      [:client-project-dataset [:catn
                                [:client :gcp.bigquery/client]
                                [:project :non-empty-string]
                                [:dataset :non-empty-string]]]
      [:client-dataset-opts [:catn [:client :gcp.bigquery/client] [:dataset :gcp.bigquery/dataset] [:opts :gcp.bigquery/BigQuery.TableListOption]]]]
   4 [:catn
      [:client :gcp.bigquery/client]
      [:project :non-empty-string]
      [:dataset :non-empty-string]
      [:opts :gcp.bigquery/BigQuery.TableListOption]]})

(defn keywordize-map [m]
  (into {}
        (map
          (fn [[k v]]
            [(keyword k) v]))
        m))

(defn- TableLite-to-edn [^com.google.cloud.bigquery.Table arg]
  (cond-> {:definition {:type (.name (.getType (.getDefinition arg)))}
           :generatedId (.getGeneratedId arg)
           :creationTime (.getCreationTime arg)
           :tableId (TableId/to-edn (.getTableId arg))}
          (seq (.getLabels arg))
          (assoc :labels (keywordize-map (.getLabels arg)))
          (seq (.getResourceTags arg))
          (assoc :resourceTags (keywordize-map (.getResourceTags arg)))))

(dwim/defdwim ->TableList
              {:facade      gcp.bigquery/list-tables
               :cmd         :gcp.bigquery/TableList
               :group       :tables
               :semantics   #{:lazy :read-only}
               :returns     {:schema :gcp.bigquery/TableInfo :collection :lazy-seq}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "listTables"}
               :arities     TableList-arities
               :normalize (fn [{:keys [cmd client dataset opts] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/TableList))
                                (let [resolved-id (get dataset :datasetId (resolve-id dataset parsed))]
                                  {:op        :gcp.bigquery/TableList
                                   :bigquery  client
                                   :datasetId resolved-id
                                   :opts      opts})))})

(defmethod g/-execute! :gcp.bigquery/TableList [{:keys [bigquery datasetId opts]}]
  (let [client (client bigquery)
        datasetId (DatasetId/from-edn datasetId)
        opts (BQ/TableListOption-Array-from-edn opts)
        res (.listTables client datasetId opts)]
    (map TableLite-to-edn (seq (.iterateAll res)))))

#!----------------------------------------------------------------------------------------------------------------------
;; TableListPartitions

(def ^:private TableListPartitions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/TableListPartitions]]]
      [:table [:catn [:table :gcp.bigquery/table]]]]
   2 [:altn
      [:client-table [:catn [:client :gcp.bigquery/client] [:table :gcp.bigquery/table]]]
      [:dataset-table [:catn [:dataset :non-empty-string] [:table :non-empty-string]]]]
   3 [:altn
      [:client-dataset-table [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:table :non-empty-string]]]
      [:project-dataset-table [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string]]]]
   4 [:catn
      [:client :gcp.bigquery/client]
      [:project :non-empty-string]
      [:dataset :non-empty-string]
      [:table :non-empty-string]]})

(dwim/defdwim ->TableListPartitions
              {:facade      gcp.bigquery/list-partitions
               :cmd         :gcp.bigquery/TableListPartitions
               :group       :tables
               :semantics   #{:sync :blocking :read-only}
               :returns     {:schema :string :collection :vector}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "listPartitions"}
               :arities     TableListPartitions-arities
               :normalize (fn [{:keys [cmd client table] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/TableListPartitions))
                                (let [resolved-id (get table :tableId (resolve-id table parsed))]
                                  {:op       :gcp.bigquery/TableListPartitions
                                   :bigquery client
                                   :tableId  resolved-id})))})

(defmethod g/-execute! :gcp.bigquery/TableListPartitions [{:keys [bigquery tableId]}]
  (let [client (client bigquery)
        tableId (TableId/from-edn tableId)]
    (vec (.listPartitions client tableId))))

#!----------------------------------------------------------------------------------------------------------------------
;; TableCreate

(def ^:private TableCreate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/TableCreate]]]
      [:tableInfo [:catn [:tableInfo :gcp.bigquery/TableInfo]]]]
   2 [:altn
      [:client-tableInfo [:catn [:client :gcp.bigquery/client] [:tableInfo :gcp.bigquery/TableInfo]]]
      [:tableInfo-opts [:catn [:tableInfo :gcp.bigquery/TableInfo] [:opts :gcp.bigquery/BigQuery.TableOption]]]]
   3 [:catn
      [:client :gcp.bigquery/client]
      [:tableInfo :gcp.bigquery/TableInfo]
      [:opts :gcp.bigquery/BigQuery.TableOption]]})

(dwim/defdwim ->TableCreate
              {:facade      gcp.bigquery/create-table
               :cmd         :gcp.bigquery/TableCreate
               :group       :tables
               :semantics   #{:sync :blocking :create}
               :returns     {:schema :gcp.bigquery/TableInfo}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "create"}
               :arities     TableCreate-arities
               :normalize (fn [{:keys [cmd client tableInfo opts]}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/TableCreate))
                                {:op        :gcp.bigquery/TableCreate
                                 :bigquery  client
                                 :tableInfo tableInfo
                                 :opts      opts}))})

(defmethod g/-execute! :gcp.bigquery/TableCreate [{:keys [bigquery tableInfo opts]}]
  (let [client (client bigquery)
        tableInfo (TableInfo/from-edn tableInfo)
        opts (BQ/TableOption-Array-from-edn opts)]
    (TableInfo/to-edn (.create client tableInfo opts))))

#!----------------------------------------------------------------------------------------------------------------------
;; TableUpdate

(def ^:private TableUpdate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/TableUpdate]]]
      [:tableInfo [:catn [:tableInfo :gcp.bigquery/TableInfo]]]]
   2 [:altn
      [:client-tableInfo [:catn [:client :gcp.bigquery/client] [:tableInfo :gcp.bigquery/TableInfo]]]
      [:tableInfo-opts [:catn [:tableInfo :gcp.bigquery/TableInfo] [:opts :gcp.bigquery/BigQuery.TableOption]]]]
   3 [:catn
      [:client :gcp.bigquery/client]
      [:tableInfo :gcp.bigquery/TableInfo]
      [:opts :gcp.bigquery/BigQuery.TableOption]]})

(dwim/defdwim ->TableUpdate
              {:facade      gcp.bigquery/update-table
               :cmd         :gcp.bigquery/TableUpdate
               :group       :tables
               :semantics   #{:sync :blocking :update}
               :returns     {:schema :gcp.bigquery/TableInfo}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "update"}
               :arities     TableUpdate-arities
               :normalize (fn [{:keys [cmd client tableInfo opts]}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/TableUpdate))
                                {:op        :gcp.bigquery/TableUpdate
                                 :bigquery  client
                                 :tableInfo tableInfo
                                 :opts      opts}))})

(defmethod g/-execute! :gcp.bigquery/TableUpdate [{:keys [bigquery tableInfo opts]}]
  (let [client (client bigquery)
        tableInfo (TableInfo/from-edn tableInfo)
        opts (BQ/TableOption-Array-from-edn opts)]
    (TableInfo/to-edn (.update client tableInfo opts))))

#!----------------------------------------------------------------------------------------------------------------------
;; TableGet

(def ^:private TableGet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/TableGet]]]
      [:table [:catn [:table :gcp.bigquery/table]]]]
   2 [:altn
      [:dataset-table-name [:catn [:dataset :gcp.bigquery/dataset] [:table :non-empty-string]]]
      [:table-opts [:catn [:table :gcp.bigquery/table] [:opts :gcp.bigquery/BigQuery.TableOption]]]
      [:client-tableId [:catn [:client :gcp.bigquery/client] [:table :gcp.bigquery/table]]]]
   3 [:altn
      [:project-dataset-table [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string]]]
      [:dataset-table-opts [:catn [:dataset :non-empty-string] [:table :non-empty-string] [:opts :gcp.bigquery/BigQuery.TableOption]]]
      [:client-dataset-table [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:table :non-empty-string]]]
      [:client-tableId-opts [:catn [:client :gcp.bigquery/client] [:table :gcp.bigquery/table] [:opts :gcp.bigquery/BigQuery.TableOption]]]]
   4 [:altn
      [:project-dataset-table-opts [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string] [:opts :gcp.bigquery/BigQuery.TableOption]]]
      [:client-project-dataset-table [:catn [:client :gcp.bigquery/client] [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string]]]
      [:client-dataset-table-opts [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:table :non-empty-string] [:opts :gcp.bigquery/BigQuery.TableOption]]]]
   5 [:catn
      [:client :gcp.bigquery/client]
      [:project :non-empty-string]
      [:dataset :non-empty-string]
      [:table :non-empty-string]
      [:opts :gcp.bigquery/BigQuery.TableOption]]})

(dwim/defdwim ->TableGet
              {:facade      gcp.bigquery/get-table
               :cmd         :gcp.bigquery/TableGet
               :group       :tables
               :semantics   #{:sync :blocking :read-only}
               :returns     {:schema :gcp.bigquery/TableInfo :nullable? true}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "getTable"}
               :arities     TableGet-arities
               :normalize (fn [{:keys [cmd client table opts] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/TableGet))
                                (let [resolved-id (get table :tableId (resolve-id table parsed))]
                                  {:op       :gcp.bigquery/TableGet
                                   :bigquery client
                                   :tableId  resolved-id
                                   :opts     opts})))})

(defmethod g/-execute! :gcp.bigquery/TableGet [{:keys [bigquery tableId opts]}]
  (let [client (client bigquery)
        tableId (TableId/from-edn tableId)
        opts (BQ/TableOption-Array-from-edn opts)]
    (some-> (.getTable client tableId opts) TableInfo/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
;; TableDelete

(def ^:private TableDelete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/TableDelete]]]
      [:table [:catn [:table :gcp.bigquery/table]]]]
   2 [:altn
      [:client-table [:catn [:client :gcp.bigquery/client] [:table :gcp.bigquery/table]]]
      [:dataset-table [:catn [:dataset :non-empty-string] [:table :non-empty-string]]]]
   3 [:altn
      [:client-dataset-table [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:table :non-empty-string]]]
      [:project-dataset-table [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string]]]]
   4 [:catn
      [:client :gcp.bigquery/client]
      [:project :non-empty-string]
      [:dataset :non-empty-string]
      [:table :non-empty-string]]})

(dwim/defdwim ->TableDelete
              {:facade      gcp.bigquery/delete-table
               :cmd         :gcp.bigquery/TableDelete
               :group       :tables
               :semantics   #{:sync :blocking :destructive}
               :returns     {:schema :boolean}
               :return-tag  'boolean
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "delete"}
               :arities     TableDelete-arities
               :normalize (fn [{:keys [cmd client table] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/TableDelete))
                                (let [resolved-id (get table :tableId (resolve-id table parsed))]
                                  {:op       :gcp.bigquery/TableDelete
                                   :bigquery client
                                   :tableId  resolved-id})))})

(defmethod g/-execute! :gcp.bigquery/TableDelete [{:keys [bigquery tableId]}]
  (let [client (client bigquery)
        tableId (TableId/from-edn tableId)]
    (.delete client tableId)))

#!----------------------------------------------------------------------------------------------------------------------
;; TableListData

(def ^:private TableListData-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/TableListData]]]
      [:tableId [:catn [:table :gcp.bigquery/table]]]]
   2 [:altn
      [:client-tableId [:catn [:client :gcp.bigquery/client] [:table :gcp.bigquery/table]]]
      [:dataset-table [:catn [:dataset :non-empty-string] [:table :non-empty-string]]]
      [:tableId-schema [:catn [:table :gcp.bigquery/table] [:schema :gcp.bigquery/Schema]]]
      [:tableId-opts [:catn [:table :gcp.bigquery/table] [:opts :gcp.bigquery/BigQuery.TableDataListOption]]]]
   3 [:altn
      [:client-dataset-table [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:table :non-empty-string]]]
      [:client-tableId-schema [:catn [:client :gcp.bigquery/client] [:table :gcp.bigquery/table] [:schema :gcp.bigquery/Schema]]]
      [:client-tableId-opts [:catn [:client :gcp.bigquery/client] [:table :gcp.bigquery/table] [:opts :gcp.bigquery/BigQuery.TableDataListOption]]]
      [:project-dataset-table [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string]]]
      [:dataset-table-schema [:catn [:dataset :non-empty-string] [:table :non-empty-string] [:schema :gcp.bigquery/Schema]]]
      [:dataset-table-opts [:catn [:dataset :non-empty-string] [:table :non-empty-string] [:opts :gcp.bigquery/BigQuery.TableDataListOption]]]
      [:tableId-schema-opts [:catn [:table :gcp.bigquery/table] [:schema :gcp.bigquery/Schema] [:opts :gcp.bigquery/BigQuery.TableDataListOption]]]]
   4 [:altn
      [:client-project-dataset-table [:catn [:client :gcp.bigquery/client] [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string]]]
      [:client-dataset-table-schema [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:table :non-empty-string] [:schema :gcp.bigquery/Schema]]]
      [:client-dataset-table-opts [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:table :non-empty-string] [:opts :gcp.bigquery/BigQuery.TableDataListOption]]]
      [:client-tableId-schema-opts [:catn [:client :gcp.bigquery/client] [:table :gcp.bigquery/table] [:schema :gcp.bigquery/Schema] [:opts :gcp.bigquery/BigQuery.TableDataListOption]]]
      [:project-dataset-table-schema [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string] [:schema :gcp.bigquery/Schema]]]
      [:project-dataset-table-opts [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string] [:opts :gcp.bigquery/BigQuery.TableDataListOption]]]
      [:dataset-table-schema-opts [:catn [:dataset :non-empty-string] [:table :non-empty-string] [:schema :gcp.bigquery/Schema] [:opts :gcp.bigquery/BigQuery.TableDataListOption]]]]
   5 [:altn
      [:client-project-dataset-table-schema [:catn [:client :gcp.bigquery/client] [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string] [:schema :gcp.bigquery/Schema]]]
      [:client-project-dataset-table-opts [:catn [:client :gcp.bigquery/client] [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string] [:opts :gcp.bigquery/BigQuery.TableDataListOption]]]
      [:client-dataset-table-schema-opts [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:table :non-empty-string] [:schema :gcp.bigquery/Schema] [:opts :gcp.bigquery/BigQuery.TableDataListOption]]]
      [:project-dataset-table-schema-opts [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string] [:schema :gcp.bigquery/Schema] [:opts :gcp.bigquery/BigQuery.TableDataListOption]]]]
   6 [:catn
      [:client :gcp.bigquery/client]
      [:project :non-empty-string]
      [:dataset :non-empty-string]
      [:table :non-empty-string]
      [:schema :gcp.bigquery/Schema]
      [:opts :gcp.bigquery/BigQuery.TableDataListOption]]})

(dwim/defdwim ->TableListData
              {:facade      gcp.bigquery/list-table-data
               :cmd         :gcp.bigquery/TableListData
               :group       :tables
               :semantics   #{:lazy :read-only}
               :returns     {:schema :gcp.bigquery/TableResult :doc "EDN rows when schema provided, or raw TableResult otherwise"}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "listTableData"}
               :arities     TableListData-arities
               :normalize (fn [{:keys [cmd client table schema opts] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/TableListData))
                                (let [resolved-id (get table :tableId (resolve-id table parsed))]
                                  {:op       :gcp.bigquery/TableListData
                                   :bigquery client
                                   :tableId  resolved-id
                                   :schema   schema
                                   :opts     opts})))})

(defmethod g/-execute! :gcp.bigquery/TableListData [{:keys [bigquery tableId schema opts]}]
  (let [client (client bigquery)
        tableId (TableId/from-edn tableId)
        opts (BQ/TableDataListOption-Array-from-edn opts)
        res (if-some [schema (some-> schema Schema/from-edn)]
              (.listTableData client tableId schema opts)
              (.listTableData client tableId opts))]
    (custom/TableResult-to-edn res)))

;;----------------------------------------------------------------------------------------------------------------------
;; JobList

(def ^:private JobList-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/JobList]]]
      [:client [:catn [:client :gcp.bigquery/client]]]
      [:opts [:catn [:opts :gcp.bigquery/BigQuery.JobListOption]]]]
   2 [:catn
      [:client :gcp.bigquery/client]
      [:opts :gcp.bigquery/BigQuery.JobListOption]]})

(dwim/defdwim ->JobList
              {:facade      gcp.bigquery/list-jobs
               :cmd         :gcp.bigquery/JobList
               :group       :jobs
               :semantics   #{:lazy :read-only}
               :returns     {:schema :gcp.bigquery/JobInfo :collection :lazy-seq}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "listJobs"}
               :arities     JobList-arities
               :normalize (fn [{:keys [cmd client opts]}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/JobList))
                                {:op :gcp.bigquery/JobList
                                 :bigquery client
                                 :opts opts}))})

(defmethod g/-execute! :gcp.bigquery/JobList [{:keys [bigquery opts]}]
  (let [client (client bigquery)
        opts (BQ/JobListOption-Array-from-edn opts)
        res (.listJobs client opts)]
    (binding [g/*strict-mode* false]
      (map (bound-fn [j] (JobInfo/to-edn j)) (seq (.iterateAll res))))))

;;----------------------------------------------------------------------------------------------------------------------
;; JobCreate

(def ^:private JobCreate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/JobCreate]]]
      [:jobInfo [:catn
                 [:jobInfo [:or :gcp.bigquery/JobInfo :gcp.bigquery/JobConfiguration]]]]]
   2 [:altn
      [:client-jobInfo [:catn
                        [:client :gcp.bigquery/client]
                        [:jobInfo [:or :gcp.bigquery/JobInfo :gcp.bigquery/JobConfiguration]]]]
      [:jobInfo-opts [:catn
                      [:jobInfo [:or :gcp.bigquery/JobInfo :gcp.bigquery/JobConfiguration]]
                      [:opts :gcp.bigquery/BigQuery.JobOption]]]]
   3 [:catn
      [:client :gcp.bigquery/client]
      [:jobInfo [:or :gcp.bigquery/JobInfo :gcp.bigquery/JobConfiguration]]
      [:opts :gcp.bigquery/BigQuery.JobOption]]})

(dwim/defdwim ->JobCreate
              {:facade      gcp.bigquery/create-job
               :cmd         :gcp.bigquery/JobCreate
               :group       :jobs
               :semantics   #{:sync :blocking :create}
               :returns     {:schema :gcp.bigquery/JobInfo}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "create"}
               :arities     JobCreate-arities
               :normalize (fn [{:keys [cmd client jobInfo opts]}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/JobCreate))
                                {:op       :gcp.bigquery/JobCreate
                                 :bigquery client
                                 :jobInfo  (if (:configuration jobInfo)
                                             jobInfo
                                             {:configuration jobInfo})
                                 :opts     opts}))})

(defmethod g/-execute! :gcp.bigquery/JobCreate
  [{:keys [bigquery jobInfo opts]}]
  (let [client (client bigquery)
        jobInfo (JobInfo/from-edn jobInfo)
        opts (BQ/JobOption-Array-from-edn opts)]
    (JobInfo/to-edn (.create client jobInfo opts))))


;;----------------------------------------------------------------------------------------------------------------------
;; JobCancel

(def ^:private JobCancel-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/JobCancel]]]
      [:job [:catn [:job :gcp.bigquery/job]]]]
   2 [:catn
      [:client :gcp.bigquery/client]
      [:job :gcp.bigquery/job]]})

(dwim/defdwim ->JobCancel
              {:facade      gcp.bigquery/cancel-job
               :cmd         :gcp.bigquery/JobCancel
               :group       :jobs
               :semantics   #{:sync :blocking :destructive}
               :returns     {:schema :boolean}
               :return-tag  'boolean
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "cancel"}
               :arities     JobCancel-arities
               :normalize (fn [{:keys [cmd client job] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/JobCancel))
                                {:op       :gcp.bigquery/JobCancel
                                 :bigquery client
                                 :jobId    (resolve-job-id job)}))})

(defmethod g/-execute! :gcp.bigquery/JobCancel [{:keys [bigquery jobId]}]
  (let [client (client bigquery)
        jobId (JobId/from-edn jobId)]
    (.cancel client jobId)))

;;----------------------------------------------------------------------------------------------------------------------
;; JobGet

(def ^:private JobGet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/JobGet]]]
      [:job [:catn [:job :gcp.bigquery/job]]]]
   2 [:altn
      [:job-opts [:catn [:job :gcp.bigquery/job] [:opts :gcp.bigquery/BigQuery.JobOption]]]
      [:client-job [:catn [:client :gcp.bigquery/client] [:job :gcp.bigquery/job]]]]
   3 [:catn
      [:client :gcp.bigquery/client]
      [:job :gcp.bigquery/job]
      [:opts :gcp.bigquery/BigQuery.JobOption]]})

(dwim/defdwim ->JobGet
              {:facade      gcp.bigquery/get-job
               :cmd         :gcp.bigquery/JobGet
               :group       :jobs
               :semantics   #{:sync :blocking :read-only}
               :returns     {:schema :gcp.bigquery/JobInfo :nullable? true}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "getJob"}
               :arities     JobGet-arities
               :normalize (fn [{:keys [cmd client job opts] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/JobGet))
                                {:op      :gcp.bigquery/JobGet
                                 :bigquery client
                                 :jobId   (resolve-job-id job)
                                 :opts    opts}))})

(defmethod g/-execute! :gcp.bigquery/JobGet [{:keys [bigquery jobId opts]}]
  (let [client (client bigquery)
        jobId  (JobId/from-edn jobId)
        opts   (BQ/JobOption-Array-from-edn opts)]
    (some-> (.getJob client jobId opts) JobInfo/to-edn)))

;;----------------------------------------------------------------------------------------------------------------------
;; JobDelete

(def ^:private JobDelete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/JobDelete]]]
      [:job [:catn [:job :gcp.bigquery/job]]]]
   2 [:catn
      [:client :gcp.bigquery/client]
      [:job :gcp.bigquery/job]]})

(dwim/defdwim ->JobDelete
              {:facade      gcp.bigquery/delete-job
               :cmd         :gcp.bigquery/JobDelete
               :group       :jobs
               :semantics   #{:sync :blocking :destructive}
               :returns     {:schema :boolean}
               :return-tag  'boolean
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "delete"}
               :arities     JobDelete-arities
               :normalize (fn [{:keys [cmd client job] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/JobDelete))
                                {:op      :gcp.bigquery/JobDelete
                                 :bigquery client
                                 :jobId   (resolve-job-id job)}))})

(defmethod g/-execute! :gcp.bigquery/JobDelete [{:keys [bigquery jobId]}]
  (let [client (client bigquery)
        jobId  (JobId/from-edn jobId)]
    (.delete client jobId)))

;;----------------------------------------------------------------------------------------------------------------------
;; JobWaitFor

(def ^:private JobWaitFor-arities
  {1 [:altn
      [:cmd [:catn
             [:cmd :gcp.bigquery/JobWaitFor]]]
      [:job [:catn
             [:job :gcp.bigquery/job]]]]
   2 [:altn
      [:job-opts [:catn
                  [:job :gcp.bigquery/job]
                  [:opts [:map {:closed true}
                          [:retryOptions {:optional true}
                           [:sequential :gcp.foreign.com.google.cloud/RetryOption]]
                          [:bigQueryRetryConfig {:optional true}
                           :gcp.bigquery/BigQueryRetryConfig]]]]]
       [:client-job [:catn
                     [:client :gcp.bigquery/client]
                     [:job :gcp.bigquery/job]]]]
      3 [:catn
         [:client :gcp.bigquery/client]
         [:job :gcp.bigquery/job]
         [:opts [:map {:closed true}
                 [:retryOptions {:optional true}
                  [:sequential :gcp.foreign.com.google.cloud/RetryOption]]
                 [:bigQueryRetryConfig {:optional true}
                  :gcp.bigquery/BigQueryRetryConfig]]]]
   })

(dwim/defdwim ->JobWaitFor
              {:facade      gcp.bigquery/wait-for
               :cmd         :gcp.bigquery/JobWaitFor
               :group       :jobs
               :semantics   #{:sync :blocking :read-only}
               :returns     {:schema :gcp.bigquery/JobInfo :nullable? true}
               :java/method {:class "com.google.cloud.bigquery.Job" :method "waitFor"}
               :arities     JobWaitFor-arities
               :normalize
               (fn [{:keys [cmd client job opts]}]
                 (or (some-> cmd (assoc :op :gcp.bigquery/JobWaitFor))
                     (cond-> {:op      :gcp.bigquery/JobWaitFor
                              :bigquery client
                              :jobId    (resolve-job-id job)}
                             (:retryOptions opts)
                             (assoc :retryOptions (:retryOptions opts))
                             (:bigQueryRetryConfig opts)
                             (assoc :bigQueryRetryConfig (:bigQueryRetryConfig opts)))))})

(defmethod g/-execute! :gcp.bigquery/JobWaitFor
  [{:keys [bigquery jobId retryOptions bigQueryRetryConfig]}]
  (let [client (client bigquery)
        jobId (JobId/from-edn jobId)
        job (.getJob client jobId (make-array BigQuery$JobOption 0))]
    (when job
      (let [retry-opts (when retryOptions
                         (into-array RetryOption
                                     (map cloud/RetryOption-from-edn retryOptions)))
            bq-retry-config (when bigQueryRetryConfig
                              (BigQueryRetryConfig/from-edn bigQueryRetryConfig))]
        (try
          (let [job (cond
                      (and retry-opts bq-retry-config)
                      (.waitFor job bq-retry-config retry-opts)

                      retry-opts
                      (.waitFor job retry-opts)

                      bq-retry-config
                      (.waitFor job bq-retry-config (make-array RetryOption 0))

                      :else
                      (.waitFor job (make-array RetryOption 0)))]
            (binding [g/*strict-mode* false]
              (JobInfo/to-edn job)))
          (catch com.google.cloud.bigquery.BigQueryException e
            (throw (BigQueryException/to-edn e))))))))

;;----------------------------------------------------------------------------------------------------------------------
;; JobIsDone

(def ^:private is-done-job-args
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/JobIsDone]]]
      [:job [:catn [:job :gcp.bigquery/job]]]]
   2 [:altn
      [:client-job [:catn [:client :gcp.bigquery/client] [:job :gcp.bigquery/job]]]
      [:job-opts [:catn
                  [:job :gcp.bigquery/job]
                  [:opts [:map {:closed true}
                          [:bigQueryRetryConfig {:optional true}
                           :gcp.bigquery/BigQueryRetryConfig]]]]]]
   3 [:catn
      [:client :gcp.bigquery/client]
      [:job :gcp.bigquery/job]
      [:opts [:map {:closed true}
              [:bigQueryRetryConfig {:optional true}
               :gcp.bigquery/BigQueryRetryConfig]]]]})

(dwim/defdwim ->JobIsDone
              {:facade      gcp.bigquery/done?
               :cmd         :gcp.bigquery/JobIsDone
               :group       :jobs
               :semantics   #{:sync :blocking :read-only}
               :returns     {:schema :boolean}
               :return-tag  'boolean
               :java/method {:class "com.google.cloud.bigquery.Job" :method "isDone"}
               :arities     is-done-job-args
               :normalize (fn [{:keys [cmd client job opts] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/JobIsDone))
                                (cond-> {:op :gcp.bigquery/JobIsDone
                                         :bigquery client
                                         :jobId (resolve-job-id job)}
                                        (:bigQueryRetryConfig opts)
                                        (assoc :bigQueryRetryConfig (:bigQueryRetryConfig opts)))))})

(defmethod g/-execute! :gcp.bigquery/JobIsDone
  [{:keys [bigquery jobId]}]
  (let [client (client bigquery)
        jobId (JobId/from-edn jobId)
        job (.getJob client jobId
                     (into-array BigQuery$JobOption
                                 [(BigQuery$JobOption/fields
                                    (into-array BigQuery$JobField
                                                [BigQuery$JobField/STATUS]))]))]
    (if job
      (if-let [status (.getStatus job)]
        (= JobStatus$State/DONE (.getState status))
        false)
      true)))

;;----------------------------------------------------------------------------------------------------------------------
;; RoutineList

(def ^:private RoutineList-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/RoutineList]]]
      [:dataset [:catn [:dataset :gcp.bigquery/dataset]]]]
   2 [:altn
      [:project-dataset [:catn [:project :non-empty-string] [:dataset :non-empty-string]]]
      [:dataset-opts [:catn [:dataset :gcp.bigquery/dataset] [:opts :gcp.bigquery/BigQuery.RoutineListOption]]]
      [:client-dataset [:catn [:client :gcp.bigquery/client] [:dataset :gcp.bigquery/dataset]]]]
   3 [:altn
      [:client-project-dataset [:catn [:client :gcp.bigquery/client] [:project :non-empty-string] [:dataset :non-empty-string]]]
      [:client-dataset-opts [:catn [:client :gcp.bigquery/client] [:dataset :gcp.bigquery/dataset] [:opts :gcp.bigquery/BigQuery.RoutineListOption]]]
      [:project-dataset-opts [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:opts :gcp.bigquery/BigQuery.RoutineListOption]]]]
   4 [:catn
      [:client :gcp.bigquery/client]
      [:project :non-empty-string]
      [:dataset :non-empty-string]
      [:opts :gcp.bigquery/BigQuery.RoutineListOption]]})

(dwim/defdwim ->RoutineList
              {:facade      gcp.bigquery/list-routines
               :cmd         :gcp.bigquery/RoutineList
               :group       :routines
               :semantics   #{:lazy :read-only}
               :returns     {:schema :gcp.bigquery/RoutineInfo :collection :lazy-seq}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "listRoutines"}
               :arities     RoutineList-arities
               :normalize (fn [{:keys [cmd client project dataset opts] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/RoutineList))
                                {:op :gcp.bigquery/RoutineList
                                 :bigquery client
                                 :datasetId (if (string? dataset)
                                              (resolve-id dataset parsed)
                                              (get dataset :datasetId (resolve-id dataset parsed)))
                                 :opts opts}))})

(defmethod g/-execute! :gcp.bigquery/RoutineList [{:keys [bigquery datasetId opts]}]
  (let [client (client bigquery)
        datasetId (DatasetId/from-edn datasetId)
        opts (BQ/RoutineListOption-Array-from-edn opts)
        res (.listRoutines client datasetId opts)]
    (map RoutineInfo/to-edn (seq (.iterateAll res)))))

;;----------------------------------------------------------------------------------------------------------------------
;; RoutineCreate

(def ^:private RoutineCreate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/RoutineCreate]]]
      [:routineInfo [:catn [:routineInfo :gcp.bigquery/RoutineInfo]]]]
   2 [:altn
      [:client-routineInfo [:catn [:client :gcp.bigquery/client] [:routineInfo :gcp.bigquery/RoutineInfo]]]
      [:routineInfo-opts [:catn [:routineInfo :gcp.bigquery/RoutineInfo] [:opts :gcp.bigquery/BigQuery.RoutineOption]]]]
   3 [:catn
      [:client :gcp.bigquery/client]
      [:routineInfo :gcp.bigquery/RoutineInfo]
      [:opts :gcp.bigquery/BigQuery.RoutineOption]]})

(dwim/defdwim ->RoutineCreate
              {:facade      gcp.bigquery/create-routine
               :cmd         :gcp.bigquery/RoutineCreate
               :group       :routines
               :semantics   #{:sync :blocking :create}
               :returns     {:schema :gcp.bigquery/RoutineInfo}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "create"}
               :arities     RoutineCreate-arities
               :normalize (fn [{:keys [cmd client routineInfo opts]}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/RoutineCreate))
                                {:op :gcp.bigquery/RoutineCreate
                                 :bigquery client
                                 :routineInfo routineInfo
                                 :opts opts}))})

(defmethod g/-execute! :gcp.bigquery/RoutineCreate [{:keys [bigquery routineInfo opts]}]
  (let [client (client bigquery)
        routineInfo (RoutineInfo/from-edn routineInfo)
        opts (BQ/RoutineOption-Array-from-edn opts)]
    (RoutineInfo/to-edn (.create client routineInfo opts))))

;;----------------------------------------------------------------------------------------------------------------------
;; RoutineUpdate

(def ^:private RoutineUpdate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/RoutineUpdate]]]
      [:routineInfo [:catn [:routineInfo :gcp.bigquery/RoutineInfo]]]]
   2 [:altn
      [:client-routineInfo [:catn [:client :gcp.bigquery/client] [:routineInfo :gcp.bigquery/RoutineInfo]]]
      [:routineInfo-opts [:catn [:routineInfo :gcp.bigquery/RoutineInfo] [:opts :gcp.bigquery/BigQuery.RoutineOption]]]]
   3 [:catn
      [:client :gcp.bigquery/client]
      [:routineInfo :gcp.bigquery/RoutineInfo]
      [:opts :gcp.bigquery/BigQuery.RoutineOption]]})

(dwim/defdwim ->RoutineUpdate
              {:facade      gcp.bigquery/update-routine
               :cmd         :gcp.bigquery/RoutineUpdate
               :group       :routines
               :semantics   #{:sync :blocking :update}
               :returns     {:schema :gcp.bigquery/RoutineInfo}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "update"}
               :arities     RoutineUpdate-arities
               :normalize (fn [{:keys [cmd client routineInfo opts]}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/RoutineUpdate))
                                {:op :gcp.bigquery/RoutineUpdate
                                 :bigquery client
                                 :routineInfo routineInfo
                                 :opts opts}))})

(defmethod g/-execute! :gcp.bigquery/RoutineUpdate [{:keys [bigquery routineInfo opts]}]
  (let [client (client bigquery)
        routineInfo (RoutineInfo/from-edn routineInfo)
        opts (BQ/RoutineOption-Array-from-edn opts)]
    (RoutineInfo/to-edn (.update client routineInfo opts))))

;;----------------------------------------------------------------------------------------------------------------------
;; RoutineGet

(def ^:private RoutineGet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/RoutineGet]]]
      [:routine [:catn [:routine :gcp.bigquery/routine]]]]
   2 [:altn
      [:client-routine [:catn [:client :gcp.bigquery/client] [:routine :gcp.bigquery/routine]]]
      [:dataset-routine [:catn [:dataset :non-empty-string] [:routine :non-empty-string]]]
      [:routine-opts [:catn [:routine :gcp.bigquery/routine] [:opts :gcp.bigquery/BigQuery.RoutineOption]]]]
   3 [:altn
      [:client-dataset-routine [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:routine :non-empty-string]]]
      [:client-routine-opts [:catn [:client :gcp.bigquery/client] [:routine :gcp.bigquery/routine] [:opts :gcp.bigquery/BigQuery.RoutineOption]]]
      [:project-dataset-routine [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:routine :non-empty-string]]]
      [:dataset-routine-opts [:catn [:dataset :non-empty-string] [:routine :non-empty-string] [:opts :gcp.bigquery/BigQuery.RoutineOption]]]]
   4 [:altn
      [:client-project-dataset-routine [:catn [:client :gcp.bigquery/client] [:project :non-empty-string] [:dataset :non-empty-string] [:routine :non-empty-string]]]
      [:client-dataset-routine-opts [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:routine :non-empty-string] [:opts :gcp.bigquery/BigQuery.RoutineOption]]]]
   5 [:catn
      [:client :gcp.bigquery/client]
      [:project :non-empty-string]
      [:dataset :non-empty-string]
      [:routine :non-empty-string]
      [:opts :gcp.bigquery/BigQuery.RoutineOption]]})

(dwim/defdwim ->RoutineGet
              {:facade      gcp.bigquery/get-routine
               :cmd         :gcp.bigquery/RoutineGet
               :group       :routines
               :semantics   #{:sync :blocking :read-only}
               :returns     {:schema :gcp.bigquery/RoutineInfo :nullable? true}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "getRoutine"}
               :arities     RoutineGet-arities
               :normalize (fn [{:keys [cmd client project dataset routine opts] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/RoutineGet))
                                {:op :gcp.bigquery/RoutineGet
                                 :bigquery client
                                 :routineId (if (string? routine)
                                              (resolve-id routine parsed)
                                              (get routine :routineId (resolve-id routine parsed)))
                                 :opts opts}))})

(defmethod g/-execute! :gcp.bigquery/RoutineGet [{:keys [bigquery routineId opts]}]
  (let [client (client bigquery)
        routineId (RoutineId/from-edn routineId)
        opts (BQ/RoutineOption-Array-from-edn opts)]
    (RoutineInfo/to-edn (.getRoutine client routineId opts))))

;;----------------------------------------------------------------------------------------------------------------------
;; RoutineDelete

(def ^:private RoutineDelete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/RoutineDelete]]]
      [:routine [:catn [:routine :gcp.bigquery/routine]]]]
   2 [:altn
      [:client-routine [:catn [:client :gcp.bigquery/client] [:routine :gcp.bigquery/routine]]]
      [:dataset-routine [:catn [:dataset :non-empty-string] [:routine :non-empty-string]]]]
   3 [:altn
      [:client-dataset-routine [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:routine :non-empty-string]]]
      [:project-dataset-routine [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:routine :non-empty-string]]]]
   4 [:catn
      [:client :gcp.bigquery/client]
      [:project :non-empty-string]
      [:dataset :non-empty-string]
      [:routine :non-empty-string]]})

(dwim/defdwim ->RoutineDelete
              {:facade      gcp.bigquery/delete-routine
               :cmd         :gcp.bigquery/RoutineDelete
               :group       :routines
               :semantics   #{:sync :blocking :destructive}
               :returns     {:schema :boolean}
               :return-tag  'boolean
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "delete"}
               :arities     RoutineDelete-arities
               :normalize (fn [{:keys [cmd client project dataset routine] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/RoutineDelete))
                                {:op :gcp.bigquery/RoutineDelete
                                 :bigquery client
                                 :routineId (if (string? routine)
                                              (resolve-id routine parsed)
                                              (get routine :routineId (resolve-id routine parsed)))}))})

(defmethod g/-execute! :gcp.bigquery/RoutineDelete [{:keys [bigquery routineId]}]
  (let [client (client bigquery)
        routineId (RoutineId/from-edn routineId)]
    (.delete client routineId)))

;;;----------------------------------------------------------------------------------------------------------------------
;; ModelList

(def ModelList-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/ModelList]]]
      [:dataset [:catn [:dataset :gcp.bigquery/dataset]]]]
   2 [:altn
      [:project-dataset [:catn [:project :non-empty-string] [:dataset :gcp.bigquery/dataset]]]
      [:client-dataset [:catn [:client :gcp.bigquery/client] [:dataset :gcp.bigquery/dataset]]]
      [:dataset-opts [:catn [:dataset :gcp.bigquery/dataset] [:opts :gcp.bigquery/BigQuery.ModelListOption]]]]
   3 [:altn
      [:client-project-dataset [:catn [:client :gcp.bigquery/client] [:project :non-empty-string] [:dataset :gcp.bigquery/dataset]]]
      [:client-dataset-opts [:catn [:client :gcp.bigquery/client] [:dataset :gcp.bigquery/dataset] [:opts :gcp.bigquery/BigQuery.ModelListOption]]]
      [:project-dataset-opts [:catn [:project :non-empty-string] [:dataset :gcp.bigquery/dataset] [:opts :gcp.bigquery/BigQuery.ModelListOption]]]]
   4 [:catn
      [:client :gcp.bigquery/client]
      [:project :non-empty-string]
      [:dataset :non-empty-string]
      [:opts :gcp.bigquery/BigQuery.ModelListOption]]})

(dwim/defdwim ->ModelList
              {:facade      gcp.bigquery/list-models
               :cmd         :gcp.bigquery/ModelList
               :group       :models
               :semantics   #{:lazy :read-only}
               :returns     {:schema :gcp.bigquery/ModelInfo :collection :lazy-seq}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "listModels"}
               :arities     ModelList-arities
               :normalize (fn [{:keys [cmd client dataset opts] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/ModelList))
                                {:op        :gcp.bigquery/ModelList
                                 :bigquery  client
                                 :datasetId (get dataset :datasetId (resolve-id dataset parsed))
                                 :opts      opts}))})

(defmethod g/-execute! :gcp.bigquery/ModelList [{:keys [bigquery datasetId opts]}]
  (let [client (client bigquery)
        datasetId (DatasetId/from-edn datasetId)
        opts (BQ/ModelListOption-Array-from-edn opts)
        res (.listModels client datasetId opts)]
    (map ModelInfo/to-edn (seq (.iterateAll res)))))


;; ModelUpdate

(def ModelUpdate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/ModelUpdate]]]
      [:modelInfo [:catn [:modelInfo :gcp.bigquery/ModelInfo]]]]
   2 [:altn
      [:client-modelInfo [:catn [:client :gcp.bigquery/client] [:modelInfo :gcp.bigquery/ModelInfo]]]
      [:modelInfo-opts [:catn [:modelInfo :gcp.bigquery/ModelInfo] [:opts :gcp.bigquery/BigQuery.ModelOption]]]]
   3 [:catn
      [:client :gcp.bigquery/client]
      [:modelInfo :gcp.bigquery/ModelInfo]
      [:opts :gcp.bigquery/BigQuery.ModelOption]]})

(dwim/defdwim ->ModelUpdate
              {:facade      gcp.bigquery/update-model
               :cmd         :gcp.bigquery/ModelUpdate
               :group       :models
               :semantics   #{:sync :blocking :update}
               :returns     {:schema :gcp.bigquery/ModelInfo}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "update"}
               :arities     ModelUpdate-arities
               :normalize (fn [{:keys [cmd client modelInfo opts]}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/ModelUpdate))
                                {:op        :gcp.bigquery/ModelUpdate
                                 :bigquery  client
                                 :modelInfo modelInfo
                                 :opts      opts}))})

(defmethod g/-execute! :gcp.bigquery/ModelUpdate [{:keys [bigquery modelInfo opts]}]
  (let [client (client bigquery)
        modelInfo (ModelInfo/from-edn modelInfo)
        opts (BQ/ModelOption-Array-from-edn opts)]
    (ModelInfo/to-edn (.update client modelInfo opts))))


;; ModelGet

(def ModelGet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/ModelGet]]]
      [:model [:catn [:model :gcp.bigquery/model]]]]
   2 [:altn
      [:client-model [:catn [:client :gcp.bigquery/client] [:model :gcp.bigquery/model]]]
      [:dataset-model [:catn [:dataset :non-empty-string] [:model :non-empty-string]]]
      [:model-opts [:catn [:model :gcp.bigquery/model] [:opts :gcp.bigquery/BigQuery.ModelOption]]]]
   3 [:altn
      [:client-dataset-model [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:model :non-empty-string]]]
      [:client-model-opts [:catn [:client :gcp.bigquery/client] [:model :gcp.bigquery/model] [:opts :gcp.bigquery/BigQuery.ModelOption]]]
      [:project-dataset-model [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:model :non-empty-string]]]
      [:dataset-model-opts [:catn [:dataset :non-empty-string] [:model :non-empty-string] [:opts :gcp.bigquery/BigQuery.ModelOption]]]]
   4 [:altn
      [:client-project-dataset-model [:catn [:client :gcp.bigquery/client] [:project :non-empty-string] [:dataset :non-empty-string] [:model :non-empty-string]]]
      [:client-dataset-model-opts [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:model :non-empty-string] [:opts :gcp.bigquery/BigQuery.ModelOption]]]]
   5 [:catn
      [:client :gcp.bigquery/client]
      [:project :non-empty-string]
      [:dataset :non-empty-string]
      [:model :non-empty-string]
      [:opts :gcp.bigquery/BigQuery.ModelOption]]})

(dwim/defdwim ->ModelGet
              {:facade      gcp.bigquery/get-model
               :cmd         :gcp.bigquery/ModelGet
               :group       :models
               :semantics   #{:sync :blocking :read-only}
               :returns     {:schema :gcp.bigquery/ModelInfo :nullable? true}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "getModel"}
               :arities     ModelGet-arities
               :normalize (fn [{:keys [cmd client model opts] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/ModelGet))
                                {:op       :gcp.bigquery/ModelGet
                                 :bigquery client
                                 :modelId  (get model :modelId (resolve-id model parsed))
                                 :opts     opts}))})

(defmethod g/-execute! :gcp.bigquery/ModelGet [{:keys [bigquery modelId opts]}]
  (let [client (client bigquery)
        modelId (ModelId/from-edn modelId)
        opts (BQ/ModelOption-Array-from-edn opts)]
    (ModelInfo/to-edn (.getModel client modelId opts))))


;; ModelDelete

(def ModelDelete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/ModelDelete]]]
      [:model [:catn [:model :gcp.bigquery/model]]]]
   2 [:altn
      [:client-model [:catn [:client :gcp.bigquery/client] [:model :gcp.bigquery/model]]]
      [:dataset-model [:catn [:dataset :non-empty-string] [:model :non-empty-string]]]]
   3 [:altn
      [:client-dataset-model [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:model :non-empty-string]]]
      [:project-dataset-model [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:model :non-empty-string]]]]
   4 [:catn
      [:client :gcp.bigquery/client]
      [:project :non-empty-string]
      [:dataset :non-empty-string]
      [:model :non-empty-string]]})

(dwim/defdwim ->ModelDelete
              {:facade      gcp.bigquery/delete-model
               :cmd         :gcp.bigquery/ModelDelete
               :group       :models
               :semantics   #{:sync :blocking :destructive}
               :returns     {:schema :boolean}
               :return-tag  'boolean
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "delete"}
               :arities     ModelDelete-arities
               :normalize (fn [{:keys [cmd client model] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/ModelDelete))
                                {:op       :gcp.bigquery/ModelDelete
                                 :bigquery client
                                 :modelId (get model :modelId (resolve-id model parsed))}))})

(defmethod g/-execute! :gcp.bigquery/ModelDelete [{:keys [bigquery modelId]}]
  (let [client (client bigquery)
        modelId (ModelId/from-edn modelId)]
    (.delete client modelId)))

#!----------------------------------------------------------------------------------------------------------------------
;; IamPolicyGet

(def IamPolicyGet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/IamPolicyGet]]]
      [:table [:catn [:table :gcp.bigquery/table]]]]
   2 [:altn
      [:client-table [:catn [:client :gcp.bigquery/client] [:table :gcp.bigquery/table]]]
      [:dataset-table [:catn [:dataset :non-empty-string] [:table :non-empty-string]]]
      [:table-opts [:catn [:table :gcp.bigquery/table] [:opts :gcp.bigquery/BigQuery.IAMOption]]]]
   3 [:altn
      [:client-dataset-table [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:table :non-empty-string]]]
      [:client-table-opts [:catn [:client :gcp.bigquery/client] [:table :gcp.bigquery/table] [:opts :gcp.bigquery/BigQuery.IAMOption]]]
      [:project-dataset-table [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string]]]
      [:dataset-table-opts [:catn [:dataset :non-empty-string] [:table :non-empty-string] [:opts :gcp.bigquery/BigQuery.IAMOption]]]]
   4 [:altn
      [:client-project-dataset-table [:catn [:client :gcp.bigquery/client] [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string]]]
      [:client-dataset-table-opts [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:table :non-empty-string] [:opts :gcp.bigquery/BigQuery.IAMOption]]]]
   5 [:catn
      [:client :gcp.bigquery/client]
      [:project :non-empty-string]
      [:dataset :non-empty-string]
      [:table :non-empty-string]
      [:opts :gcp.bigquery/BigQuery.IAMOption]]})

(dwim/defdwim ->IamPolicyGet
              {:facade      gcp.bigquery/get-iam-policy
               :cmd         :gcp.bigquery/IamPolicyGet
               :group       :iam
               :semantics   #{:sync :blocking :read-only}
               :returns     {:schema :gcp.foreign.com.google.cloud/Policy}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "getIamPolicy"}
               :arities     IamPolicyGet-arities
               :normalize (fn [{:keys [cmd client table opts] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/IamPolicyGet))
                                {:op       :gcp.bigquery/IamPolicyGet
                                 :bigquery client
                                 :tableId  (get table :tableId (resolve-id table parsed))
                                 :opts     opts}))})

(defmethod g/-execute! :gcp.bigquery/IamPolicyGet [{:keys [bigquery tableId opts]}]
  (let [client (client bigquery)
        tableId (TableId/from-edn tableId)
        opts (BQ/IAMOption-Array-from-edn opts)]
    (cloud/Policy-to-edn (.getIamPolicy client tableId opts))))

#!----------------------------------------------------------------------------------------------------------------------
;; IamPolicySet

(def IamPolicySet-arities
  {1 [:catn [:cmd :gcp.bigquery/IamPolicySet]]
   2 [:catn
      [:table :gcp.bigquery/table]
      [:policy ::cloud/Policy]]
   3 [:altn
      [:client-tableId-policy [:catn [:client :gcp.bigquery/client] [:table :gcp.bigquery/table] [:policy ::cloud/Policy]]]
      [:dataset-table-policy [:catn [:dataset :non-empty-string] [:table :non-empty-string] [:policy ::cloud/Policy]]]
      [:tableId-policy-opts [:catn [:table :gcp.bigquery/table] [:policy ::cloud/Policy] [:opts :gcp.bigquery/BigQuery.IAMOption]]]]
   4 [:altn
      [:client-dataset-table-policy [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:table :non-empty-string] [:policy ::cloud/Policy]]]
      [:project-dataset-table-policy [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string] [:policy ::cloud/Policy]]]
      [:client-table-policy-opts [:catn [:client :gcp.bigquery/client] [:table :gcp.bigquery/table] [:policy ::cloud/Policy] [:opts :gcp.bigquery/BigQuery.IAMOption]]]]
   5 [:altn
      [:client-project-dataset-table-policy [:catn [:client :gcp.bigquery/client] [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string] [:policy ::cloud/Policy]]]
      [:client-dataset-table-policy-opts [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:table :non-empty-string] [:policy ::cloud/Policy] [:opts :gcp.bigquery/BigQuery.IAMOption]]]
      [:project-dataset-table-policy-opts [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string] [:policy ::cloud/Policy] [:opts :gcp.bigquery/BigQuery.IAMOption]]]]
   6 [:catn
      [:client :gcp.bigquery/client]
      [:project :non-empty-string]
      [:dataset :non-empty-string]
      [:table :non-empty-string]
      [:policy ::cloud/Policy]
      [:opts :gcp.bigquery/BigQuery.IAMOption]]})

(dwim/defdwim ->IamPolicySet
              {:facade      gcp.bigquery/set-iam-policy
               :cmd         :gcp.bigquery/IamPolicySet
               :group       :iam
               :semantics   #{:sync :blocking :admin-iam}
               :returns     {:schema :gcp.foreign.com.google.cloud/Policy}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "setIamPolicy"}
               :arities     IamPolicySet-arities
               :normalize (fn [{:keys [cmd client table policy opts] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/IamPolicySet))
                                {:op       :gcp.bigquery/IamPolicySet
                                 :bigquery client
                                 :tableId  (get table :tableId (resolve-id table parsed))
                                 :policy   policy
                                 :opts     opts}))})

(defmethod g/-execute! :gcp.bigquery/IamPolicySet [{:keys [bigquery tableId policy opts]}]
  (let [client (client bigquery)
        tableId (TableId/from-edn tableId)
        policy (cloud/Policy-from-edn policy)
        opts (BQ/IAMOption-Array-from-edn opts)]
    (cloud/Policy-to-edn (.setIamPolicy client tableId policy opts))))

#!----------------------------------------------------------------------------------------------------------------------
;; IamPermissionsTest

(def IamPermissionsTest-arities
  {1 [:catn [:cmd :gcp.bigquery/IamPermissionsTest]]
   2 [:catn
      [:table :gcp.bigquery/table]
      [:permissions [:sequential :string]]]
   3 [:altn
      [:client-table-perms [:catn [:client :gcp.bigquery/client] [:table :gcp.bigquery/table] [:permissions [:sequential :string]]]]
      [:dataset-table-perms [:catn [:dataset :non-empty-string] [:table :non-empty-string] [:permissions [:sequential :string]]]]
      [:table-perms-opts [:catn [:table :gcp.bigquery/table] [:permissions [:sequential :string]] [:opts :gcp.bigquery/BigQuery.IAMOption]]]]
   4 [:altn
      [:client-dataset-table-perms [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:table :non-empty-string] [:permissions [:sequential :string]]]]
      [:project-dataset-table-perms [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string] [:permissions [:sequential :string]]]]
      [:client-table-perms-opts [:catn [:client :gcp.bigquery/client] [:table :gcp.bigquery/table] [:permissions [:sequential :string]] [:opts :gcp.bigquery/BigQuery.IAMOption]]]
      [:dataset-table-perms-opts [:catn [:dataset :non-empty-string] [:table :non-empty-string] [:permissions [:sequential :string]] [:opts :gcp.bigquery/BigQuery.IAMOption]]]]
   5 [:altn
      [:client-project-dataset-table-perms [:catn [:client :gcp.bigquery/client] [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string] [:permissions [:sequential :string]]]]
      [:client-dataset-table-perms-opts [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:table :non-empty-string] [:permissions [:sequential :string]] [:opts :gcp.bigquery/BigQuery.IAMOption]]]
      [:project-dataset-table-perms-opts [:catn [:project :non-empty-string] [:dataset :non-empty-string] [:table :non-empty-string] [:permissions [:sequential :string]] [:opts :gcp.bigquery/BigQuery.IAMOption]]]]
   6 [:catn
      [:client :gcp.bigquery/client]
      [:project :non-empty-string]
      [:dataset :non-empty-string]
      [:table :non-empty-string]
      [:permissions [:sequential :string]]
      [:opts :gcp.bigquery/BigQuery.IAMOption]]})

(dwim/defdwim ->IamPermissionsTest
              {:facade      gcp.bigquery/test-iam-permissions
               :cmd         :gcp.bigquery/IamPermissionsTest
               :group       :iam
               :semantics   #{:sync :blocking :read-only}
               :returns     {:schema :string :collection :vector}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "testIamPermissions"}
               :arities     IamPermissionsTest-arities
               :normalize (fn [{:keys [cmd client table permissions opts] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/IamPermissionsTest))
                                {:op          :gcp.bigquery/IamPermissionsTest
                                 :bigquery    client
                                 :tableId     (get table :tableId (resolve-id table parsed))
                                 :permissions permissions
                                 :opts        opts}))})

(defmethod g/-execute! :gcp.bigquery/IamPermissionsTest [{:keys [bigquery tableId permissions opts]}]
  (let [client (client bigquery)
        tableId (TableId/from-edn tableId)
        permissions (vec permissions)
        opts (BQ/IAMOption-Array-from-edn opts)]
    (vec (.testIamPermissions client tableId permissions opts))))

;;----------------------------------------------------------------------------------------------------------------------
;; InsertAll

(def ^:private InsertAll-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/InsertAll]]]
      [:insertAllRequest [:catn [:insertAllRequest :gcp.bigquery/InsertAllRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.bigquery/client] [:insertAllRequest :gcp.bigquery/InsertAllRequest]]]
      [:table-rows [:catn
                    [:table :gcp.bigquery/table]
                    [:rows :gcp.bigquery/insert-rows]]]]
   3 [:altn
      [:client-table-rows [:catn
                           [:client :gcp.bigquery/client]
                           [:table :gcp.bigquery/table]
                           [:rows :gcp.bigquery/insert-rows]]]
      [:dataset-table-rows [:catn
                            [:dataset :non-empty-string]
                            [:table :non-empty-string]
                            [:rows :gcp.bigquery/insert-rows]]]]
   4 [:altn
      [:client-dataset-table-rows [:catn
                                   [:client :gcp.bigquery/client]
                                   [:dataset :non-empty-string]
                                   [:table :non-empty-string]
                                   [:rows :gcp.bigquery/insert-rows]]]
      [:project-dataset-table-rows [:catn
                                    [:project :non-empty-string]
                                    [:dataset :non-empty-string]
                                    [:table :non-empty-string]
                                    [:rows :gcp.bigquery/insert-rows]]]]
   5 [:catn
      [:client :gcp.bigquery/client]
      [:project :non-empty-string]
      [:dataset :non-empty-string]
      [:table :non-empty-string]
      [:rows :gcp.bigquery/insert-rows]]})

(dwim/defdwim ->InsertAll
              {:facade      gcp.bigquery/insert-all
               :cmd         :gcp.bigquery/InsertAll
               :group       :tables
               :semantics   #{:sync :blocking :write}
               :returns     {:schema :gcp.bigquery/InsertAllResponse}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "insertAll"}
               :arities     InsertAll-arities
               :normalize (fn [{:keys [cmd client table rows insertAllRequest] :as parsed}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/InsertAll))
                                (let [resolved-table-id (get table :tableId (resolve-id table parsed))
                                      request (or insertAllRequest
                                                  {:table resolved-table-id
                                                   :rows rows})]
                                  {:op :gcp.bigquery/InsertAll
                                   :bigquery client
                                   :insertAllRequest request})))})

(defmethod g/-execute! :gcp.bigquery/InsertAll [{:keys [insertAllRequest bigquery]}]
  (let [client (client bigquery)
        request (custom/InsertAllRequest-from-edn insertAllRequest)]
    (InsertAllResponse/to-edn (.insertAll client request))))

#!----------------------------------------------------------------------------------------------------------------------
#! Query

(def ^:private Query-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/Query]]]
      [:query [:catn [:query :gcp.bigquery/query-string]]]
      [:configuration [:catn [:configuration :gcp.bigquery/QueryJobConfiguration]]]]
   2 [:altn
      [:configuration-jobId
       [:catn
        [:configuration :gcp.bigquery/QueryJobConfiguration]
        [:job :gcp.bigquery/job]]]
      [:configuration-opts
       [:catn
        [:configuration :gcp.bigquery/QueryJobConfiguration]
        [:opts :gcp.bigquery/BigQuery.JobOption]]]
      [:client-configuration
       [:catn
        [:client :gcp.bigquery/client]
        [:configuration :gcp.bigquery/QueryJobConfiguration]]]
      [:client-query
       [:catn
        [:client :gcp.bigquery/client]
        [:query :gcp.bigquery/query-string]]]
      [:query-positionalParams
       [:catn
        [:query :gcp.bigquery/query-string]
        [:positionalParameters :gcp.bigquery/PositionalParameters]]]
      [:query-namedParams
       [:catn
        [:query :gcp.bigquery/query-string]
        [:namedParameters :gcp.bigquery/NamedParameters]]]
      [:query-opts
       [:catn
        [:query :gcp.bigquery/query-string]
        [:opts :gcp.bigquery/BigQuery.JobOption]]]]
   3 [:altn
      [:configuration-job-opts
       [:catn
        [:configuration :gcp.bigquery/QueryJobConfiguration]
        [:job :gcp.bigquery/job]
        [:opts :gcp.bigquery/BigQuery.JobOption]]]
      [:client-configuration-job
       [:catn
        [:client :gcp.bigquery/client]
        [:configuration :gcp.bigquery/QueryJobConfiguration]
        [:job :gcp.bigquery/job]]]
      [:client-configuration-opts
       [:catn
        [:client :gcp.bigquery/client]
        [:configuration :gcp.bigquery/QueryJobConfiguration]
        [:opts :gcp.bigquery/BigQuery.JobOption]]]
      [:client-query-positionalParams
       [:catn
        {:error/example
         ["<client>"
          "SELECT * FROM users WHERE name = ? AND age > ?"
          ["Ada" 21]]}
        [:client :gcp.bigquery/client]
        [:query :gcp.bigquery/query-string]
        [:positionalParameters :gcp.bigquery/PositionalParameters]]]
      [:client-query-namedParams
       [:catn
        {:error/example
         ["<client>"
          "SELECT * FROM users WHERE name = @name AND age > @age"
          {:name "Ada" :age 21}]}
        [:client :gcp.bigquery/client]
        [:query :gcp.bigquery/query-string]
        [:namedParameters :gcp.bigquery/NamedParameters]]]
      [:client-query-opts
       [:catn
        [:client :gcp.bigquery/client]
        [:query :gcp.bigquery/query-string]
        [:opts :gcp.bigquery/BigQuery.JobOption]]]
      [:query-positionalParams-opts
       [:catn
        [:query :gcp.bigquery/query-string]
        [:positionalParameters :gcp.bigquery/PositionalParameters]
        [:opts :gcp.bigquery/BigQuery.JobOption]]]
      [:query-namedParams-opts
       [:catn
        [:query :gcp.bigquery/query-string]
        [:namedParameters :gcp.bigquery/NamedParameters]
        [:opts :gcp.bigquery/BigQuery.JobOption]]]]
   4 [:altn
      [:client-configuration-jobId-opts
       [:catn
        [:client :gcp.bigquery/client]
        [:configuration :gcp.bigquery/QueryJobConfiguration]
        [:job :gcp.bigquery/job]
        [:opts :gcp.bigquery/BigQuery.JobOption]]]
      [:client-query-positionalParams-opts
       [:catn
        [:client :gcp.bigquery/client]
        [:query :gcp.bigquery/query-string]
        [:positionalParameters :gcp.bigquery/PositionalParameters]
        [:opts :gcp.bigquery/BigQuery.JobOption]]]
      [:client-query-namedParams-opts
       [:catn
        [:client :gcp.bigquery/client]
        [:query :gcp.bigquery/query-string]
        [:namedParameters :gcp.bigquery/NamedParameters]
        [:opts :gcp.bigquery/BigQuery.JobOption]]]]})

(dwim/defdwim ->Query
              {:facade      gcp.bigquery/query
               :cmd         :gcp.bigquery/Query
               :group       :jobs
               :semantics   #{:sync :blocking :read-only}
               :returns     {:schema :gcp.bigquery/TableResult}
               :aliases     '[q]
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "query"}
               :arities     Query-arities
               :normalize (fn [{:keys [cmd client configuration query positionalParameters namedParameters job opts]}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/Query))
                                (if query
                                  {:op            :gcp.bigquery/Query
                                   :bigquery      client
                                   :configuration (cond-> {:type "QUERY"
                                                           :query query}
                                                          positionalParameters
                                                          (assoc :positionalParameters positionalParameters)

                                                          namedParameters
                                                          (assoc :namedParameters namedParameters))
                                   :opts          opts}
                                  (let [resolved-job-id (resolve-job-id job)]
                                    {:op            :gcp.bigquery/Query
                                     :bigquery      client
                                     :configuration configuration
                                     :jobId         resolved-job-id
                                     :opts          opts}))))})

(defmethod g/-execute! :gcp.bigquery/Query [{:keys [bigquery configuration jobId opts]}]
  (let [client (client bigquery)
        configuration (QJC/from-edn configuration)
        jobId (some-> jobId JobId/from-edn)
        opts (BQ/JobOption-Array-from-edn opts)]
    (custom/TableResult-to-edn
      (if jobId
        (.query client configuration jobId opts)
        (.query client configuration opts)))))

#!----------------------------------------------------------------------------------------------------------------------
;; QueryWithTimeout

(def ^:private QueryWithTimeout-arities
  {1 [:catn [:cmd :gcp.bigquery/QueryWithTimeout]]
   2 [:altn
      [:query-timeout
       [:catn
        [:query :gcp.bigquery/query-string]
        [:timeoutMs :int]]]]
   3 [:altn
      [:configuration-job-timeout
       [:catn
        [:configuration :gcp.bigquery/QueryJobConfiguration]
        [:job :gcp.bigquery/job]
        [:timeoutMs :int]]]
      [:query-positionalParameters-timeout
       [:catn
        [:query :gcp.bigquery/query-string]
        [:positionalParameters :gcp.bigquery/PositionalParameters]
        [:timeoutMs :int]]]
      [:query-namedParameters-timeout
       [:catn
        [:query :gcp.bigquery/query-string]
        [:namedParameters :gcp.bigquery/NamedParameters]
        [:timeoutMs :int]]]
      [:client-query-timeout
       [:catn
        [:client :gcp.bigquery/client]
        [:query :gcp.bigquery/query-string]
        [:timeoutMs :int]]]]
   4 [:altn
      [:client-configuration-job-timeout
       [:catn
        [:client :gcp.bigquery/client]
        [:configuration :gcp.bigquery/QueryJobConfiguration]
        [:job :gcp.bigquery/job]
        [:timeoutMs :int]]]
      [:configuration-job-timeout-opts
       [:catn
        [:configuration :gcp.bigquery/QueryJobConfiguration]
        [:job :gcp.bigquery/job]
        [:timeoutMs :int]
        [:opts :gcp.bigquery/BigQuery.JobOption]]]
      [:query-positionalParameters-timeout-opts
       [:catn
        [:query :gcp.bigquery/query-string]
        [:positionalParameters :gcp.bigquery/PositionalParameters]
        [:timeoutMs :int]
        [:opts :gcp.bigquery/BigQuery.JobOption]]]
      [:query-namedParameters-timeout-opts
       [:catn
        [:query :gcp.bigquery/query-string]
        [:namedParameters :gcp.bigquery/NamedParameters]
        [:timeoutMs :int]
        [:opts :gcp.bigquery/BigQuery.JobOption]]]
      [:client-query-positionalParameters-timeout
       [:catn
        [:client :gcp.bigquery/client]
        [:query :gcp.bigquery/query-string]
        [:positionalParameters :gcp.bigquery/PositionalParameters]
        [:timeoutMs :int]]]
      [:client-query-namedParameters-timeout
       [:catn
        [:client :gcp.bigquery/client]
        [:query :gcp.bigquery/query-string]
        [:namedParameters :gcp.bigquery/NamedParameters]
        [:timeoutMs :int]]]
      [:client-configuration-timeout-opts
       [:catn
        [:client :gcp.bigquery/client]
        [:configuration :gcp.bigquery/QueryJobConfiguration]
        [:timeoutMs :int]
        [:opts :gcp.bigquery/BigQuery.JobOption]]]]
   5 [:altn
      [:client-configuration-job-timeout-opts
       [:catn
        [:client :gcp.bigquery/client]
        [:configuration :gcp.bigquery/QueryJobConfiguration]
        [:job :gcp.bigquery/job]
        [:timeoutMs :int]
        [:opts :gcp.bigquery/BigQuery.JobOption]]]
      [:client-query-positionalParameters-timeout-opts
       [:catn
        [:client :gcp.bigquery/client]
        [:query :gcp.bigquery/query-string]
        [:positionalParameters :gcp.bigquery/PositionalParameters]
        [:timeoutMs :int]
        [:opts :gcp.bigquery/BigQuery.JobOption]]]
      [:client-query-namedParameters-timeout-opts
       [:catn
        [:client :gcp.bigquery/client]
        [:query :gcp.bigquery/query-string]
        [:namedParameters :gcp.bigquery/NamedParameters]
        [:timeoutMs :int]
        [:opts :gcp.bigquery/BigQuery.JobOption]]]]})

(dwim/defdwim ->QueryWithTimeout
              {:facade      gcp.bigquery/query-with-timeout
               :cmd         :gcp.bigquery/QueryWithTimeout
               :group       :jobs
               :semantics   #{:sync :blocking :read-only}
               :returns     {:handle true :class 'com.google.cloud.bigquery.TableResult :doc "Raw BigQuery TableResult handle"}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "queryWithTimeoutMs"}
               :arities     QueryWithTimeout-arities
               :normalize (fn [{:keys [cmd client configuration query
                                       positionalParameters namedParameters
                                       job timeoutMs opts]}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/QueryWithTimeout))
                                (if query
                                  {:op            :gcp.bigquery/QueryWithTimeout
                                   :bigquery      client
                                   :configuration (cond-> {:type "QUERY"
                                                           :query query}
                                                          positionalParameters
                                                          (assoc :positionalParameters positionalParameters)
                                                          namedParameters
                                                          (assoc :namedParameters namedParameters))
                                   :timeoutMs     timeoutMs
                                   :opts          opts}
                                  {:op            :gcp.bigquery/QueryWithTimeout
                                   :bigquery      client
                                   :configuration configuration
                                   :jobId         (resolve-job-id job)
                                   :timeoutMs     timeoutMs
                                   :opts          opts})))})

(defmethod g/-execute! :gcp.bigquery/QueryWithTimeout
  [{:keys [bigquery configuration jobId timeoutMs opts]}]
  (let [client (client bigquery)
        configuration (QJC/from-edn configuration)
        jobId (some-> jobId JobId/from-edn)
        timeoutMs (long timeoutMs)
        opts (BQ/JobOption-Array-from-edn opts)]
    (.queryWithTimeout client configuration jobId timeoutMs opts)))


#!----------------------------------------------------------------------------------------------------------------------
;; ConnectionCreate

(def ^:private ConnectionCreate-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/ConnectionCreate]]]
      [:client [:catn [:client :gcp.bigquery/client]]]
      [:connectionSettings [:catn [:connectionSettings :gcp.bigquery/ConnectionSettings]]]]
   2 [:catn
      [:client :gcp.bigquery/client]
      [:connectionSettings :gcp.bigquery/ConnectionSettings]]})

(dwim/defdwim ->ConnectionCreate
              {:facade      gcp.bigquery/create-connection
               :cmd         :gcp.bigquery/ConnectionCreate
               :group       :connections
               :semantics   #{:sync :blocking :create}
               :returns     {:handle true :class 'com.google.cloud.bigquery.Connection :doc "Raw BigQuery Connection handle"}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "createConnection"}
               :arities     ConnectionCreate-arities
               :normalize (fn [{:keys [cmd client connectionSettings]}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/ConnectionCreate))
                                (cond-> {:op       :gcp.bigquery/ConnectionCreate
                                         :bigquery client}
                                        connectionSettings
                                        (assoc :connectionSettings connectionSettings))))})

(defmethod g/-execute! :gcp.bigquery/ConnectionCreate [{:keys [bigquery connectionSettings]}]
  (let [client (client bigquery)]
    (if connectionSettings
      (.createConnection client (ConnectionSettings/from-edn connectionSettings))
      (.createConnection client))))

#!----------------------------------------------------------------------------------------------------------------------
;; Writer

(def ^:private Writer-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.bigquery/Writer]]]
      [:writeChannelConfiguration
       [:catn [:writeChannelConfiguration :gcp.bigquery/WriteChannelConfiguration]]]]
   2 [:altn
      [:job-configuration
       [:catn [:job :gcp.bigquery/job]
        [:writeChannelConfiguration :gcp.bigquery/WriteChannelConfiguration]]]
      [:client-configuration
       [:catn [:client :gcp.bigquery/client]
        [:writeChannelConfiguration :gcp.bigquery/WriteChannelConfiguration]]]]
   3 [:catn
      [:client :gcp.bigquery/client]
      [:job :gcp.bigquery/job]
      [:writeChannelConfiguration :gcp.bigquery/WriteChannelConfiguration]]})

(dwim/defdwim ->Writer
              {:facade      gcp.bigquery/writer
               :cmd         :gcp.bigquery/Writer
               :group       :connections
               :semantics   #{:streaming :write}
               :returns     {:handle true :class 'com.google.cloud.bigquery.TableDataWriteChannel :doc "TableDataWriteChannel for streaming load writes"}
               :java/method {:class "com.google.cloud.bigquery.BigQuery" :method "writer"}
               :arities     Writer-arities
               :normalize (fn [{:keys [cmd client job writeChannelConfiguration]}]
                            (or (some-> cmd (assoc :op :gcp.bigquery/Writer))
                                {:op                        :gcp.bigquery/Writer
                                 :bigquery                  client
                                 :writeChannelConfiguration writeChannelConfiguration
                                 :jobId                     (when job (resolve-job-id job))}))})

(defmethod g/-execute! :gcp.bigquery/Writer [{:keys [bigquery jobId writeChannelConfiguration]}]
  (let [client (client bigquery)
        writeChannelConfiguration (WriteChannelConfiguration/from-edn writeChannelConfiguration)]
    (if jobId
      (.writer client (JobId/from-edn jobId) writeChannelConfiguration)
      (.writer client writeChannelConfiguration))))
