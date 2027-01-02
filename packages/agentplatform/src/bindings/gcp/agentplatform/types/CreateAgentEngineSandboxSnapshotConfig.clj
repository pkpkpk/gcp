;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.CreateAgentEngineSandboxSnapshotConfig
  {:doc "Config for creating a Sandbox Environment Snapshot."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.CreateAgentEngineSandboxSnapshotConfig"
   :gcp.dev/certification
     {:base-seed 1798888673277
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888673277 :standard 1798888673278 :stress 1798888673279}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:53.304192866Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            CreateAgentEngineSandboxSnapshotConfig
            CreateAgentEngineSandboxSnapshotConfig$Builder]))

(declare from-edn to-edn)

(defn ^CreateAgentEngineSandboxSnapshotConfig from-edn
  [arg]
  (global/strict!
    :gcp.agentplatform.types/CreateAgentEngineSandboxSnapshotConfig
    arg
    :from-edn)
  (let [builder (CreateAgentEngineSandboxSnapshotConfig/builder)]
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :owner)) (.owner builder (get arg :owner)))
    (when (some? (get arg :ttl)) (.ttl builder (get arg :ttl)))
    (when (some? (get arg :waitForCompletion))
      (.waitForCompletion builder (get arg :waitForCompletion)))
    (.build builder)))

(defn to-edn
  [^CreateAgentEngineSandboxSnapshotConfig arg]
  (when arg
    (let [res (cond-> {}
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
                (.isPresent (.ttl arg))
                  (assoc :ttl (when (.isPresent (.ttl arg)) (.get (.ttl arg))))
                (.isPresent (.waitForCompletion arg))
                  (assoc :waitForCompletion
                    (when (.isPresent (.waitForCompletion arg))
                      (.get (.waitForCompletion arg)))))]
      (global/strict!
        :gcp.agentplatform.types/CreateAgentEngineSandboxSnapshotConfig
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for creating a Sandbox Environment Snapshot.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/CreateAgentEngineSandboxSnapshotConfig}
   [:displayName
    {:optional true,
     :doc
       "Setter for displayName.\n\ndisplayName: The display name of the sandbox snapshot."}
    [:string {:min 1, :gen/max 1}]]
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:owner
    {:optional true,
     :doc "Setter for owner.\n\nowner: The owner of the sandbox snapshot."}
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
  "gcp.agentplatform.types.CreateAgentEngineSandboxSnapshotConfig"
  {:gcp.agentplatform.types/CreateAgentEngineSandboxSnapshotConfig schema})