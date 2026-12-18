;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SessionResumptionConfig
  {:doc
     "Configuration of session resumption mechanism.\n\n<p>Included in `LiveConnectConfig.session_resumption`. If included server will send\n`LiveServerSessionResumptionUpdate` messages."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.SessionResumptionConfig"
   :gcp.dev/certification
     {:base-seed 1797600119209
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600119209 :standard 1797600119210 :stress 1797600119211}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:22:00.146284411Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types SessionResumptionConfig
            SessionResumptionConfig$Builder]))

(declare from-edn to-edn)

(defn ^SessionResumptionConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/SessionResumptionConfig arg :from-edn)
  (let [builder (SessionResumptionConfig/builder)]
    (when (some? (get arg :handle)) (.handle builder (get arg :handle)))
    (when (some? (get arg :transparent))
      (.transparent builder (get arg :transparent)))
    (.build builder)))

(defn to-edn
  [^SessionResumptionConfig arg]
  {:post [(global/strict! :gcp.genai.types/SessionResumptionConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.handle arg))
        (assoc :handle (when (.isPresent (.handle arg)) (.get (.handle arg))))
      (.isPresent (.transparent arg)) (assoc :transparent
                                        (when (.isPresent (.transparent arg))
                                          (.get (.transparent arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration of session resumption mechanism.\n\n<p>Included in `LiveConnectConfig.session_resumption`. If included server will send\n`LiveServerSessionResumptionUpdate` messages.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SessionResumptionConfig}
   [:handle
    {:optional true,
     :getter-doc
       "Session resumption handle of previous session (session to restore).\n\n<p>If not present new session will be started.",
     :setter-doc
       "Setter for handle.\n\n<p>handle: Session resumption handle of previous session (session to restore).\n\n<p>If not present new session will be started."}
    [:string {:min 1, :gen/max 1}]]
   [:transparent
    {:optional true,
     :getter-doc
       "If set the server will send `last_consumed_client_message_index` in the\n`session_resumption_update` messages to allow for transparent reconnections.",
     :setter-doc
       "Setter for transparent.\n\n<p>transparent: If set the server will send `last_consumed_client_message_index` in the\n`session_resumption_update` messages to allow for transparent reconnections."}
    :boolean]])

(global/include-registry! "gcp.genai.types.SessionResumptionConfig"
                          {:gcp.genai.types/SessionResumptionConfig schema})