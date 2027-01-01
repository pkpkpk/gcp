;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.Rotation
  {:doc
     "<pre>\nThe rotation time and period for a\n[Secret][google.cloud.secretmanager.v1.Secret]. At next_rotation_time, Secret\nManager will send a Pub/Sub notification to the topics configured on the\nSecret. [Secret.topics][google.cloud.secretmanager.v1.Secret.topics] must be\nset to configure rotation.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.Rotation}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.Rotation"
   :gcp.dev/certification
     {:base-seed 1798637265840
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637265840 :standard 1798637265841 :stress 1798637265842}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:45.850761435Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.foreign.com.google.rpc :as rpc]
            [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 Rotation Rotation$Builder
            Rotation$ManagedRotationStatus
            Rotation$ManagedRotationStatus$Builder
            Rotation$ManagedRotationStatus$State]
           [com.google.protobuf Duration Timestamp]
           [com.google.rpc Status]))

(declare from-edn
         to-edn
         ManagedRotationStatus$State-from-edn
         ManagedRotationStatus$State-to-edn
         ManagedRotationStatus-from-edn
         ManagedRotationStatus-to-edn)

(def ManagedRotationStatus$State-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThis defines the various states in which the managed rotation can be.\n</pre>\n\nProtobuf enum {@code google.cloud.secretmanager.v1.Rotation.ManagedRotationStatus.State}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.secretmanager.v1/Rotation.ManagedRotationStatus.State}
   "STATE_UNSPECIFIED" "ACTIVE" "INACTIVE"])

(defn ^Rotation$ManagedRotationStatus ManagedRotationStatus-from-edn
  [arg]
  (let [builder (Rotation$ManagedRotationStatus/newBuilder)]
    (when (some? (get arg :error))
      (.setError builder (rpc/Status-from-edn (get arg :error))))
    (when (some? (get arg :state))
      (.setState builder
                 (Rotation$ManagedRotationStatus$State/valueOf (get arg
                                                                    :state))))
    (.build builder)))

(defn ManagedRotationStatus-to-edn
  [^Rotation$ManagedRotationStatus arg]
  (when arg
    (cond-> {}
      (.hasError arg) (assoc :error (rpc/Status-to-edn (.getError arg)))
      (.getState arg) (assoc :state (.name (.getState arg))))))

(def ManagedRotationStatus-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents the status of a managed rotation.\n\nThis is applicable only to Typed Secrets. It indicates whether the\nrotation is active and any errors that may have occurred during the\nasynchronous managed rotation.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.Rotation.ManagedRotationStatus}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.secretmanager.v1/Rotation.ManagedRotationStatus}
   [:error
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Displays customer-facing issues that occurred during an\nasynchronous managed rotation. For example, if there are some permission\nerrors.\n</pre>\n\n<code>.google.rpc.Status error = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The error."}
    :gcp.foreign.com.google.rpc/Status]
   [:state
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Indicates whether the Managed Rotation is active or not.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.Rotation.ManagedRotationStatus.State state = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The state."}
    [:enum {:closed true} "STATE_UNSPECIFIED" "ACTIVE" "INACTIVE"]]])

(defn ^Rotation from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/Rotation arg :from-edn)
  (let [builder (Rotation/newBuilder)]
    (when (some? (get arg :managedRotationStatus))
      (.setManagedRotationStatus builder
                                 (ManagedRotationStatus-from-edn
                                   (get arg :managedRotationStatus))))
    (when (some? (get arg :nextRotationTime))
      (.setNextRotationTime builder
                            (protobuf/Timestamp-from-edn
                              (get arg :nextRotationTime))))
    (when (some? (get arg :rotationPeriod))
      (.setRotationPeriod builder
                          (protobuf/Duration-from-edn (get arg
                                                           :rotationPeriod))))
    (.build builder)))

