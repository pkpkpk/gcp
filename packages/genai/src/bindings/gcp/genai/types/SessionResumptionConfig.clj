;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SessionResumptionConfig
  {:doc
     "Configuration of session resumption mechanism.\n\n<p>Included in `LiveConnectConfig.session_resumption`. If included server will send\n`LiveServerSessionResumptionUpdate` messages."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.SessionResumptionConfig"
   :gcp.dev/certification
     {:base-seed 1798637239353
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637239353 :standard 1798637239354 :stress 1798637239355}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:19.357267869Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.handle arg)) (assoc :handle
                                             (when (.isPresent (.handle arg))
                                               (.get (.handle arg))))
                (.isPresent (.transparent arg))
                  (assoc :transparent
                    (when (.isPresent (.transparent arg))
                      (.get (.transparent arg)))))]
      (global/strict! :gcp.genai.types/SessionResumptionConfig res :to-edn)
      res)))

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