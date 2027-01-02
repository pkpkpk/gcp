;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.PrivateServiceConnectConfig
  {:doc "Represents configuration for private service connect."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.PrivateServiceConnectConfig"
   :gcp.dev/certification
     {:base-seed 1798888670338
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888670338 :standard 1798888670339 :stress 1798888670340}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:50.351206035Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.agentplatform.types.PSCAutomationConfig :as
             PSCAutomationConfig]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types PrivateServiceConnectConfig
            PrivateServiceConnectConfig$Builder]))

(declare from-edn to-edn)

(defn ^PrivateServiceConnectConfig from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/PrivateServiceConnectConfig
                  arg
                  :from-edn)
  (let [builder (PrivateServiceConnectConfig/builder)]
    (when (some? (get arg :enablePrivateServiceConnect))
      (.enablePrivateServiceConnect builder
                                    (get arg :enablePrivateServiceConnect)))
    (when (some? (get arg :enableSecurePrivateServiceConnect))
      (.enableSecurePrivateServiceConnect
        builder
        (get arg :enableSecurePrivateServiceConnect)))
    (when (seq (get arg :projectAllowlist))
      (.projectAllowlist builder (seq (get arg :projectAllowlist))))
    (when (seq (get arg :pscAutomationConfigs))
      (.pscAutomationConfigs builder
                             (mapv PSCAutomationConfig/from-edn
                               (get arg :pscAutomationConfigs))))
    (when (some? (get arg :serviceAttachment))
      (.serviceAttachment builder (get arg :serviceAttachment)))
    (.build builder)))

(defn to-edn
  [^PrivateServiceConnectConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.enablePrivateServiceConnect arg))
                  (assoc :enablePrivateServiceConnect
                    (when (.isPresent (.enablePrivateServiceConnect arg))
                      (.get (.enablePrivateServiceConnect arg))))
                (.isPresent (.enableSecurePrivateServiceConnect arg))
                  (assoc :enableSecurePrivateServiceConnect
                    (when (.isPresent (.enableSecurePrivateServiceConnect arg))
                      (.get (.enableSecurePrivateServiceConnect arg))))
                (.isPresent (.projectAllowlist arg))
                  (assoc :projectAllowlist
                    (when (.isPresent (.projectAllowlist arg))
                      (seq (.get (.projectAllowlist arg)))))
                (.isPresent (.pscAutomationConfigs arg))
                  (assoc :pscAutomationConfigs
                    (when (.isPresent (.pscAutomationConfigs arg))
                      (mapv PSCAutomationConfig/to-edn
                        (.get (.pscAutomationConfigs arg)))))
                (.isPresent (.serviceAttachment arg))
                  (assoc :serviceAttachment
                    (when (.isPresent (.serviceAttachment arg))
                      (.get (.serviceAttachment arg)))))]
      (global/strict! :gcp.agentplatform.types/PrivateServiceConnectConfig
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Represents configuration for private service connect.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/PrivateServiceConnectConfig}
   [:enablePrivateServiceConnect
    {:optional true,
     :doc
       "Setter for enablePrivateServiceConnect.\n\nenablePrivateServiceConnect: Required. If true, expose the IndexEndpoint via private\nservice connect."}
    :boolean]
   [:enableSecurePrivateServiceConnect
    {:optional true,
     :doc
       "Setter for enableSecurePrivateServiceConnect.\n\nenableSecurePrivateServiceConnect: Optional. If set to true, enable secure private service\nconnect with IAM authorization. Otherwise, private service connect will be done without\nauthorization. Note latency will be slightly increased if authorization is enabled."}
    :boolean]
   [:projectAllowlist
    {:optional true,
     :doc
       "Setter for projectAllowlist.\n\nprojectAllowlist: A list of Projects from which the forwarding rule will target the\nservice attachment."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:pscAutomationConfigs
    {:optional true,
     :doc
       "Setter for pscAutomationConfigs.\n\npscAutomationConfigs: Optional. List of projects and networks where the PSC endpoints will\nbe created. This field is used by Online Inference(Prediction) only."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.agentplatform.types/PSCAutomationConfig]]
   [:serviceAttachment
    {:optional true,
     :doc
       "Setter for serviceAttachment.\n\nserviceAttachment: Output only. The name of the generated service attachment resource.\nThis is only populated if the endpoint is deployed with PrivateServiceConnect."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.agentplatform.types.PrivateServiceConnectConfig"
                          {:gcp.agentplatform.types/PrivateServiceConnectConfig
                             schema})