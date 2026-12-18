;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CreateBatchJobConfig
  {:doc "Config for optional parameters."
   :file-git-sha "ac0e49e187ecbda2b58d10e60161b3ab6fd24667"
   :fqcn "com.google.genai.types.CreateBatchJobConfig"
   :gcp.dev/certification
     {:base-seed 1797600241138
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600241138 :standard 1797600241139 :stress 1797600241140}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:24:03.570159157Z"}}
  (:require [gcp.genai.types.BatchJobDestination :as BatchJobDestination]
            [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.genai.types.WebhookConfig :as WebhookConfig]
            [gcp.global :as global])
  (:import [com.google.genai.types CreateBatchJobConfig
            CreateBatchJobConfig$Builder]))

(declare from-edn to-edn)

(defn ^CreateBatchJobConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/CreateBatchJobConfig arg :from-edn)
  (let [builder (CreateBatchJobConfig/builder)]
    (when (some? (get arg :dest))
      (.dest builder (BatchJobDestination/from-edn (get arg :dest))))
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :webhookConfig))
      (.webhookConfig builder
                      (WebhookConfig/from-edn (get arg :webhookConfig))))
    (.build builder)))

(defn to-edn
  [^CreateBatchJobConfig arg]
  {:post [(global/strict! :gcp.genai.types/CreateBatchJobConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.dest arg)) (assoc :dest
                                 (when (.isPresent (.dest arg))
                                   (BatchJobDestination/to-edn (.get (.dest
                                                                       arg)))))
      (.isPresent (.displayName arg)) (assoc :displayName
                                        (when (.isPresent (.displayName arg))
                                          (.get (.displayName arg))))
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg)))))
      (.isPresent (.webhookConfig arg))
        (assoc :webhookConfig
          (when (.isPresent (.webhookConfig arg))
            (WebhookConfig/to-edn (.get (.webhookConfig arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Config for optional parameters.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CreateBatchJobConfig}
   [:dest
    {:optional true,
     :getter-doc
       "GCS or BigQuery URI prefix for the output predictions. Example: \"gs://path/to/output/data\" or\n\"bq://projectId.bqDatasetId.bqTableId\".",
     :setter-doc
       "Setter for dest.\n\n<p>dest: GCS or BigQuery URI prefix for the output predictions. Example:\n\"gs://path/to/output/data\" or \"bq://projectId.bqDatasetId.bqTableId\"."}
    :gcp.genai.types/BatchJobDestination]
   [:displayName
    {:optional true,
     :getter-doc "The user-defined name of this BatchJob.",
     :setter-doc
       "Setter for displayName.\n\n<p>displayName: The user-defined name of this BatchJob."}
    [:string {:min 1, :gen/max 1}]]
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:webhookConfig
    {:optional true,
     :getter-doc
       "Webhook configuration for receiving notifications when the batch operation completes.",
     :setter-doc
       "Setter for webhookConfig.\n\n<p>webhookConfig: Webhook configuration for receiving notifications when the batch operation\ncompletes."}
    :gcp.genai.types/WebhookConfig]])

(global/include-registry! "gcp.genai.types.CreateBatchJobConfig"
                          {:gcp.genai.types/CreateBatchJobConfig schema})