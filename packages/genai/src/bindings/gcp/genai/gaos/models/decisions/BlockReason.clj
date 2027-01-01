;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.BlockReason
  {:doc
     "BlockReason\n\n<p>Optional. If set, the input was blocked and no answers are returned."
   :file-git-sha "237e9a307db588cbf40d4051fdc717970b6165be"
   :fqcn "com.google.genai.gaos.models.decisions.BlockReason"
   :gcp.dev/certification
     {:base-seed 1798637242858
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637242858 :standard 1798637242859 :stress 1798637242860}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:22.860923872Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.value arg)]
      (global/strict! :gcp.genai.gaos.models.decisions/BlockReason res :to-edn)
      res)))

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