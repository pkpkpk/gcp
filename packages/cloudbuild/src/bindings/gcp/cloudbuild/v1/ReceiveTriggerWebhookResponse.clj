;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.ReceiveTriggerWebhookResponse
  {:doc
     "ReceiveTriggerWebhookResponse [Experimental] is the response object for the\nReceiveTriggerWebhook method.\n\nProtobuf type `google.devtools.cloudbuild.v1.ReceiveTriggerWebhookResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.ReceiveTriggerWebhookResponse"
   :gcp.dev/certification
     {:base-seed 1798854193196
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854193196 :standard 1798854193197 :stress 1798854193198}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:13.200572427Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 ReceiveTriggerWebhookResponse
            ReceiveTriggerWebhookResponse$Builder]))

(declare from-edn to-edn)

(defn ^ReceiveTriggerWebhookResponse from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/ReceiveTriggerWebhookResponse
                  arg
                  :from-edn)
  (let [builder (ReceiveTriggerWebhookResponse/newBuilder)] (.build builder)))

(defn to-edn
  [^ReceiveTriggerWebhookResponse arg]
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.cloudbuild.v1/ReceiveTriggerWebhookResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "ReceiveTriggerWebhookResponse [Experimental] is the response object for the\nReceiveTriggerWebhook method.\n\nProtobuf type `google.devtools.cloudbuild.v1.ReceiveTriggerWebhookResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/ReceiveTriggerWebhookResponse}])

(global/include-registry! "gcp.cloudbuild.v1.ReceiveTriggerWebhookResponse"
                          {:gcp.cloudbuild.v1/ReceiveTriggerWebhookResponse
                             schema})