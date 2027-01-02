;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.SandboxEnvironment
  {:doc "A sandbox environment."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.SandboxEnvironment"
   :gcp.dev/certification
     {:base-seed 1798888672575
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888672575 :standard 1798888672576 :stress 1798888672577}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:52.607143550Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get instance? let some? when])
  (:require [gcp.agentplatform.types.SandboxEnvironmentConnectionInfo :as
             SandboxEnvironmentConnectionInfo]
            [gcp.agentplatform.types.SandboxEnvironmentSpec :as
             SandboxEnvironmentSpec]
            [gcp.agentplatform.types.SandboxState :as SandboxState]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types SandboxEnvironment
            SandboxEnvironment$Builder]))

(declare from-edn to-edn)

(defn ^SandboxEnvironment from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/SandboxEnvironment arg :from-edn)
  (let [builder (SandboxEnvironment/builder)]
    (when (some? (get arg :connectionInfo))
      (.connectionInfo builder
                       (SandboxEnvironmentConnectionInfo/from-edn
                         (get arg :connectionInfo))))
    (when (some? (get arg :createTime))
      (.createTime builder
                   (if (instance? java.time.Instant (get arg :createTime))
                     (get arg :createTime)
                     (.toInstant (get arg :createTime)))))
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :expireTime))
      (.expireTime builder
                   (if (instance? java.time.Instant (get arg :expireTime))
                     (get arg :expireTime)
                     (.toInstant (get arg :expireTime)))))
    (when (some? (get arg :latestSandboxEnvironmentSnapshot))
      (.latestSandboxEnvironmentSnapshot
        builder
        (get arg :latestSandboxEnvironmentSnapshot)))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :owner)) (.owner builder (get arg :owner)))
    (when (some? (get arg :sandboxEnvironmentSnapshot))
      (.sandboxEnvironmentSnapshot builder
                                   (get arg :sandboxEnvironmentSnapshot)))
    (when (some? (get arg :sandboxEnvironmentTemplate))
      (.sandboxEnvironmentTemplate builder
                                   (get arg :sandboxEnvironmentTemplate)))
    (when (some? (get arg :spec))
      (.spec builder (SandboxEnvironmentSpec/from-edn (get arg :spec))))
    (when (some? (get arg :state))
      (.state builder (SandboxState/from-edn (get arg :state))))
    (when (some? (get arg :ttl)) (.ttl builder (get arg :ttl)))
    (when (some? (get arg :updateTime))
      (.updateTime builder
                   (if (instance? java.time.Instant (get arg :updateTime))
                     (get arg :updateTime)
                     (.toInstant (get arg :updateTime)))))
    (.build builder)))

