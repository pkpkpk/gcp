(ns gcp.bigquery.aux
  {:doc "convenience functions that sugar top-level api functions"}
  (:require
    [clojure.java.io :as io]
    [clojure.string :as string]
    [gcp.bigquery :as bq]
    [gcp.global :as g])
  (:import
   (java.io OutputStream)
   (java.nio.channels Channels WritableByteChannel)))

(def ^:private aux-schemas
  {:gcp.bigquery.aux/export-format  [:enum "JSON" "CSV" "AVRO" "PARQUET"]
   :gcp.bigquery.aux/extract-format :non-empty-string})

(g/include-registry! "gcp.bigquery.aux" aux-schemas)

(defn- create-job*
  [client jobInfo opts]
  (cond
    (and (some? client) (some? opts)) (bq/create-job client jobInfo opts)
    (some? client)                    (bq/create-job client jobInfo)
    (some? opts)                      (bq/create-job jobInfo opts)
    :else                             (bq/create-job jobInfo)))

(defn- wait-for*
  [client job]
  (if (some? client)
    (bq/wait-for client job nil)
    (bq/wait-for job)))

(defn- query*
  ([client sql]
   (if (some? client)
     (bq/query client sql)
     (bq/query sql)))
  ([client sql params]
   (if (some? client)
     (bq/query client sql params)
     (bq/query sql params))))

(defn- writer*
  [client jobId cfg]
  (if (some? client)
    (bq/writer client jobId cfg)
    (bq/writer jobId cfg)))

(defn- get-job*
  [client jobId]
  (if (some? client)
    (bq/get-job client jobId nil)
    (bq/get-job jobId)))

(defn get-schema
  "Returns the :schema map from a BigQuery table definition, or nil if the table does not exist."
  {:gcp/contract {:arities {2 [:catn [:dataset :non-empty-string] [:table :non-empty-string]]
                            3 [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:table :non-empty-string]]}
                  :returns {:schema :gcp.bigquery/Schema :nullable? true}}}
  ([dataset table]
   (get-schema nil dataset table))
  ([client dataset table]
   (when-let [T (if (some? client)
                  (bq/get-table client nil dataset table nil)
                  (bq/get-table dataset table))]
     (get-in T [:definition :schema]))))

(defn export-query
  "Exports the result of a SQL query directly to a GCS bucket using EXPORT DATA.
   `format` should be 'JSON' (for JSONL), 'CSV', 'AVRO', or 'PARQUET'.
   If the URI does not contain a wildcard '*', one is automatically inserted before the extension."
  {:gcp/contract {:arities {3 [:catn [:query :non-empty-string] [:uri :non-empty-string] [:format :gcp.bigquery.aux/export-format]]
                            4 [:catn [:client :gcp.bigquery/client] [:query :non-empty-string] [:uri :non-empty-string] [:format :gcp.bigquery.aux/export-format]]}
                  :returns {:schema :gcp.bigquery/TableResult}}}
  ([query uri format]
   (export-query nil query uri format))
  ([client query uri format]
   (g/strict! :gcp.bigquery.aux/export-format format)
   (let [uri (if (string/includes? uri "*")
               uri
               (let [idx (.lastIndexOf ^String uri ".")]
                 (if (pos? idx)
                   (str (subs uri 0 idx) "-*" (subs uri idx))
                   (str uri "-*"))))]
     (query* client
             (str "EXPORT DATA OPTIONS(uri= ?, format= ?, overwrite=true) AS " query)
             [uri format]))))

