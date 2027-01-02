;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.WebhookRequest
  {:doc
     "RPC request object accepted by the ReceiveWebhook RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.WebhookRequest`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.WebhookRequest"
   :gcp.dev/certification
     {:base-seed 1798854192849
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854192849 :standard 1798854192850 :stress 1798854192851}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:12.880524655Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.api :as api]
            [gcp.global :as global])
  (:import [com.google.api HttpBody]
           [com.google.cloudbuild.v1 WebhookRequest WebhookRequest$Builder]))

(declare from-edn to-edn)

(defn ^WebhookRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/WebhookRequest arg :from-edn)
  (let [builder (WebhookRequest/newBuilder)]
    (when (some? (get arg :body))
      (.setBody builder (api/HttpBody-from-edn (get arg :body))))
    (when (some? (get arg :webhookKey))
      (.setWebhookKey builder (get arg :webhookKey)))
    (.build builder)))

(defn to-edn
  [^WebhookRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasBody arg) (assoc :body
                                 (api/HttpBody-to-edn (.getBody arg)))
                (some->> (.getWebhookKey arg)
                         (not= ""))
                  (assoc :webhookKey (.getWebhookKey arg)))]
      (global/strict! :gcp.cloudbuild.v1/WebhookRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "RPC request object accepted by the ReceiveWebhook RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.WebhookRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/WebhookRequest}
   [:body
    {:optional true,
     :doc "HTTP request body.\n\n`.google.api.HttpBody body = 2;`"}
    :gcp.foreign.com.google.api/HttpBody]
   [:webhookKey
    {:optional true,
     :doc
       "For GitHub Enterprise webhooks, this key is used to associate the webhook\nrequest with the GitHubEnterpriseConfig to use for validation.\n\n`string webhook_key = 3;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.WebhookRequest"
                          {:gcp.cloudbuild.v1/WebhookRequest schema})