(defn to-edn
  [^SandboxEnvironment arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.connectionInfo arg))
                  (assoc :connectionInfo
                    (when (.isPresent (.connectionInfo arg))
                      (SandboxEnvironmentConnectionInfo/to-edn
                        (.get (.connectionInfo arg)))))
                (.isPresent (.createTime arg)) (assoc :createTime
                                                 (when (.isPresent (.createTime
                                                                     arg))
                                                   (.get (.createTime arg))))
                (.isPresent (.displayName arg)) (assoc :displayName
                                                  (when (.isPresent
                                                          (.displayName arg))
                                                    (.get (.displayName arg))))
                (.isPresent (.expireTime arg)) (assoc :expireTime
                                                 (when (.isPresent (.expireTime
                                                                     arg))
                                                   (.get (.expireTime arg))))
                (.isPresent (.latestSandboxEnvironmentSnapshot arg))
                  (assoc :latestSandboxEnvironmentSnapshot
                    (when (.isPresent (.latestSandboxEnvironmentSnapshot arg))
                      (.get (.latestSandboxEnvironmentSnapshot arg))))
                (.isPresent (.name arg)) (assoc :name
                                           (when (.isPresent (.name arg))
                                             (.get (.name arg))))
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
                (.isPresent (.spec arg)) (assoc :spec
                                           (when (.isPresent (.spec arg))
                                             (SandboxEnvironmentSpec/to-edn
                                               (.get (.spec arg)))))
                (.isPresent (.state arg)) (assoc :state
                                            (when (.isPresent (.state arg))
                                              (SandboxState/to-edn
                                                (.get (.state arg)))))
                (.isPresent (.ttl arg))
                  (assoc :ttl (when (.isPresent (.ttl arg)) (.get (.ttl arg))))
                (.isPresent (.updateTime arg)) (assoc :updateTime
                                                 (when (.isPresent (.updateTime
                                                                     arg))
                                                   (.get (.updateTime arg)))))]
      (global/strict! :gcp.agentplatform.types/SandboxEnvironment res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "A sandbox environment.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/SandboxEnvironment}
   [:connectionInfo
    {:optional true,
     :doc
       "Setter for connectionInfo.\n\nconnectionInfo: Output only. The connection information of the SandboxEnvironment."}
    :gcp.agentplatform.types/SandboxEnvironmentConnectionInfo]
   [:createTime
    {:optional true,
     :doc
       "Setter for createTime.\n\ncreateTime: Output only. The timestamp when this SandboxEnvironment was created."}
    :inst]
   [:displayName
    {:optional true,
     :doc
       "Setter for displayName.\n\ndisplayName: Required. The display name of the SandboxEnvironment."}
    [:string {:min 1, :gen/max 1}]]
   [:expireTime
    {:optional true,
     :doc
       "Setter for expireTime.\n\nexpireTime: Optional. Timestamp in UTC of when this SandboxEnvironment is considered\nexpired. This is *always* provided on output, regardless of what `expiration` was sent on\ninput."}
    :inst]
   [:latestSandboxEnvironmentSnapshot
    {:optional true,
     :doc
       "Setter for latestSandboxEnvironmentSnapshot.\n\nlatestSandboxEnvironmentSnapshot: Output only. The resource name of the latest snapshot\ntaken for this SandboxEnvironment."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "Setter for name.\n\nname: Identifier. The name of the SandboxEnvironment."}
    [:string {:min 1, :gen/max 1}]]
   [:owner
    {:optional true,
     :doc
       "Setter for owner.\n\nowner: Optional. Owner information for this sandbox environment. A Sandbox can only be\nrestored from a snapshot that belongs to the same owner. If not set, sandbox will be created\nas the default owner."}
    [:string {:min 1, :gen/max 1}]]
   [:sandboxEnvironmentSnapshot
    {:optional true,
     :doc
       "Setter for sandboxEnvironmentSnapshot.\n\nsandboxEnvironmentSnapshot: Optional. The resource name of the SandboxEnvironmentSnapshot\nto use for creating this SandboxEnvironment. Format:\n`projects/{project}/locations/{location}/reasoningEngines/{reasoning_engine}/sandboxEnvironmentSnapshots/{sandbox_environment_snapshot}`"}
    [:string {:min 1, :gen/max 1}]]
   [:sandboxEnvironmentTemplate
    {:optional true,
     :doc
       "Setter for sandboxEnvironmentTemplate.\n\nsandboxEnvironmentTemplate: Optional. The name of the SandboxEnvironmentTemplate specified\nin the parent Agent Engine resource that this SandboxEnvironment is created from."}
    [:string {:min 1, :gen/max 1}]]
   [:spec
    {:optional true,
     :doc
       "Setter for spec.\n\nspec: Optional. The configuration of the SandboxEnvironment."}
    :gcp.agentplatform.types/SandboxEnvironmentSpec]
   [:state
    {:optional true,
     :doc
       "Setter for state.\n\nstate: Output only. The runtime state of the SandboxEnvironment."}
    :gcp.agentplatform.types/SandboxState]
   [:ttl
    {:optional true,
     :doc
       "Setter for ttl.\n\nttl: Optional. Input only. The TTL for the sandbox environment. The expiration time is\ncomputed: now + TTL."}
    :Duration]
   [:updateTime
    {:optional true,
     :doc
       "Setter for updateTime.\n\nupdateTime: Output only. The timestamp when this SandboxEnvironment was most recently\nupdated."}
    :inst]])

(global/include-registry! "gcp.agentplatform.types.SandboxEnvironment"
                          {:gcp.agentplatform.types/SandboxEnvironment schema})