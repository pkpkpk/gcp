;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.revisions
  {:gcp.dev/facade-hash "2093cc3c-51f1-56d5-9cde-98df1467ebf1"}
  (:require
   [gcp.run.revisions.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.run.revisions."
  ([] (discovery/discover 'gcp.run.revisions))
  ([action & args] (apply discovery/discover 'gcp.run.revisions action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.run.revisions."
  []
  (manifest/build-info 'gcp.run.revisions))

#!----------------------------------------------------------------------------------------------------------------------
#! REVISIONS

(defn delete-revision-async
  "Deletes a Revision asynchronously, returning a wrapped OperationFuture that yields the deleted revision as EDN on @fut.

Semantics: Async · Destructive

Preferred:
  (gcp.run.revisions/delete-revision-async \"projects/my-project/locations/us-central1/services/my-service/revisions/my-revision\")
  (gcp.run.revisions/delete-revision-async {:name \"projects/my-project/locations/us-central1/services/my-service/revisions/my-revision\" :validateOnly true})

Arities:
  1 arg:
    (gcp.run.revisions/delete-revision-async <cmd>)
    (gcp.run.revisions/delete-revision-async <request>)
    (gcp.run.revisions/delete-revision-async <name>)
  2 args:
    (gcp.run.revisions/delete-revision-async <client> <request>)
    (gcp.run.revisions/delete-revision-async <client> <name>)

Parameters:
  <client>  :gcp.run.revisions.core/client — A RevisionsClient instance, RevisionsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.revisions.core/DeleteRevisionAsync — {:client :gcp.run.revisions.core/client (opt), :op {:= :gcp.run.revisions.core/DeleteRevisionAsync} (opt), :request :gcp.run.v2/DeleteRevisionRequest (req)}
  <name>    :string
  <request> :gcp.run.v2/DeleteRevisionRequest — Request message for deleting a retired Revision.

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/Revision; g/operation-metadata -> :gcp.run.v2/Revision).

Examples:
  ;; Delete a retired revision by name
  (gcp.run.revisions/delete-revision-async \"projects/my-project/locations/us-central1/services/my-service/revisions/my-revision\")
  ;; Delete a revision using a request map with validation
  (gcp.run.revisions/delete-revision-async {:name \"projects/my-project/locations/us-central1/services/my-service/revisions/my-revision\" :validateOnly true})

See Also:
  Validate:     (gcp.run.revisions/discover :validate 'delete-revision-async [...])
  Schemas:      (gcp.run.revisions/discover :schema :gcp.run.revisions.core/DeleteRevisionAsync {:depth 2})
                (gcp.run.revisions/discover :schema :gcp.run.revisions.core/client {:depth 2})
                (gcp.run.revisions/discover :schema :gcp.run.v2/DeleteRevisionRequest {:depth 2})
                (gcp.run.revisions/discover :schema :gcp.run.v2/Revision {:depth 2})
                (gcp.global/get-schema :gcp.run.revisions.core/DeleteRevisionAsync)
                (gcp.global/explain :gcp.run.revisions.core/DeleteRevisionAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.revisions.core/DeleteRevisionAsync}
  ([cmd]
   (g/check-return! (:returns core/DeleteRevisionAsync-command)
                    (core/execute! (core/->DeleteRevisionAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteRevisionAsync-command)
                    (core/execute! (core/->DeleteRevisionAsync [client request])))))

(defn get-revision
  "Gets information about a Cloud Run revision.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.run.revisions/get-revision \"projects/my-project/locations/us-central1/services/my-service/revisions/my-revision\")
  (gcp.run.revisions/get-revision {:name \"projects/my-project/locations/us-central1/services/my-service/revisions/my-revision\"})

Arities:
  1 arg:
    (gcp.run.revisions/get-revision <cmd>)
    (gcp.run.revisions/get-revision <request>)
    (gcp.run.revisions/get-revision <name>)
  2 args:
    (gcp.run.revisions/get-revision <client> <request>)
    (gcp.run.revisions/get-revision <client> <name>)

Parameters:
  <client>  :gcp.run.revisions.core/client — A RevisionsClient instance, RevisionsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.revisions.core/GetRevision — {:client :gcp.run.revisions.core/client (opt), :op {:= :gcp.run.revisions.core/GetRevision} (opt), :request :gcp.run.v2/GetRevisionRequest (req)}
  <name>    :string
  <request> :gcp.run.v2/GetRevisionRequest — Request message for obtaining a Revision by its full name.

Returns:
  :gcp.run.v2/Revision.

Examples:
  ;; Get revision by its full resource name string
  (gcp.run.revisions/get-revision \"projects/my-project/locations/us-central1/services/my-service/revisions/my-revision\")
  ;; Get revision using a request map
  (gcp.run.revisions/get-revision {:name \"projects/my-project/locations/us-central1/services/my-service/revisions/my-revision\"})

See Also:
  Validate:     (gcp.run.revisions/discover :validate 'get-revision [...])
  Schemas:      (gcp.run.revisions/discover :schema :gcp.run.revisions.core/GetRevision {:depth 2})
                (gcp.run.revisions/discover :schema :gcp.run.revisions.core/client {:depth 2})
                (gcp.run.revisions/discover :schema :gcp.run.v2/GetRevisionRequest {:depth 2})
                (gcp.run.revisions/discover :schema :gcp.run.v2/Revision {:depth 2})
                (gcp.global/get-schema :gcp.run.revisions.core/GetRevision)
                (gcp.global/explain :gcp.run.revisions.core/GetRevision <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.revisions.core/GetRevision}
  ([cmd]
   (g/check-return! (:returns core/GetRevision-command)
                    (core/execute! (core/->GetRevision [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetRevision-command)
                    (core/execute! (core/->GetRevision [client request])))))

(defn list-revisions
  "Lists Revisions from a given Service or location, sorted by creation time descending.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.run.revisions/list-revisions \"projects/my-project/locations/us-central1/services/my-service\")
  (gcp.run.revisions/list-revisions {:parent \"projects/my-project/locations/us-central1/services/my-service\" :pageSize 50})

Arities:
  1 arg:
    (gcp.run.revisions/list-revisions <cmd>)
    (gcp.run.revisions/list-revisions <request>)
    (gcp.run.revisions/list-revisions <parent>)
  2 args:
    (gcp.run.revisions/list-revisions <client> <request>)
    (gcp.run.revisions/list-revisions <client> <parent>)

Parameters:
  <client>  :gcp.run.revisions.core/client — A RevisionsClient instance, RevisionsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.revisions.core/ListRevisions — {:client :gcp.run.revisions.core/client (opt), :op {:= :gcp.run.revisions.core/ListRevisions} (opt), :request :gcp.run.v2/ListRevisionsRequest (req)}
  <parent>  :string
  <request> :gcp.run.v2/ListRevisionsRequest — Request message for retrieving a list of Revisions.

Returns:
  lazy-seq of :gcp.run.v2/Revision.

Examples:
  ;; List revisions for a service
  (gcp.run.revisions/list-revisions \"projects/my-project/locations/us-central1/services/my-service\")
  ;; List revisions with options
  (gcp.run.revisions/list-revisions {:parent \"projects/my-project/locations/us-central1/services/my-service\" :pageSize 10 :showDeleted true})

See Also:
  Validate:     (gcp.run.revisions/discover :validate 'list-revisions [...])
  Schemas:      (gcp.run.revisions/discover :schema :gcp.run.revisions.core/ListRevisions {:depth 2})
                (gcp.run.revisions/discover :schema :gcp.run.revisions.core/client {:depth 2})
                (gcp.run.revisions/discover :schema :gcp.run.v2/ListRevisionsRequest {:depth 2})
                (gcp.run.revisions/discover :schema :gcp.run.v2/Revision {:depth 2})
                (gcp.global/get-schema :gcp.run.revisions.core/ListRevisions)
                (gcp.global/explain :gcp.run.revisions.core/ListRevisions <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.revisions.core/ListRevisions}
  ([cmd]
   (g/check-return! (:returns core/ListRevisions-command)
                    (core/execute! (core/->ListRevisions [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListRevisions-command)
                    (core/execute! (core/->ListRevisions [client request])))))
