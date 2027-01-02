;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.WebhookConfig
  {:doc
     "WebhookConfig describes the configuration of a trigger that\ncreates a build whenever a webhook is sent to a trigger's webhook URL.\n\nProtobuf type `google.devtools.cloudbuild.v1.WebhookConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.WebhookConfig"
   :gcp.dev/certification
     {:base-seed 1798854190037
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854190037 :standard 1798854190038 :stress 1798854190039}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:10.060090759Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 WebhookConfig WebhookConfig$AuthMethodCase
            WebhookConfig$Builder WebhookConfig$State]))

(declare from-edn
         to-edn
         State-from-edn
         State-to-edn
         AuthMethodCase-from-edn
         AuthMethodCase-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "Enumerates potential issues with the Secret Manager secret provided by the\nuser.\n\nProtobuf enum `google.devtools.cloudbuild.v1.WebhookConfig.State`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/WebhookConfig.State} "STATE_UNSPECIFIED" "OK"
   "SECRET_DELETED"])

(def AuthMethodCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/WebhookConfig.AuthMethodCase} "SECRET"
   "AUTHMETHOD_NOT_SET"])

(defn ^WebhookConfig from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/WebhookConfig arg :from-edn)
  (let [builder (WebhookConfig/newBuilder)]
    (when (some? (get arg :state))
      (.setState builder (WebhookConfig$State/valueOf (get arg :state))))
    (cond (contains? arg :secret) (.setSecret builder (get arg :secret)))
    (.build builder)))

(defn to-edn
  [^WebhookConfig arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (.getState arg) (assoc :state
                                            (.name (.getState arg))))
                    res (case (.name (.getAuthMethodCase arg))
                          "SECRET" (assoc res :secret (.getSecret arg))
                          res)]
                res)]
      (global/strict! :gcp.cloudbuild.v1/WebhookConfig res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "WebhookConfig describes the configuration of a trigger that\ncreates a build whenever a webhook is sent to a trigger's webhook URL.\n\nProtobuf type `google.devtools.cloudbuild.v1.WebhookConfig`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.cloudbuild.v1/WebhookConfig}
   [:map {:closed true}
    [:secret
     {:doc
        "Required. Resource name for the secret required as a URL parameter.\n\n`string secret = 3 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
     [:string {:min 1, :gen/max 1}]]
    [:state
     {:optional true,
      :doc
        "Potential issues with the underlying Pub/Sub subscription configuration.\nOnly populated on get requests.\n\n`.google.devtools.cloudbuild.v1.WebhookConfig.State state = 4;`"}
     [:enum {:closed true} "STATE_UNSPECIFIED" "OK" "SECRET_DELETED"]]]
   [:fn {:error/message "Only one of these keys may be present: #{:secret}"}
    (quote (fn [m] (<= (count (filter (set (keys m)) #{:secret})) 1)))]])

(global/include-registry! "gcp.cloudbuild.v1.WebhookConfig"
                          {:gcp.cloudbuild.v1/WebhookConfig schema,
                           :gcp.cloudbuild.v1/WebhookConfig.AuthMethodCase
                             AuthMethodCase-schema,
                           :gcp.cloudbuild.v1/WebhookConfig.State State-schema})