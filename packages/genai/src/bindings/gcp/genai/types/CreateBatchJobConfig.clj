;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CreateBatchJobConfig
  {:doc "Config for optional parameters."
   :file-git-sha "ac0e49e187ecbda2b58d10e60161b3ab6fd24667"
   :fqcn "com.google.genai.types.CreateBatchJobConfig"
   :gcp.dev/certification
     {:base-seed 1798842866037
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842866037 :standard 1798842866038 :stress 1798842866039}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:26.678750246Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.dest arg)) (assoc :dest
                                           (when (.isPresent (.dest arg))
                                             (BatchJobDestination/to-edn
                                               (.get (.dest arg)))))
                (.isPresent (.displayName arg)) (assoc :displayName
                                                  (when (.isPresent
                                                          (.displayName arg))
                                                    (.get (.displayName arg))))
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg)))))
                (.isPresent (.webhookConfig arg))
                  (assoc :webhookConfig
                    (when (.isPresent (.webhookConfig arg))
                      (WebhookConfig/to-edn (.get (.webhookConfig arg))))))]
      (global/strict! :gcp.genai.types/CreateBatchJobConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for optional parameters.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CreateBatchJobConfig}
   [:dest
    {:optional true,
     :doc
       "Setter for dest.\n\ndest: GCS or BigQuery URI prefix for the output predictions. Example:\n\"gs://path/to/output/data\" or \"bq://projectId.bqDatasetId.bqTableId\"."}
    :gcp.genai.types/BatchJobDestination]
   [:displayName
    {:optional true,
     :doc
       "Setter for displayName.\n\ndisplayName: The user-defined name of this BatchJob."}
    [:string {:min 1, :gen/max 1}]]
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:webhookConfig
    {:optional true,
     :doc
       "Setter for webhookConfig.\n\nwebhookConfig: Webhook configuration for receiving notifications when the batch operation\ncompletes."}
    :gcp.genai.types/WebhookConfig]])

(global/include-registry! "gcp.genai.types.CreateBatchJobConfig"
                          {:gcp.genai.types/CreateBatchJobConfig schema})