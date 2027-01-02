# gcp.genai

[![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.genai.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.genai) [![cljdoc badge](https://cljdoc.org/badge/com.github.pkpkpk/gcp.genai)](https://cljdoc.org/d/com.github.pkpkpk/gcp.genai)

Upstream: [`google-genai@2.12.0`](https://github.com/googleapis/java-genai/tree/ff512a7b3109dcbe8c2848cfe2b7b9815a8e56af) · [CHANGELOG.md](./CHANGELOG.md) · [All GCP Packages](../../README.md)

edn bindings for the google-genai sdk (upstream `google-genai@2.12.0`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.genai {:mvn/version "2.12.0.3"}}
```

## Client & Quickstart

- `(gcp.genai/client)` (or with opts map) caches and reuses one shared client instance per config.
- Override per scope with `(binding [gcp.genai.core/*client* ...] ...)`.

```clojure
(require '[gcp.genai :as genai]
         '[gcp.genai.decisions :as decisions])

;; Requires GEMINI_API_KEY (or Vertex AI config map)
(genai/generate-content "gemini-3.5-flash-lite" "Summarize EDN in one line.")

(decisions/create
  {:model "gemini-decision-1"
   :input "Deletes the bucket."
   :questions {:destructive {:type "noul"
                             :instructions "Is this destructive?"
                             :criteria {:trueDescription "Destructive."
                                        :falseDescription "Safe."}}}}
  {:api-version "v1beta"})
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.
- **GenAI notes:** `gcp.genai.async` returns Java `CompletableFuture` (not wrapped `OperationFuture`). For `gcp.genai.decisions/create`, use `"gemini-decision-1"` with `{:api-version "v1beta"}`; filter `{:thought true}` parts on Gemma 4 responses; use `"gemini-3.5-flash-lite"` / `"gemini-3.5-flash"` (2.5 models are retired 404).

## Operations

| Group | Ops | Operations |
| --- | ---: | --- |
| `async` | 3 | async/create-batch, async/create-decision, async/generate-content |
| `batches` | 6 | batches/cancel, batches/create, batches/create-embeddings, batches/delete, batches/get, batches/list |
| `caches` | 5 | caches/create, caches/delete, caches/get, caches/list, caches/update |
| `chats` | 4 | chats/create, chats/get-history, chats/send-message, chats/send-message-stream |
| `decisions` | 1 | decisions/create |
| `files` | 16 | file-search-stores/create, file-search-stores/delete, file-search-stores/delete-document, file-search-stores/download-media, file-search-stores/get, file-search-stores/get-document, file-search-stores/import-file, file-search-stores/list, file-search-stores/list-documents, file-search-stores/upload-to-file-search-store, files/delete, files/download, files/get, files/list, files/register-files, files/upload |
| `live` | 2 | live/connect, tokens/create |
| `models` | 15 | compute-tokens, count-tokens, delete-model, edit-image, embed-content, generate-content, generate-content-stream, generate-images, generate-videos, get-model, list-models, recontext-image, segment-image, update-model, upscale-image |
| `tunings` | 9 | local-tokenizer/compute-tokens, local-tokenizer/count-tokens, local-tokenizer/tokenizer, operations/get, operations/get-videos-operation, tunings/cancel, tunings/get, tunings/list, tunings/tune |

## Offline Discovery

```clojure
(require '[gcp.genai :as genai])

(genai/discover)                         ;; summary, groups, op/schema counts
(genai/discover :readme)                 ;; this package README (offline from JAR)
(genai/discover :search "compute") ;; offline search
(genai/discover :schema :gcp.genai.gaos.models.decisions/Answer {:depth 2})
(genai/discover :contract 'compute-tokens)
```

---

### See Also

- [Root `README.md`](../../README.md) — DWIM, offline `discover`, async & LROs, client lifecycle, and consumer AOT (`compile-clj`).
- Offline copy bundled in JAR (`(pkg/discover :readme)`): `resources/gcp/genai/README.md`.
