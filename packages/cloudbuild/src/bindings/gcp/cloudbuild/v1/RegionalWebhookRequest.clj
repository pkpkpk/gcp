;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.RegionalWebhookRequest
  {:doc
     "RPC request object accepted by the ReceiveRegionalWebhook RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.RegionalWebhookRequest`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.RegionalWebhookRequest"
   :gcp.dev/certification
     {:base-seed 1798854193466
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854193466 :standard 1798854193467 :stress 1798854193468}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:13.489295374Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.api :as api]
            [gcp.global :as global])
  (:import [com.google.api HttpBody]
           [com.google.cloudbuild.v1 RegionalWebhookRequest
            RegionalWebhookRequest$Builder]))

(declare from-edn to-edn)

(defn ^RegionalWebhookRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/RegionalWebhookRequest arg :from-edn)
  (let [builder (RegionalWebhookRequest/newBuilder)]
    (when (some? (get arg :body))
      (.setBody builder (api/HttpBody-from-edn (get arg :body))))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :webhookKey))
      (.setWebhookKey builder (get arg :webhookKey)))
    (.build builder)))

(defn to-edn
  [^RegionalWebhookRequest arg]
  (when arg
    (let [res (cond-> {:location (.getLocation arg)}
                (.hasBody arg) (assoc :body
                                 (api/HttpBody-to-edn (.getBody arg)))
                (some->> (.getWebhookKey arg)
                         (not= ""))
                  (assoc :webhookKey (.getWebhookKey arg)))]
      (global/strict! :gcp.cloudbuild.v1/RegionalWebhookRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "RPC request object accepted by the ReceiveRegionalWebhook RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.RegionalWebhookRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/RegionalWebhookRequest}
   [:body
    {:optional true,
     :doc "HTTP request body.\n\n`.google.api.HttpBody body = 2;`"}
    :gcp.foreign.com.google.api/HttpBody]
   [:location
    {:doc
       "Required. The location where the webhook should be sent.\n\n`string location = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:webhookKey
    {:optional true,
     :doc
       "For GitHub Enterprise webhooks, this key is used to associate the webhook\nrequest with the GitHubEnterpriseConfig to use for validation.\n\n`string webhook_key = 3;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.RegionalWebhookRequest"
                          {:gcp.cloudbuild.v1/RegionalWebhookRequest schema})