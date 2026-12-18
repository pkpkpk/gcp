(ns gcp.genai.batches
  "Idiomatic Clojure facade for Google GenAI Batches (client.batches)."
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.genai.batches.core :as core]
   [gcp.genai.core :as genai-core])
  (:import
   [com.google.genai Client]))

(defn create
  "Creates a batch job."
  ([model src]
   (core/create (genai-core/client) model src nil))
  ([a b c]
   (if (instance? Client a)
     (core/create a b c nil)
     (core/create (genai-core/client) a b c)))
  ([^Client cli model src config]
   (core/create cli model src config)))

(defn create-embeddings
  "Creates an embeddings batch job."
  ([model src]
   (core/create-embeddings (genai-core/client) model src nil))
  ([a b c]
   (if (instance? Client a)
     (core/create-embeddings a b c nil)
     (core/create-embeddings (genai-core/client) a b c)))
  ([^Client cli model src config]
   (core/create-embeddings cli model src config)))

(defn get
  "Gets a batch job by name."
  ([name]
   (core/get-job (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/get-job a b nil)
     (core/get-job (genai-core/client) a b)))
  ([^Client cli name config]
   (core/get-job cli name config)))

(defn cancel
  "Cancels a batch job by name."
  ([name]
   (core/cancel (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/cancel a b nil)
     (core/cancel (genai-core/client) a b)))
  ([^Client cli name config]
   (core/cancel cli name config)))

(defn delete
  "Deletes a batch job by name."
  ([name]
   (core/delete (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/delete a b nil)
     (core/delete (genai-core/client) a b)))
  ([^Client cli name config]
   (core/delete cli name config)))

(defn list
  "Lists batch jobs."
  ([]
   (core/list-jobs (genai-core/client) nil))
  ([arg]
   (if (instance? Client arg)
     (core/list-jobs arg nil)
     (core/list-jobs (genai-core/client) arg)))
  ([^Client cli config]
   (core/list-jobs cli config)))
