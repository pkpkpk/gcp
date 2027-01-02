;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.CloudSqlSingleUserCredentials
  {:doc
     "These are the credentials required for Cloud SQL DB for Single user\nManaged Rotation.\n\nProtobuf type `google.cloud.secretmanager.v1.CloudSqlSingleUserCredentials`"
   :file-git-sha "efb34974e8a6525d246ba6d83468498d57654404"
   :fqcn "com.google.cloud.secretmanager.v1.CloudSqlSingleUserCredentials"
   :gcp.dev/certification
     {:base-seed 1798842895809
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842895809 :standard 1798842895810 :stress 1798842895811}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:55.813553313Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 CloudSqlSingleUserCredentials
            CloudSqlSingleUserCredentials$Builder]))

(declare from-edn to-edn)

(defn ^CloudSqlSingleUserCredentials from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/CloudSqlSingleUserCredentials
                  arg
                  :from-edn)
  (let [builder (CloudSqlSingleUserCredentials/newBuilder)]
    (when (some? (get arg :instanceId))
      (.setInstanceId builder (get arg :instanceId)))
    (when (some? (get arg :password))
      (.setPassword builder (get arg :password)))
    (when (some? (get arg :username))
      (.setUsername builder (get arg :username)))
    (.build builder)))

(defn to-edn
  [^CloudSqlSingleUserCredentials arg]
  (when arg
    (let [res (cond-> {:instanceId (.getInstanceId arg),
                       :username (.getUsername arg)}
                (some->> (.getPassword arg)
                         (not= ""))
                  (assoc :password (.getPassword arg)))]
      (global/strict! :gcp.secretmanager.v1/CloudSqlSingleUserCredentials
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "These are the credentials required for Cloud SQL DB for Single user\nManaged Rotation.\n\nProtobuf type `google.cloud.secretmanager.v1.CloudSqlSingleUserCredentials`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/CloudSqlSingleUserCredentials}
   [:instanceId
    {:doc
       "Required. Instance ID of the Cloud SQL instance.\n\n`string instance_id = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:password
    {:optional true,
     :doc
       "Optional. Password of the Cloud SQL instance. If this is not provided,\na random password will be generated.\n\n`string password = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:username
    {:doc
       "Required. Username of the Cloud SQL instance.\n\n`string username = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.CloudSqlSingleUserCredentials"
                          {:gcp.secretmanager.v1/CloudSqlSingleUserCredentials
                             schema})