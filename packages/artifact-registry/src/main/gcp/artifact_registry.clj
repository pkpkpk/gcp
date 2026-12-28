;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry
  {:gcp.dev/facade-hash "06d4676e-1b1a-55d9-ae6a-0d02be24d1b2"}
  (:require
   [gcp.artifact-registry.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.artifact-registry."
  ([] (discovery/discover 'gcp.artifact-registry))
  ([action & args] (apply discovery/discover 'gcp.artifact-registry action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.artifact-registry."
  []
  (manifest/build-info 'gcp.artifact-registry))

#!----------------------------------------------------------------------------------------------------------------------
#! APT

(defn import-apt-artifacts-async
  "Imports Apt artifacts asynchronously from Google Cloud Storage into an Artifact Registry repository, returning a wrapped OperationFuture that yields the import response as EDN on @fut.

Semantics: Async · Create/Write

Preferred:
  (gcp.artifact-registry/import-apt-artifacts-async {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :gcsSource {:uris [\"gs://my-bucket/package.deb\"]}})
  (gcp.artifact-registry/import-apt-artifacts-async nil {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :gcsSource {:uris [\"gs://my-bucket/package.deb\"]}})

Pitfalls:
  - Imported artifacts that conflict with existing resources in the repository are silently ignored.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.artifact-registry/import-apt-artifacts-async <cmd>)
    (gcp.artifact-registry/import-apt-artifacts-async <request>)
  2 args:
    (gcp.artifact-registry/import-apt-artifacts-async <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/ImportAptArtifactsAsync — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/ImportAptArtifactsAsync} (opt), :request :gcp.artifact-registry.v1/ImportAptArtifactsRequest (req)}
  <request> :gcp.artifact-registry.v1/ImportAptArtifactsRequest — The request to import new apt artifacts.

Returns:
  wrapped OperationFuture (@fut -> :gcp.artifact-registry.v1/ImportAptArtifactsResponse; g/operation-metadata -> :gcp.artifact-registry.v1/ImportAptArtifactsMetadata).

Examples:
  ;; Import Apt package files from GCS into an Artifact Registry repository
  (gcp.artifact-registry/import-apt-artifacts-async
    {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\"
     :gcsSource {:uris [\"gs://my-bucket/package.deb\"]}})
  ;; Import Apt packages using explicit client config
  (gcp.artifact-registry/import-apt-artifacts-async
    nil
    {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\"
     :gcsSource {:uris [\"gs://my-bucket/package.deb\"] :useWildcards false}})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'import-apt-artifacts-async [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/ImportAptArtifactsAsync {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ImportAptArtifactsMetadata {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ImportAptArtifactsRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ImportAptArtifactsResponse {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/ImportAptArtifactsAsync)
                (gcp.global/explain :gcp.artifact-registry.core/ImportAptArtifactsAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/ImportAptArtifactsAsync}
  ([cmd]
   (g/check-return! (:returns core/ImportAptArtifactsAsync-command)
                    (core/execute! (core/->ImportAptArtifactsAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ImportAptArtifactsAsync-command)
                    (core/execute! (core/->ImportAptArtifactsAsync [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! ARTIFACTS

(defn export-artifact-async
  "Exports an artifact to a Cloud Storage bucket asynchronously, returning a wrapped OperationFuture that yields the export response as EDN on @fut.

Semantics: Async

Preferred:
  (gcp.artifact-registry/export-artifact-async {:request {:repository \"projects/my-project/locations/us-central1/repositories/my-repo\"}})

Pitfalls:
  - Only one of :gcsPath may be present.
  - Only one of :sourceTag or :sourceVersion may be present.
  - Requires a valid :repository in the format projects/{project}/locations/{location}/repositories/{repository}.

Arities:
  1 arg:
    (gcp.artifact-registry/export-artifact-async <cmd>)
    (gcp.artifact-registry/export-artifact-async <request>)
  2 args:
    (gcp.artifact-registry/export-artifact-async <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/ExportArtifactAsync — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/ExportArtifactAsync} (opt), :request :gcp.artifact-registry.v1/ExportArtifactRequest (req)}
  <request> :gcp.artifact-registry.v1/ExportArtifactRequest — The request for exporting an artifact to a destination.

Returns:
  wrapped OperationFuture (@fut -> :gcp.artifact-registry.v1/ExportArtifactResponse; g/operation-metadata -> :gcp.artifact-registry.v1/ExportArtifactMetadata).

Examples:
  ;; Export an artifact using a source version
  (gcp.artifact-registry/export-artifact-async {:request {:repository \"projects/my-project/locations/us-central1/repositories/my-repo\" :sourceVersion \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/1.0.0\"}})
  ;; Export an artifact with an explicit client and GCS destination path
  (gcp.artifact-registry/export-artifact-async nil {:repository \"projects/my-project/locations/us-central1/repositories/my-repo\" :sourceTag \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/tags/latest\" :gcsPath \"my-bucket/path\"})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'export-artifact-async [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/ExportArtifactAsync {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ExportArtifactMetadata {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ExportArtifactRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ExportArtifactResponse {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/ExportArtifactAsync)
                (gcp.global/explain :gcp.artifact-registry.core/ExportArtifactAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/ExportArtifactAsync}
  ([cmd]
   (g/check-return! (:returns core/ExportArtifactAsync-command)
                    (core/execute! (core/->ExportArtifactAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ExportArtifactAsync-command)
                    (core/execute! (core/->ExportArtifactAsync [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! ATTACHMENTS

(defn create-attachment-async
  "Creates an attachment for an Artifact Registry resource asynchronously, returning a wrapped OperationFuture that yields the created attachment as EDN on @fut.

Semantics: Async · Create/Write

Preferred:
  (gcp.artifact-registry/create-attachment-async {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :attachmentId \"my-attachment\" :attachment {:target \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/v1\" :files [\"projects/my-project/locations/us-central1/repositories/my-repo/files/sha256:12345\"]}})
  (gcp.artifact-registry/create-attachment-async {:request {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :attachmentId \"my-attachment\" :attachment {:target \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/v1\" :files [\"projects/my-project/locations/us-central1/repositories/my-repo/files/sha256:12345\"]}}})

Pitfalls:
  - Map keys must use exact camelCase keywords (e.g. `:attachmentId`, `:attachmentNamespace`).
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.artifact-registry/create-attachment-async <cmd>)
    (gcp.artifact-registry/create-attachment-async <request>)
  2 args:
    (gcp.artifact-registry/create-attachment-async <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/CreateAttachmentAsync — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/CreateAttachmentAsync} (opt), :request :gcp.artifact-registry.v1/CreateAttachmentRequest (req)}
  <request> :gcp.artifact-registry.v1/CreateAttachmentRequest — The request to create a new attachment.

Returns:
  wrapped OperationFuture (@fut -> :gcp.artifact-registry.v1/Attachment; g/operation-metadata -> :gcp.artifact-registry.v1/OperationMetadata).

Examples:
  ;; Asynchronously create an attachment and dereference for the EDN result
  @(gcp.artifact-registry/create-attachment-async
     {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\"
      :attachmentId \"sbom-attachment\"
      :attachment {:target \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/v1\"
                   :files [\"projects/my-project/locations/us-central1/repositories/my-repo/files/sha256:12345\"]
                   :type \"application/vnd.spdx+json\"}})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'create-attachment-async [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/CreateAttachmentAsync {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Attachment {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/CreateAttachmentRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/OperationMetadata {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/CreateAttachmentAsync)
                (gcp.global/explain :gcp.artifact-registry.core/CreateAttachmentAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/CreateAttachmentAsync}
  ([cmd]
   (g/check-return! (:returns core/CreateAttachmentAsync-command)
                    (core/execute! (core/->CreateAttachmentAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateAttachmentAsync-command)
                    (core/execute! (core/->CreateAttachmentAsync [client request])))))

(defn delete-attachment-async
  "Deletes an attachment asynchronously, returning a wrapped OperationFuture (@fut yields nil).

Semantics: Async · Destructive

Preferred:
  (gcp.artifact-registry/delete-attachment-async {:request {:name \"projects/my-project/locations/us-central1/repositories/my-repo/attachments/my-att\"}})
  (gcp.artifact-registry/delete-attachment-async \"projects/my-project/locations/us-central1/repositories/my-repo/attachments/my-att\")

Pitfalls:
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion (@fut yields nil; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.artifact-registry/delete-attachment-async <cmd>)
    (gcp.artifact-registry/delete-attachment-async <request>)
    (gcp.artifact-registry/delete-attachment-async <name>)
  2 args:
    (gcp.artifact-registry/delete-attachment-async <client> <request>)
    (gcp.artifact-registry/delete-attachment-async <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/DeleteAttachmentAsync — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/DeleteAttachmentAsync} (opt), :request :gcp.artifact-registry.v1/DeleteAttachmentRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/DeleteAttachmentRequest — The request to delete an attachment.

Returns:
  wrapped OperationFuture (@fut -> nil; g/operation-metadata -> :gcp.artifact-registry.v1/OperationMetadata).

Examples:
  ;; Delete an attachment by name asynchronously
  (gcp.artifact-registry/delete-attachment-async \"projects/my-project/locations/us-central1/repositories/my-repo/attachments/my-att\")

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'delete-attachment-async [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/DeleteAttachmentAsync {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/DeleteAttachmentRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/OperationMetadata {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/DeleteAttachmentAsync)
                (gcp.global/explain :gcp.artifact-registry.core/DeleteAttachmentAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/DeleteAttachmentAsync}
  ([cmd]
   (g/check-return! (:returns core/DeleteAttachmentAsync-command)
                    (core/execute! (core/->DeleteAttachmentAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteAttachmentAsync-command)
                    (core/execute! (core/->DeleteAttachmentAsync [client request])))))

(defn get-attachment
  "Gets an attachment.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.artifact-registry/get-attachment \"projects/my-project/locations/us-central1/repositories/my-repo/attachments/my-attachment\")
  (gcp.artifact-registry/get-attachment {:name \"projects/my-project/locations/us-central1/repositories/my-repo/attachments/my-attachment\"})

Arities:
  1 arg:
    (gcp.artifact-registry/get-attachment <cmd>)
    (gcp.artifact-registry/get-attachment <request>)
    (gcp.artifact-registry/get-attachment <name>)
  2 args:
    (gcp.artifact-registry/get-attachment <client> <request>)
    (gcp.artifact-registry/get-attachment <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/GetAttachment — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/GetAttachment} (opt), :request :gcp.artifact-registry.v1/GetAttachmentRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/GetAttachmentRequest — The request to retrieve an attachment.

Returns:
  :gcp.artifact-registry.v1/Attachment.

Examples:
  ;; Get an attachment by its resource name
  (gcp.artifact-registry/get-attachment \"projects/my-project/locations/us-central1/repositories/my-repo/attachments/my-attachment\")

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'get-attachment [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/GetAttachment {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Attachment {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/GetAttachmentRequest {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/GetAttachment)
                (gcp.global/explain :gcp.artifact-registry.core/GetAttachment <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/GetAttachment}
  ([cmd]
   (g/check-return! (:returns core/GetAttachment-command)
                    (core/execute! (core/->GetAttachment [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetAttachment-command)
                    (core/execute! (core/->GetAttachment [client request])))))

(defn list-attachments
  "Lists attachments.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.artifact-registry/list-attachments \"projects/my-project/locations/us-central1/repositories/my-repo\")
  (gcp.artifact-registry/list-attachments {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :pageSize 50})

Arities:
  1 arg:
    (gcp.artifact-registry/list-attachments <cmd>)
    (gcp.artifact-registry/list-attachments <request>)
    (gcp.artifact-registry/list-attachments <parent>)
  2 args:
    (gcp.artifact-registry/list-attachments <client> <request>)
    (gcp.artifact-registry/list-attachments <client> <parent>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/ListAttachments — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/ListAttachments} (opt), :request :gcp.artifact-registry.v1/ListAttachmentsRequest (req)}
  <parent>  :string
  <request> :gcp.artifact-registry.v1/ListAttachmentsRequest — The request to list attachments.

Returns:
  lazy-seq of :gcp.artifact-registry.v1/Attachment.

Examples:
  ;; List attachments for a repository
  (gcp.artifact-registry/list-attachments \"projects/my-project/locations/us-central1/repositories/my-repo\")
  ;; List attachments with filter and page size
  (gcp.artifact-registry/list-attachments {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :filter \"type=VULNERABILITY\" :pageSize 100})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'list-attachments [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/ListAttachments {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Attachment {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ListAttachmentsRequest {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/ListAttachments)
                (gcp.global/explain :gcp.artifact-registry.core/ListAttachments <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/ListAttachments}
  ([cmd]
   (g/check-return! (:returns core/ListAttachments-command)
                    (core/execute! (core/->ListAttachments [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListAttachments-command)
                    (core/execute! (core/->ListAttachments [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! DOCKER-IMAGES

(defn get-docker-image
  "Gets a docker image.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.artifact-registry/get-docker-image \"projects/my-project/locations/us-central1/repositories/my-repo/dockerImages/my-image:latest\")
  (gcp.artifact-registry/get-docker-image {:name \"projects/my-project/locations/us-central1/repositories/my-repo/dockerImages/my-image:latest\"})

Arities:
  1 arg:
    (gcp.artifact-registry/get-docker-image <cmd>)
    (gcp.artifact-registry/get-docker-image <request>)
    (gcp.artifact-registry/get-docker-image <name>)
  2 args:
    (gcp.artifact-registry/get-docker-image <client> <request>)
    (gcp.artifact-registry/get-docker-image <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/GetDockerImage — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/GetDockerImage} (opt), :request :gcp.artifact-registry.v1/GetDockerImageRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/GetDockerImageRequest — The request to get docker images.

Returns:
  :gcp.artifact-registry.v1/DockerImage.

Examples:
  ;; Get a docker image by its resource name
  (gcp.artifact-registry/get-docker-image \"projects/my-project/locations/us-central1/repositories/my-repo/dockerImages/my-image:latest\")

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'get-docker-image [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/GetDockerImage {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/DockerImage {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/GetDockerImageRequest {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/GetDockerImage)
                (gcp.global/explain :gcp.artifact-registry.core/GetDockerImage <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/GetDockerImage}
  ([cmd]
   (g/check-return! (:returns core/GetDockerImage-command)
                    (core/execute! (core/->GetDockerImage [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetDockerImage-command)
                    (core/execute! (core/->GetDockerImage [client request])))))

(defn list-docker-images
  "Lists docker images in the Artifact Registry.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.artifact-registry/list-docker-images \"projects/my-project/locations/us-central1/repositories/my-repo\")
  (gcp.artifact-registry/list-docker-images {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :pageSize 50})

Arities:
  1 arg:
    (gcp.artifact-registry/list-docker-images <cmd>)
    (gcp.artifact-registry/list-docker-images <request>)
    (gcp.artifact-registry/list-docker-images <parent>)
  2 args:
    (gcp.artifact-registry/list-docker-images <client> <request>)
    (gcp.artifact-registry/list-docker-images <client> <parent>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/ListDockerImages — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/ListDockerImages} (opt), :request :gcp.artifact-registry.v1/ListDockerImagesRequest (req)}
  <parent>  :string
  <request> :gcp.artifact-registry.v1/ListDockerImagesRequest — The request to list docker images.

Returns:
  lazy-seq of :gcp.artifact-registry.v1/DockerImage.

Examples:
  ;; List docker images by parent path string
  (gcp.artifact-registry/list-docker-images \"projects/my-project/locations/us-central1/repositories/my-repo\")
  ;; List docker images with a request map
  (gcp.artifact-registry/list-docker-images {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :pageSize 10})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'list-docker-images [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/ListDockerImages {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/DockerImage {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ListDockerImagesRequest {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/ListDockerImages)
                (gcp.global/explain :gcp.artifact-registry.core/ListDockerImages <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/ListDockerImages}
  ([cmd]
   (g/check-return! (:returns core/ListDockerImages-command)
                    (core/execute! (core/->ListDockerImages [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListDockerImages-command)
                    (core/execute! (core/->ListDockerImages [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! FILES

(defn delete-file-async
  "Deletes a file and all of its content asynchronously, returning a wrapped OperationFuture (@fut yields nil). Only allowed on generic repositories.

Semantics: Async · Destructive

Preferred:
  (gcp.artifact-registry/delete-file-async {:name \"projects/my-project/locations/us-central1/repositories/my-repo/files/my-file\"})
  (gcp.artifact-registry/delete-file-async nil {:name \"projects/my-project/locations/us-central1/repositories/my-repo/files/my-file\"})

Pitfalls:
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion (@fut yields nil; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.artifact-registry/delete-file-async <cmd>)
    (gcp.artifact-registry/delete-file-async <request>)
    (gcp.artifact-registry/delete-file-async <name>)
  2 args:
    (gcp.artifact-registry/delete-file-async <client> <request>)
    (gcp.artifact-registry/delete-file-async <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/DeleteFileAsync — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/DeleteFileAsync} (opt), :request :gcp.artifact-registry.v1/DeleteFileRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/DeleteFileRequest — The request to delete a file.

Returns:
  wrapped OperationFuture (@fut -> nil; g/operation-metadata -> :gcp.artifact-registry.v1/OperationMetadata).

Examples:
  ;; Delete a file asynchronously using a request map
  (gcp.artifact-registry/delete-file-async {:name \"projects/my-project/locations/us-central1/repositories/my-repo/files/my-file\"})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'delete-file-async [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/DeleteFileAsync {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/DeleteFileRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/OperationMetadata {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/DeleteFileAsync)
                (gcp.global/explain :gcp.artifact-registry.core/DeleteFileAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/DeleteFileAsync}
  ([cmd]
   (g/check-return! (:returns core/DeleteFileAsync-command)
                    (core/execute! (core/->DeleteFileAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteFileAsync-command)
                    (core/execute! (core/->DeleteFileAsync [client request])))))

(defn get-file
  "Gets a file from Artifact Registry.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.artifact-registry/get-file \"projects/my-project/locations/us-central1/repositories/my-repo/files/my-file\")
  (gcp.artifact-registry/get-file {:name \"projects/my-project/locations/us-central1/repositories/my-repo/files/my-file\"})

Arities:
  1 arg:
    (gcp.artifact-registry/get-file <cmd>)
    (gcp.artifact-registry/get-file <request>)
    (gcp.artifact-registry/get-file <name>)
  2 args:
    (gcp.artifact-registry/get-file <client> <request>)
    (gcp.artifact-registry/get-file <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/GetFile — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/GetFile} (opt), :request :gcp.artifact-registry.v1/GetFileRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/GetFileRequest — The request to retrieve a file.

Returns:
  :gcp.artifact-registry.v1/File.

Examples:
  ;; Retrieve a file by its resource name
  (gcp.artifact-registry/get-file \"projects/my-project/locations/us-central1/repositories/my-repo/files/my-file\")

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'get-file [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/GetFile {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/File {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/GetFileRequest {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/GetFile)
                (gcp.global/explain :gcp.artifact-registry.core/GetFile <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/GetFile}
  ([cmd]
   (g/check-return! (:returns core/GetFile-command)
                    (core/execute! (core/->GetFile [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetFile-command)
                    (core/execute! (core/->GetFile [client request])))))

(defn list-files
  "Lists files within an Artifact Registry repository.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.artifact-registry/list-files \"projects/my-project/locations/us-central1/repositories/my-repo\")
  (gcp.artifact-registry/list-files {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\"})

Pitfalls:
  - Returns a lazy sequence or iterable wrapper; pagination may be required for large result sets via pageToken.
  - The parent string must follow the format projects/{project}/locations/{location}/repositories/{repository}.

Arities:
  1 arg:
    (gcp.artifact-registry/list-files <cmd>)
    (gcp.artifact-registry/list-files <request>)
    (gcp.artifact-registry/list-files <parent>)
  2 args:
    (gcp.artifact-registry/list-files <client> <request>)
    (gcp.artifact-registry/list-files <client> <parent>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/ListFiles — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/ListFiles} (opt), :request :gcp.artifact-registry.v1/ListFilesRequest (req)}
  <parent>  :string
  <request> :gcp.artifact-registry.v1/ListFilesRequest — The request to list files.

Returns:
  lazy-seq of :gcp.artifact-registry.v1/File.

Examples:
  ;; List files in a repository with a filter
  (gcp.artifact-registry/list-files {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :filter \"name=\\\"projects/my-project/locations/us-central1/repositories/my-repo/files/my-file.txt\\\"\"})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'list-files [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/ListFiles {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/File {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ListFilesRequest {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/ListFiles)
                (gcp.global/explain :gcp.artifact-registry.core/ListFiles <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/ListFiles}
  ([cmd]
   (g/check-return! (:returns core/ListFiles-command)
                    (core/execute! (core/->ListFiles [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListFiles-command)
                    (core/execute! (core/->ListFiles [client request])))))

(defn update-file
  "Updates a file in Artifact Registry using an update mask to specify which fields to replace.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.artifact-registry/update-file {:file {:name \"projects/my-project/locations/us-central1/repositories/my-repo/files/my-file.txt\" :annotations {\"env\" \"prod\"}} :updateMask [\"annotations\"]})
  (gcp.artifact-registry/update-file nil {:file {:name \"projects/my-project/locations/us-central1/repositories/my-repo/files/my-file.txt\" :annotations {\"env\" \"prod\"}} :updateMask [\"annotations\"]})

Pitfalls:
  - Both `:file` and `:updateMask` are required in the request map.
  - `:updateMask` must be a vector of field path strings (e.g., `[\"annotations\"]`).

Arities:
  1 arg:
    (gcp.artifact-registry/update-file <cmd>)
    (gcp.artifact-registry/update-file <request>)
  2 args:
    (gcp.artifact-registry/update-file <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/UpdateFile — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/UpdateFile} (opt), :request :gcp.artifact-registry.v1/UpdateFileRequest (req)}
  <request> :gcp.artifact-registry.v1/UpdateFileRequest — The request to update a file.

Returns:
  :gcp.artifact-registry.v1/File.

Examples:
  ;; Update a file's annotations in Artifact Registry
  (gcp.artifact-registry/update-file
   {:file {:name \"projects/my-project/locations/us-central1/repositories/my-repo/files/my-file.txt\"
          :annotations {\"env\" \"prod\"}}
    :updateMask [\"annotations\"]})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'update-file [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/UpdateFile {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/File {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/UpdateFileRequest {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/UpdateFile)
                (gcp.global/explain :gcp.artifact-registry.core/UpdateFile <args>)
  Docs:         https://developers.google.com/protocol-buffers/docs/reference/google.protobuf#fieldmask
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/UpdateFile}
  ([cmd]
   (g/check-return! (:returns core/UpdateFile-command)
                    (core/execute! (core/->UpdateFile [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateFile-command)
                    (core/execute! (core/->UpdateFile [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! IAM

(defn get-iam-policy
  "Gets the IAM policy for a given resource.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.artifact-registry/get-iam-policy \"projects/my-project/locations/us-central1/repositories/my-repo\")
  (gcp.artifact-registry/get-iam-policy nil {:resource \"projects/my-project/locations/us-central1/repositories/my-repo\"})

Arities:
  1 arg:
    (gcp.artifact-registry/get-iam-policy <cmd>)
    (gcp.artifact-registry/get-iam-policy <request>)
    (gcp.artifact-registry/get-iam-policy <resource>)
  2 args:
    (gcp.artifact-registry/get-iam-policy <client> <request>)
    (gcp.artifact-registry/get-iam-policy <client> <resource>)

Parameters:
  <client>   :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>      :gcp.artifact-registry.core/GetIamPolicy — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/GetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest (req)}
  <request>  :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest
  <resource> :string

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  (gcp.artifact-registry/get-iam-policy \"projects/my-project/locations/us-central1/repositories/my-repo\")
  (gcp.artifact-registry/get-iam-policy {:request {:resource \"projects/my-project/locations/us-central1/repositories/my-repo\"}})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/GetIamPolicy {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/GetIamPolicy)
                (gcp.global/explain :gcp.artifact-registry.core/GetIamPolicy <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/GetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [client request])))))

(defn set-iam-policy
  "Updates the IAM policy for a specified Artifact Registry resource, replacing the existing policy.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.artifact-registry/set-iam-policy {:request {:resource \"projects/my-project/locations/us-central1/repositories/my-repo\" :policy {:bindings [{:role \"roles/artifactregistry.reader\" :members [\"user:alice@example.com\"]}] :etag (com.google.protobuf.ByteString/copyFromUtf8 \"\") :version 1}}})
  (gcp.artifact-registry/set-iam-policy nil {:resource \"projects/my-project/locations/us-central1/repositories/my-repo\" :policy {:bindings [{:role \"roles/artifactregistry.reader\" :members [\"user:alice@example.com\"]}] :etag (com.google.protobuf.ByteString/copyFromUtf8 \"\") :version 1}})

Pitfalls:
  - Updating an IAM policy replaces the existing policy entirely; any bindings omitted from the request policy will be removed.
  - Concurrency control relies on the policy :etag; an outdated etag may result in overwriting concurrent updates or rejection by GCP.
  - :resource must be a fully qualified resource string, such as \"projects/my-project/locations/us-central1/repositories/my-repo\".

Arities:
  1 arg:
    (gcp.artifact-registry/set-iam-policy <cmd>)
    (gcp.artifact-registry/set-iam-policy <request>)
  2 args:
    (gcp.artifact-registry/set-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/SetIamPolicy — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/SetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Update the IAM policy for a repository using the 1-arg command map
  (gcp.artifact-registry/set-iam-policy {:request {:resource \"projects/my-project/locations/us-central1/repositories/my-repo\" :policy {:bindings [{:role \"roles/artifactregistry.reader\" :members [\"user:alice@example.com\"]}] :etag (com.google.protobuf.ByteString/copyFromUtf8 \"\") :version 1}}})
  ;; Update the IAM policy for a repository using the default client (2-arg form)
  (gcp.artifact-registry/set-iam-policy nil {:resource \"projects/my-project/locations/us-central1/repositories/my-repo\" :policy {:bindings [{:role \"roles/artifactregistry.reader\" :members [\"user:alice@example.com\"]}] :etag (com.google.protobuf.ByteString/copyFromUtf8 \"\") :version 1}})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'set-iam-policy [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/SetIamPolicy {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/SetIamPolicy)
                (gcp.global/explain :gcp.artifact-registry.core/SetIamPolicy <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/SetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [client request])))))

(defn test-iam-permissions
  "Tests whether the caller holds the specified IAM permissions on an Artifact Registry resource.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.artifact-registry/test-iam-permissions {:resource \"projects/my-project/locations/us-central1/repositories/my-repo\" :permissions [\"artifactregistry.repositories.get\"]})
  (gcp.artifact-registry/test-iam-permissions nil {:resource \"projects/my-project/locations/us-central1/repositories/my-repo\" :permissions [\"artifactregistry.repositories.get\"]})

Pitfalls:
  - Resource strings must be fully qualified GCP resource names (e.g., 'projects/PROJECT/locations/LOCATION/repositories/REPOSITORY').
  - Returns only the subset of requested permissions that the caller actually possesses; ungranted permissions are omitted from the response.

Arities:
  1 arg:
    (gcp.artifact-registry/test-iam-permissions <cmd>)
    (gcp.artifact-registry/test-iam-permissions <request>)
  2 args:
    (gcp.artifact-registry/test-iam-permissions <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/TestIamPermissions — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/TestIamPermissions} (opt), :request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest

Returns:
  :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse.

Examples:
  ;; Test IAM permissions on an Artifact Registry repository
  (gcp.artifact-registry/test-iam-permissions
   {:resource \"projects/my-project/locations/us-central1/repositories/my-repo\"
    :permissions [\"artifactregistry.repositories.get\"]})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'test-iam-permissions [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/TestIamPermissions {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/TestIamPermissions)
                (gcp.global/explain :gcp.artifact-registry.core/TestIamPermissions <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/TestIamPermissions}
  ([cmd]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [cmd]))))
  ([client request]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! LOCATIONS

(defn get-location
  "Gets information about a location in Artifact Registry.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.artifact-registry/get-location {:name \"projects/my-project/locations/us-central1\"})
  (gcp.artifact-registry/get-location nil {:name \"projects/my-project/locations/us-central1\"})

Arities:
  1 arg:
    (gcp.artifact-registry/get-location <cmd>)
    (gcp.artifact-registry/get-location <request>)
    (gcp.artifact-registry/get-location <name>)
  2 args:
    (gcp.artifact-registry/get-location <client> <request>)
    (gcp.artifact-registry/get-location <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/GetLocation — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/GetLocation} (opt), :request :gcp.foreign.com.google.cloud.location/GetLocationRequest (req)}
  <name>    :string
  <request> :gcp.foreign.com.google.cloud.location/GetLocationRequest

Returns:
  :gcp.foreign.com.google.cloud.location/Location.

Examples:
  ;; Get location details
  (gcp.artifact-registry/get-location {:name \"projects/my-project/locations/us-central1\"})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'get-location [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/GetLocation {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.foreign.com.google.cloud.location/GetLocationRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.foreign.com.google.cloud.location/Location {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/GetLocation)
                (gcp.global/explain :gcp.artifact-registry.core/GetLocation <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/GetLocation}
  ([cmd]
   (g/check-return! (:returns core/GetLocation-command)
                    (core/execute! (core/->GetLocation [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetLocation-command)
                    (core/execute! (core/->GetLocation [client request])))))

(defn list-locations
  "Lists information about the supported locations for an Artifact Registry service.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.artifact-registry/list-locations {:name \"projects/my-project\" :filter \"\" :pageSize 50 :pageToken \"\"})
  (gcp.artifact-registry/list-locations nil {:name \"projects/my-project\" :filter \"\" :pageSize 50 :pageToken \"\"})

Pitfalls:
  - Returns a lazy sequence or pager object; ensure iteration handles pagination tokens correctly.
  - Java camelCase keys are required in the request map (:pageSize, :pageToken).
  - Fails if the parent resource name is malformed or unauthorized.

Arities:
  1 arg:
    (gcp.artifact-registry/list-locations <cmd>)
    (gcp.artifact-registry/list-locations <request>)
  2 args:
    (gcp.artifact-registry/list-locations <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/ListLocations — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/ListLocations} (opt), :request :gcp.foreign.com.google.cloud.location/ListLocationsRequest (req)}
  <request> :gcp.foreign.com.google.cloud.location/ListLocationsRequest

Returns:
  lazy-seq of :gcp.foreign.com.google.cloud.location/Location.

Examples:
  ;; List locations for a specific project
  (gcp.artifact-registry/list-locations {:name \"projects/my-project\" :filter \"\" :pageSize 10 :pageToken \"\"})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'list-locations [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/ListLocations {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.foreign.com.google.cloud.location/ListLocationsRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.foreign.com.google.cloud.location/Location {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/ListLocations)
                (gcp.global/explain :gcp.artifact-registry.core/ListLocations <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/ListLocations}
  ([cmd]
   (g/check-return! (:returns core/ListLocations-command)
                    (core/execute! (core/->ListLocations [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListLocations-command)
                    (core/execute! (core/->ListLocations [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! MAVEN-ARTIFACTS

(defn get-maven-artifact
  "Gets a maven artifact.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.artifact-registry/get-maven-artifact \"projects/my-project/locations/us-central1/repositories/my-repo/mavenArtifacts/my-artifact\")
  (gcp.artifact-registry/get-maven-artifact {:name \"projects/my-project/locations/us-central1/repositories/my-repo/mavenArtifacts/my-artifact\"})

Arities:
  1 arg:
    (gcp.artifact-registry/get-maven-artifact <cmd>)
    (gcp.artifact-registry/get-maven-artifact <request>)
    (gcp.artifact-registry/get-maven-artifact <name>)
  2 args:
    (gcp.artifact-registry/get-maven-artifact <client> <request>)
    (gcp.artifact-registry/get-maven-artifact <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/GetMavenArtifact — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/GetMavenArtifact} (opt), :request :gcp.artifact-registry.v1/GetMavenArtifactRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/GetMavenArtifactRequest — The request to get maven artifacts.

Returns:
  :gcp.artifact-registry.v1/MavenArtifact.

Examples:
  ;; Get a maven artifact by its resource name
  (gcp.artifact-registry/get-maven-artifact \"projects/my-project/locations/us-central1/repositories/my-repo/mavenArtifacts/my-artifact\")

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'get-maven-artifact [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/GetMavenArtifact {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/GetMavenArtifactRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/MavenArtifact {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/GetMavenArtifact)
                (gcp.global/explain :gcp.artifact-registry.core/GetMavenArtifact <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/GetMavenArtifact}
  ([cmd]
   (g/check-return! (:returns core/GetMavenArtifact-command)
                    (core/execute! (core/->GetMavenArtifact [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetMavenArtifact-command)
                    (core/execute! (core/->GetMavenArtifact [client request])))))

(defn list-maven-artifacts
  "Lists maven artifacts.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.artifact-registry/list-maven-artifacts \"projects/my-project/locations/us-central1/repositories/my-repo\")
  (gcp.artifact-registry/list-maven-artifacts {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\"})
  (gcp.artifact-registry/list-maven-artifacts nil {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\"})

Arities:
  1 arg:
    (gcp.artifact-registry/list-maven-artifacts <cmd>)
    (gcp.artifact-registry/list-maven-artifacts <request>)
    (gcp.artifact-registry/list-maven-artifacts <parent>)
  2 args:
    (gcp.artifact-registry/list-maven-artifacts <client> <request>)
    (gcp.artifact-registry/list-maven-artifacts <client> <parent>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/ListMavenArtifacts — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/ListMavenArtifacts} (opt), :request :gcp.artifact-registry.v1/ListMavenArtifactsRequest (req)}
  <parent>  :string
  <request> :gcp.artifact-registry.v1/ListMavenArtifactsRequest — The request to list maven artifacts.

Returns:
  lazy-seq of :gcp.artifact-registry.v1/MavenArtifact.

Examples:
  (gcp.artifact-registry/list-maven-artifacts \"projects/my-project/locations/us-central1/repositories/my-repo\")
  (gcp.artifact-registry/list-maven-artifacts {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :pageSize 50})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'list-maven-artifacts [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/ListMavenArtifacts {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ListMavenArtifactsRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/MavenArtifact {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/ListMavenArtifacts)
                (gcp.global/explain :gcp.artifact-registry.core/ListMavenArtifacts <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/ListMavenArtifacts}
  ([cmd]
   (g/check-return! (:returns core/ListMavenArtifacts-command)
                    (core/execute! (core/->ListMavenArtifacts [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListMavenArtifacts-command)
                    (core/execute! (core/->ListMavenArtifacts [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! NPM-PACKAGES

(defn get-npm-package
  "Gets an npm package from Artifact Registry.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.artifact-registry/get-npm-package \"projects/my-project/locations/us-central1/repositories/my-repo/npmPackages/my-package\")
  (gcp.artifact-registry/get-npm-package {:name \"projects/my-project/locations/us-central1/repositories/my-repo/npmPackages/my-package\"})

Arities:
  1 arg:
    (gcp.artifact-registry/get-npm-package <cmd>)
    (gcp.artifact-registry/get-npm-package <request>)
    (gcp.artifact-registry/get-npm-package <name>)
  2 args:
    (gcp.artifact-registry/get-npm-package <client> <request>)
    (gcp.artifact-registry/get-npm-package <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/GetNpmPackage — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/GetNpmPackage} (opt), :request :gcp.artifact-registry.v1/GetNpmPackageRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/GetNpmPackageRequest — The request to get npm packages.

Returns:
  :gcp.artifact-registry.v1/NpmPackage.

Examples:
  ;; Get an npm package by resource name string
  (gcp.artifact-registry/get-npm-package \"projects/my-project/locations/us-central1/repositories/my-repo/npmPackages/my-package\")
  ;; Get an npm package using a request map
  (gcp.artifact-registry/get-npm-package {:name \"projects/my-project/locations/us-central1/repositories/my-repo/npmPackages/my-package\"})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'get-npm-package [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/GetNpmPackage {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/GetNpmPackageRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/NpmPackage {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/GetNpmPackage)
                (gcp.global/explain :gcp.artifact-registry.core/GetNpmPackage <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/GetNpmPackage}
  ([cmd]
   (g/check-return! (:returns core/GetNpmPackage-command)
                    (core/execute! (core/->GetNpmPackage [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetNpmPackage-command)
                    (core/execute! (core/->GetNpmPackage [client request])))))

(defn list-npm-packages
  "Lists npm packages.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.artifact-registry/list-npm-packages \"projects/my-project/locations/us-central1/repositories/my-repo\")
  (gcp.artifact-registry/list-npm-packages {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :pageSize 50})

Pitfalls:
  - Returns a lazy sequence or pager that may make remote network calls upon iteration.
  - Ensure parent resource name is fully qualified (e.g., projects/.../locations/.../repositories/...)

Arities:
  1 arg:
    (gcp.artifact-registry/list-npm-packages <cmd>)
    (gcp.artifact-registry/list-npm-packages <request>)
    (gcp.artifact-registry/list-npm-packages <parent>)
  2 args:
    (gcp.artifact-registry/list-npm-packages <client> <request>)
    (gcp.artifact-registry/list-npm-packages <client> <parent>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/ListNpmPackages — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/ListNpmPackages} (opt), :request :gcp.artifact-registry.v1/ListNpmPackagesRequest (req)}
  <parent>  :string
  <request> :gcp.artifact-registry.v1/ListNpmPackagesRequest — The request to list npm packages.

Returns:
  lazy-seq of :gcp.artifact-registry.v1/NpmPackage.

Examples:
  (let [packages (gcp.artifact-registry/list-npm-packages \"projects/my-project/locations/us-central1/repositories/my-repo\")]
    (vec packages))

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'list-npm-packages [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/ListNpmPackages {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ListNpmPackagesRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/NpmPackage {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/ListNpmPackages)
                (gcp.global/explain :gcp.artifact-registry.core/ListNpmPackages <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/ListNpmPackages}
  ([cmd]
   (g/check-return! (:returns core/ListNpmPackages-command)
                    (core/execute! (core/->ListNpmPackages [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListNpmPackages-command)
                    (core/execute! (core/->ListNpmPackages [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! PACKAGES

(defn delete-package-async
  "Deletes a package and all of its versions and tags asynchronously, returning a wrapped OperationFuture (@fut yields nil).

Semantics: Async · Destructive

Preferred:
  (gcp.artifact-registry/delete-package-async \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package\")
  (gcp.artifact-registry/delete-package-async {:request {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package\"}})

Pitfalls:
  - Destructive operation: permanently deletes the package along with all contained versions and tags.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion (@fut yields nil; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.artifact-registry/delete-package-async <cmd>)
    (gcp.artifact-registry/delete-package-async <request>)
    (gcp.artifact-registry/delete-package-async <name>)
  2 args:
    (gcp.artifact-registry/delete-package-async <client> <request>)
    (gcp.artifact-registry/delete-package-async <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/DeletePackageAsync — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/DeletePackageAsync} (opt), :request :gcp.artifact-registry.v1/DeletePackageRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/DeletePackageRequest — The request to delete a package.

Returns:
  wrapped OperationFuture (@fut -> nil; g/operation-metadata -> :gcp.artifact-registry.v1/OperationMetadata).

Examples:
  ;; Delete a package by name string
  (gcp.artifact-registry/delete-package-async \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package\")
  ;; Delete a package via request map
  (gcp.artifact-registry/delete-package-async {:request {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package\"}})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'delete-package-async [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/DeletePackageAsync {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/DeletePackageRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/OperationMetadata {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/DeletePackageAsync)
                (gcp.global/explain :gcp.artifact-registry.core/DeletePackageAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/DeletePackageAsync}
  ([cmd]
   (g/check-return! (:returns core/DeletePackageAsync-command)
                    (core/execute! (core/->DeletePackageAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeletePackageAsync-command)
                    (core/execute! (core/->DeletePackageAsync [client request])))))

(defn get-package
  "Gets a package from Artifact Registry.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.artifact-registry/get-package \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg\")
  (gcp.artifact-registry/get-package {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg\"})

Arities:
  1 arg:
    (gcp.artifact-registry/get-package <cmd>)
    (gcp.artifact-registry/get-package <request>)
    (gcp.artifact-registry/get-package <name>)
  2 args:
    (gcp.artifact-registry/get-package <client> <request>)
    (gcp.artifact-registry/get-package <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/GetPackage — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/GetPackage} (opt), :request :gcp.artifact-registry.v1/GetPackageRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/GetPackageRequest — The request to retrieve a package.

Returns:
  :gcp.artifact-registry.v1/Package.

Examples:
  ;; Get a package by its resource name
  (gcp.artifact-registry/get-package \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg\")

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'get-package [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/GetPackage {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/GetPackageRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Package {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/GetPackage)
                (gcp.global/explain :gcp.artifact-registry.core/GetPackage <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/GetPackage}
  ([cmd]
   (g/check-return! (:returns core/GetPackage-command)
                    (core/execute! (core/->GetPackage [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetPackage-command)
                    (core/execute! (core/->GetPackage [client request])))))

(defn list-packages
  "Lists packages in an Artifact Registry repository.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.artifact-registry/list-packages \"projects/my-project/locations/us-central1/repositories/my-repo\")
  (gcp.artifact-registry/list-packages nil {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\"})

Arities:
  1 arg:
    (gcp.artifact-registry/list-packages <cmd>)
    (gcp.artifact-registry/list-packages <request>)
    (gcp.artifact-registry/list-packages <parent>)
  2 args:
    (gcp.artifact-registry/list-packages <client> <request>)
    (gcp.artifact-registry/list-packages <client> <parent>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/ListPackages — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/ListPackages} (opt), :request :gcp.artifact-registry.v1/ListPackagesRequest (req)}
  <parent>  :string
  <request> :gcp.artifact-registry.v1/ListPackagesRequest — The request to list packages.

Returns:
  lazy-seq of :gcp.artifact-registry.v1/Package.

Examples:
  ;; List packages in a repository
  (gcp.artifact-registry/list-packages \"projects/my-project/locations/us-central1/repositories/my-repo\")
  ;; List packages with a filter and page size
  (gcp.artifact-registry/list-packages {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :pageSize 50 :filter \"name=\\\"my-package\\\"\"})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'list-packages [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/ListPackages {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ListPackagesRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Package {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/ListPackages)
                (gcp.global/explain :gcp.artifact-registry.core/ListPackages <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/ListPackages}
  ([cmd]
   (g/check-return! (:returns core/ListPackages-command)
                    (core/execute! (core/->ListPackages [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListPackages-command)
                    (core/execute! (core/->ListPackages [client request])))))

(defn update-package
  "Updates a package's metadata in Artifact Registry.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.artifact-registry/update-package {:package {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg\" :displayName \"Updated Package Name\"} :updateMask [\"displayName\"]})
  (gcp.artifact-registry/update-package nil {:package {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg\" :displayName \"Updated Package Name\"} :updateMask [\"displayName\"]})

Pitfalls:
  - Must specify an `:updateMask` vector (e.g., `[\"displayName\"]`) to indicate which fields should be updated.
  - Map keys must be camelCase keywords (e.g. `:displayName`, `:updateMask`).

Arities:
  1 arg:
    (gcp.artifact-registry/update-package <cmd>)
    (gcp.artifact-registry/update-package <request>)
  2 args:
    (gcp.artifact-registry/update-package <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/UpdatePackage — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/UpdatePackage} (opt), :request :gcp.artifact-registry.v1/UpdatePackageRequest (req)}
  <request> :gcp.artifact-registry.v1/UpdatePackageRequest — The request to update a package.

Returns:
  :gcp.artifact-registry.v1/Package.

Examples:
  ;; Update package display name using request map
  (gcp.artifact-registry/update-package {:package {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg\" :displayName \"Updated Package Name\"} :updateMask [\"displayName\"]})
  ;; => {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg\", :displayName \"Updated Package Name\"}

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'update-package [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/UpdatePackage {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Package {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/UpdatePackageRequest {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/UpdatePackage)
                (gcp.global/explain :gcp.artifact-registry.core/UpdatePackage <args>)
  Docs:         https://developers.google.com/protocol-buffers/docs/reference/google.protobuf#fieldmask
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/UpdatePackage}
  ([cmd]
   (g/check-return! (:returns core/UpdatePackage-command)
                    (core/execute! (core/->UpdatePackage [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdatePackage-command)
                    (core/execute! (core/->UpdatePackage [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! PYTHON-PACKAGES

(defn get-python-package
  "Gets a python package.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.artifact-registry/get-python-package {:request {:name \"projects/my-project/locations/us-central1/repositories/my-repo/pythonPackages/my-package\"}})
  (gcp.artifact-registry/get-python-package \"projects/my-project/locations/us-central1/repositories/my-repo/pythonPackages/my-package\")

Arities:
  1 arg:
    (gcp.artifact-registry/get-python-package <cmd>)
    (gcp.artifact-registry/get-python-package <request>)
    (gcp.artifact-registry/get-python-package <name>)
  2 args:
    (gcp.artifact-registry/get-python-package <client> <request>)
    (gcp.artifact-registry/get-python-package <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/GetPythonPackage — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/GetPythonPackage} (opt), :request :gcp.artifact-registry.v1/GetPythonPackageRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/GetPythonPackageRequest — The request to get python packages.

Returns:
  :gcp.artifact-registry.v1/PythonPackage.

Examples:
  ;; Get a Python package by its resource name
  (gcp.artifact-registry/get-python-package \"projects/my-project/locations/us-central1/repositories/my-repo/pythonPackages/my-package\")

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'get-python-package [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/GetPythonPackage {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/GetPythonPackageRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/PythonPackage {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/GetPythonPackage)
                (gcp.global/explain :gcp.artifact-registry.core/GetPythonPackage <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/GetPythonPackage}
  ([cmd]
   (g/check-return! (:returns core/GetPythonPackage-command)
                    (core/execute! (core/->GetPythonPackage [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetPythonPackage-command)
                    (core/execute! (core/->GetPythonPackage [client request])))))

(defn list-python-packages
  "Lists python packages in an Artifact Registry repository.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.artifact-registry/list-python-packages \"projects/my-project/locations/us-central1/repositories/my-repo\")
  (gcp.artifact-registry/list-python-packages {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\"})

Pitfalls:
  - Returns a lazy sequence or paged response; ensure network I/O exceptions are handled appropriately.

Arities:
  1 arg:
    (gcp.artifact-registry/list-python-packages <cmd>)
    (gcp.artifact-registry/list-python-packages <request>)
    (gcp.artifact-registry/list-python-packages <parent>)
  2 args:
    (gcp.artifact-registry/list-python-packages <client> <request>)
    (gcp.artifact-registry/list-python-packages <client> <parent>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/ListPythonPackages — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/ListPythonPackages} (opt), :request :gcp.artifact-registry.v1/ListPythonPackagesRequest (req)}
  <parent>  :string
  <request> :gcp.artifact-registry.v1/ListPythonPackagesRequest — The request to list python packages.

Returns:
  lazy-seq of :gcp.artifact-registry.v1/PythonPackage.

Examples:
  ;; List python packages by parent resource name string
  (gcp.artifact-registry/list-python-packages \"projects/my-project/locations/us-central1/repositories/my-repo\")
  ;; List python packages using a request map with pagination
  (gcp.artifact-registry/list-python-packages {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :pageSize 50})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'list-python-packages [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/ListPythonPackages {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ListPythonPackagesRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/PythonPackage {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/ListPythonPackages)
                (gcp.global/explain :gcp.artifact-registry.core/ListPythonPackages <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/ListPythonPackages}
  ([cmd]
   (g/check-return! (:returns core/ListPythonPackages-command)
                    (core/execute! (core/->ListPythonPackages [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListPythonPackages-command)
                    (core/execute! (core/->ListPythonPackages [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! REPOSITORIES

(defn create-repository-async
  "Asynchronously creates a repository in the specified project and location, returning a wrapped OperationFuture that yields the created repository as EDN on @fut.

Semantics: Async · Create/Write

Preferred:
  (gcp.artifact-registry/create-repository-async {:parent \"projects/my-project/locations/us-central1\" :repositoryId \"my-repo\" :repository {:format \"DOCKER\"}})
  (gcp.artifact-registry/create-repository-async nil {:parent \"projects/my-project/locations/us-central1\" :repositoryId \"my-repo\" :repository {:format \"DOCKER\"}})

Pitfalls:
  - Request maps require camelCase keys (`:parent`, `:repositoryId`, `:repository`).
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.artifact-registry/create-repository-async <cmd>)
    (gcp.artifact-registry/create-repository-async <request>)
  2 args:
    (gcp.artifact-registry/create-repository-async <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/CreateRepositoryAsync — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/CreateRepositoryAsync} (opt), :request :gcp.artifact-registry.v1/CreateRepositoryRequest (req)}
  <request> :gcp.artifact-registry.v1/CreateRepositoryRequest — The request to create a new repository.

Returns:
  wrapped OperationFuture (@fut -> :gcp.artifact-registry.v1/Repository; g/operation-metadata -> :gcp.artifact-registry.v1/OperationMetadata).

Examples:
  ;; Asynchronously create a Docker repository and dereference for the EDN result
  @(gcp.artifact-registry/create-repository-async
     {:parent \"projects/my-project/locations/us-central1\"
      :repositoryId \"my-docker-repo\"
      :repository {:format \"DOCKER\"
                   :description \"My Docker repository\"}})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'create-repository-async [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/CreateRepositoryAsync {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/CreateRepositoryRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/OperationMetadata {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Repository {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/CreateRepositoryAsync)
                (gcp.global/explain :gcp.artifact-registry.core/CreateRepositoryAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/CreateRepositoryAsync}
  ([cmd]
   (g/check-return! (:returns core/CreateRepositoryAsync-command)
                    (core/execute! (core/->CreateRepositoryAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateRepositoryAsync-command)
                    (core/execute! (core/->CreateRepositoryAsync [client request])))))

(defn delete-repository-async
  "Deletes a repository and all of its contents asynchronously, returning a wrapped OperationFuture (@fut yields nil).

Semantics: Async · Destructive

Preferred:
  (gcp.artifact-registry/delete-repository-async \"projects/my-project/locations/us-central1/repositories/my-repo\")
  (gcp.artifact-registry/delete-repository-async {:name \"projects/my-project/locations/us-central1/repositories/my-repo\"})

Pitfalls:
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion (@fut yields nil; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.artifact-registry/delete-repository-async <cmd>)
    (gcp.artifact-registry/delete-repository-async <request>)
    (gcp.artifact-registry/delete-repository-async <name>)
  2 args:
    (gcp.artifact-registry/delete-repository-async <client> <request>)
    (gcp.artifact-registry/delete-repository-async <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/DeleteRepositoryAsync — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/DeleteRepositoryAsync} (opt), :request :gcp.artifact-registry.v1/DeleteRepositoryRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/DeleteRepositoryRequest — The request to delete a repository.

Returns:
  wrapped OperationFuture (@fut -> nil; g/operation-metadata -> :gcp.artifact-registry.v1/OperationMetadata).

Examples:
  ;; Delete a repository by its resource name
  (gcp.artifact-registry/delete-repository-async \"projects/my-project/locations/us-central1/repositories/my-repo\")

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'delete-repository-async [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/DeleteRepositoryAsync {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/DeleteRepositoryRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/OperationMetadata {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/DeleteRepositoryAsync)
                (gcp.global/explain :gcp.artifact-registry.core/DeleteRepositoryAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/DeleteRepositoryAsync}
  ([cmd]
   (g/check-return! (:returns core/DeleteRepositoryAsync-command)
                    (core/execute! (core/->DeleteRepositoryAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteRepositoryAsync-command)
                    (core/execute! (core/->DeleteRepositoryAsync [client request])))))

(defn get-repository
  "Retrieves a repository from Artifact Registry.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.artifact-registry/get-repository \"projects/my-project/locations/us-central1/repositories/my-repo\")
  (gcp.artifact-registry/get-repository {:name \"projects/my-project/locations/us-central1/repositories/my-repo\"})

Arities:
  1 arg:
    (gcp.artifact-registry/get-repository <cmd>)
    (gcp.artifact-registry/get-repository <request>)
    (gcp.artifact-registry/get-repository <name>)
  2 args:
    (gcp.artifact-registry/get-repository <client> <request>)
    (gcp.artifact-registry/get-repository <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/GetRepository — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/GetRepository} (opt), :request :gcp.artifact-registry.v1/GetRepositoryRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/GetRepositoryRequest — The request to retrieve a repository.

Returns:
  :gcp.artifact-registry.v1/Repository.

Examples:
  ;; Get a repository by its resource name string
  (gcp.artifact-registry/get-repository \"projects/my-project/locations/us-central1/repositories/my-repo\")
  ;; Get a repository using a request map
  (gcp.artifact-registry/get-repository {:name \"projects/my-project/locations/us-central1/repositories/my-repo\"})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'get-repository [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/GetRepository {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/GetRepositoryRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Repository {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/GetRepository)
                (gcp.global/explain :gcp.artifact-registry.core/GetRepository <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/GetRepository}
  ([cmd]
   (g/check-return! (:returns core/GetRepository-command)
                    (core/execute! (core/->GetRepository [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetRepository-command)
                    (core/execute! (core/->GetRepository [client request])))))

(defn list-repositories
  "Lists repositories under a parent resource.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.artifact-registry/list-repositories \"projects/my-project/locations/us-central1\")
  (gcp.artifact-registry/list-repositories {:parent \"projects/my-project/locations/us-central1\" :pageSize 50})

Arities:
  1 arg:
    (gcp.artifact-registry/list-repositories <cmd>)
    (gcp.artifact-registry/list-repositories <request>)
    (gcp.artifact-registry/list-repositories <parent>)
  2 args:
    (gcp.artifact-registry/list-repositories <client> <request>)
    (gcp.artifact-registry/list-repositories <client> <parent>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/ListRepositories — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/ListRepositories} (opt), :request :gcp.artifact-registry.v1/ListRepositoriesRequest (req)}
  <parent>  :string
  <request> :gcp.artifact-registry.v1/ListRepositoriesRequest — The request to list repositories.

Returns:
  lazy-seq of :gcp.artifact-registry.v1/Repository.

Examples:
  ;; List repositories in a region with a page size limit
  (gcp.artifact-registry/list-repositories {:parent \"projects/my-project/locations/us-central1\" :pageSize 50})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'list-repositories [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/ListRepositories {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ListRepositoriesRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Repository {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/ListRepositories)
                (gcp.global/explain :gcp.artifact-registry.core/ListRepositories <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/ListRepositories}
  ([cmd]
   (g/check-return! (:returns core/ListRepositories-command)
                    (core/execute! (core/->ListRepositories [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListRepositories-command)
                    (core/execute! (core/->ListRepositories [client request])))))

(defn update-repository
  "Updates an existing Artifact Registry repository according to the provided update mask.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.artifact-registry/update-repository {:request {:repository {:name \"projects/my-project/locations/us-central1/repositories/my-repo\", :description \"Updated description\"}, :updateMask [\"description\"]}})
  (gcp.artifact-registry/update-repository nil {:repository {:name \"projects/my-project/locations/us-central1/repositories/my-repo\", :description \"Updated description\"}, :updateMask [\"description\"]})

Pitfalls:
  - An updateMask (e.g., [\"description\"]) is required to specify which repository fields are modified.
  - Throws an exception if the specified repository does not exist.

Arities:
  1 arg:
    (gcp.artifact-registry/update-repository <cmd>)
    (gcp.artifact-registry/update-repository <request>)
  2 args:
    (gcp.artifact-registry/update-repository <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/UpdateRepository — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/UpdateRepository} (opt), :request :gcp.artifact-registry.v1/UpdateRepositoryRequest (req)}
  <request> :gcp.artifact-registry.v1/UpdateRepositoryRequest — The request to update a repository.

Returns:
  :gcp.artifact-registry.v1/Repository.

Examples:
  ;; Update the description of an existing repository
  (gcp.artifact-registry/update-repository
   {:request {:repository {:name \"projects/my-project/locations/us-central1/repositories/my-repo\"
                           :description \"Updated repository description\"}
              :updateMask [\"description\"]}})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'update-repository [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/UpdateRepository {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Repository {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/UpdateRepositoryRequest {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/UpdateRepository)
                (gcp.global/explain :gcp.artifact-registry.core/UpdateRepository <args>)
  Docs:         https://developers.google.com/protocol-buffers/docs/reference/google.protobuf#fieldmask
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/UpdateRepository}
  ([cmd]
   (g/check-return! (:returns core/UpdateRepository-command)
                    (core/execute! (core/->UpdateRepository [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateRepository-command)
                    (core/execute! (core/->UpdateRepository [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! RULES

(defn create-rule
  "Creates a rule for an Artifact Registry repository.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.artifact-registry/create-rule {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :ruleId \"rule-1\" :rule {:action \"ALLOW\" :operation \"DOWNLOAD\"}})
  (gcp.artifact-registry/create-rule {:request {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :ruleId \"rule-1\" :rule {:action \"ALLOW\" :operation \"DOWNLOAD\"}}})

Arities:
  1 arg:
    (gcp.artifact-registry/create-rule <cmd>)
    (gcp.artifact-registry/create-rule <request>)
  2 args:
    (gcp.artifact-registry/create-rule <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/CreateRule — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/CreateRule} (opt), :request :gcp.artifact-registry.v1/CreateRuleRequest (req)}
  <request> :gcp.artifact-registry.v1/CreateRuleRequest — The request to create a new rule.

Returns:
  :gcp.artifact-registry.v1/Rule.

Examples:
  ;; Create a download rule for a repository
  (gcp.artifact-registry/create-rule {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :ruleId \"rule-1\" :rule {:action \"ALLOW\" :operation \"DOWNLOAD\"}})
  ;; => {:name \"projects/my-project/locations/us-central1/repositories/my-repo/rules/rule-1\", :action \"ALLOW\", :operation \"DOWNLOAD\"}

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'create-rule [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/CreateRule {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/CreateRuleRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Rule {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/CreateRule)
                (gcp.global/explain :gcp.artifact-registry.core/CreateRule <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/CreateRule}
  ([cmd]
   (g/check-return! (:returns core/CreateRule-command)
                    (core/execute! (core/->CreateRule [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateRule-command)
                    (core/execute! (core/->CreateRule [client request])))))

(defn delete-rule
  "Deletes a rule.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.artifact-registry/delete-rule \"projects/my-project/locations/us-central1/repositories/my-repo/rules/my-rule\")
  (gcp.artifact-registry/delete-rule nil {:name \"projects/my-project/locations/us-central1/repositories/my-repo/rules/my-rule\"})

Arities:
  1 arg:
    (gcp.artifact-registry/delete-rule <cmd>)
    (gcp.artifact-registry/delete-rule <request>)
    (gcp.artifact-registry/delete-rule <name>)
  2 args:
    (gcp.artifact-registry/delete-rule <client> <request>)
    (gcp.artifact-registry/delete-rule <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/DeleteRule — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/DeleteRule} (opt), :request :gcp.artifact-registry.v1/DeleteRuleRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/DeleteRuleRequest — The request to delete a rule.

Returns:
  nil.

Examples:
  ;; Delete an artifact registry rule by name
  (gcp.artifact-registry/delete-rule \"projects/my-project/locations/us-central1/repositories/my-repo/rules/my-rule\")

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'delete-rule [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/DeleteRule {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/DeleteRuleRequest {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/DeleteRule)
                (gcp.global/explain :gcp.artifact-registry.core/DeleteRule <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/DeleteRule}
  ([cmd]
   (g/check-return! (:returns core/DeleteRule-command)
                    (core/execute! (core/->DeleteRule [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteRule-command)
                    (core/execute! (core/->DeleteRule [client request])))))

(defn get-rule
  "Gets a rule.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.artifact-registry/get-rule \"projects/my-project/locations/us-central1/repositories/my-repo/rules/my-rule\")
  (gcp.artifact-registry/get-rule nil {:name \"projects/my-project/locations/us-central1/repositories/my-repo/rules/my-rule\"})

Arities:
  1 arg:
    (gcp.artifact-registry/get-rule <cmd>)
    (gcp.artifact-registry/get-rule <request>)
    (gcp.artifact-registry/get-rule <name>)
  2 args:
    (gcp.artifact-registry/get-rule <client> <request>)
    (gcp.artifact-registry/get-rule <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/GetRule — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/GetRule} (opt), :request :gcp.artifact-registry.v1/GetRuleRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/GetRuleRequest — The request to retrieve a rule.

Returns:
  :gcp.artifact-registry.v1/Rule.

Examples:
  ;; Retrieve a rule by its resource name
  (gcp.artifact-registry/get-rule \"projects/my-project/locations/us-central1/repositories/my-repo/rules/my-rule\")

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'get-rule [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/GetRule {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/GetRuleRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Rule {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/GetRule)
                (gcp.global/explain :gcp.artifact-registry.core/GetRule <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/GetRule}
  ([cmd]
   (g/check-return! (:returns core/GetRule-command)
                    (core/execute! (core/->GetRule [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetRule-command)
                    (core/execute! (core/->GetRule [client request])))))

(defn list-rules
  "Lists rules for a given repository parent.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.artifact-registry/list-rules \"projects/p1/locations/us-central1/repositories/repo1\")
  (gcp.artifact-registry/list-rules {:parent \"projects/p1/locations/us-central1/repositories/repo1\"})

Arities:
  1 arg:
    (gcp.artifact-registry/list-rules <cmd>)
    (gcp.artifact-registry/list-rules <request>)
    (gcp.artifact-registry/list-rules <parent>)
  2 args:
    (gcp.artifact-registry/list-rules <client> <request>)
    (gcp.artifact-registry/list-rules <client> <parent>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/ListRules — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/ListRules} (opt), :request :gcp.artifact-registry.v1/ListRulesRequest (req)}
  <parent>  :string
  <request> :gcp.artifact-registry.v1/ListRulesRequest — The request to list rules.

Returns:
  lazy-seq of :gcp.artifact-registry.v1/Rule.

Examples:
  (gcp.artifact-registry/list-rules \"projects/p1/locations/us-central1/repositories/repo1\")
  (gcp.artifact-registry/list-rules {:parent \"projects/p1/locations/us-central1/repositories/repo1\" :pageSize 50})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'list-rules [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/ListRules {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ListRulesRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Rule {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/ListRules)
                (gcp.global/explain :gcp.artifact-registry.core/ListRules <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/ListRules}
  ([cmd]
   (g/check-return! (:returns core/ListRules-command)
                    (core/execute! (core/->ListRules [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListRules-command)
                    (core/execute! (core/->ListRules [client request])))))

(defn update-rule
  "Updates a rule.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.artifact-registry/update-rule {:request {:rule {:name \"projects/p1/locations/us-central1/repositories/repo1/rules/rule1\" :action \"ALLOW\"}}})

Arities:
  1 arg:
    (gcp.artifact-registry/update-rule <cmd>)
    (gcp.artifact-registry/update-rule <request>)
  2 args:
    (gcp.artifact-registry/update-rule <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/UpdateRule — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/UpdateRule} (opt), :request :gcp.artifact-registry.v1/UpdateRuleRequest (req)}
  <request> :gcp.artifact-registry.v1/UpdateRuleRequest — The request to update a rule.

Returns:
  :gcp.artifact-registry.v1/Rule.

Examples:
  ;; Update a rule with an update mask
  (gcp.artifact-registry/update-rule {:request {:rule {:name \"projects/p1/locations/us-central1/repositories/repo1/rules/rule1\" :action \"DENY\"} :updateMask [\"action\"]}})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'update-rule [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/UpdateRule {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Rule {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/UpdateRuleRequest {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/UpdateRule)
                (gcp.global/explain :gcp.artifact-registry.core/UpdateRule <args>)
  Docs:         https://developers.google.com/protocol-buffers/docs/reference/google.protobuf#fieldmask
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/UpdateRule}
  ([cmd]
   (g/check-return! (:returns core/UpdateRule-command)
                    (core/execute! (core/->UpdateRule [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateRule-command)
                    (core/execute! (core/->UpdateRule [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! SETTINGS

(defn get-project-settings
  "Retrieves the project settings for an Artifact Registry project.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.artifact-registry/get-project-settings {:name \"projects/my-project/projectSettings\"})
  (gcp.artifact-registry/get-project-settings {:client nil :request {:name \"projects/my-project/projectSettings\"}})

Arities:
  1 arg:
    (gcp.artifact-registry/get-project-settings <cmd>)
    (gcp.artifact-registry/get-project-settings <request>)
    (gcp.artifact-registry/get-project-settings <name>)
  2 args:
    (gcp.artifact-registry/get-project-settings <client> <request>)
    (gcp.artifact-registry/get-project-settings <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/GetProjectSettings — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/GetProjectSettings} (opt), :request :gcp.artifact-registry.v1/GetProjectSettingsRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/GetProjectSettingsRequest — Gets the redirection status for a project.

Returns:
  :gcp.artifact-registry.v1/ProjectSettings.

Examples:
  ;; Get project settings using the project settings resource name
  (gcp.artifact-registry/get-project-settings \"projects/my-project/projectSettings\")
  ;; Get project settings using a request map and explicit client configuration
  (gcp.artifact-registry/get-project-settings nil {:name \"projects/my-project/projectSettings\"})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'get-project-settings [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/GetProjectSettings {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/GetProjectSettingsRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ProjectSettings {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/GetProjectSettings)
                (gcp.global/explain :gcp.artifact-registry.core/GetProjectSettings <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/GetProjectSettings}
  ([cmd]
   (g/check-return! (:returns core/GetProjectSettings-command)
                    (core/execute! (core/->GetProjectSettings [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetProjectSettings-command)
                    (core/execute! (core/->GetProjectSettings [client request])))))

(defn update-project-settings
  "Updates Artifact Registry settings for a GCP project, such as legacy GCR redirection state.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.artifact-registry/update-project-settings {:projectSettings {:name \"projects/my-project/projectSettings\" :legacyRedirectionState \"REDIRECTION_FROM_GCR_IO_ENABLED\"} :updateMask [\"legacyRedirectionState\"]})
  (gcp.artifact-registry/update-project-settings {:endpoint \"artifactregistry.googleapis.com:443\"} {:projectSettings {:name \"projects/my-project/projectSettings\" :legacyRedirectionState \"REDIRECTION_FROM_GCR_IO_ENABLED\"} :updateMask [\"legacyRedirectionState\"]})

Pitfalls:
  - Use updateMask (e.g. [\"legacyRedirectionState\"]) to ensure only specified fields are updated.
  - In 2-arg calls, pass the request map directly as the second argument rather than wrapping it in a :request key.

Arities:
  1 arg:
    (gcp.artifact-registry/update-project-settings <cmd>)
    (gcp.artifact-registry/update-project-settings <request>)
  2 args:
    (gcp.artifact-registry/update-project-settings <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/UpdateProjectSettings — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/UpdateProjectSettings} (opt), :request :gcp.artifact-registry.v1/UpdateProjectSettingsRequest (req)}
  <request> :gcp.artifact-registry.v1/UpdateProjectSettingsRequest — Sets the settings of the project.

Returns:
  :gcp.artifact-registry.v1/ProjectSettings.

Examples:
  ;; Update project settings to enable GCR redirection
  (gcp.artifact-registry/update-project-settings
    {:projectSettings {:name \"projects/my-project/projectSettings\"
                      :legacyRedirectionState \"REDIRECTION_FROM_GCR_IO_ENABLED\"}
     :updateMask [\"legacyRedirectionState\"]})
  ;; Update project settings using explicit client configuration
  (gcp.artifact-registry/update-project-settings
    {:endpoint \"artifactregistry.googleapis.com:443\"}
    {:projectSettings {:name \"projects/my-project/projectSettings\"
                      :legacyRedirectionState \"REDIRECTION_FROM_GCR_IO_DISABLED\"}
     :updateMask [\"legacyRedirectionState\"]})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'update-project-settings [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/UpdateProjectSettings {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ProjectSettings {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/UpdateProjectSettingsRequest {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/UpdateProjectSettings)
                (gcp.global/explain :gcp.artifact-registry.core/UpdateProjectSettings <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/UpdateProjectSettings}
  ([cmd]
   (g/check-return! (:returns core/UpdateProjectSettings-command)
                    (core/execute! (core/->UpdateProjectSettings [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateProjectSettings-command)
                    (core/execute! (core/->UpdateProjectSettings [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! TAGS

(defn create-tag
  "Creates a tag in Artifact Registry associated with a package version.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.artifact-registry/create-tag {:parent \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg\", :tagId \"v1.0.0\", :tag {:version \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/v1.0.0\"}})
  (gcp.artifact-registry/create-tag {:request {:parent \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg\", :tagId \"v1.0.0\", :tag {:version \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/v1.0.0\"}}})

Pitfalls:
  - Tag IDs and package names with special characters outside [a-zA-Z0-9\\-._~:@] must be URL-encoded.

Arities:
  1 arg:
    (gcp.artifact-registry/create-tag <cmd>)
    (gcp.artifact-registry/create-tag <request>)
  2 args:
    (gcp.artifact-registry/create-tag <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/CreateTag — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/CreateTag} (opt), :request :gcp.artifact-registry.v1/CreateTagRequest (req)}
  <request> :gcp.artifact-registry.v1/CreateTagRequest — The request to create a new tag.

Returns:
  :gcp.artifact-registry.v1/Tag.

Examples:
  ;; Create a tag pointing to a package version
  (gcp.artifact-registry/create-tag {:parent \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg\", :tagId \"v1.0.0\", :tag {:version \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/v1.0.0\"}})
  ;; => {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/tags/v1.0.0\", :version \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/v1.0.0\"}

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'create-tag [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/CreateTag {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/CreateTagRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Tag {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/CreateTag)
                (gcp.global/explain :gcp.artifact-registry.core/CreateTag <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/CreateTag}
  ([cmd]
   (g/check-return! (:returns core/CreateTag-command)
                    (core/execute! (core/->CreateTag [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateTag-command)
                    (core/execute! (core/->CreateTag [client request])))))

(defn delete-tag
  "Deletes a tag from a package in Artifact Registry.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.artifact-registry/delete-tag \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/tags/v1.0.0\")
  (gcp.artifact-registry/delete-tag {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/tags/v1.0.0\"})

Pitfalls:
  - Destructive operation: permanently deletes the specified tag.
  - Requires artifactregistry.tags.delete IAM permission.

Arities:
  1 arg:
    (gcp.artifact-registry/delete-tag <cmd>)
    (gcp.artifact-registry/delete-tag <request>)
    (gcp.artifact-registry/delete-tag <name>)
  2 args:
    (gcp.artifact-registry/delete-tag <client> <request>)
    (gcp.artifact-registry/delete-tag <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/DeleteTag — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/DeleteTag} (opt), :request :gcp.artifact-registry.v1/DeleteTagRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/DeleteTagRequest — The request to delete a tag.

Returns:
  nil.

Examples:
  ;; Delete a tag by tag resource name
  (gcp.artifact-registry/delete-tag
    \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/tags/v1.0.0\")
  ;; Delete a tag using a request map
  (gcp.artifact-registry/delete-tag
    {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/tags/v1.0.0\"})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'delete-tag [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/DeleteTag {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/DeleteTagRequest {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/DeleteTag)
                (gcp.global/explain :gcp.artifact-registry.core/DeleteTag <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/DeleteTag}
  ([cmd]
   (g/check-return! (:returns core/DeleteTag-command)
                    (core/execute! (core/->DeleteTag [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteTag-command)
                    (core/execute! (core/->DeleteTag [client request])))))

(defn get-tag
  "Gets a tag by its resource name.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.artifact-registry/get-tag \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/tags/my-tag\")
  (gcp.artifact-registry/get-tag {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/tags/my-tag\"})

Arities:
  1 arg:
    (gcp.artifact-registry/get-tag <cmd>)
    (gcp.artifact-registry/get-tag <request>)
    (gcp.artifact-registry/get-tag <name>)
  2 args:
    (gcp.artifact-registry/get-tag <client> <request>)
    (gcp.artifact-registry/get-tag <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/GetTag — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/GetTag} (opt), :request :gcp.artifact-registry.v1/GetTagRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/GetTagRequest — The request to retrieve a tag.

Returns:
  :gcp.artifact-registry.v1/Tag.

Examples:
  (gcp.artifact-registry/get-tag \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/tags/my-tag\")
  (gcp.artifact-registry/get-tag {:request {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/tags/my-tag\"}})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'get-tag [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/GetTag {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/GetTagRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Tag {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/GetTag)
                (gcp.global/explain :gcp.artifact-registry.core/GetTag <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/GetTag}
  ([cmd]
   (g/check-return! (:returns core/GetTag-command)
                    (core/execute! (core/->GetTag [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetTag-command)
                    (core/execute! (core/->GetTag [client request])))))

(defn list-tags
  "Lists tags for a package in Artifact Registry.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.artifact-registry/list-tags \"projects/p1/locations/us-central1/repositories/repo1/packages/pkg1\")
  (gcp.artifact-registry/list-tags {:parent \"projects/p1/locations/us-central1/repositories/repo1/packages/pkg1\" :pageSize 100})

Pitfalls:
  - Returns a lazy sequence or paged response; network IO occurs during iteration.
  - Java interop types and camelCase keys are required in request maps.

Arities:
  1 arg:
    (gcp.artifact-registry/list-tags <cmd>)
    (gcp.artifact-registry/list-tags <request>)
    (gcp.artifact-registry/list-tags <parent>)
  2 args:
    (gcp.artifact-registry/list-tags <client> <request>)
    (gcp.artifact-registry/list-tags <client> <parent>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/ListTags — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/ListTags} (opt), :request :gcp.artifact-registry.v1/ListTagsRequest (req)}
  <parent>  :string
  <request> :gcp.artifact-registry.v1/ListTagsRequest — The request to list tags.

Returns:
  lazy-seq of :gcp.artifact-registry.v1/Tag.

Examples:
  ;; List tags by parent resource name string
  (gcp.artifact-registry/list-tags \"projects/p1/locations/us-central1/repositories/repo1/packages/pkg1\")
  ;; List tags using a request map with filtering and pagination
  (gcp.artifact-registry/list-tags {:parent \"projects/p1/locations/us-central1/repositories/repo1/packages/pkg1\" :filter \"name=\\\"*tag*\\\"\" :pageSize 50})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'list-tags [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/ListTags {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ListTagsRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Tag {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/ListTags)
                (gcp.global/explain :gcp.artifact-registry.core/ListTags <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/ListTags}
  ([cmd]
   (g/check-return! (:returns core/ListTags-command)
                    (core/execute! (core/->ListTags [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListTags-command)
                    (core/execute! (core/->ListTags [client request])))))

(defn update-tag
  "Updates a tag.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.artifact-registry/update-tag {:request {:tag {:name \"projects/p1/locations/us-central1/repositories/repo1/packages/pkg1/tags/tag1\"}}})

Arities:
  1 arg:
    (gcp.artifact-registry/update-tag <cmd>)
    (gcp.artifact-registry/update-tag <request>)
  2 args:
    (gcp.artifact-registry/update-tag <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/UpdateTag — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/UpdateTag} (opt), :request :gcp.artifact-registry.v1/UpdateTagRequest (req)}
  <request> :gcp.artifact-registry.v1/UpdateTagRequest — The request to create or update a tag.

Returns:
  :gcp.artifact-registry.v1/Tag.

Examples:
  ;; Update an existing tag
  (gcp.artifact-registry/update-tag {:request {:tag {:name \"projects/p1/locations/us-central1/repositories/repo1/packages/pkg1/tags/tag1\" :version \"projects/p1/locations/us-central1/repositories/repo1/packages/pkg1/versions/sha256:5243811\"}}})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'update-tag [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/UpdateTag {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Tag {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/UpdateTagRequest {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/UpdateTag)
                (gcp.global/explain :gcp.artifact-registry.core/UpdateTag <args>)
  Docs:         https://developers.google.com/protocol-buffers/docs/reference/google.protobuf#fieldmask
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/UpdateTag}
  ([cmd]
   (g/check-return! (:returns core/UpdateTag-command)
                    (core/execute! (core/->UpdateTag [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateTag-command)
                    (core/execute! (core/->UpdateTag [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! VERSIONS

(defn batch-delete-versions-async
  "Deletes multiple artifact versions across a repository asynchronously, returning a wrapped OperationFuture (@fut yields nil).

Semantics: Async · Destructive

Preferred:
  (gcp.artifact-registry/batch-delete-versions-async {:names [\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/1.0.0\"]})
  (gcp.artifact-registry/batch-delete-versions-async nil {:parent \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg\" :names [\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/1.0.0\"]})

Pitfalls:
  - Destructive operation: permanently deletes specified package versions unless validateOnly is set to true.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion (@fut yields nil; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.artifact-registry/batch-delete-versions-async <cmd>)
    (gcp.artifact-registry/batch-delete-versions-async <request>)
  2 args:
    (gcp.artifact-registry/batch-delete-versions-async <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/BatchDeleteVersionsAsync — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/BatchDeleteVersionsAsync} (opt), :request :gcp.artifact-registry.v1/BatchDeleteVersionsRequest (req)}
  <request> :gcp.artifact-registry.v1/BatchDeleteVersionsRequest — The request to delete multiple versions across a repository.

Returns:
  wrapped OperationFuture (@fut -> nil; g/operation-metadata -> :gcp.artifact-registry.v1/BatchDeleteVersionsMetadata).

Examples:
  ;; Perform a dry-run validation before batch deleting artifact versions
  (gcp.artifact-registry/batch-delete-versions-async
    {:parent \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg\"
     :names [\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/1.0.0\"]
     :validateOnly true})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'batch-delete-versions-async [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/BatchDeleteVersionsAsync {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/BatchDeleteVersionsMetadata {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/BatchDeleteVersionsRequest {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/BatchDeleteVersionsAsync)
                (gcp.global/explain :gcp.artifact-registry.core/BatchDeleteVersionsAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/BatchDeleteVersionsAsync}
  ([cmd]
   (g/check-return! (:returns core/BatchDeleteVersionsAsync-command)
                    (core/execute! (core/->BatchDeleteVersionsAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/BatchDeleteVersionsAsync-command)
                    (core/execute! (core/->BatchDeleteVersionsAsync [client request])))))

(defn delete-version-async
  "Deletes a version and all of its content asynchronously, returning a wrapped OperationFuture (@fut yields nil).

Semantics: Async · Destructive

Preferred:
  (gcp.artifact-registry/delete-version-async \"projects/p/locations/l/repositories/r/packages/pk/versions/v\")
  (gcp.artifact-registry/delete-version-async {:name \"projects/p/locations/l/repositories/r/packages/pk/versions/v\" :force true})

Pitfalls:
  - A version that is tagged may not be deleted by default unless force is set to true.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion (@fut yields nil; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.artifact-registry/delete-version-async <cmd>)
    (gcp.artifact-registry/delete-version-async <request>)
    (gcp.artifact-registry/delete-version-async <name>)
  2 args:
    (gcp.artifact-registry/delete-version-async <client> <request>)
    (gcp.artifact-registry/delete-version-async <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/DeleteVersionAsync — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/DeleteVersionAsync} (opt), :request :gcp.artifact-registry.v1/DeleteVersionRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/DeleteVersionRequest — The request to delete a version.

Returns:
  wrapped OperationFuture (@fut -> nil; g/operation-metadata -> :gcp.artifact-registry.v1/OperationMetadata).

Examples:
  ;; Delete a version by name asynchronously
  (gcp.artifact-registry/delete-version-async \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/v1.0\")
  ;; Delete a version with force enabled via a request map
  (gcp.artifact-registry/delete-version-async {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/v1.0\" :force true})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'delete-version-async [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/DeleteVersionAsync {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/DeleteVersionRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/OperationMetadata {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/DeleteVersionAsync)
                (gcp.global/explain :gcp.artifact-registry.core/DeleteVersionAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/DeleteVersionAsync}
  ([cmd]
   (g/check-return! (:returns core/DeleteVersionAsync-command)
                    (core/execute! (core/->DeleteVersionAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteVersionAsync-command)
                    (core/execute! (core/->DeleteVersionAsync [client request])))))

(defn get-version
  "Retrieves a specified version of an artifact in Artifact Registry.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.artifact-registry/get-version \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/my-version\")
  (gcp.artifact-registry/get-version {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/my-version\" :view \"BASIC\"})

Arities:
  1 arg:
    (gcp.artifact-registry/get-version <cmd>)
    (gcp.artifact-registry/get-version <request>)
    (gcp.artifact-registry/get-version <name>)
  2 args:
    (gcp.artifact-registry/get-version <client> <request>)
    (gcp.artifact-registry/get-version <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/GetVersion — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/GetVersion} (opt), :request :gcp.artifact-registry.v1/GetVersionRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/GetVersionRequest — The request to retrieve a version.

Returns:
  :gcp.artifact-registry.v1/Version.

Examples:
  ;; Retrieve a version by name
  (gcp.artifact-registry/get-version \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/1.0.0\")
  ;; Retrieve a version using a request map with view
  (gcp.artifact-registry/get-version {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/1.0.0\" :view \"FULL\"})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'get-version [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/GetVersion {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/GetVersionRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Version {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/GetVersion)
                (gcp.global/explain :gcp.artifact-registry.core/GetVersion <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/GetVersion}
  ([cmd]
   (g/check-return! (:returns core/GetVersion-command)
                    (core/execute! (core/->GetVersion [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetVersion-command)
                    (core/execute! (core/->GetVersion [client request])))))

(defn list-versions
  "Lists versions.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.artifact-registry/list-versions \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package\")
  (gcp.artifact-registry/list-versions {:parent \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package\" :pageSize 50})

Arities:
  1 arg:
    (gcp.artifact-registry/list-versions <cmd>)
    (gcp.artifact-registry/list-versions <request>)
    (gcp.artifact-registry/list-versions <parent>)
  2 args:
    (gcp.artifact-registry/list-versions <client> <request>)
    (gcp.artifact-registry/list-versions <client> <parent>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/ListVersions — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/ListVersions} (opt), :request :gcp.artifact-registry.v1/ListVersionsRequest (req)}
  <parent>  :string
  <request> :gcp.artifact-registry.v1/ListVersionsRequest — The request to list versions.

Returns:
  lazy-seq of :gcp.artifact-registry.v1/Version.

Examples:
  ;; List versions for a given parent resource
  (gcp.artifact-registry/list-versions \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package\")
  ;; List versions with options
  (gcp.artifact-registry/list-versions {:parent \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package\" :pageSize 10 :view \"BASIC\"})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'list-versions [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/ListVersions {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ListVersionsRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Version {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/ListVersions)
                (gcp.global/explain :gcp.artifact-registry.core/ListVersions <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/ListVersions}
  ([cmd]
   (g/check-return! (:returns core/ListVersions-command)
                    (core/execute! (core/->ListVersions [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListVersions-command)
                    (core/execute! (core/->ListVersions [client request])))))

(defn update-version
  "Updates a package version resource in Artifact Registry.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.artifact-registry/update-version {:version {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/v1\"}})
  (gcp.artifact-registry/update-version nil {:version {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/v1\"}})

Pitfalls:
  - An updateMask should be supplied to specify which fields to update; unmasked fields are left unmodified.
  - Requires the `artifactregistry.versions.update` IAM permission.

Arities:
  1 arg:
    (gcp.artifact-registry/update-version <cmd>)
    (gcp.artifact-registry/update-version <request>)
  2 args:
    (gcp.artifact-registry/update-version <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/UpdateVersion — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/UpdateVersion} (opt), :request :gcp.artifact-registry.v1/UpdateVersionRequest (req)}
  <request> :gcp.artifact-registry.v1/UpdateVersionRequest — The request to update a version.

Returns:
  :gcp.artifact-registry.v1/Version.

Examples:
  ;; Update a package version's description
  (gcp.artifact-registry/update-version {:updateMask [\"description\"], :version {:description \"Updated description\", :name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/v1\"}})
  \\n
  ;; Update a version using default client
  (gcp.artifact-registry/update-version nil {:version {:name \"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/v1\"}})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'update-version [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/UpdateVersion {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/UpdateVersionRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/Version {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/UpdateVersion)
                (gcp.global/explain :gcp.artifact-registry.core/UpdateVersion <args>)
  Docs:         https://developers.google.com/protocol-buffers/docs/reference/google.protobuf#fieldmask
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/UpdateVersion}
  ([cmd]
   (g/check-return! (:returns core/UpdateVersion-command)
                    (core/execute! (core/->UpdateVersion [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateVersion-command)
                    (core/execute! (core/->UpdateVersion [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! VPCSC

(defn get-vpcsc-config
  "Retrieves the VPC Service Controls config for a project.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.artifact-registry/get-vpcsc-config {:request {:name \"projects/my-project/locations/my-location/vpcscConfig\"}})
  (gcp.artifact-registry/get-vpcsc-config \"projects/my-project/locations/my-location/vpcscConfig\")

Arities:
  1 arg:
    (gcp.artifact-registry/get-vpcsc-config <cmd>)
    (gcp.artifact-registry/get-vpcsc-config <request>)
    (gcp.artifact-registry/get-vpcsc-config <name>)
  2 args:
    (gcp.artifact-registry/get-vpcsc-config <client> <request>)
    (gcp.artifact-registry/get-vpcsc-config <client> <name>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/GetVPCSCConfig — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/GetVPCSCConfig} (opt), :request :gcp.artifact-registry.v1/GetVPCSCConfigRequest (req)}
  <name>    :string
  <request> :gcp.artifact-registry.v1/GetVPCSCConfigRequest — Gets the VPC SC config for a project.

Returns:
  :gcp.artifact-registry.v1/VPCSCConfig.

Examples:
  ;; Get the VPCSC config using a request map
  (gcp.artifact-registry/get-vpcsc-config {:request {:name \"projects/my-project/locations/us-central1/vpcscConfig\"}})
  ;; Get the VPCSC config by resource name string
  (gcp.artifact-registry/get-vpcsc-config \"projects/my-project/locations/us-central1/vpcscConfig\")

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'get-vpcsc-config [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/GetVPCSCConfig {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/GetVPCSCConfigRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/VPCSCConfig {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/GetVPCSCConfig)
                (gcp.global/explain :gcp.artifact-registry.core/GetVPCSCConfig <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/GetVPCSCConfig}
  ([cmd]
   (g/check-return! (:returns core/GetVPCSCConfig-command)
                    (core/execute! (core/->GetVPCSCConfig [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetVPCSCConfig-command)
                    (core/execute! (core/->GetVPCSCConfig [client request])))))

(defn update-vpcsc-config
  "Updates the VPC Service Controls (VPC SC) configuration for a project in Artifact Registry.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.artifact-registry/update-vpcsc-config {:request {:vpcscConfig {:vpcscPolicy \"ALLOW\"} :updateMask [\"vpcsc_policy\"]}})
  (gcp.artifact-registry/update-vpcsc-config nil {:vpcscConfig {:vpcscPolicy \"ALLOW\"} :updateMask [\"vpcsc_policy\"]})

Pitfalls:
  - Keys in request maps must use camelCase.
  - The vpcscConfig.name field should not be set in update requests.
  - Field names inside updateMask must use snake_case protobuf field paths (e.g. \"vpcsc_policy\").

Arities:
  1 arg:
    (gcp.artifact-registry/update-vpcsc-config <cmd>)
    (gcp.artifact-registry/update-vpcsc-config <request>)
  2 args:
    (gcp.artifact-registry/update-vpcsc-config <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/UpdateVPCSCConfig — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/UpdateVPCSCConfig} (opt), :request :gcp.artifact-registry.v1/UpdateVPCSCConfigRequest (req)}
  <request> :gcp.artifact-registry.v1/UpdateVPCSCConfigRequest — Sets the VPCSC config of the project.

Returns:
  :gcp.artifact-registry.v1/VPCSCConfig.

Examples:
  ;; Update VPCSC policy for a project using command map
  (gcp.artifact-registry/update-vpcsc-config
    {:request {:vpcscConfig {:vpcscPolicy \"ALLOW\"}
               :updateMask [\"vpcsc_policy\"]}})
  ;; Update VPCSC policy using explicit client argument (nil for default client)
  (gcp.artifact-registry/update-vpcsc-config
    nil
    {:vpcscConfig {:vpcscPolicy \"DENY\"}
     :updateMask [\"vpcsc_policy\"]})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'update-vpcsc-config [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/UpdateVPCSCConfig {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/UpdateVPCSCConfigRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/VPCSCConfig {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/UpdateVPCSCConfig)
                (gcp.global/explain :gcp.artifact-registry.core/UpdateVPCSCConfig <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/UpdateVPCSCConfig}
  ([cmd]
   (g/check-return! (:returns core/UpdateVPCSCConfig-command)
                    (core/execute! (core/->UpdateVPCSCConfig [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateVPCSCConfig-command)
                    (core/execute! (core/->UpdateVPCSCConfig [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! YUM

(defn import-yum-artifacts-async
  "Imports Yum (RPM) artifacts asynchronously from Google Cloud Storage into an Artifact Registry repository, returning a wrapped OperationFuture that yields the import response as EDN on @fut.

Semantics: Async · Create/Write

Preferred:
  (gcp.artifact-registry/import-yum-artifacts-async {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :gcsSource {:uris [\"gs://my-bucket/package.rpm\"]}})
  (gcp.artifact-registry/import-yum-artifacts-async nil {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\" :gcsSource {:uris [\"gs://my-bucket/package.rpm\"]}})

Pitfalls:
  - Requires both Artifact Registry write permissions on the parent repository and Storage Object Viewer permissions on the source GCS bucket.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.artifact-registry/import-yum-artifacts-async <cmd>)
    (gcp.artifact-registry/import-yum-artifacts-async <request>)
  2 args:
    (gcp.artifact-registry/import-yum-artifacts-async <client> <request>)

Parameters:
  <client>  :gcp.artifact-registry.core/client — An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client.
  <cmd>     :gcp.artifact-registry.core/ImportYumArtifactsAsync — {:client :gcp.artifact-registry.core/client (opt), :op {:= :gcp.artifact-registry.core/ImportYumArtifactsAsync} (opt), :request :gcp.artifact-registry.v1/ImportYumArtifactsRequest (req)}
  <request> :gcp.artifact-registry.v1/ImportYumArtifactsRequest — The request to import new yum artifacts.

Returns:
  wrapped OperationFuture (@fut -> :gcp.artifact-registry.v1/ImportYumArtifactsResponse; g/operation-metadata -> :gcp.artifact-registry.v1/ImportYumArtifactsMetadata).

Examples:
  ;; Asynchronously import RPM packages from GCS using wildcards
  (gcp.artifact-registry/import-yum-artifacts-async
    {:parent \"projects/my-project/locations/us-central1/repositories/my-repo\"
     :gcsSource {:uris [\"gs://my-bucket/packages/*.rpm\"]
                 :useWildcards true}})

See Also:
  Validate:     (gcp.artifact-registry/discover :validate 'import-yum-artifacts-async [...])
  Schemas:      (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/ImportYumArtifactsAsync {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.core/client {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ImportYumArtifactsMetadata {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ImportYumArtifactsRequest {:depth 2})
                (gcp.artifact-registry/discover :schema :gcp.artifact-registry.v1/ImportYumArtifactsResponse {:depth 2})
                (gcp.global/get-schema :gcp.artifact-registry.core/ImportYumArtifactsAsync)
                (gcp.global/explain :gcp.artifact-registry.core/ImportYumArtifactsAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.artifact-registry.core/ImportYumArtifactsAsync}
  ([cmd]
   (g/check-return! (:returns core/ImportYumArtifactsAsync-command)
                    (core/execute! (core/->ImportYumArtifactsAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ImportYumArtifactsAsync-command)
                    (core/execute! (core/->ImportYumArtifactsAsync [client request])))))
