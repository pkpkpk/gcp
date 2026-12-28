;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.source-upload
  {:gcp.dev/facade-hash "3817fa26-b680-5e83-b0f5-def9f45b88b7"}
  (:require
   [gcp.run.source-upload.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.run.source-upload."
  ([] (discovery/discover 'gcp.run.source-upload))
  ([action & args] (apply discovery/discover 'gcp.run.source-upload action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.run.source-upload."
  []
  (manifest/build-info 'gcp.run.source-upload))

#!----------------------------------------------------------------------------------------------------------------------
#! SOURCE-UPLOAD

(defn upload-source
  "Uploads a source archive to a Google Cloud Storage bucket through Cloud Run for resource deployments.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.run.source-upload/upload-source \"projects/my-project/locations/us-central1\")
  (gcp.run.source-upload/upload-source {:parent \"projects/my-project/locations/us-central1\"})

Pitfalls:
  - User is responsible for managing the lifecycle of the uploaded object.
  - Only one of :service or other exclusive fields may be present in the request depending on API constraints.

Arities:
  1 arg:
    (gcp.run.source-upload/upload-source <cmd>)
    (gcp.run.source-upload/upload-source <request>)
    (gcp.run.source-upload/upload-source <parent>)
  2 args:
    (gcp.run.source-upload/upload-source <client> <request>)
    (gcp.run.source-upload/upload-source <client> <parent>)

Parameters:
  <client>  :gcp.run.source-upload.core/client — A SourceUploadClient instance, SourceUploadSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.source-upload.core/UploadSource — {:client :gcp.run.source-upload.core/client (opt), :op {:= :gcp.run.source-upload.core/UploadSource} (opt), :request :gcp.run.v2/UploadSourceRequest (req)}
  <parent>  :string
  <request> :gcp.run.v2/UploadSourceRequest — The request message for the UploadSource method.

Returns:
  :gcp.run.v2/UploadSourceResponse.

Examples:
  ;; Upload source using parent path string
  (gcp.run.source-upload/upload-source \"projects/my-project/locations/us-central1\")
  ;; Upload source using an explicit request map
  (gcp.run.source-upload/upload-source {:parent \"projects/my-project/locations/us-central1\"})

See Also:
  Validate:     (gcp.run.source-upload/discover :validate 'upload-source [...])
  Schemas:      (gcp.run.source-upload/discover :schema :gcp.run.source-upload.core/UploadSource {:depth 2})
                (gcp.run.source-upload/discover :schema :gcp.run.source-upload.core/client {:depth 2})
                (gcp.run.source-upload/discover :schema :gcp.run.v2/UploadSourceRequest {:depth 2})
                (gcp.run.source-upload/discover :schema :gcp.run.v2/UploadSourceResponse {:depth 2})
                (gcp.global/get-schema :gcp.run.source-upload.core/UploadSource)
                (gcp.global/explain :gcp.run.source-upload.core/UploadSource <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.source-upload.core/UploadSource}
  ([cmd]
   (g/check-return! (:returns core/UploadSource-command)
                    (core/execute! (core/->UploadSource [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UploadSource-command)
                    (core/execute! (core/->UploadSource [client request])))))
