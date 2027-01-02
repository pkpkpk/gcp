;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SessionResumptionConfig
  {:doc
     "Configuration of session resumption mechanism.\n\nIncluded in `LiveConnectConfig.session_resumption`. If included server will send\n`LiveServerSessionResumptionUpdate` messages."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.SessionResumptionConfig"
   :gcp.dev/certification
     {:base-seed 1798842860732
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842860732 :standard 1798842860733 :stress 1798842860734}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:20.735821656Z"}}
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
      "Configuration of session resumption mechanism.\n\nIncluded in `LiveConnectConfig.session_resumption`. If included server will send\n`LiveServerSessionResumptionUpdate` messages.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SessionResumptionConfig}
   [:handle
    {:optional true,
     :doc
       "Setter for handle.\n\nhandle: Session resumption handle of previous session (session to restore).\n\nIf not present new session will be started."}
    [:string {:min 1, :gen/max 1}]]
   [:transparent
    {:optional true,
     :doc
       "Setter for transparent.\n\ntransparent: If set the server will send `last_consumed_client_message_index` in the\n`session_resumption_update` messages to allow for transparent reconnections."}
    :boolean]])

(global/include-registry! "gcp.genai.types.SessionResumptionConfig"
                          {:gcp.genai.types/SessionResumptionConfig schema})