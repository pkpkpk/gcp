(ns gcp.genai
  "Idiomatic Clojure facade for Google GenAI (com.google.genai)."
  (:require
   [gcp.genai.core :as core]
   [gcp.global.discovery :as discovery])
  (:import
   [com.google.genai Client]))

(defn ^Client client
  "Returns a cached or default com.google.genai.Client."
  ([] (core/client))
  ([arg] (core/client arg)))

(defn generate-content
  "Generates model content for a model, contents (string, Content, or seq of Content), and optional config."
  ([arg]
   (let [{:keys [client model contents config]} arg]
     (core/generate-content (or client (core/client)) model contents config)))
  ([a b]
   (if (instance? Client a)
     (let [{:keys [model contents config]} b]
       (core/generate-content a model contents config))
     (core/generate-content (core/client) a b nil)))
  ([a b c]
   (if (instance? Client a)
     (core/generate-content a b c nil)
     (core/generate-content (core/client) a b c)))
  ([^Client cli model contents config]
   (core/generate-content cli model contents config)))

(defn generate-content-stream
  "Streams model content as a lazy eduction of GenerateContentResponse EDN maps."
  ([model contents]
   (core/generate-content-stream (core/client) model contents nil))
  ([a b c]
   (if (instance? Client a)
     (core/generate-content-stream a b c nil)
     (core/generate-content-stream (core/client) a b c)))
  ([^Client cli model contents config]
   (core/generate-content-stream cli model contents config)))

(defn embed-content
  "Generates embeddings for a model and contents."
  ([model contents]
   (core/embed-content (core/client) model contents nil))
  ([a b c]
   (if (instance? Client a)
     (core/embed-content a b c nil)
     (core/embed-content (core/client) a b c)))
  ([^Client cli model contents config]
   (core/embed-content cli model contents config)))

(defn count-tokens
  "Counts tokens for a model and contents."
  ([model contents]
   (core/count-tokens (core/client) model contents nil))
  ([a b c]
   (if (instance? Client a)
     (core/count-tokens a b c nil)
     (core/count-tokens (core/client) a b c)))
  ([^Client cli model contents config]
   (core/count-tokens cli model contents config)))

(defn compute-tokens
  "Computes tokens for a model and contents."
  ([model contents]
   (core/compute-tokens (core/client) model contents nil))
  ([a b c]
   (if (instance? Client a)
     (core/compute-tokens a b c nil)
     (core/compute-tokens (core/client) a b c)))
  ([^Client cli model contents config]
   (core/compute-tokens cli model contents config)))

(defn generate-videos
  "Generates videos for a model, GenerateVideosSource, and optional config."
  ([model source]
   (core/generate-videos (core/client) model source nil))
  ([a b c]
   (if (instance? Client a)
     (core/generate-videos a b c nil)
     (core/generate-videos (core/client) a b c)))
  ([^Client cli model source config]
   (core/generate-videos cli model source config)))

(defn upscale-image
  "Upscales an image by upscale-factor."
  ([model image upscale-factor]
   (core/upscale-image (core/client) model image upscale-factor nil))
  ([a b c d]
   (if (instance? Client a)
     (core/upscale-image a b c d nil)
     (core/upscale-image (core/client) a b c d)))
  ([^Client cli model image upscale-factor config]
   (core/upscale-image cli model image upscale-factor config)))

(defn recontext-image
  "Recontextualizes an image."
  ([model source]
   (core/recontext-image (core/client) model source nil))
  ([a b c]
   (if (instance? Client a)
     (core/recontext-image a b c nil)
     (core/recontext-image (core/client) a b c)))
  ([^Client cli model source config]
   (core/recontext-image cli model source config)))

(defn segment-image
  "Segments an image."
  ([model source]
   (core/segment-image (core/client) model source nil))
  ([a b c]
   (if (instance? Client a)
     (core/segment-image a b c nil)
     (core/segment-image (core/client) a b c)))
  ([^Client cli model source config]
   (core/segment-image cli model source config)))

(defn get-model
  "Gets a model by name."
  ([model]
   (core/get-model (core/client) model nil))
  ([a b]
   (if (instance? Client a)
     (core/get-model a b nil)
     (core/get-model (core/client) a b)))
  ([^Client cli model config]
   (core/get-model cli model config)))

(defn update-model
  "Updates a model."
  ([model config]
   (core/update-model (core/client) model config))
  ([^Client cli model config]
   (core/update-model cli model config)))

(defn delete-model
  "Deletes a model."
  ([model]
   (core/delete-model (core/client) model nil))
  ([a b]
   (if (instance? Client a)
     (core/delete-model a b nil)
     (core/delete-model (core/client) a b)))
  ([^Client cli model config]
   (core/delete-model cli model config)))

(defn list-models
  "Lists models."
  ([]
   (core/list-models (core/client) nil))
  ([arg]
   (if (instance? Client arg)
     (core/list-models arg nil)
     (core/list-models (core/client) arg)))
  ([^Client cli config]
   (core/list-models cli config)))

(defn generate-images
  "Generates images for a model and prompt."
  ([model prompt]
   (core/generate-images (core/client) model prompt nil))
  ([a b c]
   (if (instance? Client a)
     (core/generate-images a b c nil)
     (core/generate-images (core/client) a b c)))
  ([^Client cli model prompt config]
   (core/generate-images cli model prompt config)))

(defn edit-image
  "Edits an image with reference images."
  ([model prompt reference-images]
   (core/edit-image (core/client) model prompt reference-images nil))
  ([a b c d]
   (if (instance? Client a)
     (core/edit-image a b c d nil)
     (core/edit-image (core/client) a b c d)))
  ([^Client cli model prompt reference-images config]
   (core/edit-image cli model prompt reference-images config)))

(defn discover
  "Unified discovery & validation entry point for gcp.genai."
  ([] (discovery/discover 'gcp.genai))
  ([action & args] (apply discovery/discover 'gcp.genai action args)))

(defn build-info
  "Returns build metadata for gcp.genai."
  []
  {:name 'gcp.genai
   :version "2.10.0"})