(defn
  ^{:urls ["https://cloud.google.com/bigquery/docs/exporting-data"
           "https://cloud.google.com/bigquery/docs/reference/standard-sql/export-statements"
           "https://cloud.google.com/java/docs/reference/google-cloud-bigquery/latest/com.google.cloud.bigquery.ExtractJobConfiguration"]
    :gcp/contract {:arities {4 [:catn [:table [:or :gcp.bigquery/TableId :gcp.bigquery/TableInfo]]
                                      [:format :gcp.bigquery.aux/extract-format]
                                      [:compression [:maybe :string]]
                                      [:dst [:or :non-empty-string [:sequential :non-empty-string]]]]
                             5 [:catn [:table [:or :gcp.bigquery/TableId :gcp.bigquery/TableInfo]]
                                      [:format :gcp.bigquery.aux/extract-format]
                                      [:compression [:maybe :string]]
                                      [:dst [:or :non-empty-string [:sequential :non-empty-string]]]
                                      [:opts [:maybe :gcp.bigquery/BigQuery.JobOption]]]
                             6 [:catn [:client :gcp.bigquery/client]
                                      [:table [:or :gcp.bigquery/TableId :gcp.bigquery/TableInfo]]
                                      [:format :gcp.bigquery.aux/extract-format]
                                      [:compression [:maybe :string]]
                                      [:dst [:or :non-empty-string [:sequential :non-empty-string]]]
                                      [:opts [:maybe :gcp.bigquery/BigQuery.JobOption]]]}
                   :returns {:schema :gcp.bigquery/JobInfo}}}
  extract-table
  ([table format compression dst]
   (extract-table nil table format compression dst nil))
  ([table format compression dst opts]
   (extract-table nil table format compression dst opts))
  ([client table format compression dst opts]
   (let [effective-client (or client (:bigquery table))
         table-id (if (g/valid? :gcp.bigquery/TableId table)
                    table
                    (if (g/valid? :gcp.bigquery/TableInfo table)
                      (get table :tableId)
                      (throw (ex-info "must provide valid tableId" {:table table
                                                                    :format format
                                                                    :dst dst
                                                                    :opts opts}))))
         dst (if (string? dst)
               [dst]
               (if (g/valid? [:sequential :string] dst)
                 dst
                 (throw (ex-info "destination should be string uris" {:table table
                                                                      :format format
                                                                      :dst dst
                                                                      :opts opts}))))
         _ (g/strict! :gcp.bigquery.aux/extract-format format)
         configuration (cond-> {:type            "EXTRACT"
                                :sourceTable     (g/coerce :gcp.bigquery/TableId table-id)
                                :format          format
                                :destinationUris dst}
                               compression (assoc :compression compression))
         jobInfo {:configuration (g/coerce :gcp.bigquery/ExtractJobConfiguration configuration)}]
     (create-job* effective-client jobInfo opts))))

(defn export-from-temp
  "Executes a query into a temporary table, then uses the Extract API to export it.
   This bypasses the wildcard requirement of EXPORT DATA and the table-only limitation of EXTRACT.
   `dataset` is required to determine where to create the temporary table.
   `format` should be 'NEWLINE_DELIMITED_JSON' or 'CSV'.
   `params` is an optional sequence of positional SQL parameters."
  {:gcp/contract {:arities {4 [:catn [:dataset :non-empty-string]
                                     [:uri :non-empty-string]
                                     [:format :gcp.bigquery.aux/extract-format]
                                     [:query :non-empty-string]]
                            5 [:catn [:dataset :non-empty-string]
                                     [:uri :non-empty-string]
                                     [:format :gcp.bigquery.aux/extract-format]
                                     [:query :non-empty-string]
                                     [:params [:maybe :gcp.bigquery/PositionalParameters]]]
                            6 [:catn [:client :gcp.bigquery/client]
                                     [:dataset :non-empty-string]
                                     [:uri :non-empty-string]
                                     [:format :gcp.bigquery.aux/extract-format]
                                     [:query :non-empty-string]
                                     [:params [:maybe :gcp.bigquery/PositionalParameters]]]}
                  :returns {:schema :gcp.bigquery/JobInfo}}}
  ([dataset uri format query]
   (export-from-temp nil dataset uri format query nil))
  ([dataset uri format query params]
   (export-from-temp nil dataset uri format query params))
  ([client dataset uri format query params]
   (when-not dataset
     (throw (ex-info "dataset is required for export-from-temp" {:query query :uri uri})))
   (let [temp-table   (str "tmp_export_" (string/replace (str (random-uuid)) "-" ""))
         table-id     {:dataset dataset :table temp-table}
         query-config (cond-> {:type "QUERY"
                               :query query
                               :destinationTable table-id
                               :writeDisposition "WRITE_TRUNCATE"}
                              (seq params) (assoc :useLegacySql false
                                                  :parameterMode "POSITIONAL"
                                                  :queryParameters params))]
     (try
       (wait-for* client (create-job* client {:configuration query-config} nil))
       (wait-for* client (extract-table client table-id format nil uri nil))
       (finally
         (try (query* client (str "DROP TABLE IF EXISTS `" dataset "." temp-table "`"))
              (catch Exception _)))))))

