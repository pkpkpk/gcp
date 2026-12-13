(ns gcp.dev.packages.vertexai
  "Package definition for gcp.vertexai."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]))

(def pkg-key :vertexai)

(def package
  {:name                    'gcp.vertexai
   :lib                     'com.github.pkpkpk/gcp.vertexai
   :description             "edn bindings for the google-cloud-vertexai sdk"
   :package-root            (io/file layout/packages-root "vertexai")
   :bindings-target-root    (io/file layout/packages-root "vertexai/src/bindings")
   :state-root              (io/file layout/state-root "vertexai")
   :type                    :static
   :discovery-url           "https://aiplatform.googleapis.com/$discovery/rest?version=v1"
   :googleapis/mvn-org      "com.google.cloud"
   :googleapis/mvn-artifact "google-cloud-vertexai"
   :googleapis/git-repo     "java-vertexai"
   :api-roots               ["com.google.cloud.vertexai.VertexAI"
                             "com.google.cloud.vertexai.api.LlmUtilityServiceSettings"
                             "com.google.cloud.vertexai.api.PredictionServiceSettings"
                             "com.google.cloud.vertexai.api.EndpointServiceSettings"
                             "com.google.cloud.vertexai.genai.Client"]
   :include                 ["/google-cloud-vertexai/src/main/java/com/google/cloud/vertexai/VertexAI.java"
                             "/google-cloud-vertexai/src/main/java/com/google/cloud/vertexai/api"
                             "/google-cloud-vertexai/src/main/java/com/google/cloud/vertexai/genai"
                             "/proto-google-cloud-vertexai-v1/src/main/java/com/google/cloud/vertexai/api"]
   :exclude                 ["/google-cloud-vertexai/src/main/java/com/google/cloud/vertexai/api/stub"
                             "/google-cloud-vertexai/src/main/java/com/google/cloud/vertexai/generativeai"]
   :exempt-types            #{"com.google.cloud.vertexai.api.PredictionServiceClient.ListLocationsPagedResponse"
                              "com.google.cloud.vertexai.api.EndpointServiceClient.ListEndpointsPagedResponse"
                              "com.google.cloud.vertexai.api.EndpointServiceClient.ListLocationsPagedResponse"
                              "com.google.cloud.vertexai.api.LlmUtilityServiceClient.ListLocationsPagedResponse"
                              "com.google.cloud.vertexai.api.PredictionServiceSettings"
                              "com.google.cloud.vertexai.api.EndpointServiceSettings"
                              "com.google.cloud.vertexai.api.LlmUtilityServiceSettings"
                              "com.google.cloud.vertexai.api.stub.PredictionServiceStub"
                              "com.google.cloud.vertexai.api.stub.EndpointServiceStub"
                              "com.google.cloud.vertexai.api.stub.LlmUtilityServiceStub"}
   :package-prefixes        #{"com.google.cloud.vertexai"}})

(reg/register! :vertexai package)
