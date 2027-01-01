;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.RemoteFunctionOptions
  {:doc
     "Represents Remote Function Options. Options for a remote user-defined function."
   :file-git-sha "4c8b704dc49b7fdb0d61ac141575d46eba34d407"
   :fqcn "com.google.cloud.bigquery.RemoteFunctionOptions"
   :gcp.dev/certification
     {:base-seed 1798637196249
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637196249 :standard 1798637196250 :stress 1798637196251}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:36.257868386Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery RemoteFunctionOptions
            RemoteFunctionOptions$Builder]))

(declare from-edn to-edn)

(defn ^RemoteFunctionOptions from-edn
  [arg]
  (global/strict! :gcp.bigquery/RemoteFunctionOptions arg :from-edn)
  (let [builder (RemoteFunctionOptions/newBuilder)]
    (when (some? (get arg :connection))
      (.setConnection builder (get arg :connection)))
    (when (some? (get arg :endpoint))
      (.setEndpoint builder (get arg :endpoint)))
    (when (some? (get arg :maxBatchingRows))
      (.setMaxBatchingRows builder (long (get arg :maxBatchingRows))))
    (when (seq (get arg :userDefinedContext))
      (.setUserDefinedContext builder
                              (global/stringify-keys
                                (get arg :userDefinedContext))))
    (.build builder)))

(defn to-edn
  [^RemoteFunctionOptions arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getConnection arg)
                         (not= ""))
                  (assoc :connection (.getConnection arg))
                (some->> (.getEndpoint arg)
                         (not= ""))
                  (assoc :endpoint (.getEndpoint arg))
                (.getMaxBatchingRows arg) (assoc :maxBatchingRows
                                            (.getMaxBatchingRows arg))
                (seq (.getUserDefinedContext arg))
                  (assoc :userDefinedContext
                    (global/keywordize-keys (.getUserDefinedContext arg))))]
      (global/strict! :gcp.bigquery/RemoteFunctionOptions res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents Remote Function Options. Options for a remote user-defined function.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/RemoteFunctionOptions}
   [:connection
    {:optional true,
     :getter-doc
       "Returns the fully qualified name of the user-provided connection object.\n\n@return String",
     :setter-doc
       "Fully qualified name of the user-provided connection object which holds the authentication\ninformation to send requests to the remote service. Format: {@code\nprojects/{projectId}/locations/{locationId}/connections/{connectionId}}."}
    [:string {:min 1, :gen/max 1}]]
   [:endpoint
    {:optional true,
     :getter-doc
       "Returns the endpoint of the user-provided service.\n\n@return String",
     :setter-doc
       "Sets the endpoint of the user-provided remote service, for example {@code\nhttps://us-east1-my_gcf_project.cloudfunctions.net/remote_add}."}
    [:string {:min 1, :gen/max 1}]]
   [:maxBatchingRows
    {:optional true,
     :getter-doc
       "Returns max number of rows in each batch sent to the remote service.\n\n@return Long",
     :setter-doc
       "Max number of rows in each batch sent to the remote service. If absent or if 0, BigQuery\ndynamically decides the number of rows in a batch."}
    :i64]
   [:userDefinedContext
    {:optional true,
     :getter-doc
       "Returns the user-defined context as a set of key/value pairs.\n\n@return Map&lt;String, String&gt;",
     :setter-doc
       "User-defined context as a set of key/value pairs, which will be sent as function invocation\ncontext together with batched arguments in the requests to the remote service. The total\nnumber of bytes of keys and values must be less than 8KB."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.bigquery.RemoteFunctionOptions"
                          {:gcp.bigquery/RemoteFunctionOptions schema})