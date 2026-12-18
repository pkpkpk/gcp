;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.WebhookConfig
  {:doc
     "Configuration for webhook notifications.\n\n<p>Used to configure webhook endpoints that will receive notifications when long-running\noperations (e.g., batch jobs, video generation) complete."
   :file-git-sha "ac0e49e187ecbda2b58d10e60161b3ab6fd24667"
   :fqcn "com.google.genai.types.WebhookConfig"
   :gcp.dev/certification
     {:base-seed 1797534398764
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534398764 :standard 1797534398765 :stress 1797534398766}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:06:39.647033209Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types WebhookConfig WebhookConfig$Builder]))

(declare from-edn to-edn)

(defn ^WebhookConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/WebhookConfig arg :from-edn)
  (let [builder (WebhookConfig/builder)]
    (when (seq (get arg :uris)) (.uris builder (seq (get arg :uris))))
    (when (seq (get arg :userMetadata))
      (.userMetadata
        builder
        (into {} (map (fn [[k v]] [(name k) v])) (get arg :userMetadata))))
    (.build builder)))

(defn to-edn
  [^WebhookConfig arg]
  {:post [(global/strict! :gcp.genai.types/WebhookConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.uris arg))
        (assoc :uris (when (.isPresent (.uris arg)) (seq (.get (.uris arg)))))
      (.isPresent (.userMetadata arg)) (assoc :userMetadata
                                         (when (.isPresent (.userMetadata arg))
                                           (into
                                             {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.get (.userMetadata arg))))))))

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