(ns gcp.dev.packages.genai
  "Package definition, REPL workflow, and 3-tier update protocol for gcp.genai."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]))

(def pkg-key :genai)

(def main-namespaces
  ['gcp.genai])

(def package
  {:name                    'gcp.genai
   :lib                     'com.github.pkpkpk/gcp.genai
   :description             "edn bindings for the google-genai sdk"
   :package-root            (io/file layout/packages-root "genai")
   :bindings-target-root    (io/file layout/packages-root "genai/src/bindings")
   :state-root              (io/file layout/state-root "genai")
   :type                    :static
   :discovery-url           "https://generativelanguage.googleapis.com/$discovery/rest?version=v1beta"
   :googleapis/mvn-org      "com.google.genai"
   :googleapis/mvn-artifact "google-genai"
   :googleapis/git-repo     "java-genai"
   :main-namespaces         main-namespaces
   :facades                 [{:facade-ns     'gcp.genai
                              :generated?    false
                              :service       "generativelanguage"
                              :version       "v1beta"
                              :discovery-url "https://generativelanguage.googleapis.com/$discovery/rest?version=v1beta"
                              :dk-filter     "uri = \"https://ai.google.dev/*\""}]
   :api-roots               ["com.google.genai.Client"]
   :include                 ["/src/main/java/com/google/genai"]
   :exclude                 ["/src/main/java/com/google/genai/gaos/operations"
                             "/src/main/java/com/google/genai/gaos/utils"
                             "/src/main/java/com/google/genai/gaos/hooks"
                             "/src/main/java/com/google/genai/gaos/models/errors"
                             "/src/main/java/com/google/genai/gaos/models/operations"]
   :certify-roots           ["com.google.genai.gaos.models.decisions.CreateDecisionRequest"
                             "com.google.genai.gaos.models.decisions.CreateDecisionResponse"
                             "com.google.genai.types.AuthToken"
                             "com.google.genai.types.BatchJob"
                             "com.google.genai.types.BatchJobSource"
                             "com.google.genai.types.CachedContent"
                             "com.google.genai.types.CancelBatchJobConfig"
                             "com.google.genai.types.CancelTuningJobConfig"
                             "com.google.genai.types.CancelTuningJobResponse"
                             "com.google.genai.types.ComputeTokensConfig"
                             "com.google.genai.types.ComputeTokensResponse"
                             "com.google.genai.types.ComputeTokensResult"
                             "com.google.genai.types.Content"
                             "com.google.genai.types.CountTokensConfig"
                             "com.google.genai.types.CountTokensResponse"
                             "com.google.genai.types.CountTokensResult"
                             "com.google.genai.types.CreateAuthTokenConfig"
                             "com.google.genai.types.CreateBatchJobConfig"
                             "com.google.genai.types.CreateCachedContentConfig"
                             "com.google.genai.types.CreateEmbeddingsBatchJobConfig"
                             "com.google.genai.types.CreateFileSearchStoreConfig"
                             "com.google.genai.types.DeleteBatchJobConfig"
                             "com.google.genai.types.DeleteCachedContentConfig"
                             "com.google.genai.types.DeleteCachedContentResponse"
                             "com.google.genai.types.DeleteDocumentConfig"
                             "com.google.genai.types.DeleteFileConfig"
                             "com.google.genai.types.DeleteFileResponse"
                             "com.google.genai.types.DeleteFileSearchStoreConfig"
                             "com.google.genai.types.DeleteModelConfig"
                             "com.google.genai.types.DeleteModelResponse"
                             "com.google.genai.types.DeleteResourceJob"
                             "com.google.genai.types.Document"
                             "com.google.genai.types.DownloadFileConfig"
                             "com.google.genai.types.DownloadMediaConfig"
                             "com.google.genai.types.EditImageConfig"
                             "com.google.genai.types.EditImageResponse"
                             "com.google.genai.types.EmbedContentConfig"
                             "com.google.genai.types.EmbedContentResponse"
                             "com.google.genai.types.EmbeddingsBatchJobSource"
                             "com.google.genai.types.File"
                             "com.google.genai.types.FileSearchStore"
                             "com.google.genai.types.GenerateContentConfig"
                             "com.google.genai.types.GenerateContentResponse"
                             "com.google.genai.types.GenerateImagesConfig"
                             "com.google.genai.types.GenerateImagesResponse"
                             "com.google.genai.types.GenerateVideosConfig"
                             "com.google.genai.types.GenerateVideosOperation"
                             "com.google.genai.types.GenerateVideosSource"
                             "com.google.genai.types.GeneratedVideo"
                             "com.google.genai.types.GetBatchJobConfig"
                             "com.google.genai.types.GetCachedContentConfig"
                             "com.google.genai.types.GetDocumentConfig"
                             "com.google.genai.types.GetFileConfig"
                             "com.google.genai.types.GetFileSearchStoreConfig"
                             "com.google.genai.types.GetModelConfig"
                             "com.google.genai.types.GetOperationConfig"
                             "com.google.genai.types.GetTuningJobConfig"
                             "com.google.genai.types.Image"
                             "com.google.genai.types.ImportFileConfig"
                             "com.google.genai.types.ImportFileOperation"
                             "com.google.genai.types.ListBatchJobsConfig"
                             "com.google.genai.types.ListCachedContentsConfig"
                             "com.google.genai.types.ListDocumentsConfig"
                             "com.google.genai.types.ListFileSearchStoresConfig"
                             "com.google.genai.types.ListFilesConfig"
                             "com.google.genai.types.ListModelsConfig"
                             "com.google.genai.types.ListTuningJobsConfig"
                             "com.google.genai.types.LiveClientContextUpdate"
                             "com.google.genai.types.LiveConnectConfig"
                             "com.google.genai.types.LiveSendClientContentParameters"
                             "com.google.genai.types.LiveSendRealtimeInputParameters"
                             "com.google.genai.types.LiveSendToolResponseParameters"
                             "com.google.genai.types.LiveServerMessage"
                             "com.google.genai.types.LiveServerSetupComplete"
                             "com.google.genai.types.Model"
                             "com.google.genai.types.Part"
                             "com.google.genai.types.RecontextImageConfig"
                             "com.google.genai.types.RecontextImageResponse"
                             "com.google.genai.types.RecontextImageSource"
                             "com.google.genai.types.RegisterFilesConfig"
                             "com.google.genai.types.RegisterFilesResponse"
                             "com.google.genai.types.SegmentImageConfig"
                             "com.google.genai.types.SegmentImageResponse"
                             "com.google.genai.types.SegmentImageSource"
                             "com.google.genai.types.TuningDataset"
                             "com.google.genai.types.UpdateCachedContentConfig"
                             "com.google.genai.types.UpdateModelConfig"
                             "com.google.genai.types.UploadFileConfig"
                             "com.google.genai.types.UploadToFileSearchStoreConfig"
                             "com.google.genai.types.UploadToFileSearchStoreOperation"
                             "com.google.genai.types.UpscaleImageConfig"
                             "com.google.genai.types.UpscaleImageResponse"
                             "com.google.genai.types.Video"]
   :package-prefixes        #{"com.google.genai"}})

(reg/register! :genai package)

#!----------------------------------------------------------------------------------------------------------------------

(defn fetch!
  "Fetches all upstream commits and tags for gcp.genai."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.genai."
  []
  (p/status pkg-key))

(defn releases
  "Lists google-genai releases and resolved git tags,
   optionally sliced to [from-ver .. to-ver] inclusive."
  ([] (sync/releases (p/as-pkg pkg-key)))
  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))

(defn delta
  "Returns SDK-scoped commits and raw file changes for gcp.genai."
  ([] (p/delta pkg-key))
  ([new-rev] (p/delta pkg-key new-rev))
  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))

(defn summary
  "Returns classified commits, AST-analyzed Java changes, and 3-tier triage for gcp.genai."
  ([] (p/summary pkg-key))
  ([new-rev] (p/summary pkg-key new-rev))
  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))

(defn tier
  "Returns :superficial, :regenerate, or :interpret for gcp.genai."
  ([] (tier (summary)))
  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))

