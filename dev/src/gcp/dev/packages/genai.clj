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
                              :dk-filter     "uri = \"https://ai.google.dev/*\""
                              :groups        [{:id    :models
                                               :title "Models & Content Generation"
                                               :doc   "Generate content, streams, embeddings, images, videos, and manage models."
                                               :url   "https://ai.google.dev/api/generate-content"}
                                              {:id    :decisions
                                               :title "Decisions (/v1beta)"
                                               :doc   "Evaluate structured noul/choice/score questions (0 output tokens)."
                                               :url   "https://ai.google.dev/api"}
                                              {:id    :batches
                                               :title "Batch Jobs"
                                               :doc   "Submit and manage asynchronous inline/JSONL/GCS batch generation jobs (50% discount)."
                                               :url   "https://ai.google.dev/api/batch-api"}
                                              {:id    :caches
                                               :title "Context Caching"
                                               :doc   "Cache large prompt prefixes server-side."
                                               :url   "https://ai.google.dev/api/caching"}
                                              {:id    :chats
                                               :title "Stateful Chats"
                                               :doc   "Multi-turn stateful chat sessions."
                                               :url   "https://ai.google.dev/api/generate-content"}
                                              {:id    :files
                                               :title "Files & File Search Stores"
                                               :doc   "Upload/manage files and RAG file search stores."
                                               :url   "https://ai.google.dev/api/files"}
                                              {:id    :live
                                               :title "Live WebSocket & Ephemeral Tokens"
                                               :doc   "Bidirectional WebSocket streaming sessions and ephemeral auth tokens."
                                               :url   "https://ai.google.dev/api/live"}
                                              {:id    :async
                                               :title "Async Sub-Clients"
                                               :doc   "CompletableFuture-returning async wrappers."
                                               :url   "https://ai.google.dev/api"}
                                              {:id    :tunings
                                               :title "Tunings, Operations & Local Tokenizer"
                                               :doc   "Supervised fine-tuning, LRO polling, and offline tokenization."
                                               :url   "https://ai.google.dev/api/tuning"}]
                              :ops-overrides
                              {'gcp.genai/generate-content
                               {:group    :models
                                :summary  "Generates model content for a model, contents (String/Content/seq), and optional GenerateContentConfig."
                                :semantics #{:sync :blocking}
                                :pitfalls ["Gemma 4 models emit {:thought true} parts; filter them when extracting answer text."
                                           "gemini-2.5-flash and gemini-2.5-flash-lite return 404 for new users; use gemini-3.5-flash-lite or gemini-3.5-flash."]}
                               'gcp.genai/generate-content-stream
                               {:group     :models
                                :summary   "Streams model content as a lazy eduction of GenerateContentResponse EDN maps."
                                :semantics #{:streaming}}
                               'gcp.genai/embed-content
                               {:group     :models
                                :summary   "Generates vector embeddings for a model and contents."
                                :semantics #{:sync :blocking}}
                               'gcp.genai/count-tokens
                               {:group     :models
                                :summary   "Counts tokens remotely for a model and contents."
                                :semantics #{:sync :read-only :blocking}}
                               'gcp.genai/compute-tokens
                               {:group     :models
                                :summary   "Computes token IDs and pieces for a model and contents."
                                :semantics #{:sync :read-only :blocking}}
                               'gcp.genai/generate-videos
                               {:group     :models
                                :summary   "Starts an asynchronous video generation long-running operation."
                                :semantics #{:async}}
                               'gcp.genai/generate-images
                               {:group     :models
                                :summary   "Generates images from a text prompt using an Imagen model."
                                :semantics #{:sync :blocking}}
                               'gcp.genai/edit-image
                               {:group     :models
                                :summary   "Edits an image with a prompt and reference images."
                                :semantics #{:sync :blocking}}
                               'gcp.genai/upscale-image
                               {:group     :models
                                :summary   "Upscales an image by upscale-factor."
                                :semantics #{:sync :blocking}}
                               'gcp.genai/recontext-image
                               {:group     :models
                                :summary   "Recontextualizes an image."
                                :semantics #{:sync :blocking}}
                               'gcp.genai/segment-image
                               {:group     :models
                                :summary   "Segments objects/regions inside an image."
                                :semantics #{:sync :blocking}}
                               'gcp.genai/get-model
                               {:group     :models
                                :summary   "Retrieves metadata for a model by name."
                                :semantics #{:sync :read-only :blocking}}
                               'gcp.genai/update-model
                               {:group     :models
                                :summary   "Updates mutable metadata fields on a tuned model."
                                :semantics #{:sync :update :blocking}}
                               'gcp.genai/delete-model
                               {:group     :models
                                :summary   "Deletes a tuned model by name."
                                :semantics #{:sync :destructive :blocking}}
                               'gcp.genai/list-models
                               {:group     :models
                                :summary   "Lists available GenAI models as a lazy eduction."
                                :semantics #{:lazy :read-only}}
                               'gcp.genai.decisions/create
                               {:group     :decisions
                                :summary   "Evaluates structured noul/choice/score decision questions against a shared context (0 output tokens)."
                                :semantics #{:sync :read-only :blocking}
                                :pitfalls  ["Use \"gemini-decision-1\" or \"gemini-decision-2\" — chat models return 404."
                                            ":model lives inside request, :instructions inside each question map, and :type is required (\"noul\"/\"choice\"/\"score\")."
                                            "Pass {:api-version \"v1beta\"} as opts."]}
                               'gcp.genai.batches/create
                               {:group     :batches
                                :summary   "Creates a batch generation job (50% discount vs synchronous generate-content)."
                                :semantics #{:async :create}
                                :pitfalls  ["gemini-2.5-flash-lite is retired for new users (404); use \"gemini-3.5-flash-lite\"."
                                            "gemma-4-26b-a4b-it and gemma-4-31b-it do NOT support batches/create."
                                            "In :inlinedRequests, :contents must be [{:role \"user\" :parts [{:text prompt}]}], not a bare string."
                                            "Responses may contain :thoughtSignature Byte vectors; strip before Fressian/konserve caching."]}
                               'gcp.genai.batches/create-embeddings
                               {:group     :batches
                                :summary   "Creates an embeddings batch job."
                                :semantics #{:async :create}}
                               'gcp.genai.batches/get
                               {:group     :batches
                                :summary   "Retrieves a batch job status and results by name."
                                :semantics #{:sync :read-only :blocking}}
                               'gcp.genai.batches/cancel
                               {:group     :batches
                                :summary   "Cancels an in-flight batch job by name."
                                :semantics #{:sync :destructive :blocking}}
                               'gcp.genai.batches/delete
                               {:group     :batches
                                :summary   "Deletes a batch job by name."
                                :semantics #{:sync :destructive :blocking}}
                               'gcp.genai.batches/list
                               {:group     :batches
                                :summary   "Lists batch jobs as a lazy eduction."
                                :semantics #{:lazy :read-only}}
                               'gcp.genai.caches/create
                               {:group :caches :summary "Creates a server-side context cache." :semantics #{:sync :create :blocking}}
                               'gcp.genai.caches/get
                               {:group :caches :summary "Retrieves a context cache by name." :semantics #{:sync :read-only :blocking}}
                               'gcp.genai.caches/update
                               {:group :caches :summary "Updates TTL/expiration on a context cache." :semantics #{:sync :update :blocking}}
                               'gcp.genai.caches/delete
                               {:group :caches :summary "Deletes a context cache by name." :semantics #{:sync :destructive :blocking}}
                               'gcp.genai.caches/list
                               {:group :caches :summary "Lists context caches as a lazy eduction." :semantics #{:lazy :read-only}}
                               'gcp.genai.chats/create
                               {:group :chats :summary "Creates a stateful multi-turn Chat session." :semantics #{:pure-local}}
                               'gcp.genai.chats/send-message
                               {:group :chats :summary "Sends a message on a Chat session." :semantics #{:sync :blocking}}
                               'gcp.genai.chats/send-message-stream
                               {:group :chats :summary "Streams a reply on a Chat session." :semantics #{:streaming}}
                               'gcp.genai.chats/get-history
                               {:group :chats :summary "Returns Chat history as a vector of Content EDN maps." :semantics #{:pure-local :read-only}}
                               'gcp.genai.files/upload
                               {:group :files :summary "Uploads a file to the Gemini Files API." :semantics #{:sync :create :blocking}}
                               'gcp.genai.files/download
                               {:group :files :summary "Downloads a file/video to local disk." :semantics #{:sync :read-only :blocking}}
                               'gcp.genai.files/register-files
                               {:group :files :summary "Registers GCS URIs with GoogleCredentials." :semantics #{:sync :create :blocking}}
                               'gcp.genai.files/get
                               {:group :files :summary "Retrieves file metadata by name." :semantics #{:sync :read-only :blocking}}
                               'gcp.genai.files/delete
                               {:group :files :summary "Deletes an uploaded file by name." :semantics #{:sync :destructive :blocking}}
                               'gcp.genai.files/list
                               {:group :files :summary "Lists uploaded files as a lazy eduction." :semantics #{:lazy :read-only}}
                               'gcp.genai.file-search-stores/create
                               {:group :files :summary "Creates a RAG file search store." :semantics #{:sync :create :blocking}}
                               'gcp.genai.file-search-stores/get
                               {:group :files :summary "Retrieves a file search store by name." :semantics #{:sync :read-only :blocking}}
                               'gcp.genai.file-search-stores/delete
                               {:group :files :summary "Deletes a file search store by name." :semantics #{:sync :destructive :blocking}}
                               'gcp.genai.file-search-stores/list
                               {:group :files :summary "Lists file search stores as a lazy eduction." :semantics #{:lazy :read-only}}
                               'gcp.genai.file-search-stores/import-file
                               {:group :files :summary "Imports a GenAI file into a file search store." :semantics #{:async :create}}
                               'gcp.genai.file-search-stores/upload-to-file-search-store
                               {:group :files :summary "Uploads a file directly into a file search store." :semantics #{:async :create}}
                               'gcp.genai.file-search-stores/download-media
                               {:group :files :summary "Downloads raw media bytes from a file search store." :semantics #{:sync :read-only :blocking}}
                               'gcp.genai.file-search-stores/get-document
                               {:group :files :summary "Gets a document in a file search store." :semantics #{:sync :read-only :blocking}}
                               'gcp.genai.file-search-stores/delete-document
                               {:group :files :summary "Deletes a document in a file search store." :semantics #{:sync :destructive :blocking}}
                               'gcp.genai.file-search-stores/list-documents
                               {:group :files :summary "Lists documents in a file search store." :semantics #{:lazy :read-only}}
                               'gcp.genai.live/connect
                               {:group :live :summary "Opens a bidirectional Live API WebSocket session." :semantics #{:async :streaming}}
                               'gcp.genai.tokens/create
                               {:group :live :summary "Creates an ephemeral auth token." :semantics #{:sync :create :blocking}}
                               'gcp.genai.operations/get
                               {:group :tunings :summary "Polls a long-running operation." :semantics #{:sync :read-only :blocking}}
                               'gcp.genai.operations/get-videos-operation
                               {:group :tunings :summary "Polls a GenerateVideosOperation." :semantics #{:sync :read-only :blocking}}
                               'gcp.genai.local-tokenizer/tokenizer
                               {:group :tunings :summary "Constructs an offline LocalTokenizer." :semantics #{:pure-local}}
                               'gcp.genai.local-tokenizer/count-tokens
                               {:group :tunings :summary "Counts tokens locally with zero network calls." :semantics #{:pure-local :read-only}}
                               'gcp.genai.local-tokenizer/compute-tokens
                               {:group :tunings :summary "Computes token IDs locally with zero network calls." :semantics #{:pure-local :read-only}}
                               'gcp.genai.tunings/tune
                               {:group :tunings :summary "Creates a supervised fine-tuning job." :semantics #{:async :create}}
                               'gcp.genai.tunings/get
                               {:group :tunings :summary "Retrieves a tuning job by name." :semantics #{:sync :read-only :blocking}}
                               'gcp.genai.tunings/cancel
                               {:group :tunings :summary "Cancels a running tuning job." :semantics #{:sync :destructive :blocking}}
                               'gcp.genai.tunings/list
                               {:group :tunings :summary "Lists tuning jobs as a lazy eduction." :semantics #{:lazy :read-only}}
                               'gcp.genai.async/generate-content
                               {:group :async :summary "Async CompletableFuture wrapper for generate-content." :semantics #{:async}}
                               'gcp.genai.async/create-batch
                               {:group :async :summary "Async CompletableFuture wrapper for batches/create." :semantics #{:async :create}}
                               'gcp.genai.async/create-decision
                               {:group :async :summary "Async CompletableFuture wrapper for decisions/create." :semantics #{:async :read-only}}}}]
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
