;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ProjectSettings
  {:doc
     "<pre>\nThe Artifact Registry settings that apply to a Project.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ProjectSettings}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ProjectSettings"
   :gcp.dev/certification
     {:base-seed 1798637250139
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637250139 :standard 1798637250140 :stress 1798637250141}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:30.143275200Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ProjectSettings
            ProjectSettings$Builder ProjectSettings$RedirectionState]))

(declare from-edn to-edn RedirectionState-from-edn RedirectionState-to-edn)

(def RedirectionState-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe possible redirection states for legacy repositories.\n</pre>\n\nProtobuf enum {@code google.devtools.artifactregistry.v1.ProjectSettings.RedirectionState}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/ProjectSettings.RedirectionState}
   "REDIRECTION_STATE_UNSPECIFIED" "REDIRECTION_FROM_GCR_IO_DISABLED"
   "REDIRECTION_FROM_GCR_IO_ENABLED"
   "REDIRECTION_FROM_GCR_IO_ENABLED_AND_COPYING"
   "REDIRECTION_FROM_GCR_IO_PARTIAL_AND_COPYING"])

(defn ^ProjectSettings from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ProjectSettings arg :from-edn)
  (let [builder (ProjectSettings/newBuilder)]
    (when (some? (get arg :legacyRedirectionState))
      (.setLegacyRedirectionState builder
                                  (ProjectSettings$RedirectionState/valueOf
                                    (get arg :legacyRedirectionState))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :pullPercent))
      (.setPullPercent builder (int (get arg :pullPercent))))
    (.build builder)))

(defn to-edn
  [^ProjectSettings arg]
  (when arg
    (let [res (cond-> {}
                (.getLegacyRedirectionState arg)
                  (assoc :legacyRedirectionState
                    (.name (.getLegacyRedirectionState arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.getPullPercent arg) (assoc :pullPercent
                                        (.getPullPercent arg)))]
      (global/strict! :gcp.artifact-registry.v1/ProjectSettings res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe Artifact Registry settings that apply to a Project.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ProjectSettings}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ProjectSettings}
   [:legacyRedirectionState
    {:optional true,
     :getter-doc
       "<pre>\nThe redirection state of the legacy repositories in this project.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.ProjectSettings.RedirectionState legacy_redirection_state = 2;\n</code>\n\n@return The legacyRedirectionState.",
     :setter-doc
       "<pre>\nThe redirection state of the legacy repositories in this project.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.ProjectSettings.RedirectionState legacy_redirection_state = 2;\n</code>\n\n@param value The legacyRedirectionState to set.\n@return This builder for chaining."}
    [:enum {:closed true} "REDIRECTION_STATE_UNSPECIFIED"
     "REDIRECTION_FROM_GCR_IO_DISABLED" "REDIRECTION_FROM_GCR_IO_ENABLED"
     "REDIRECTION_FROM_GCR_IO_FINALIZED"
     "REDIRECTION_FROM_GCR_IO_ENABLED_AND_COPYING"
     "REDIRECTION_FROM_GCR_IO_PARTIAL_AND_COPYING"]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the project's settings.\n\nAlways of the form:\nprojects/{project-id}/projectSettings\n\nIn update request: never set\nIn response: always set\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe name of the project's settings.\n\nAlways of the form:\nprojects/{project-id}/projectSettings\n\nIn update request: never set\nIn response: always set\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pullPercent
    {:optional true,
     :getter-doc
       "<pre>\nThe percentage of pull traffic to redirect from GCR to AR when using\npartial redirection.\n</pre>\n\n<code>int32 pull_percent = 3;</code>\n\n@return The pullPercent.",
     :setter-doc
       "<pre>\nThe percentage of pull traffic to redirect from GCR to AR when using\npartial redirection.\n</pre>\n\n<code>int32 pull_percent = 3;</code>\n\n@param value The pullPercent to set.\n@return This builder for chaining."}
    :i32]])

(global/include-registry!
  "gcp.artifact-registry.v1.ProjectSettings"
  {:gcp.artifact-registry.v1/ProjectSettings schema,
   :gcp.artifact-registry.v1/ProjectSettings.RedirectionState
     RedirectionState-schema})