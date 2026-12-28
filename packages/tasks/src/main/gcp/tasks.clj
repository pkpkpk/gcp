;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks
  {:gcp.dev/facade-hash "15dfdccf-25db-5a7d-a177-465966a0aa98"}
  (:require
   [gcp.tasks.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.tasks."
  ([] (discovery/discover 'gcp.tasks))
  ([action & args] (apply discovery/discover 'gcp.tasks action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.tasks."
  []
  (manifest/build-info 'gcp.tasks))

#!----------------------------------------------------------------------------------------------------------------------
#! CMEK

(defn get-cmek-config
  "Gets the Customer Managed Encryption Key (CMEK) configuration for a Cloud Tasks location.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.tasks/get-cmek-config \"projects/my-project/locations/us-central1/CmekConfig\")
  (gcp.tasks/get-cmek-config {:name \"projects/my-project/locations/us-central1/CmekConfig\"})

Arities:
  1 arg:
    (gcp.tasks/get-cmek-config <cmd>)
    (gcp.tasks/get-cmek-config <request>)
    (gcp.tasks/get-cmek-config <name>)
  2 args:
    (gcp.tasks/get-cmek-config <client> <request>)
    (gcp.tasks/get-cmek-config <client> <name>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/GetCmekConfig — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/GetCmekConfig} (opt), :request :gcp.tasks.v2/GetCmekConfigRequest (req)}
  <name>    :string
  <request> :gcp.tasks.v2/GetCmekConfigRequest — Request message for [GetCmekConfig][google.cloud.tasks.v2.CloudTasks.GetCmekConfig].

Returns:
  :gcp.tasks.v2/CmekConfig.

Examples:
  ;; Fetch CMEK config by resource name string
  (gcp.tasks/get-cmek-config \"projects/my-project/locations/us-central1/CmekConfig\")
  ;; Fetch CMEK config using a request map
  (gcp.tasks/get-cmek-config {:name \"projects/my-project/locations/us-central1/CmekConfig\"})

See Also:
  Validate:     (gcp.tasks/discover :validate 'get-cmek-config [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.tasks.core/GetCmekConfig {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/CmekConfig {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/GetCmekConfigRequest {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/GetCmekConfig)
                (gcp.global/explain :gcp.tasks.core/GetCmekConfig <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/GetCmekConfig}
  ([cmd]
   (g/check-return! (:returns core/GetCmekConfig-command)
                    (core/execute! (core/->GetCmekConfig [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetCmekConfig-command)
                    (core/execute! (core/->GetCmekConfig [client request])))))

(defn update-cmek-config
  "Creates or updates the Customer Managed Encryption Key (CMEK) configuration for a Cloud Tasks location.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.tasks/update-cmek-config {:cmekConfig {:name \"projects/my-project/locations/us-central1/cmekConfig\" :kmsKey \"projects/my-project/locations/us-central1/keyRings/my-ring/cryptoKeys/my-key\"}})
  (gcp.tasks/update-cmek-config {:endpoint \"cloudtasks.googleapis.com:443\"} {:cmekConfig {:name \"projects/my-project/locations/us-central1/cmekConfig\" :kmsKey \"projects/my-project/locations/us-central1/keyRings/my-ring/cryptoKeys/my-key\"} :updateMask [\"kmsKey\"]})

Pitfalls:
  - Setting :kmsKey to an empty string in :cmekConfig turns off CMEK encryption for the region.
  - :updateMask must be a vector of field path strings (e.g. [\"kmsKey\"]), not a map with a :paths key.

Arities:
  1 arg:
    (gcp.tasks/update-cmek-config <cmd>)
    (gcp.tasks/update-cmek-config <request>)
  2 args:
    (gcp.tasks/update-cmek-config <client> <request>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/UpdateCmekConfig — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/UpdateCmekConfig} (opt), :request :gcp.tasks.v2/UpdateCmekConfigRequest (req)}
  <request> :gcp.tasks.v2/UpdateCmekConfigRequest — Request message for [UpdateCmekConfig][google.cloud.tasks.v2.CloudTasks.UpdateCmekConfig].

Returns:
  :gcp.tasks.v2/CmekConfig.

Examples:
  ;; Update the CMEK config for a Cloud Tasks location
  (gcp.tasks/update-cmek-config
    {:cmekConfig {:name \"projects/my-project/locations/us-central1/cmekConfig\"
                  :kmsKey \"projects/my-project/locations/us-central1/keyRings/my-ring/cryptoKeys/my-key\"}
     :updateMask [\"kmsKey\"]})
  ;; Update CMEK config using a command map with explicit client settings
  (gcp.tasks/update-cmek-config
    {:client {:endpoint \"cloudtasks.googleapis.com:443\"}
     :request {:cmekConfig {:name \"projects/my-project/locations/us-central1/cmekConfig\"
                            :kmsKey \"projects/my-project/locations/us-central1/keyRings/my-ring/cryptoKeys/my-key\"}}})

See Also:
  Validate:     (gcp.tasks/discover :validate 'update-cmek-config [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.tasks.core/UpdateCmekConfig {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/CmekConfig {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/UpdateCmekConfigRequest {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/UpdateCmekConfig)
                (gcp.global/explain :gcp.tasks.core/UpdateCmekConfig <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/UpdateCmekConfig}
  ([cmd]
   (g/check-return! (:returns core/UpdateCmekConfig-command)
                    (core/execute! (core/->UpdateCmekConfig [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateCmekConfig-command)
                    (core/execute! (core/->UpdateCmekConfig [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! IAM

(defn get-iam-policy
  "Gets the access control policy for a Cloud Tasks Queue or resource.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.tasks/get-iam-policy \"projects/my-project/locations/us-central1/queues/my-queue\")
  (gcp.tasks/get-iam-policy {:resource \"projects/my-project/locations/us-central1/queues/my-queue\"})

Pitfalls:
  - Requires `cloudtasks.queues.getIamPolicy` IAM permission on the resource.
  - Returns an empty policy map if the resource exists but has no policy set.

Arities:
  1 arg:
    (gcp.tasks/get-iam-policy <cmd>)
    (gcp.tasks/get-iam-policy <request>)
    (gcp.tasks/get-iam-policy <resource>)
  2 args:
    (gcp.tasks/get-iam-policy <client> <request>)
    (gcp.tasks/get-iam-policy <client> <resource>)

Parameters:
  <client>   :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>      :gcp.tasks.core/GetIamPolicy — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/GetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest (req)}
  <request>  :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest
  <resource> :string

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Get IAM policy using a queue resource string
  (gcp.tasks/get-iam-policy \"projects/my-project/locations/us-central1/queues/my-queue\")
  ;; Get IAM policy using a default client and request map
  (gcp.tasks/get-iam-policy nil {:resource \"projects/my-project/locations/us-central1/queues/my-queue\"})

See Also:
  Validate:     (gcp.tasks/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest {:depth 2})
                (gcp.tasks/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/GetIamPolicy {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/GetIamPolicy)
                (gcp.global/explain :gcp.tasks.core/GetIamPolicy <args>)
  Docs:         https://cloud.google.com/iam
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/GetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [client request])))))

(defn set-iam-policy
  "Sets the IAM access control policy for a Cloud Tasks queue, replacing any existing policy.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.tasks/set-iam-policy {:request {:resource \"projects/my-project/locations/us-central1/queues/my-queue\" :policy {:bindings [{:role \"roles/cloudtasks.viewer\" :members [\"user:alice@example.com\"]}] :etag (com.google.protobuf.ByteString/copyFromUtf8 \"\") :version 1}}})
  (gcp.tasks/set-iam-policy nil {:resource \"projects/my-project/locations/us-central1/queues/my-queue\" :policy {:bindings [{:role \"roles/cloudtasks.viewer\" :members [\"user:alice@example.com\"]}] :etag (com.google.protobuf.ByteString/copyFromUtf8 \"\") :version 1}})

Pitfalls:
  - Replaces any existing policy on the resource completely; perform a get-iam-policy first to avoid accidentally overwriting bindings.
  - Requires the cloudtasks.queues.setIamPolicy IAM permission on the target resource.

Arities:
  1 arg:
    (gcp.tasks/set-iam-policy <cmd>)
    (gcp.tasks/set-iam-policy <request>)
  2 args:
    (gcp.tasks/set-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/SetIamPolicy — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/SetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Set IAM access policy for a Cloud Tasks queue
  (gcp.tasks/set-iam-policy
    {:request {:resource \"projects/my-project/locations/us-central1/queues/my-queue\"
               :policy {:bindings [{:role \"roles/cloudtasks.viewer\"
                                    :members [\"user:alice@example.com\"]}]
                        :etag (com.google.protobuf.ByteString/copyFromUtf8 \"\")
                        :version 1}}})

See Also:
  Validate:     (gcp.tasks/discover :validate 'set-iam-policy [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.tasks/discover :schema :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/SetIamPolicy {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/SetIamPolicy)
                (gcp.global/explain :gcp.tasks.core/SetIamPolicy <args>)
  Docs:         https://cloud.google.com/iam
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/SetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [client request])))))

(defn test-iam-permissions
  "Returns permissions that a caller has on a Cloud Tasks resource (such as a queue). Returns an empty set of permissions if the resource does not exist.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.tasks/test-iam-permissions {:permissions [\"cloudtasks.queues.get\"] :resource \"projects/my-project/locations/us-central1/queues/my-queue\"})
  (gcp.tasks/test-iam-permissions nil {:permissions [\"cloudtasks.queues.get\"] :resource \"projects/my-project/locations/us-central1/queues/my-queue\"})

Pitfalls:
  - Designed for building permission-aware UIs, not authorization checking; may fail open without warning.
  - If the target resource does not exist, this returns an empty set of permissions rather than throwing a NOT_FOUND error.

Arities:
  1 arg:
    (gcp.tasks/test-iam-permissions <cmd>)
    (gcp.tasks/test-iam-permissions <request>)
  2 args:
    (gcp.tasks/test-iam-permissions <client> <request>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/TestIamPermissions — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/TestIamPermissions} (opt), :request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest

Returns:
  :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse.

Examples:
  ;; Test permissions on a Cloud Tasks Queue
  (gcp.tasks/test-iam-permissions
    {:permissions [\"cloudtasks.queues.get\" \"cloudtasks.queues.update\"]
     :resource \"projects/my-project/locations/us-central1/queues/my-queue\"})

See Also:
  Validate:     (gcp.tasks/discover :validate 'test-iam-permissions [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest {:depth 2})
                (gcp.tasks/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/TestIamPermissions {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/TestIamPermissions)
                (gcp.global/explain :gcp.tasks.core/TestIamPermissions <args>)
  Docs:         https://cloud.google.com/iam/docs/overview#permissions
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/TestIamPermissions}
  ([cmd]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [cmd]))))
  ([client request]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! LOCATIONS

(defn get-location
  "Gets information about a Cloud Tasks location.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.tasks/get-location \"projects/my-project/locations/us-central1\")
  (gcp.tasks/get-location nil {:name \"projects/my-project/locations/us-central1\"})

Pitfalls:
  - Location resource names must follow the format `projects/<project-id>/locations/<location-id>`.
  - Throws an exception if the specified location is not found or access is denied.

Arities:
  1 arg:
    (gcp.tasks/get-location <cmd>)
    (gcp.tasks/get-location <request>)
    (gcp.tasks/get-location <name>)
  2 args:
    (gcp.tasks/get-location <client> <request>)
    (gcp.tasks/get-location <client> <name>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/GetLocation — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/GetLocation} (opt), :request :gcp.foreign.com.google.cloud.location/GetLocationRequest (req)}
  <name>    :string
  <request> :gcp.foreign.com.google.cloud.location/GetLocationRequest

Returns:
  :gcp.foreign.com.google.cloud.location/Location.

Examples:
  ;; Get location details by location resource name
  (gcp.tasks/get-location \"projects/my-project/locations/us-central1\")
  ;; Get location details using explicit GetLocationRequest map and default client
  (gcp.tasks/get-location nil {:name \"projects/my-project/locations/us-central1\"})

See Also:
  Validate:     (gcp.tasks/discover :validate 'get-location [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.foreign.com.google.cloud.location/GetLocationRequest {:depth 2})
                (gcp.tasks/discover :schema :gcp.foreign.com.google.cloud.location/Location {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/GetLocation {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/GetLocation)
                (gcp.global/explain :gcp.tasks.core/GetLocation <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/GetLocation}
  ([cmd]
   (g/check-return! (:returns core/GetLocation-command)
                    (core/execute! (core/->GetLocation [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetLocation-command)
                    (core/execute! (core/->GetLocation [client request])))))

(defn list-locations
  "Lists information about the supported locations for Cloud Tasks in a project or globally.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.tasks/list-locations {:name \"projects/my-project\" :filter \"\" :pageSize 10 :pageToken \"\"})
  (gcp.tasks/list-locations nil {:name \"projects/my-project\" :filter \"\" :pageSize 10 :pageToken \"\"})

Pitfalls:
  - All request schema fields (:name, :filter, :pageSize, :pageToken) are required; pass empty strings or 0 if not filtering or paginating.

Arities:
  1 arg:
    (gcp.tasks/list-locations <cmd>)
    (gcp.tasks/list-locations <request>)
  2 args:
    (gcp.tasks/list-locations <client> <request>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/ListLocations — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/ListLocations} (opt), :request :gcp.foreign.com.google.cloud.location/ListLocationsRequest (req)}
  <request> :gcp.foreign.com.google.cloud.location/ListLocationsRequest

Returns:
  lazy-seq of :gcp.foreign.com.google.cloud.location/Location.

Examples:
  ;; List available Cloud Tasks locations for a project
  (gcp.tasks/list-locations {:name \"projects/my-project\" :filter \"\" :pageSize 10 :pageToken \"\"})

See Also:
  Validate:     (gcp.tasks/discover :validate 'list-locations [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.foreign.com.google.cloud.location/ListLocationsRequest {:depth 2})
                (gcp.tasks/discover :schema :gcp.foreign.com.google.cloud.location/Location {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/ListLocations {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/ListLocations)
                (gcp.global/explain :gcp.tasks.core/ListLocations <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/ListLocations}
  ([cmd]
   (g/check-return! (:returns core/ListLocations-command)
                    (core/execute! (core/->ListLocations [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListLocations-command)
                    (core/execute! (core/->ListLocations [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! QUEUES

(defn create-queue
  "Creates a Cloud Tasks queue in the specified location. Tasks placed in created queues live for a maximum of 31 days before deletion.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.tasks/create-queue {:parent \"projects/my-project/locations/us-central1\" :queue {:name \"projects/my-project/locations/us-central1/queues/my-queue\"}})
  (gcp.tasks/create-queue nil {:parent \"projects/my-project/locations/us-central1\" :queue {:name \"projects/my-project/locations/us-central1/queues/my-queue\"}})

Pitfalls:
  - Tasks in created queues have a 31-day maximum TTL and will be automatically deleted after 31 days regardless of dispatch status.
  - Using this method may conflict with or cause side effects if queue.yaml or queue.xml files are used for queue management.

Arities:
  1 arg:
    (gcp.tasks/create-queue <cmd>)
    (gcp.tasks/create-queue <request>)
  2 args:
    (gcp.tasks/create-queue <client> <request>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/CreateQueue — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/CreateQueue} (opt), :request :gcp.tasks.v2/CreateQueueRequest (req)}
  <request> :gcp.tasks.v2/CreateQueueRequest — Request message for [CreateQueue][google.cloud.tasks.v2.CloudTasks.CreateQueue].

Returns:
  :gcp.tasks.v2/Queue.

Examples:
  ;; Create a queue with parent location and queue definition
  (gcp.tasks/create-queue {:parent \"projects/my-project/locations/us-central1\" :queue {:name \"projects/my-project/locations/us-central1/queues/my-queue\"}})
  ;; Create a queue passing explicit client (or nil for default) and request map
  (gcp.tasks/create-queue nil {:parent \"projects/my-project/locations/us-central1\" :queue {:name \"projects/my-project/locations/us-central1/queues/my-queue\"}})
  ;; Create a queue using a command map
  (gcp.tasks/create-queue {:request {:parent \"projects/my-project/locations/us-central1\" :queue {:name \"projects/my-project/locations/us-central1/queues/my-queue\"}}})

See Also:
  Validate:     (gcp.tasks/discover :validate 'create-queue [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.tasks.core/CreateQueue {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/CreateQueueRequest {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/Queue {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/CreateQueue)
                (gcp.global/explain :gcp.tasks.core/CreateQueue <args>)
  Docs:         https://cloud.google.com/tasks/docs/queue-yaml
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/CreateQueue}
  ([cmd]
   (g/check-return! (:returns core/CreateQueue-command)
                    (core/execute! (core/->CreateQueue [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateQueue-command)
                    (core/execute! (core/->CreateQueue [client request])))))

(defn delete-queue
  "Deletes a queue, even if it contains tasks.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.tasks/delete-queue \"projects/my-project/locations/my-location/queues/my-queue\")
  (gcp.tasks/delete-queue nil \"projects/my-project/locations/my-location/queues/my-queue\")

Pitfalls:
  - Using this method may have unintended side effects if you manage queues via App Engine queue.yaml/queue.xml.
  - Deleted queue names may enter a tombstone window of up to 3 days, preventing immediate recreation with the same name.

Arities:
  1 arg:
    (gcp.tasks/delete-queue <cmd>)
    (gcp.tasks/delete-queue <request>)
    (gcp.tasks/delete-queue <name>)
  2 args:
    (gcp.tasks/delete-queue <client> <request>)
    (gcp.tasks/delete-queue <client> <name>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/DeleteQueue — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/DeleteQueue} (opt), :request :gcp.tasks.v2/DeleteQueueRequest (req)}
  <name>    :string
  <request> :gcp.tasks.v2/DeleteQueueRequest — Request message for [DeleteQueue][google.cloud.tasks.v2.CloudTasks.DeleteQueue].

Returns:
  nil.

Examples:
  ;; Delete a queue by its resource name string
  (gcp.tasks/delete-queue \"projects/my-project/locations/my-location/queues/my-queue\")
  (gcp.tasks/delete-queue {:request {:name \"projects/my-project/locations/my-location/queues/my-queue\"}})

See Also:
  Validate:     (gcp.tasks/discover :validate 'delete-queue [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.tasks.core/DeleteQueue {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/DeleteQueueRequest {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/DeleteQueue)
                (gcp.global/explain :gcp.tasks.core/DeleteQueue <args>)
  Docs:         https://cloud.google.com/tasks/docs/queue-yaml
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/DeleteQueue}
  ([cmd]
   (g/check-return! (:returns core/DeleteQueue-command)
                    (core/execute! (core/->DeleteQueue [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteQueue-command)
                    (core/execute! (core/->DeleteQueue [client request])))))

(defn get-queue
  "Gets a queue by its resource name.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.tasks/get-queue \"projects/my-project/locations/my-location/queues/my-queue\")
  (gcp.tasks/get-queue {:name \"projects/my-project/locations/my-location/queues/my-queue\"})

Arities:
  1 arg:
    (gcp.tasks/get-queue <cmd>)
    (gcp.tasks/get-queue <request>)
    (gcp.tasks/get-queue <name>)
  2 args:
    (gcp.tasks/get-queue <client> <request>)
    (gcp.tasks/get-queue <client> <name>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/GetQueue — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/GetQueue} (opt), :request :gcp.tasks.v2/GetQueueRequest (req)}
  <name>    :string
  <request> :gcp.tasks.v2/GetQueueRequest — Request message for [GetQueue][google.cloud.tasks.v2.CloudTasks.GetQueue].

Returns:
  :gcp.tasks.v2/Queue.

Examples:
  (gcp.tasks/get-queue \"projects/my-project/locations/my-location/queues/my-queue\")
  (gcp.tasks/get-queue {:name \"projects/my-project/locations/my-location/queues/my-queue\"})

See Also:
  Validate:     (gcp.tasks/discover :validate 'get-queue [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.tasks.core/GetQueue {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/GetQueueRequest {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/Queue {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/GetQueue)
                (gcp.global/explain :gcp.tasks.core/GetQueue <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/GetQueue}
  ([cmd]
   (g/check-return! (:returns core/GetQueue-command)
                    (core/execute! (core/->GetQueue [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetQueue-command)
                    (core/execute! (core/->GetQueue [client request])))))

(defn list-queues
  "Lists queues in lexicographical order.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.tasks/list-queues \"projects/my-project/locations/my-location\")
  (gcp.tasks/list-queues {:parent \"projects/my-project/locations/my-location\" :pageSize 100})

Pitfalls:
  - Using filters might cause fewer queues than the requested pageSize to be returned.

Arities:
  1 arg:
    (gcp.tasks/list-queues <cmd>)
    (gcp.tasks/list-queues <request>)
    (gcp.tasks/list-queues <parent>)
  2 args:
    (gcp.tasks/list-queues <client> <request>)
    (gcp.tasks/list-queues <client> <parent>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/ListQueues — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/ListQueues} (opt), :request :gcp.tasks.v2/ListQueuesRequest (req)}
  <parent>  :string
  <request> :gcp.tasks.v2/ListQueuesRequest — Request message for [ListQueues][google.cloud.tasks.v2.CloudTasks.ListQueues].

Returns:
  lazy-seq of :gcp.tasks.v2/Queue.

Examples:
  ;; List queues for a location
                    (gcp.tasks/list-queues \"projects/my-project/locations/us-central1\")
  ;; List queues with a filter and page size
                    (gcp.tasks/list-queues {:parent \"projects/my-project/locations/us-central1\" :filter \"state: PAUSED\" :pageSize 50})

See Also:
  Validate:     (gcp.tasks/discover :validate 'list-queues [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.tasks.core/ListQueues {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/ListQueuesRequest {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/Queue {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/ListQueues)
                (gcp.global/explain :gcp.tasks.core/ListQueues <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/ListQueues}
  ([cmd]
   (g/check-return! (:returns core/ListQueues-command)
                    (core/execute! (core/->ListQueues [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListQueues-command)
                    (core/execute! (core/->ListQueues [client request])))))

(defn pause-queue
  "Pauses a Cloud Tasks queue. While paused, task execution stops until resumed, though new tasks can still be added to the queue.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.tasks/pause-queue \"projects/my-project/locations/us-central1/queues/my-queue\")
  (gcp.tasks/pause-queue {:name \"projects/my-project/locations/us-central1/queues/my-queue\"})

Pitfalls:
  - Pausing a queue halts task dispatching but does not delete tasks or prevent new tasks from being enqueued.

Arities:
  1 arg:
    (gcp.tasks/pause-queue <cmd>)
    (gcp.tasks/pause-queue <request>)
    (gcp.tasks/pause-queue <name>)
  2 args:
    (gcp.tasks/pause-queue <client> <request>)
    (gcp.tasks/pause-queue <client> <name>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/PauseQueue — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/PauseQueue} (opt), :request :gcp.tasks.v2/PauseQueueRequest (req)}
  <name>    :string
  <request> :gcp.tasks.v2/PauseQueueRequest — Request message for [PauseQueue][google.cloud.tasks.v2.CloudTasks.PauseQueue].

Returns:
  :gcp.tasks.v2/Queue.

Examples:
  ;; Pause a queue by queue resource name
  (gcp.tasks/pause-queue \"projects/my-project/locations/us-central1/queues/my-queue\")
  ;; Pause a queue using a request map
  (gcp.tasks/pause-queue {:name \"projects/my-project/locations/us-central1/queues/my-queue\"})

See Also:
  Validate:     (gcp.tasks/discover :validate 'pause-queue [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.tasks.core/PauseQueue {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/PauseQueueRequest {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/Queue {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/PauseQueue)
                (gcp.global/explain :gcp.tasks.core/PauseQueue <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/PauseQueue}
  ([cmd]
   (g/check-return! (:returns core/PauseQueue-command)
                    (core/execute! (core/->PauseQueue [cmd]))))
  ([client request]
   (g/check-return! (:returns core/PauseQueue-command)
                    (core/execute! (core/->PauseQueue [client request])))))

(defn purge-queue
  "Purges a queue by permanently deleting all of its tasks. This operation is irreversible and can take up to one minute to take effect.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.tasks/purge-queue \"projects/my-project/locations/my-location/queues/my-queue\")
  (gcp.tasks/purge-queue nil {:name \"projects/my-project/locations/my-location/queues/my-queue\"})

Pitfalls:
  - Purge operations are irreversible and tasks created before this method is called are permanently deleted.
  - Purge operations can take up to one minute to take effect; tasks might still be dispatched during this window.

Arities:
  1 arg:
    (gcp.tasks/purge-queue <cmd>)
    (gcp.tasks/purge-queue <request>)
    (gcp.tasks/purge-queue <name>)
  2 args:
    (gcp.tasks/purge-queue <client> <request>)
    (gcp.tasks/purge-queue <client> <name>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/PurgeQueue — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/PurgeQueue} (opt), :request :gcp.tasks.v2/PurgeQueueRequest (req)}
  <name>    :string
  <request> :gcp.tasks.v2/PurgeQueueRequest — Request message for [PurgeQueue][google.cloud.tasks.v2.CloudTasks.PurgeQueue].

Returns:
  :gcp.tasks.v2/Queue.

Examples:
  ;; Purge a queue by its resource name string
  (gcp.tasks/purge-queue \"projects/my-project/locations/us-central1/queues/my-queue\")
  (gcp.tasks/purge-queue {:name \"projects/my-project/locations/us-central1/queues/my-queue\"})

See Also:
  Validate:     (gcp.tasks/discover :validate 'purge-queue [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.tasks.core/PurgeQueue {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/PurgeQueueRequest {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/Queue {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/PurgeQueue)
                (gcp.global/explain :gcp.tasks.core/PurgeQueue <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/PurgeQueue}
  ([cmd]
   (g/check-return! (:returns core/PurgeQueue-command)
                    (core/execute! (core/->PurgeQueue [cmd]))))
  ([client request]
   (g/check-return! (:returns core/PurgeQueue-command)
                    (core/execute! (core/->PurgeQueue [client request])))))

(defn resume-queue
  "Resumes a paused or disabled queue, setting its state to RUNNING.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.tasks/resume-queue \"projects/PROJECT_ID/location/LOCATION_ID/queues/QUEUE_ID\")
  (gcp.tasks/resume-queue {:request {:name \"projects/PROJECT_ID/location/LOCATION_ID/queues/QUEUE_ID\"}})

Pitfalls:
  - Resuming many high-QPS queues simultaneously can lead to target overloading; follow the 500/50/5 pattern.

Arities:
  1 arg:
    (gcp.tasks/resume-queue <cmd>)
    (gcp.tasks/resume-queue <request>)
    (gcp.tasks/resume-queue <name>)
  2 args:
    (gcp.tasks/resume-queue <client> <request>)
    (gcp.tasks/resume-queue <client> <name>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/ResumeQueue — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/ResumeQueue} (opt), :request :gcp.tasks.v2/ResumeQueueRequest (req)}
  <name>    :string
  <request> :gcp.tasks.v2/ResumeQueueRequest — Request message for [ResumeQueue][google.cloud.tasks.v2.CloudTasks.ResumeQueue].

Returns:
  :gcp.tasks.v2/Queue.

Examples:
  ;; Resume a queue by its resource name string
  (gcp.tasks/resume-queue \"projects/my-project/location/us-central1/queues/my-queue\")
  ;; Resume a queue using a request map
  (gcp.tasks/resume-queue {:request {:name \"projects/my-project/location/us-central1/queues/my-queue\"}})

See Also:
  Validate:     (gcp.tasks/discover :validate 'resume-queue [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.tasks.core/ResumeQueue {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/Queue {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/ResumeQueueRequest {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/ResumeQueue)
                (gcp.global/explain :gcp.tasks.core/ResumeQueue <args>)
  Docs:         https://cloud.google.com/tasks/docs/manage-cloud-task-scaling
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/ResumeQueue}
  ([cmd]
   (g/check-return! (:returns core/ResumeQueue-command)
                    (core/execute! (core/->ResumeQueue [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ResumeQueue-command)
                    (core/execute! (core/->ResumeQueue [client request])))))

(defn update-queue
  "Updates a queue or creates it if it does not exist.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.tasks/update-queue {:request {:queue {:name \"projects/my-project/locations/my-location/queues/my-queue\"}}})

Pitfalls:
  - Output only fields cannot be modified; any value specified for them will be ignored, and the queue name cannot be changed.
  - Using this method may have unintended side effects if you use queue.yaml or queue.xml to manage your queues.

Arities:
  1 arg:
    (gcp.tasks/update-queue <cmd>)
    (gcp.tasks/update-queue <request>)
  2 args:
    (gcp.tasks/update-queue <client> <request>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/UpdateQueue — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/UpdateQueue} (opt), :request :gcp.tasks.v2/UpdateQueueRequest (req)}
  <request> :gcp.tasks.v2/UpdateQueueRequest — Request message for [UpdateQueue][google.cloud.tasks.v2.CloudTasks.UpdateQueue].

Returns:
  :gcp.tasks.v2/Queue.

Examples:
  ;; Update or create a queue
  (gcp.tasks/update-queue {:request {:queue {:name \"projects/my-project/locations/my-location/queues/my-queue\"}}})

See Also:
  Validate:     (gcp.tasks/discover :validate 'update-queue [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.tasks.core/UpdateQueue {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/Queue {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/UpdateQueueRequest {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/UpdateQueue)
                (gcp.global/explain :gcp.tasks.core/UpdateQueue <args>)
  Docs:         https://cloud.google.com/tasks/docs/queue-yaml
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/UpdateQueue}
  ([cmd]
   (g/check-return! (:returns core/UpdateQueue-command)
                    (core/execute! (core/->UpdateQueue [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateQueue-command)
                    (core/execute! (core/->UpdateQueue [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! TASKS

(defn batch-create-tasks-async
  "Creates a batch of tasks and adds them to a queue asynchronously, returning a wrapped OperationFuture that yields the batch response as EDN on @fut.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.tasks/batch-create-tasks-async <cmd>)
    (gcp.tasks/batch-create-tasks-async <request>)
  2 args:
    (gcp.tasks/batch-create-tasks-async <client> <request>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/BatchCreateTasksAsync — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/BatchCreateTasksAsync} (opt), :request :gcp.tasks.v2/BatchCreateTasksRequest (req)}
  <request> :gcp.tasks.v2/BatchCreateTasksRequest — Request message for [BatchCreateTasks].

Returns:
  wrapped OperationFuture (@fut -> :gcp.tasks.v2/BatchCreateTasksResponse; g/operation-metadata -> :gcp.tasks.v2/BatchCreateTasksMetadata).

See Also:
  Validate:     (gcp.tasks/discover :validate 'batch-create-tasks-async [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.tasks.core/BatchCreateTasksAsync {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/BatchCreateTasksMetadata {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/BatchCreateTasksRequest {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/BatchCreateTasksResponse {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/BatchCreateTasksAsync)
                (gcp.global/explain :gcp.tasks.core/BatchCreateTasksAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/BatchCreateTasksAsync}
  ([cmd]
   (g/check-return! (:returns core/BatchCreateTasksAsync-command)
                    (core/execute! (core/->BatchCreateTasksAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/BatchCreateTasksAsync-command)
                    (core/execute! (core/->BatchCreateTasksAsync [client request])))))

(defn batch-delete-tasks-async
  "Deletes a batch of tasks asynchronously, returning a wrapped OperationFuture (@fut yields nil).

Semantics: Async · Destructive

Preferred:
  (gcp.tasks/batch-delete-tasks-async {:request {:parent \"projects/my-project/locations/my-location/queues/my-queue\" :names [\"projects/my-project/locations/my-location/queues/my-queue/tasks/my-task\"]}})
  (gcp.tasks/batch-delete-tasks-async nil {:parent \"projects/my-project/locations/my-location/queues/my-queue\" :names [\"projects/my-project/locations/my-location/queues/my-queue/tasks/my-task\"]})

Pitfalls:
  - This is a non-atomic operation: deletion failure for some tasks can still succeed for others.
  - A maximum of 1000 tasks can be deleted in a single batch.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion (@fut yields nil; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.tasks/batch-delete-tasks-async <cmd>)
    (gcp.tasks/batch-delete-tasks-async <request>)
  2 args:
    (gcp.tasks/batch-delete-tasks-async <client> <request>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/BatchDeleteTasksAsync — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/BatchDeleteTasksAsync} (opt), :request :gcp.tasks.v2/BatchDeleteTasksRequest (req)}
  <request> :gcp.tasks.v2/BatchDeleteTasksRequest — Request message for deleting a batch of tasks using [BatchDeleteTasks][google.cloud.tasks.v2.CloudTasks.BatchDeleteTasks].

Returns:
  wrapped OperationFuture (@fut -> nil; g/operation-metadata -> :gcp.tasks.v2/BatchDeleteTasksMetadata).

Examples:
  ;; Delete a batch of tasks asynchronously
      (gcp.tasks/batch-delete-tasks-async
        {:request
         {:parent \"projects/my-project/locations/us-central1/queues/my-queue\"
          :names [\"projects/my-project/locations/us-central1/queues/my-queue/tasks/task-1\"]}})

See Also:
  Validate:     (gcp.tasks/discover :validate 'batch-delete-tasks-async [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.tasks.core/BatchDeleteTasksAsync {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/BatchDeleteTasksMetadata {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/BatchDeleteTasksRequest {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/BatchDeleteTasksAsync)
                (gcp.global/explain :gcp.tasks.core/BatchDeleteTasksAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/BatchDeleteTasksAsync}
  ([cmd]
   (g/check-return! (:returns core/BatchDeleteTasksAsync-command)
                    (core/execute! (core/->BatchDeleteTasksAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/BatchDeleteTasksAsync-command)
                    (core/execute! (core/->BatchDeleteTasksAsync [client request])))))

(defn create-task
  "Creates a task and adds it to a queue. Tasks cannot be updated after creation and have a maximum size of 100KB.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.tasks/create-task {:parent \"projects/my-project/locations/us-central1/queues/my-queue\" :task {:name \"my-task\"}})
  (gcp.tasks/create-task nil {:parent \"projects/my-project/locations/us-central1/queues/my-queue\" :task {:name \"my-task\"}})
  (gcp.tasks/create-task {:client nil :request {:parent \"projects/my-project/locations/us-central1/queues/my-queue\" :task {:name \"my-task\"}}})

Pitfalls:
  - Explicitly specifying a task ID enables de-duplication, which significantly increases latency and causes failures with ALREADY_EXISTS if the ID was recently used.
  - The target queue must already exist.

Arities:
  1 arg:
    (gcp.tasks/create-task <cmd>)
    (gcp.tasks/create-task <request>)
  2 args:
    (gcp.tasks/create-task <client> <request>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/CreateTask — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/CreateTask} (opt), :request :gcp.tasks.v2/CreateTaskRequest (req)}
  <request> :gcp.tasks.v2/CreateTaskRequest — Request message for [CreateTask][google.cloud.tasks.v2.CloudTasks.CreateTask].

Returns:
  :gcp.tasks.v2/Task.

Examples:
  ;; Create a task with a system-generated unique ID in a queue
  (gcp.tasks/create-task {:parent \"projects/my-project/locations/us-central1/queues/my-queue\"
                          :task {:httpRequest {:url \"https://example.com/webhook\"
                                               :httpMethod \"POST\"}}})

See Also:
  Validate:     (gcp.tasks/discover :validate 'create-task [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.tasks.core/CreateTask {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/CreateTaskRequest {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/Task {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/CreateTask)
                (gcp.global/explain :gcp.tasks.core/CreateTask <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/CreateTask}
  ([cmd]
   (g/check-return! (:returns core/CreateTask-command)
                    (core/execute! (core/->CreateTask [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateTask-command)
                    (core/execute! (core/->CreateTask [client request])))))

(defn delete-task
  "Deletes a scheduled or dispatched task.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.tasks/delete-task \"projects/my-project/locations/us-central1/queues/my-queue/tasks/my-task\")
  (gcp.tasks/delete-task {:request {:name \"projects/my-project/locations/us-central1/queues/my-queue/tasks/my-task\"}})

Pitfalls:
  - A task cannot be deleted if it has executed successfully or permanently failed.
  - The task name must be fully qualified: projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID/tasks/TASK_ID

Arities:
  1 arg:
    (gcp.tasks/delete-task <cmd>)
    (gcp.tasks/delete-task <request>)
    (gcp.tasks/delete-task <name>)
  2 args:
    (gcp.tasks/delete-task <client> <request>)
    (gcp.tasks/delete-task <client> <name>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/DeleteTask — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/DeleteTask} (opt), :request :gcp.tasks.v2/DeleteTaskRequest (req)}
  <name>    :string
  <request> :gcp.tasks.v2/DeleteTaskRequest — Request message for deleting a task using [DeleteTask][google.cloud.tasks.v2.CloudTasks.DeleteTask].

Returns:
  nil.

Examples:
  ;; Delete a task by its resource name string
  (gcp.tasks/delete-task \"projects/my-project/locations/us-central1/queues/my-queue/tasks/my-task\")

See Also:
  Validate:     (gcp.tasks/discover :validate 'delete-task [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.tasks.core/DeleteTask {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/DeleteTaskRequest {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/DeleteTask)
                (gcp.global/explain :gcp.tasks.core/DeleteTask <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/DeleteTask}
  ([cmd]
   (g/check-return! (:returns core/DeleteTask-command)
                    (core/execute! (core/->DeleteTask [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteTask-command)
                    (core/execute! (core/->DeleteTask [client request])))))

(defn get-task
  "Gets a task by name, returning its resource representation.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.tasks/get-task \"projects/my-project/locations/my-location/queues/my-queue/tasks/my-task\")
  (gcp.tasks/get-task {:name \"projects/my-project/locations/my-location/queues/my-queue/tasks/my-task\" :responseView \"BASIC\"})

Pitfalls:
  - A GET request for a deleted task returns a NOT_FOUND error.

Arities:
  1 arg:
    (gcp.tasks/get-task <cmd>)
    (gcp.tasks/get-task <request>)
    (gcp.tasks/get-task <name>)
  2 args:
    (gcp.tasks/get-task <client> <request>)
    (gcp.tasks/get-task <client> <name>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/GetTask — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/GetTask} (opt), :request :gcp.tasks.v2/GetTaskRequest (req)}
  <name>    :string
  <request> :gcp.tasks.v2/GetTaskRequest — Request message for getting a task using [GetTask][google.cloud.tasks.v2.CloudTasks.GetTask].

Returns:
  :gcp.tasks.v2/Task.

Examples:
  ;; Get a task by its resource name string
  (gcp.tasks/get-task \"projects/my-project/locations/us-central1/queues/my-queue/tasks/task-1\")
  ;; Get a task using a request map with a specific response view
  (gcp.tasks/get-task {:name \"projects/my-project/locations/us-central1/queues/my-queue/tasks/task-1\" :responseView \"FULL\"})

See Also:
  Validate:     (gcp.tasks/discover :validate 'get-task [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.tasks.core/GetTask {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/GetTaskRequest {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/Task {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/GetTask)
                (gcp.global/explain :gcp.tasks.core/GetTask <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/GetTask}
  ([cmd]
   (g/check-return! (:returns core/GetTask-command)
                    (core/execute! (core/->GetTask [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetTask-command)
                    (core/execute! (core/->GetTask [client request])))))

(defn list-tasks
  "Lists tasks in a Cloud Tasks queue. Defaults to BASIC view unless FULL is explicitly requested.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.tasks/list-tasks \"projects/my-project/locations/us-central1/queues/my-queue\")
  (gcp.tasks/list-tasks {:parent \"projects/my-project/locations/us-central1/queues/my-queue\" :pageSize 100})

Pitfalls:
  - By default, only the BASIC task view is returned; payload data requires setting :responseView to \"FULL\".
  - Retrieving FULL view requires the cloudtasks.tasks.fullView IAM permission.
  - Page tokens are valid for only 2 hours.

Arities:
  1 arg:
    (gcp.tasks/list-tasks <cmd>)
    (gcp.tasks/list-tasks <request>)
    (gcp.tasks/list-tasks <parent>)
  2 args:
    (gcp.tasks/list-tasks <client> <request>)
    (gcp.tasks/list-tasks <client> <parent>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/ListTasks — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/ListTasks} (opt), :request :gcp.tasks.v2/ListTasksRequest (req)}
  <parent>  :string
  <request> :gcp.tasks.v2/ListTasksRequest — Request message for listing tasks using [ListTasks][google.cloud.tasks.v2.CloudTasks.ListTasks].

Returns:
  lazy-seq of :gcp.tasks.v2/Task.

Examples:
  ;; List tasks in a queue using a parent string
  (gcp.tasks/list-tasks \"projects/my-project/locations/us-central1/queues/my-queue\")
  ;; List tasks with full payload view
  (gcp.tasks/list-tasks {:parent \"projects/my-project/locations/us-central1/queues/my-queue\" :pageSize 50 :responseView \"FULL\"})

See Also:
  Validate:     (gcp.tasks/discover :validate 'list-tasks [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.tasks.core/ListTasks {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/ListTasksRequest {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/Task {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/ListTasks)
                (gcp.global/explain :gcp.tasks.core/ListTasks <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/ListTasks}
  ([cmd]
   (g/check-return! (:returns core/ListTasks-command)
                    (core/execute! (core/->ListTasks [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListTasks-command)
                    (core/execute! (core/->ListTasks [client request])))))

(defn run-task
  "Forces a Cloud Task to run immediately, bypassing queue rate limits or paused status.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.tasks/run-task \"projects/my-project/locations/us-central1/queues/my-queue/tasks/my-task\")
  (gcp.tasks/run-task {:name \"projects/my-project/locations/us-central1/queues/my-queue/tasks/my-task\", :responseView \"BASIC\"})

Pitfalls:
  - Throws an exception (NOT_FOUND) if called on a task that has already succeeded or permanently failed.
  - Requires 'cloudtasks.tasks.fullView' IAM permission when requesting :responseView \"FULL\".

Arities:
  1 arg:
    (gcp.tasks/run-task <cmd>)
    (gcp.tasks/run-task <request>)
    (gcp.tasks/run-task <name>)
  2 args:
    (gcp.tasks/run-task <client> <request>)
    (gcp.tasks/run-task <client> <name>)

Parameters:
  <client>  :gcp.tasks.core/client — A CloudTasksClient instance, CloudTasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.tasks.core/RunTask — {:client :gcp.tasks.core/client (opt), :op {:= :gcp.tasks.core/RunTask} (opt), :request :gcp.tasks.v2/RunTaskRequest (req)}
  <name>    :string
  <request> :gcp.tasks.v2/RunTaskRequest — Request message for forcing a task to run now using [RunTask][google.cloud.tasks.v2.CloudTasks.RunTask].

Returns:
  :gcp.tasks.v2/Task.

Examples:
  ;; Force run a task by resource name
  (gcp.tasks/run-task \"projects/my-project/locations/us-central1/queues/my-queue/tasks/my-task\")
  ;; Force run a task specifying response view
  (gcp.tasks/run-task {:name \"projects/my-project/locations/us-central1/queues/my-queue/tasks/my-task\"
                       :responseView \"FULL\"})

See Also:
  Validate:     (gcp.tasks/discover :validate 'run-task [...])
  Schemas:      (gcp.tasks/discover :schema :gcp.tasks.core/RunTask {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.core/client {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/RunTaskRequest {:depth 2})
                (gcp.tasks/discover :schema :gcp.tasks.v2/Task {:depth 2})
                (gcp.global/get-schema :gcp.tasks.core/RunTask)
                (gcp.global/explain :gcp.tasks.core/RunTask <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.tasks.core/RunTask}
  ([cmd]
   (g/check-return! (:returns core/RunTask-command)
                    (core/execute! (core/->RunTask [cmd]))))
  ([client request]
   (g/check-return! (:returns core/RunTask-command)
                    (core/execute! (core/->RunTask [client request])))))