(defn needs-interpretation?
  "Returns true if the update is tier :interpret (requires human/LLM review)."
  ([] (needs-interpretation? (summary)))
  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))

(defn handoff
  "Builds a structured handoff report mapping upstream changes onto local gcp.genai files."
  ([] (sync/handoff (p/as-pkg pkg-key)))
  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))

(defn patch
  "Returns the unified diff patch for gcp.genai.
   Supports (patch), (patch opts), (patch summary-or-delta), or (patch summary-or-delta opts)."
  ([] (p/patch pkg-key (summary)))
  ([arg]
   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))
     (p/patch pkg-key arg)
     (p/patch pkg-key (summary) arg)))
  ([summary-or-delta opts]
   (p/patch pkg-key summary-or-delta opts)))

(defn class-patch
  "Returns the unified git diff for a single GenAI class (FQCN or simple class name)."
  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))
  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))

(defn inspect
  "Inspects gcp.genai update status, 3-tier classification, local custom files, and next steps."
  [& opts]
  (apply upd/inspect pkg-key opts))

(defn sync!
  "Syncs gcp.genai manifest.edn, deps.edn, and worktree to the latest Maven release."
  []
  (upd/sync! pkg-key))

(defn regenerate!
  "Regenerates and fuzz-certifies bindings for gcp.genai per the 3-tier gate."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Verifies runtime SDK, certification freshness, and reloads main GenAI namespaces."
  []
  (upd/verify! pkg-key main-namespaces))

(defn release-status
  "Returns read-only release readiness, next version, and global status for gcp.genai."
  []
  (upd/release-status pkg-key))

(defn remaining
  "Returns uncertified GenAI API types grouped by category."
  []
  (upd/remaining-by-category pkg-key))

(defn user-types
  "Returns topologically ordered peer types reachable from client-fqcns (defaults to GenAI Client)."
  ([] (user-types "com.google.genai.Client"))
  ([& client-fqcns] (apply upd/user-types client-fqcns)))

(defn client-methods
  "Returns cleaned method signatures for client-fqcn (defaults to com.google.genai.Client)."
  ([] (client-methods "com.google.genai.Client"))
  ([client-fqcn] (map upd/clean-method (:methods (p/lookup-class pkg-key client-fqcn)))))

(comment
  ;; 3-tier GenAI update protocol:
  (fetch!)
  (inspect)
  (sync!)
  ;; If manifest advanced and JVM had an older SDK loaded, restart REPL now.
  ;; Tier :superficial -> done (or verify!)
  ;; Tier :regenerate  -> (regenerate!) then (verify!)
  ;; Tier :interpret   -> review (handoff) / (class-patch "Client"), update custom/main/definitions,
  ;;                      then (regenerate! :force? true) and (verify!)
  )
