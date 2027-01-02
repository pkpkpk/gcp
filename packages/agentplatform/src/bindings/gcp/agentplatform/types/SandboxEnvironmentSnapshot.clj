;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.SandboxEnvironmentSnapshot
  {:doc "A sandbox environment snapshot."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.SandboxEnvironmentSnapshot"
   :gcp.dev/certification
     {:base-seed 1798888671196
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888671196 :standard 1798888671197 :stress 1798888671198}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:51.224521118Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get instance? let long some? when])
  (:require [gcp.agentplatform.types.PostSnapshotAction :as PostSnapshotAction]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types SandboxEnvironmentSnapshot
            SandboxEnvironmentSnapshot$Builder]))

(declare from-edn to-edn)

(defn ^SandboxEnvironmentSnapshot from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/SandboxEnvironmentSnapshot
                  arg
                  :from-edn)
  (let [builder (SandboxEnvironmentSnapshot/builder)]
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
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :owner)) (.owner builder (get arg :owner)))
    (when (some? (get arg :parentSnapshot))
      (.parentSnapshot builder (get arg :parentSnapshot)))
    (when (some? (get arg :postSnapshotAction))
      (.postSnapshotAction builder
                           (PostSnapshotAction/from-edn
                             (get arg :postSnapshotAction))))
    (when (some? (get arg :sizeBytes))
      (.sizeBytes builder (long (get arg :sizeBytes))))
    (when (some? (get arg :sourceSandboxEnvironment))
      (.sourceSandboxEnvironment builder (get arg :sourceSandboxEnvironment)))
    (when (some? (get arg :ttl)) (.ttl builder (get arg :ttl)))
    (when (some? (get arg :updateTime))
      (.updateTime builder
                   (if (instance? java.time.Instant (get arg :updateTime))
                     (get arg :updateTime)
                     (.toInstant (get arg :updateTime)))))
    (when (some? (get arg :useGkeTd)) (.useGkeTd builder (get arg :useGkeTd)))
    (.build builder)))

