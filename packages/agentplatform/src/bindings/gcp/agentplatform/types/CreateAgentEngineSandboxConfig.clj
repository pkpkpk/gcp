;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.CreateAgentEngineSandboxConfig
  {:doc "Config for creating a Sandbox."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.CreateAgentEngineSandboxConfig"
   :gcp.dev/certification
     {:base-seed 1798888672734
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888672734 :standard 1798888672735 :stress 1798888672736}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:52.766435295Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types CreateAgentEngineSandboxConfig
            CreateAgentEngineSandboxConfig$Builder]))

(declare from-edn to-edn)

(defn ^CreateAgentEngineSandboxConfig from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/CreateAgentEngineSandboxConfig
                  arg
                  :from-edn)
  (let [builder (CreateAgentEngineSandboxConfig/builder)]
    (when (some? (get arg :description))
      (.description builder (get arg :description)))
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :owner)) (.owner builder (get arg :owner)))
    (when (some? (get arg :sandboxEnvironmentSnapshot))
      (.sandboxEnvironmentSnapshot builder
                                   (get arg :sandboxEnvironmentSnapshot)))
    (when (some? (get arg :sandboxEnvironmentTemplate))
      (.sandboxEnvironmentTemplate builder
                                   (get arg :sandboxEnvironmentTemplate)))
    (when (some? (get arg :ttl)) (.ttl builder (get arg :ttl)))
    (when (some? (get arg :waitForCompletion))
      (.waitForCompletion builder (get arg :waitForCompletion)))
    (.build builder)))

(defn to-edn
  [^CreateAgentEngineSandboxConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.description arg)) (assoc :description
                                                  (when (.isPresent
                                                          (.description arg))
                                                    (.get (.description arg))))
                (.isPresent (.displayName arg)) (assoc :displayName
                                                  (when (.isPresent
                                                          (.displayName arg))
                                                    (.get (.displayName arg))))
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg)))))
                (.isPresent (.owner arg)) (assoc :owner
                                            (when (.isPresent (.owner arg))
                                              (.get (.owner arg))))
                (.isPresent (.sandboxEnvironmentSnapshot arg))
                  (assoc :sandboxEnvironmentSnapshot
                    (when (.isPresent (.sandboxEnvironmentSnapshot arg))
                      (.get (.sandboxEnvironmentSnapshot arg))))
                (.isPresent (.sandboxEnvironmentTemplate arg))
                  (assoc :sandboxEnvironmentTemplate
                    (when (.isPresent (.sandboxEnvironmentTemplate arg))
                      (.get (.sandboxEnvironmentTemplate arg))))
                (.isPresent (.ttl arg))
                  (assoc :ttl (when (.isPresent (.ttl arg)) (.get (.ttl arg))))
                (.isPresent (.waitForCompletion arg))
                  (assoc :waitForCompletion
                    (when (.isPresent (.waitForCompletion arg))
                      (.get (.waitForCompletion arg)))))]
      (global/strict! :gcp.agentplatform.types/CreateAgentEngineSandboxConfig
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for creating a Sandbox.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/CreateAgentEngineSandboxConfig}
   [:description
    {:optional true,
     :doc
       "Setter for description.\n\ndescription: The description of the sandbox."}
    [:string {:min 1, :gen/max 1}]]
   [:displayName
    {:optional true,
     :doc
       "Setter for displayName.\n\ndisplayName: The display name of the sandbox."}
    [:string {:min 1, :gen/max 1}]]
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:owner
    {:optional true,
     :doc
       "Setter for owner.\n\nowner: Owner information for this sandbox environment. A sandbox can only be restored from\na snapshot belonging to the same owner."}
    [:string {:min 1, :gen/max 1}]]
   [:sandboxEnvironmentSnapshot
    {:optional true,
     :doc
       "Setter for sandboxEnvironmentSnapshot.\n\nsandboxEnvironmentSnapshot: The name of the sandbox environment snapshot to restore the\nsandbox from. The sandbox environment snapshot should be in the format:\nprojects/{project}/locations/{location}/agentEngines/{agent_engine}/sandboxEnvironmentSnapshots/{sandbox_environment_snapshot}"}
    [:string {:min 1, :gen/max 1}]]
   [:sandboxEnvironmentTemplate
    {:optional true,
     :doc
       "Setter for sandboxEnvironmentTemplate.\n\nsandboxEnvironmentTemplate: The name of the sandbox environment template to create the\nsandbox from. The sandbox environment template should be in the format:\nprojects/{project}/locations/{location}/agentEngines/{agent_engine}/sandboxEnvironmentTemplates/{sandbox_environment_template}"}
    [:string {:min 1, :gen/max 1}]]
   [:ttl
    {:optional true,
     :doc
       "Setter for ttl.\n\nttl: The TTL for this resource. The expiration time is computed: now + TTL."}
    :Duration]
   [:waitForCompletion
    {:optional true,
     :doc
       "Setter for waitForCompletion.\n\nwaitForCompletion: Waits for the operation to complete before returning."}
    :boolean]])

(global/include-registry!
  "gcp.agentplatform.types.CreateAgentEngineSandboxConfig"
  {:gcp.agentplatform.types/CreateAgentEngineSandboxConfig schema})