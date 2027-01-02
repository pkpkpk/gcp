(ns gcp.dev.packages.all
  "Loads all GCP package namespaces so every package is registered in gcp.dev.pkg.registry."
  (:require
   [gcp.dev.packages.agentplatform]
   [gcp.dev.packages.artifact-registry]
   [gcp.dev.packages.bigquery]
   [gcp.dev.packages.cloudbuild]
   [gcp.dev.packages.compute]
   [gcp.dev.packages.developer-knowledge]
   [gcp.dev.packages.genai]
   [gcp.dev.packages.iam-admin]
   [gcp.dev.packages.iam-credentials]
   [gcp.dev.packages.iam-policy]
   [gcp.dev.packages.logging]
   [gcp.dev.packages.monitoring]
   [gcp.dev.packages.pubsub]
   [gcp.dev.packages.run]
   [gcp.dev.packages.scheduler]
   [gcp.dev.packages.secretmanager]
   [gcp.dev.packages.storage]
   [gcp.dev.packages.storage-control]
   [gcp.dev.packages.tasks]
   [gcp.dev.packages.vertexai]))
