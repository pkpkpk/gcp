;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.instances
  {:gcp.dev/facade-hash "1153afb6-a8b8-50d4-a6ba-aaa8bbd3a271"}
  (:require
   [gcp.run.instances.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.run.instances."
  ([] (discovery/discover 'gcp.run.instances))
  ([action & args] (apply discovery/discover 'gcp.run.instances action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.run.instances."
  []
  (manifest/build-info 'gcp.run.instances))

#!----------------------------------------------------------------------------------------------------------------------
#! IAM-POLICY

(defn get-iam-policy
  "Gets the IAM Access Control policy currently in effect for the given Instance (excluding inherited policies).

Semantics: Sync/Blocking · Read-only · Admin/IAM

Preferred:
  (gcp.run.instances/get-iam-policy {:request {:resource \"projects/my-project/locations/us-central1/instances/my-instance\"}})
  (gcp.run.instances/get-iam-policy \"projects/my-project/locations/us-central1/instances/my-instance\")

Arities:
  1 arg:
    (gcp.run.instances/get-iam-policy <cmd>)
    (gcp.run.instances/get-iam-policy <request>)
    (gcp.run.instances/get-iam-policy <resource>)
  2 args:
    (gcp.run.instances/get-iam-policy <client> <request>)
    (gcp.run.instances/get-iam-policy <client> <resource>)

Parameters:
  <client>   :gcp.run.instances.core/client — A InstancesClient instance, InstancesSettings map/instance, or nil for the default client.
  <cmd>      :gcp.run.instances.core/GetIamPolicy — {:client :gcp.run.instances.core/client (opt), :op {:= :gcp.run.instances.core/GetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest (req)}
  <request>  :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest
  <resource> :string

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Get IAM policy by resource name string
  (gcp.run.instances/get-iam-policy \"projects/my-project/locations/us-central1/instances/my-instance\")
  ;; Get IAM policy using a request map
  (gcp.run.instances/get-iam-policy {:request {:resource \"projects/my-project/locations/us-central1/instances/my-instance\"}})

See Also:
  Validate:     (gcp.run.instances/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.run.instances/discover :schema :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest {:depth 2})
                (gcp.run.instances/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.instances.core/GetIamPolicy {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.instances.core/client {:depth 2})
                (gcp.global/get-schema :gcp.run.instances.core/GetIamPolicy)
                (gcp.global/explain :gcp.run.instances.core/GetIamPolicy <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.instances.core/GetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [client request])))))

(defn set-iam-policy
  "Sets the IAM Access control policy for the specified Instance. Overwrites any existing policy.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.run.instances/set-iam-policy {:request {:resource \"projects/my-project/locations/us-central1/instances/my-instance\" :policy {:etag (com.google.protobuf.ByteString.copyFromUtf8 \"etag1\") :version 1 :bindings []}}})
  (gcp.run.instances/set-iam-policy nil {:request {:resource \"projects/my-project/locations/us-central1/instances/my-instance\" :policy {:etag (com.google.protobuf.ByteString.copyFromUtf8 \"etag1\") :version 1 :bindings []}}})

Pitfalls:
  - Overwrites any existing IAM policy completely; ensure the policy object contains all required bindings to avoid accidental lockout.

Arities:
  1 arg:
    (gcp.run.instances/set-iam-policy <cmd>)
    (gcp.run.instances/set-iam-policy <request>)
  2 args:
    (gcp.run.instances/set-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.run.instances.core/client — A InstancesClient instance, InstancesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.instances.core/SetIamPolicy — {:client :gcp.run.instances.core/client (opt), :op {:= :gcp.run.instances.core/SetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Set the IAM access control policy for an instance
  (gcp.run.instances/set-iam-policy
    {:request
     {:resource \"projects/my-project/locations/us-central1/instances/my-instance\"
      :policy {:etag (com.google.protobuf.ByteString.copyFromUtf8 \"etag1\")
               :version 1
               :bindings []}}})

See Also:
  Validate:     (gcp.run.instances/discover :validate 'set-iam-policy [...])
  Schemas:      (gcp.run.instances/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.run.instances/discover :schema :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.instances.core/SetIamPolicy {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.instances.core/client {:depth 2})
                (gcp.global/get-schema :gcp.run.instances.core/SetIamPolicy)
                (gcp.global/explain :gcp.run.instances.core/SetIamPolicy <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.instances.core/SetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [client request])))))

(defn test-iam-permissions
  "Returns the IAM permissions that the caller holds on the specified Cloud Run Instance.

Semantics: Sync/Blocking · Read-only · Admin/IAM

Preferred:
  (gcp.run.instances/test-iam-permissions {:permissions [\"run.instances.get\"] :resource \"projects/my-project/locations/us-central1/instances/my-instance\"})
  (gcp.run.instances/test-iam-permissions nil {:permissions [\"run.instances.get\"] :resource \"projects/my-project/locations/us-central1/instances/my-instance\"})

Arities:
  1 arg:
    (gcp.run.instances/test-iam-permissions <cmd>)
    (gcp.run.instances/test-iam-permissions <request>)
  2 args:
    (gcp.run.instances/test-iam-permissions <client> <request>)

Parameters:
  <client>  :gcp.run.instances.core/client — A InstancesClient instance, InstancesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.instances.core/TestIamPermissions — {:client :gcp.run.instances.core/client (opt), :op {:= :gcp.run.instances.core/TestIamPermissions} (opt), :request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest

Returns:
  :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse.

Examples:
  ;; Test whether the caller has get permission on a Cloud Run instance
  (gcp.run.instances/test-iam-permissions
    {:permissions [\"run.instances.get\"]
     :resource \"projects/my-project/locations/us-central1/instances/my-instance\"})

See Also:
  Validate:     (gcp.run.instances/discover :validate 'test-iam-permissions [...])
  Schemas:      (gcp.run.instances/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest {:depth 2})
                (gcp.run.instances/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.instances.core/TestIamPermissions {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.instances.core/client {:depth 2})
                (gcp.global/get-schema :gcp.run.instances.core/TestIamPermissions)
                (gcp.global/explain :gcp.run.instances.core/TestIamPermissions <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.instances.core/TestIamPermissions}
  ([cmd]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [cmd]))))
  ([client request]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! INSTANCES

(defn create-instance-async
  "Asynchronously creates a Cloud Run instance resource, returning a wrapped OperationFuture that yields the created instance as EDN on @fut.

Semantics: Async · Create/Write

Preferred:
  (gcp.run.instances/create-instance-async {:parent \"projects/my-project/locations/us-central1\" :instance {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/hello\"}]}})
  (gcp.run.instances/create-instance-async nil {:parent \"projects/my-project/locations/us-central1\" :instance {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/hello\"}]}})

Pitfalls:
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.run.instances/create-instance-async <cmd>)
    (gcp.run.instances/create-instance-async <request>)
  2 args:
    (gcp.run.instances/create-instance-async <client> <request>)

Parameters:
  <client>  :gcp.run.instances.core/client — A InstancesClient instance, InstancesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.instances.core/CreateInstanceAsync — {:client :gcp.run.instances.core/client (opt), :op {:= :gcp.run.instances.core/CreateInstanceAsync} (opt), :request :gcp.run.v2/CreateInstanceRequest (req)}
  <request> :gcp.run.v2/CreateInstanceRequest — Protobuf type `google.cloud.run.v2.CreateInstanceRequest`

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/Instance; g/operation-metadata -> :gcp.run.v2/Instance).

Examples:
  ;; Create a new Cloud Run instance asynchronously with default client settings
  (gcp.run.instances/create-instance-async {:parent \"projects/my-project/locations/us-central1\" :instance {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/hello\"}]} :instanceId \"my-instance\"})

See Also:
  Validate:     (gcp.run.instances/discover :validate 'create-instance-async [...])
  Schemas:      (gcp.run.instances/discover :schema :gcp.run.instances.core/CreateInstanceAsync {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.instances.core/client {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.v2/CreateInstanceRequest {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.v2/Instance {:depth 2})
                (gcp.global/get-schema :gcp.run.instances.core/CreateInstanceAsync)
                (gcp.global/explain :gcp.run.instances.core/CreateInstanceAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.instances.core/CreateInstanceAsync}
  ([cmd]
   (g/check-return! (:returns core/CreateInstanceAsync-command)
                    (core/execute! (core/->CreateInstanceAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateInstanceAsync-command)
                    (core/execute! (core/->CreateInstanceAsync [client request])))))

(defn delete-instance-async
  "Deletes a Cloud Run instance asynchronously, returning a wrapped OperationFuture that yields the deleted instance as EDN on @fut.

Semantics: Async · Destructive

Preferred:
  (gcp.run.instances/delete-instance-async {:request {:name \"projects/my-project/locations/us-central1/instances/my-instance\"}})
  (gcp.run.instances/delete-instance-async nil {:name \"projects/my-project/locations/us-central1/instances/my-instance\"})

Pitfalls:
  - The :name parameter is required and must follow the full resource path format.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.run.instances/delete-instance-async <cmd>)
    (gcp.run.instances/delete-instance-async <request>)
    (gcp.run.instances/delete-instance-async <name>)
  2 args:
    (gcp.run.instances/delete-instance-async <client> <request>)
    (gcp.run.instances/delete-instance-async <client> <name>)

Parameters:
  <client>  :gcp.run.instances.core/client — A InstancesClient instance, InstancesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.instances.core/DeleteInstanceAsync — {:client :gcp.run.instances.core/client (opt), :op {:= :gcp.run.instances.core/DeleteInstanceAsync} (opt), :request :gcp.run.v2/DeleteInstanceRequest (req)}
  <name>    :string
  <request> :gcp.run.v2/DeleteInstanceRequest — Protobuf type `google.cloud.run.v2.DeleteInstanceRequest`

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/Instance; g/operation-metadata -> :gcp.run.v2/Instance).

Examples:
  ;; Delete an instance asynchronously using a request map
  (gcp.run.instances/delete-instance-async {:request {:name \"projects/my-project/locations/us-central1/instances/my-instance\"}})

See Also:
  Validate:     (gcp.run.instances/discover :validate 'delete-instance-async [...])
  Schemas:      (gcp.run.instances/discover :schema :gcp.run.instances.core/DeleteInstanceAsync {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.instances.core/client {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.v2/DeleteInstanceRequest {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.v2/Instance {:depth 2})
                (gcp.global/get-schema :gcp.run.instances.core/DeleteInstanceAsync)
                (gcp.global/explain :gcp.run.instances.core/DeleteInstanceAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.instances.core/DeleteInstanceAsync}
  ([cmd]
   (g/check-return! (:returns core/DeleteInstanceAsync-command)
                    (core/execute! (core/->DeleteInstanceAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteInstanceAsync-command)
                    (core/execute! (core/->DeleteInstanceAsync [client request])))))

(defn get-instance
  "Gets an Instance.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.run.instances/get-instance \"projects/my-project/locations/us-central1/instances/my-instance\")
  (gcp.run.instances/get-instance {:name \"projects/my-project/locations/us-central1/instances/my-instance\"})

Arities:
  1 arg:
    (gcp.run.instances/get-instance <cmd>)
    (gcp.run.instances/get-instance <request>)
    (gcp.run.instances/get-instance <name>)
  2 args:
    (gcp.run.instances/get-instance <client> <request>)
    (gcp.run.instances/get-instance <client> <name>)

Parameters:
  <client>  :gcp.run.instances.core/client — A InstancesClient instance, InstancesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.instances.core/GetInstance — {:client :gcp.run.instances.core/client (opt), :op {:= :gcp.run.instances.core/GetInstance} (opt), :request :gcp.run.v2/GetInstanceRequest (req)}
  <name>    :string
  <request> :gcp.run.v2/GetInstanceRequest — Protobuf type `google.cloud.run.v2.GetInstanceRequest`

Returns:
  :gcp.run.v2/Instance.

Examples:
  ;; Get an instance by its resource name
  (gcp.run.instances/get-instance \"projects/my-project/locations/us-central1/instances/my-instance\")

See Also:
  Validate:     (gcp.run.instances/discover :validate 'get-instance [...])
  Schemas:      (gcp.run.instances/discover :schema :gcp.run.instances.core/GetInstance {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.instances.core/client {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.v2/GetInstanceRequest {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.v2/Instance {:depth 2})
                (gcp.global/get-schema :gcp.run.instances.core/GetInstance)
                (gcp.global/explain :gcp.run.instances.core/GetInstance <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.instances.core/GetInstance}
  ([cmd]
   (g/check-return! (:returns core/GetInstance-command)
                    (core/execute! (core/->GetInstance [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetInstance-command)
                    (core/execute! (core/->GetInstance [client request])))))

(defn list-instances
  "Lists Instances. Results are sorted by creation time, descending.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.run.instances/list-instances \"projects/my-project/locations/us-central1\")
  (gcp.run.instances/list-instances nil {:parent \"projects/my-project/locations/us-central1\"})

Arities:
  1 arg:
    (gcp.run.instances/list-instances <cmd>)
    (gcp.run.instances/list-instances <request>)
    (gcp.run.instances/list-instances <parent>)
  2 args:
    (gcp.run.instances/list-instances <client> <request>)
    (gcp.run.instances/list-instances <client> <parent>)

Parameters:
  <client>  :gcp.run.instances.core/client — A InstancesClient instance, InstancesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.instances.core/ListInstances — {:client :gcp.run.instances.core/client (opt), :op {:= :gcp.run.instances.core/ListInstances} (opt), :request :gcp.run.v2/ListInstancesRequest (req)}
  <parent>  :string
  <request> :gcp.run.v2/ListInstancesRequest — Request message for retrieving a list of Instances.

Returns:
  lazy-seq of :gcp.run.v2/Instance.

Examples:
  ;; List instances in a given location
  (gcp.run.instances/list-instances \"projects/my-project/locations/us-central1\")
  ;; List instances with pagination options
  (gcp.run.instances/list-instances {:parent \"projects/my-project/locations/us-central1\" :pageSize 50})

See Also:
  Validate:     (gcp.run.instances/discover :validate 'list-instances [...])
  Schemas:      (gcp.run.instances/discover :schema :gcp.run.instances.core/ListInstances {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.instances.core/client {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.v2/Instance {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.v2/ListInstancesRequest {:depth 2})
                (gcp.global/get-schema :gcp.run.instances.core/ListInstances)
                (gcp.global/explain :gcp.run.instances.core/ListInstances <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.instances.core/ListInstances}
  ([cmd]
   (g/check-return! (:returns core/ListInstances-command)
                    (core/execute! (core/->ListInstances [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListInstances-command)
                    (core/execute! (core/->ListInstances [client request])))))

(defn start-instance-async
  "Starts an Instance asynchronously, returning a wrapped OperationFuture that yields the started instance as EDN on @fut.

Semantics: Async · Update/Mutate

Preferred:
  (gcp.run.instances/start-instance-async \"projects/my-project/locations/my-location/instances/my-instance\")
  (gcp.run.instances/start-instance-async {:name \"projects/my-project/locations/my-location/instances/my-instance\" :validateOnly true})

Arities:
  1 arg:
    (gcp.run.instances/start-instance-async <cmd>)
    (gcp.run.instances/start-instance-async <request>)
    (gcp.run.instances/start-instance-async <name>)
  2 args:
    (gcp.run.instances/start-instance-async <client> <request>)
    (gcp.run.instances/start-instance-async <client> <name>)

Parameters:
  <client>  :gcp.run.instances.core/client — A InstancesClient instance, InstancesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.instances.core/StartInstanceAsync — {:client :gcp.run.instances.core/client (opt), :op {:= :gcp.run.instances.core/StartInstanceAsync} (opt), :request :gcp.run.v2/StartInstanceRequest (req)}
  <name>    :string
  <request> :gcp.run.v2/StartInstanceRequest — Request message for starting an Instance.

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/Instance; g/operation-metadata -> :gcp.run.v2/Instance).

Examples:
  (gcp.run.instances/start-instance-async \"projects/my-project/locations/my-location/instances/my-instance\")
  (gcp.run.instances/start-instance-async {:name \"projects/my-project/locations/my-location/instances/my-instance\" :validateOnly true})

See Also:
  Validate:     (gcp.run.instances/discover :validate 'start-instance-async [...])
  Schemas:      (gcp.run.instances/discover :schema :gcp.run.instances.core/StartInstanceAsync {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.instances.core/client {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.v2/Instance {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.v2/StartInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.run.instances.core/StartInstanceAsync)
                (gcp.global/explain :gcp.run.instances.core/StartInstanceAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.instances.core/StartInstanceAsync}
  ([cmd]
   (g/check-return! (:returns core/StartInstanceAsync-command)
                    (core/execute! (core/->StartInstanceAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/StartInstanceAsync-command)
                    (core/execute! (core/->StartInstanceAsync [client request])))))

(defn stop-instance-async
  "Stops an Instance asynchronously, returning a wrapped OperationFuture that yields the stopped instance as EDN on @fut.

Semantics: Async · Update/Mutate

Preferred:
  (gcp.run.instances/stop-instance-async \"projects/my-project/locations/us-central1/instances/my-instance\")
  (gcp.run.instances/stop-instance-async {:name \"projects/my-project/locations/us-central1/instances/my-instance\" :validateOnly true})

Arities:
  1 arg:
    (gcp.run.instances/stop-instance-async <cmd>)
    (gcp.run.instances/stop-instance-async <request>)
    (gcp.run.instances/stop-instance-async <name>)
  2 args:
    (gcp.run.instances/stop-instance-async <client> <request>)
    (gcp.run.instances/stop-instance-async <client> <name>)

Parameters:
  <client>  :gcp.run.instances.core/client — A InstancesClient instance, InstancesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.instances.core/StopInstanceAsync — {:client :gcp.run.instances.core/client (opt), :op {:= :gcp.run.instances.core/StopInstanceAsync} (opt), :request :gcp.run.v2/StopInstanceRequest (req)}
  <name>    :string
  <request> :gcp.run.v2/StopInstanceRequest — Request message for deleting an Instance.

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/Instance; g/operation-metadata -> :gcp.run.v2/Instance).

Examples:
  ;; Stop an instance asynchronously by name
  (gcp.run.instances/stop-instance-async \"projects/my-project/locations/us-central1/instances/my-instance\")
  ;; Stop an instance with a request map
  (gcp.run.instances/stop-instance-async {:name \"projects/my-project/locations/us-central1/instances/my-instance\" :validateOnly false})

See Also:
  Validate:     (gcp.run.instances/discover :validate 'stop-instance-async [...])
  Schemas:      (gcp.run.instances/discover :schema :gcp.run.instances.core/StopInstanceAsync {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.instances.core/client {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.v2/Instance {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.v2/StopInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.run.instances.core/StopInstanceAsync)
                (gcp.global/explain :gcp.run.instances.core/StopInstanceAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.instances.core/StopInstanceAsync}
  ([cmd]
   (g/check-return! (:returns core/StopInstanceAsync-command)
                    (core/execute! (core/->StopInstanceAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/StopInstanceAsync-command)
                    (core/execute! (core/->StopInstanceAsync [client request])))))

(defn update-instance-async
  "Asynchronously updates a Cloud Run Instance, returning a wrapped OperationFuture that yields the updated instance as EDN on @fut.

Semantics: Async · Update/Mutate

Preferred:
  (gcp.run.instances/update-instance-async {:instance {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/hello\"}]} :allowMissing true})
  (gcp.run.instances/update-instance-async nil {:instance {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/hello\"}]}})

Pitfalls:
  - Setting `allowMissing` to true requires `run.instances.create` IAM permissions if the instance does not already exist.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.run.instances/update-instance-async <cmd>)
    (gcp.run.instances/update-instance-async <request>)
  2 args:
    (gcp.run.instances/update-instance-async <client> <request>)

Parameters:
  <client>  :gcp.run.instances.core/client — A InstancesClient instance, InstancesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.instances.core/UpdateInstanceAsync — {:client :gcp.run.instances.core/client (opt), :op {:= :gcp.run.instances.core/UpdateInstanceAsync} (opt), :request :gcp.run.v2/UpdateInstanceRequest (req)}
  <request> :gcp.run.v2/UpdateInstanceRequest — Request message for updating an Instance.

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/Instance; g/operation-metadata -> :gcp.run.v2/Instance).

Examples:
  ;; Asynchronously update an instance using a request map
  (gcp.run.instances/update-instance-async {:instance {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/hello\"}]} :allowMissing true})
  ;; Asynchronously update an instance with default client explicitly specified
  (gcp.run.instances/update-instance-async nil {:instance {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/hello\"}]}})

See Also:
  Validate:     (gcp.run.instances/discover :validate 'update-instance-async [...])
  Schemas:      (gcp.run.instances/discover :schema :gcp.run.instances.core/UpdateInstanceAsync {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.instances.core/client {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.v2/Instance {:depth 2})
                (gcp.run.instances/discover :schema :gcp.run.v2/UpdateInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.run.instances.core/UpdateInstanceAsync)
                (gcp.global/explain :gcp.run.instances.core/UpdateInstanceAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.instances.core/UpdateInstanceAsync}
  ([cmd]
   (g/check-return! (:returns core/UpdateInstanceAsync-command)
                    (core/execute! (core/->UpdateInstanceAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateInstanceAsync-command)
                    (core/execute! (core/->UpdateInstanceAsync [client request])))))
