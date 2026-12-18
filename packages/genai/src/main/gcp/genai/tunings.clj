(ns gcp.genai.tunings
  "Idiomatic Clojure facade for Google GenAI Tunings (client.tunings)."
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.genai.core :as genai-core]
   [gcp.genai.tunings.core :as core])
  (:import
   [com.google.genai Client]))

(defn tune
  "Creates a tuning job."
  ([base-model dataset]
   (core/tune (genai-core/client) base-model dataset nil))
  ([a b c]
   (if (instance? Client a)
     (core/tune a b c nil)
     (core/tune (genai-core/client) a b c)))
  ([^Client cli base-model dataset config]
   (core/tune cli base-model dataset config)))

(defn get
  "Gets a tuning job by name."
  ([name]
   (core/get-job (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/get-job a b nil)
     (core/get-job (genai-core/client) a b)))
  ([^Client cli name config]
   (core/get-job cli name config)))

(defn cancel
  "Cancels a tuning job by name."
  ([name]
   (core/cancel (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/cancel a b nil)
     (core/cancel (genai-core/client) a b)))
  ([^Client cli name config]
   (core/cancel cli name config)))

(defn list
  "Lists tuning jobs."
  ([]
   (core/list-jobs (genai-core/client) nil))
  ([arg]
   (if (instance? Client arg)
     (core/list-jobs arg nil)
     (core/list-jobs (genai-core/client) arg)))
  ([^Client cli config]
   (core/list-jobs cli config)))