(defn extract-parquet
  "Extracts a BigQuery table to GCS as GZIP-compressed Parquet."
  {:gcp/contract {:arities {3 [:catn [:dataset :non-empty-string]
                                     [:table :non-empty-string]
                                     [:bucket :non-empty-string]]
                            4 [:catn [:client :gcp.bigquery/client]
                                     [:dataset :non-empty-string]
                                     [:table :non-empty-string]
                                     [:bucket :non-empty-string]]}
                  :returns {:schema :gcp.bigquery/JobInfo}}}
  ([dataset table bucket]
   (extract-parquet nil dataset table bucket))
  ([client dataset table bucket]
   (extract-table client {:dataset dataset :table table} "PARQUET" "GZIP" (str "gs://" bucket "/" table ".parquet") nil)))

(defn extract-jsonl
  "Extracts a BigQuery table to GCS as GZIP-compressed newline-delimited JSON."
  {:gcp/contract {:arities {3 [:catn [:dataset :non-empty-string]
                                     [:table :non-empty-string]
                                     [:bucket :non-empty-string]]
                            4 [:catn [:dataset :non-empty-string]
                                     [:table :non-empty-string]
                                     [:bucket :non-empty-string]
                                     [:filename :non-empty-string]]
                            5 [:catn [:client :gcp.bigquery/client]
                                     [:dataset :non-empty-string]
                                     [:table :non-empty-string]
                                     [:bucket :non-empty-string]
                                     [:filename :non-empty-string]]}
                  :returns {:schema :gcp.bigquery/JobInfo}}}
  ([dataset table bucket]
   (extract-jsonl nil dataset table bucket table))
  ([dataset table bucket filename]
   (extract-jsonl nil dataset table bucket filename))
  ([client dataset table bucket filename]
   (extract-table client {:dataset dataset :table table} "NEWLINE_DELIMITED_JSON" "GZIP" (str "gs://" bucket "/" filename ".jsonl") nil)))

(defn- clone-table*
  [client source destination]
  (let [source-tables (if (g/valid? [:sequential :gcp.bigquery/TableId] source)
                        source
                        (if (g/valid? :gcp.bigquery/TableId source)
                          [source]
                          (if (g/valid? :gcp.bigquery/TableInfo source)
                            [(:tableId source)]
                            (if (g/valid? [:sequential :gcp.bigquery/TableInfo] source)
                              (mapv :tableId source)
                              (throw (ex-info "cannot create clone source"
                                              {:source      source
                                               :destination destination}))))))
        destination-table (if (g/valid? :gcp.bigquery/TableId destination)
                            destination
                            (if (string? destination)
                              (if (= 1 (count source-tables))
                                {:dataset destination
                                 :table   (get (first source-tables) :table)}
                                (throw (ex-info "must provide name for composite destination table"
                                                {:source source
                                                 :destination destination})))
                              (throw (ex-info "cannot create clone destination"
                                              {:source source
                                               :destination destination}))))
        configuration {:type "COPY"
                       :sourceTables     (g/coerce [:sequential :gcp.bigquery/TableId] source-tables)
                       :destinationTable (g/coerce :gcp.bigquery/TableId destination-table)
                       :operationType    "CLONE"
                       :writeDisposition "WRITE_EMPTY"}
        jobInfo {:configuration (g/coerce :gcp.bigquery/CopyJobConfiguration configuration)}]
    (create-job* client jobInfo nil)))

