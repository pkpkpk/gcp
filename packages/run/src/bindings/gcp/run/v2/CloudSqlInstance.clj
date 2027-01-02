;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.CloudSqlInstance
  {:doc
     "Represents a set of Cloud SQL instances. Each one will be available under\n/cloudsql/[instance]. Visit\nhttps://cloud.google.com/sql/docs/mysql/connect-run for more information on\nhow to connect Cloud SQL and Cloud Run.\n\nProtobuf type `google.cloud.run.v2.CloudSqlInstance`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.CloudSqlInstance"
   :gcp.dev/certification
     {:base-seed 1798842881839
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842881839 :standard 1798842881840 :stress 1798842881841}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:41.848031074Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.run.v2 CloudSqlInstance CloudSqlInstance$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^CloudSqlInstance from-edn
  [arg]
  (global/strict! :gcp.run.v2/CloudSqlInstance arg :from-edn)
  (let [builder (CloudSqlInstance/newBuilder)]
    (when (seq (get arg :instances))
      (.addAllInstances builder (seq (get arg :instances))))
    (.build builder)))

(defn to-edn
  [^CloudSqlInstance arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getInstancesList arg))
                  (assoc :instances
                    (protobuf/ProtocolStringList-to-edn (.getInstancesList
                                                          arg))))]
      (global/strict! :gcp.run.v2/CloudSqlInstance res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents a set of Cloud SQL instances. Each one will be available under\n/cloudsql/[instance]. Visit\nhttps://cloud.google.com/sql/docs/mysql/connect-run for more information on\nhow to connect Cloud SQL and Cloud Run.\n\nProtobuf type `google.cloud.run.v2.CloudSqlInstance`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/CloudSqlInstance}
   [:instances
    {:optional true,
     :doc
       "A list of Cloud SQL instance connection names. Cloud Run uses these\nto establish connections to the specified Cloud SQL instances.\nWhile the SQL instance name itself is unique within a project,\nthe full connection name requires the location for proper routing.\nFormat: `{project}:{location}:{instance}`\nExample: `my-project:us-central1:my-instance`\n\nYou can find this value on the instance's **Overview** page in the\nGoogle Cloud console or by using the following `gcloud` command:\n\n```sh\ngcloud sql instances describe INSTANCE_NAME &#92;\n--format='value(connectionName)'\n```\n\nVisit https://cloud.google.com/sql/docs/mysql/connect-run for more\ninformation on how to connect Cloud SQL and Cloud Run.\n\n`repeated string instances = 1;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.run.v2.CloudSqlInstance"
                          {:gcp.run.v2/CloudSqlInstance schema})