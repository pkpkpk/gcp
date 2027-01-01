;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.WebhookConfig
  {:doc
     "Configuration for webhook notifications.\n\n<p>Used to configure webhook endpoints that will receive notifications when long-running\noperations (e.g., batch jobs, video generation) complete."
   :file-git-sha "ac0e49e187ecbda2b58d10e60161b3ab6fd24667"
   :fqcn "com.google.genai.types.WebhookConfig"
   :gcp.dev/certification
     {:base-seed 1798637225160
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225160 :standard 1798637225161 :stress 1798637225162}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.168093597Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types WebhookConfig WebhookConfig$Builder]))

(declare from-edn to-edn)

(defn ^WebhookConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/WebhookConfig arg :from-edn)
  (let [builder (WebhookConfig/builder)]
    (when (seq (get arg :uris)) (.uris builder (seq (get arg :uris))))
    (when (seq (get arg :userMetadata))
      (.userMetadata builder (global/stringify-keys (get arg :userMetadata))))
    (.build builder)))

(defn to-edn
  [^WebhookConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.uris arg)) (assoc :uris
                                           (when (.isPresent (.uris arg))
                                             (seq (.get (.uris arg)))))
                (.isPresent (.userMetadata arg))
                  (assoc :userMetadata
                    (when (.isPresent (.userMetadata arg))
                      (global/keywordize-keys (.get (.userMetadata arg))))))]
      (global/strict! :gcp.genai.types/WebhookConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration for webhook notifications.\n\n<p>Used to configure webhook endpoints that will receive notifications when long-running\noperations (e.g., batch jobs, video generation) complete.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/WebhookConfig}
   [:uris
    {:optional true,
     :getter-doc
       "The webhook URIs to receive notifications. If set, these webhook URIs will be used instead of\nthe registered webhooks.",
     :setter-doc
       "Setter for uris.\n\n<p>uris: The webhook URIs to receive notifications. If set, these webhook URIs will be used\ninstead of the registered webhooks."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:userMetadata
    {:optional true,
     :getter-doc
       "User metadata that will be included in each webhook event notification. Use this to attach\ncustom key-value data to correlate webhook events with your internal systems.",
     :setter-doc
       "Setter for userMetadata.\n\n<p>userMetadata: User metadata that will be included in each webhook event notification. Use\nthis to attach custom key-value data to correlate webhook events with your internal systems."}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]])

(global/include-registry! "gcp.genai.types.WebhookConfig"
                          {:gcp.genai.types/WebhookConfig schema})