(defn clone-table
  "Creates a BigQuery COPY job with operationType \"CLONE\"."
  {:gcp/contract {:arities {2 [:catn [:source :any] [:destination :any]]
                            3 [:altn
                               [:client-source-dest [:catn [:client :gcp.bigquery/client] [:source :any] [:destination :any]]]
                               [:dataset-table-dest [:catn [:sourceDataset :non-empty-string] [:sourceTable :non-empty-string] [:destinationDataset :non-empty-string]]]]
                            4 [:catn [:sourceDataset :non-empty-string]
                                     [:sourceTable :non-empty-string]
                                     [:destinationDataset :non-empty-string]
                                     [:destinationTable :non-empty-string]]
                            5 [:catn [:client :gcp.bigquery/client]
                                     [:sourceDataset :non-empty-string]
                                     [:sourceTable :non-empty-string]
                                     [:destinationDataset :non-empty-string]
                                     [:destinationTable :non-empty-string]]}
                  :returns {:schema :gcp.bigquery/JobInfo}}}
  ([source destination]
   (clone-table* nil source destination))
  ([a b c]
   (if (and (not (string? a)) (g/valid? :gcp.bigquery/client a))
     (clone-table* a b c)
     (let [source (g/coerce :gcp.bigquery/TableId {:dataset a :table b})]
       (clone-table* nil source c))))
  ([sourceDataset sourceTable destinationDataset destinationTable]
   (let [source (g/coerce :gcp.bigquery/TableId {:dataset sourceDataset :table sourceTable})
         destination (g/coerce :gcp.bigquery/TableId {:dataset destinationDataset :table destinationTable})]
     (clone-table* nil source destination)))
  ([client sourceDataset sourceTable destinationDataset destinationTable]
   (let [source (g/coerce :gcp.bigquery/TableId {:dataset sourceDataset :table sourceTable})
         destination (g/coerce :gcp.bigquery/TableId {:dataset destinationDataset :table destinationTable})]
     (clone-table* client source destination))))

(defn- filename-without-ext [f]
  (let [name    (.getName ^java.io.File f)
        idx     (.lastIndexOf name ".")]
    (if (pos? idx)
      (subs name 0 idx)
      name)))

(defn open-csv-writer
  "Returns a java.io.Writer that streams directly to BigQuery as CSV.
   The caller must close the writer (e.g. using with-open) to trigger the job.
   Once closed, use `gcp.bigquery/wait-for` on the `jobId` to await completion.

   Its recommended to use the otherwise optional location field of the jobId such that
   it can be retrieved using bq/get-job"
  {:gcp/contract {:arities {2 [:catn [:tableId :gcp.bigquery/TableId] [:jobId :gcp.bigquery/job]]
                            3 [:catn [:tableId :gcp.bigquery/TableId] [:jobId :gcp.bigquery/job] [:cfg [:maybe :gcp.bigquery/WriteChannelConfiguration]]]
                            4 [:catn [:client :gcp.bigquery/client] [:tableId :gcp.bigquery/TableId] [:jobId :gcp.bigquery/job] [:cfg [:maybe :gcp.bigquery/WriteChannelConfiguration]]]}
                  :returns {:handle true :class 'java.io.Writer :doc "Streaming CSV writer backed by BigQuery TableDataWriteChannel"}}}
  ([tableId jobId]
   (open-csv-writer nil tableId jobId nil))
  ([tableId jobId cfg]
   (open-csv-writer nil tableId jobId cfg))
  ([client tableId jobId cfg]
   (let [cfg     (merge {:destinationTable tableId
                         :formatOptions    {:type "CSV"}} cfg)
         ^WritableByteChannel channel (writer* client jobId cfg)
         stream  (Channels/newOutputStream channel)]
     (io/writer stream))))

(defn load-local-file
  "Streams a local file into a BigQuery table using a TableDataWriteChannel and returns the created job."
  {:gcp/contract {:arities {3 [:catn [:dataset :non-empty-string] [:table :non-empty-string] [:file :any]]
                            4 [:catn [:dataset :non-empty-string] [:table :non-empty-string] [:file :any] [:formatOptions :gcp.bigquery/FormatOptions]]
                            5 [:catn [:client :gcp.bigquery/client] [:dataset :non-empty-string] [:table :non-empty-string] [:file :any] [:formatOptions :gcp.bigquery/FormatOptions]]}
                  :returns {:schema :gcp.bigquery/JobInfo :nullable? true}}}
  ([dataset table file]
   (load-local-file nil dataset table file {:type "CSV"}))
  ([dataset table file formatOptions]
   (load-local-file nil dataset table file formatOptions))
  ([client dataset table file formatOptions]
   (g/coerce :gcp.bigquery/FormatOptions formatOptions)
   (let [file (io/file file)
         _ (assert (.exists file))
         cfg {:destinationTable {:dataset dataset :table table}
              :autodetect true
              :formatOptions formatOptions}
         jobId {:job (str "load_local_file__" (filename-without-ext file) "__" (random-uuid))}]
     (let [^WritableByteChannel writer (writer* client jobId cfg)]
       (with-open [^OutputStream stream (Channels/newOutputStream writer)]
         (io/copy file stream))
       (get-job* client jobId)))))