(defn to-edn
  [^SandboxEnvironmentSnapshot arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.createTime arg)) (assoc :createTime
                                               (when (.isPresent (.createTime
                                                                   arg))
                                                 (.get (.createTime arg))))
              (.isPresent (.displayName arg)) (assoc :displayName
                                                (when (.isPresent (.displayName
                                                                    arg))
                                                  (.get (.displayName arg))))
              (.isPresent (.expireTime arg)) (assoc :expireTime
                                               (when (.isPresent (.expireTime
                                                                   arg))
                                                 (.get (.expireTime arg))))
              (.isPresent (.name arg))
                (assoc :name (when (.isPresent (.name arg)) (.get (.name arg))))
              (.isPresent (.owner arg)) (assoc :owner
                                          (when (.isPresent (.owner arg))
                                            (.get (.owner arg))))
              (.isPresent (.parentSnapshot arg))
                (assoc :parentSnapshot
                  (when (.isPresent (.parentSnapshot arg))
                    (.get (.parentSnapshot arg))))
              (.isPresent (.postSnapshotAction arg))
                (assoc :postSnapshotAction
                  (when (.isPresent (.postSnapshotAction arg))
                    (PostSnapshotAction/to-edn (.get (.postSnapshotAction
                                                       arg)))))
              (.isPresent (.sizeBytes arg))
                (assoc :sizeBytes
                  (when (.isPresent (.sizeBytes arg)) (.get (.sizeBytes arg))))
              (.isPresent (.sourceSandboxEnvironment arg))
                (assoc :sourceSandboxEnvironment
                  (when (.isPresent (.sourceSandboxEnvironment arg))
                    (.get (.sourceSandboxEnvironment arg))))
              (.isPresent (.ttl arg))
                (assoc :ttl (when (.isPresent (.ttl arg)) (.get (.ttl arg))))
              (.isPresent (.updateTime arg)) (assoc :updateTime
                                               (when (.isPresent (.updateTime
                                                                   arg))
                                                 (.get (.updateTime arg))))
              (.isPresent (.useGkeTd arg)) (assoc :useGkeTd
                                             (when (.isPresent (.useGkeTd arg))
                                               (.get (.useGkeTd arg)))))]
      (global/strict! :gcp.agentplatform.types/SandboxEnvironmentSnapshot
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "A sandbox environment snapshot.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/SandboxEnvironmentSnapshot}
   [:createTime
    {:optional true,
     :doc
       "Setter for createTime.\n\ncreateTime: Output only. The timestamp when this SandboxEnvironmentSnapshot was created."}
    :inst]
   [:displayName
    {:optional true,
     :doc
       "Setter for displayName.\n\ndisplayName: The display name of the sandbox environment snapshot."}
    [:string {:min 1, :gen/max 1}]]
   [:expireTime
    {:optional true,
     :doc
       "Setter for expireTime.\n\nexpireTime: Optional. Timestamp in UTC of when this SandboxEnvironmentSnapshot is\nconsidered expired. This is *always* provided on output, regardless of what `expiration` was\nsent on input."}
    :inst]
   [:name
    {:optional true,
     :doc
       "Setter for name.\n\nname: Identifier. The resource name of the SandboxEnvironmentSnapshot. Format:\n`projects/{project}/locations/{location}/reasoningEngines/{reasoning_engine}/sandboxEnvironmentSnapshots/{sandbox_environment_snapshot}`"}
    [:string {:min 1, :gen/max 1}]]
   [:owner
    {:optional true,
     :doc
       "Setter for owner.\n\nowner: Optional. Owner information for this sandbox snapshot. Different owners will have\nisolations on snapshot storage and identity. If not set, snapshot will be created as the\ndefault owner."}
    [:string {:min 1, :gen/max 1}]]
   [:parentSnapshot
    {:optional true,
     :doc
       "Setter for parentSnapshot.\n\nparentSnapshot: Output only. The resource name of the parent SandboxEnvironmentSnapshot.\nEmpty if this is a root Snapshot (the first snapshot from a newly created sandbox). Can be\nused to reconstruct the whole ancestry tree of snapshots."}
    [:string {:min 1, :gen/max 1}]]
   [:postSnapshotAction
    {:optional true,
     :doc
       "Setter for postSnapshotAction.\n\npostSnapshotAction: Optional. Input only. Action to take on the source SandboxEnvironment\nafter the snapshot is taken. This field is only used in\nCreateSandboxEnvironmentSnapshotRequest and it is not stored in the resource."}
    :gcp.agentplatform.types/PostSnapshotAction]
   [:sizeBytes
    {:optional true,
     :doc
       "Setter for sizeBytes.\n\nsizeBytes: Optional. Output only. Size of the snapshot data in bytes."}
    :i64]
   [:sourceSandboxEnvironment
    {:optional true,
     :doc
       "Setter for sourceSandboxEnvironment.\n\nsourceSandboxEnvironment: Required. The resource name of the source SandboxEnvironment\nthis snapshot was taken from."}
    [:string {:min 1, :gen/max 1}]]
   [:ttl
    {:optional true,
     :doc
       "Setter for ttl.\n\nttl: Optional. Input only. The TTL for the sandbox environment snapshot. The expiration\ntime is computed: now + TTL."}
    :Duration]
   [:updateTime
    {:optional true,
     :doc
       "Setter for updateTime.\n\nupdateTime: Output only. The timestamp when this SandboxEnvironment was most recently\nupdated."}
    :inst]
   [:useGkeTd
    {:optional true,
     :doc
       "Setter for useGkeTd.\n\nuseGkeTd: Output only. Whether the source SandboxEnvironment uses the GKE TD pool."}
    :boolean]])

(global/include-registry! "gcp.agentplatform.types.SandboxEnvironmentSnapshot"
                          {:gcp.agentplatform.types/SandboxEnvironmentSnapshot
                             schema})