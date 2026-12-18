;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.BlockReason
  {:doc
     "BlockReason\n\n<p>Optional. If set, the input was blocked and no answers are returned."
   :file-git-sha "237e9a307db588cbf40d4051fdc717970b6165be"
   :fqcn "com.google.genai.gaos.models.decisions.BlockReason"
   :gcp.dev/certification
     {:base-seed 1797598577038
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598577038 :standard 1797598577039 :stress 1797598577040}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:56:17.930088001Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions BlockReason
            BlockReason$BlockReasonEnum]))

(declare from-edn to-edn BlockReasonEnum-from-edn BlockReasonEnum-to-edn)

(def BlockReasonEnum-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.gaos.models.decisions/BlockReason.BlockReasonEnum}
   "SAFETY" "OTHER" "BLOCKLIST" "PROHIBITED_CONTENT" "IMAGE_SAFETY"])

(defn ^BlockReason from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/BlockReason arg :from-edn)
  (BlockReason/of arg))

(defn to-edn
  [^BlockReason arg]
  {:post
     [(global/strict! :gcp.genai.gaos.models.decisions/BlockReason % :to-edn)]}
  (when arg (.value arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "BlockReason\n\n<p>Optional. If set, the input was blocked and no answers are returned.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.gaos.models.decisions/BlockReason} "safety" "other"
   "blocklist" "prohibited_content" "image_safety"])

(global/include-registry!
  "gcp.genai.gaos.models.decisions.BlockReason"
  {:gcp.genai.gaos.models.decisions/BlockReason schema,
   :gcp.genai.gaos.models.decisions/BlockReason.BlockReasonEnum
     BlockReasonEnum-schema})