(defn to-edn
  [^Rotation arg]
  (when arg
    (let [res (cond-> {}
                (.hasManagedRotationStatus arg) (assoc :managedRotationStatus
                                                  (ManagedRotationStatus-to-edn
                                                    (.getManagedRotationStatus
                                                      arg)))
                (.hasNextRotationTime arg) (assoc :nextRotationTime
                                             (protobuf/Timestamp-to-edn
                                               (.getNextRotationTime arg)))
                (.hasRotationPeriod arg) (assoc :rotationPeriod
                                           (protobuf/Duration-to-edn
                                             (.getRotationPeriod arg))))]
      (global/strict! :gcp.secretmanager.v1/Rotation res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe rotation time and period for a\n[Secret][google.cloud.secretmanager.v1.Secret]. At next_rotation_time, Secret\nManager will send a Pub/Sub notification to the topics configured on the\nSecret. [Secret.topics][google.cloud.secretmanager.v1.Secret.topics] must be\nset to configure rotation.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.Rotation}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/Rotation}
   [:managedRotationStatus
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The current status of the managed rotation.\nThis field is only applicable to Typed Secrets.\nThis field is set by the service and cannot be set by the user.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.Rotation.ManagedRotationStatus managed_rotation_status = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The managedRotationStatus."}
    [:ref :gcp.secretmanager.v1/Rotation.ManagedRotationStatus]]
   [:nextRotationTime
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Timestamp in UTC at which the\n[Secret][google.cloud.secretmanager.v1.Secret] is scheduled to rotate.\nCannot be set to less than 300s (5 min) in the future and at most\n3153600000s (100 years).\n\n[next_rotation_time][google.cloud.secretmanager.v1.Rotation.next_rotation_time]\nMUST  be set if\n[rotation_period][google.cloud.secretmanager.v1.Rotation.rotation_period]\nis set.\n</pre>\n\n<code>\n.google.protobuf.Timestamp next_rotation_time = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The nextRotationTime.",
     :setter-doc
       "<pre>\nOptional. Timestamp in UTC at which the\n[Secret][google.cloud.secretmanager.v1.Secret] is scheduled to rotate.\nCannot be set to less than 300s (5 min) in the future and at most\n3153600000s (100 years).\n\n[next_rotation_time][google.cloud.secretmanager.v1.Rotation.next_rotation_time]\nMUST  be set if\n[rotation_period][google.cloud.secretmanager.v1.Rotation.rotation_period]\nis set.\n</pre>\n\n<code>\n.google.protobuf.Timestamp next_rotation_time = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:rotationPeriod
    {:optional true,
     :getter-doc
       "<pre>\nInput only. The Duration between rotation notifications. Must be in seconds\nand at least 3600s (1h) and at most 3153600000s (100 years).\n\nIf\n[rotation_period][google.cloud.secretmanager.v1.Rotation.rotation_period]\nis set,\n[next_rotation_time][google.cloud.secretmanager.v1.Rotation.next_rotation_time]\nmust be set.\n[next_rotation_time][google.cloud.secretmanager.v1.Rotation.next_rotation_time]\nwill be advanced by this period when the service automatically sends\nrotation notifications.\n</pre>\n\n<code>\n.google.protobuf.Duration rotation_period = 2 [(.google.api.field_behavior) = INPUT_ONLY];\n</code>\n\n@return The rotationPeriod.",
     :setter-doc
       "<pre>\nInput only. The Duration between rotation notifications. Must be in seconds\nand at least 3600s (1h) and at most 3153600000s (100 years).\n\nIf\n[rotation_period][google.cloud.secretmanager.v1.Rotation.rotation_period]\nis set,\n[next_rotation_time][google.cloud.secretmanager.v1.Rotation.next_rotation_time]\nmust be set.\n[next_rotation_time][google.cloud.secretmanager.v1.Rotation.next_rotation_time]\nwill be advanced by this period when the service automatically sends\nrotation notifications.\n</pre>\n\n<code>\n.google.protobuf.Duration rotation_period = 2 [(.google.api.field_behavior) = INPUT_ONLY];\n</code>"}
    :gcp.foreign.com.google.protobuf/Duration]])

(global/include-registry!
  "gcp.secretmanager.v1.Rotation"
  {:gcp.secretmanager.v1/Rotation schema,
   :gcp.secretmanager.v1/Rotation.ManagedRotationStatus
     ManagedRotationStatus-schema,
   :gcp.secretmanager.v1/Rotation.ManagedRotationStatus.State
     ManagedRotationStatus$State-schema})