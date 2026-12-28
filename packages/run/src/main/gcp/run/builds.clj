;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.builds
  {:gcp.dev/facade-hash "09178565-1fae-5427-8f90-0cabb8d8684d"}
  (:require
   [gcp.run.builds.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.run.builds."
  ([] (discovery/discover 'gcp.run.builds))
  ([action & args] (apply discovery/discover 'gcp.run.builds action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.run.builds."
  []
  (manifest/build-info 'gcp.run.builds))

#!----------------------------------------------------------------------------------------------------------------------
#! BUILDS

(defn submit-build
  "Submits a build in a given project using Google Cloud Run Builds API.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.run.builds/submit-build {:request {:parent \"projects/my-project/locations/us-central1\" :imageUri \"us-central1-docker.pkg.dev/my-project/repo/image:tag\" :storageSource {:bucket \"my-bucket\" :object \"source.tar.gz\"}}})
  (gcp.run.builds/submit-build nil {:parent \"projects/my-project/locations/us-central1\" :imageUri \"us-central1-docker.pkg.dev/my-project/repo/image:tag\" :storageSource {:bucket \"my-bucket\" :object \"source.tar.gz\"}})

Arities:
  1 arg:
    (gcp.run.builds/submit-build <cmd>)
    (gcp.run.builds/submit-build <request>)
  2 args:
    (gcp.run.builds/submit-build <client> <request>)

Parameters:
  <client>  :gcp.run.builds.core/client — A BuildsClient instance, BuildsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.builds.core/SubmitBuild — {:client :gcp.run.builds.core/client (opt), :op {:= :gcp.run.builds.core/SubmitBuild} (opt), :request :gcp.run.v2/SubmitBuildRequest (req)}
  <request> :gcp.run.v2/SubmitBuildRequest — Request message for submitting a Build.

Returns:
  :gcp.run.v2/SubmitBuildResponse.

Examples:
  ;; Submit a source build using Cloud Storage source and a Dockerfile
  (gcp.run.builds/submit-build
    {:request
     {:parent \"projects/my-project/locations/us-central1\"
      :imageUri \"us-central1-docker.pkg.dev/my-project/repo/my-image:latest\"
      :storageSource {:bucket \"my-source-bucket\" :object \"source.tar.gz\"}
      :dockerBuild {}}})

See Also:
  Validate:     (gcp.run.builds/discover :validate 'submit-build [...])
  Schemas:      (gcp.run.builds/discover :schema :gcp.run.builds.core/SubmitBuild {:depth 2})
                (gcp.run.builds/discover :schema :gcp.run.builds.core/client {:depth 2})
                (gcp.run.builds/discover :schema :gcp.run.v2/SubmitBuildRequest {:depth 2})
                (gcp.run.builds/discover :schema :gcp.run.v2/SubmitBuildResponse {:depth 2})
                (gcp.global/get-schema :gcp.run.builds.core/SubmitBuild)
                (gcp.global/explain :gcp.run.builds.core/SubmitBuild <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.builds.core/SubmitBuild}
  ([cmd]
   (g/check-return! (:returns core/SubmitBuild-command)
                    (core/execute! (core/->SubmitBuild [cmd]))))
  ([client request]
   (g/check-return! (:returns core/SubmitBuild-command)
                    (core/execute! (core/->SubmitBuild [client request])))))
