;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.AgentEngineSandboxSnapshotOperation
  {:doc "Operation that has an agent engine sandbox snapshot as a response."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.AgentEngineSandboxSnapshotOperation"
   :gcp.dev/certification
     {:base-seed 1798888672150
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888672150 :standard 1798888672151 :stress 1798888672152}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:52.184725125Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.agentplatform.types.SandboxEnvironmentSnapshot :as
             SandboxEnvironmentSnapshot]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            AgentEngineSandboxSnapshotOperation
            AgentEngineSandboxSnapshotOperation$Builder]))

(declare from-edn to-edn)

(defn ^AgentEngineSandboxSnapshotOperation from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/AgentEngineSandboxSnapshotOperation
                  arg
                  :from-edn)
  (let [builder (AgentEngineSandboxSnapshotOperation/builder)]
    (when (some? (get arg :done)) (.done builder (get arg :done)))
    (when (seq (get arg :error))
      (.error builder (global/stringify-keys (get arg :error))))
    (when (seq (get arg :metadata))
      (.metadata builder (global/stringify-keys (get arg :metadata))))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :response))
      (.response builder
                 (SandboxEnvironmentSnapshot/from-edn (get arg :response))))
    (.build builder)))

(defn to-edn
  [^AgentEngineSandboxSnapshotOperation arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.done arg))
                (assoc :done (when (.isPresent (.done arg)) (.get (.done arg))))
              (.isPresent (.error arg)) (assoc :error
                                          (when (.isPresent (.error arg))
                                            (global/keywordize-keys
                                              (.get (.error arg)))))
              (.isPresent (.metadata arg)) (assoc :metadata
                                             (when (.isPresent (.metadata arg))
                                               (global/keywordize-keys
                                                 (.get (.metadata arg)))))
              (.isPresent (.name arg))
                (assoc :name (when (.isPresent (.name arg)) (.get (.name arg))))
              (.isPresent (.response arg))
                (assoc :response
                  (when (.isPresent (.response arg))
                    (SandboxEnvironmentSnapshot/to-edn (.get (.response
                                                               arg))))))]
      (global/strict!
        :gcp.agentplatform.types/AgentEngineSandboxSnapshotOperation
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Operation that has an agent engine sandbox snapshot as a response.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/AgentEngineSandboxSnapshotOperation}
   [:done
    {:optional true,
     :doc
       "Setter for done.\n\ndone: If the value is `false`, it means the operation is still in progress. If `true`, the\noperation is completed, and either `error` or `response` is available."}
    :boolean]
   [:error
    {:optional true,
     :doc
       "Setter for error.\n\nerror: The error result of the operation in case of failure or cancellation."}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]
   [:metadata
    {:optional true,
     :doc
       "Setter for metadata.\n\nmetadata: Service-specific metadata associated with the operation. It typically contains\nprogress information and common metadata such as create time. Some services might not provide\nsuch metadata. Any method that returns a long-running operation should document the metadata\ntype, if any."}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]
   [:name
    {:optional true,
     :doc
       "Setter for name.\n\nname: The server-assigned name, which is only unique within the same service that\noriginally returns it. If you use the default HTTP mapping, the `name` should be a resource\nname ending with `operations/{unique_id}`."}
    [:string {:min 1, :gen/max 1}]]
   [:response
    {:optional true,
     :doc
       "Setter for response.\n\nresponse: The Agent Engine Sandbox Snapshot."}
    :gcp.agentplatform.types/SandboxEnvironmentSnapshot]])

(global/include-registry!
  "gcp.agentplatform.types.AgentEngineSandboxSnapshotOperation"
  {:gcp.agentplatform.types/AgentEngineSandboxSnapshotOperation schema})