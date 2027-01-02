;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.ReceiveTriggerWebhookRequest
  {:doc
     "ReceiveTriggerWebhookRequest [Experimental] is the request object accepted by\nthe ReceiveTriggerWebhook method.\n\nProtobuf type `google.devtools.cloudbuild.v1.ReceiveTriggerWebhookRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.ReceiveTriggerWebhookRequest"
   :gcp.dev/certification
     {:base-seed 1798854189587
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854189587 :standard 1798854189588 :stress 1798854189589}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:09.611646080Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.api :as api]
            [gcp.global :as global])
  (:import [com.google.api HttpBody]
           [com.google.cloudbuild.v1 ReceiveTriggerWebhookRequest
            ReceiveTriggerWebhookRequest$Builder]))

(declare from-edn to-edn)

(defn ^ReceiveTriggerWebhookRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/ReceiveTriggerWebhookRequest arg :from-edn)
  (let [builder (ReceiveTriggerWebhookRequest/newBuilder)]
    (when (some? (get arg :body))
      (.setBody builder (api/HttpBody-from-edn (get arg :body))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :projectId))
      (.setProjectId builder (get arg :projectId)))
    (when (some? (get arg :secret)) (.setSecret builder (get arg :secret)))
    (when (some? (get arg :trigger)) (.setTrigger builder (get arg :trigger)))
    (.build builder)))

(defn to-edn
  [^ReceiveTriggerWebhookRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasBody arg) (assoc :body
                                 (api/HttpBody-to-edn (.getBody arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (some->> (.getProjectId arg)
                         (not= ""))
                  (assoc :projectId (.getProjectId arg))
                (some->> (.getSecret arg)
                         (not= ""))
                  (assoc :secret (.getSecret arg))
                (some->> (.getTrigger arg)
                         (not= ""))
                  (assoc :trigger (.getTrigger arg)))]
      (global/strict! :gcp.cloudbuild.v1/ReceiveTriggerWebhookRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "ReceiveTriggerWebhookRequest [Experimental] is the request object accepted by\nthe ReceiveTriggerWebhook method.\n\nProtobuf type `google.devtools.cloudbuild.v1.ReceiveTriggerWebhookRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/ReceiveTriggerWebhookRequest}
   [:body
    {:optional true,
     :doc "HTTP request body.\n\n`.google.api.HttpBody body = 1;`"}
    :gcp.foreign.com.google.api/HttpBody]
   [:name
    {:optional true,
     :doc
       "The name of the `ReceiveTriggerWebhook` to retrieve.\nFormat: `projects/{project}/locations/{location}/triggers/{trigger}`\n\n`string name = 5;`"}
    [:string {:min 1, :gen/max 1}]]
   [:projectId
    {:optional true,
     :doc
       "Project in which the specified trigger lives\n\n`string project_id = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:secret
    {:optional true,
     :doc
       "Secret token used for authorization if an OAuth token isn't provided.\n\n`string secret = 4;`"}
    [:string {:min 1, :gen/max 1}]]
   [:trigger
    {:optional true,
     :doc
       "Name of the trigger to run the payload against\n\n`string trigger = 3;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.ReceiveTriggerWebhookRequest"
                          {:gcp.cloudbuild.v1/ReceiveTriggerWebhookRequest
                             schema})