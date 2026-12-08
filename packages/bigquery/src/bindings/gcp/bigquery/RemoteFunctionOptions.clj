;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.RemoteFunctionOptions
  {:doc
     "Represents Remote Function Options. Options for a remote user-defined function."
   :file-git-sha "4c8b704dc49b7fdb0d61ac141575d46eba34d407"
   :fqcn "com.google.cloud.bigquery.RemoteFunctionOptions"
   :gcp.dev/certification
     {:base-seed 1796747504957
      :manifest "27bdcb22-0283-5b0c-8fb3-ca87c9caf408"
      :passed-stages
        {:smoke 1796747504957 :standard 1796747504958 :stress 1796747504959}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:31:46.539895059Z"}}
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
                              (into {}
                                    (map (fn [[k v]] [(name k) v]))
                                    (get arg :userDefinedContext))))
    (.build builder)))

(defn to-edn
  [^RemoteFunctionOptions arg]
  {:post [(global/strict! :gcp.bigquery/RemoteFunctionOptions % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getConnection arg)
               (not= ""))
        (assoc :connection (.getConnection arg))
      (some->> (.getEndpoint arg)
               (not= ""))
        (assoc :endpoint (.getEndpoint arg))
      (.getMaxBatchingRows arg) (assoc :maxBatchingRows
                                  (.getMaxBatchingRows arg))
      (seq (.getUserDefinedContext arg)) (assoc :userDefinedContext
                                           (into
                                             {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getUserDefinedContext arg))))))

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