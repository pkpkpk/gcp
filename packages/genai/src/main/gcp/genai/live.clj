(ns gcp.genai.live
  "Idiomatic Clojure facade for Google GenAI Live WebSocket (client.async.live)."
  (:require
   [gcp.genai.core :as genai-core]
   [gcp.genai.live.core :as core])
  (:import
   [com.google.genai AsyncSession Client]))

(defn connect
  "Connects to the Live API, returning a CompletableFuture<AsyncSession>."
  ([model]
   (core/connect (genai-core/client) model nil))
  ([a b]
   (if (instance? Client a)
     (core/connect a b nil)
     (core/connect (genai-core/client) a b)))
  ([^Client cli model config]
   (core/connect cli model config)))

(defn send-client-content
  [^AsyncSession session params]
  (core/send-client-content session params))

(defn send-realtime-input
  [^AsyncSession session params]
  (core/send-realtime-input session params))

(defn send-tool-response
  [^AsyncSession session params]
  (core/send-tool-response session params))

(defn send-context-update
  [^AsyncSession session params]
  (core/send-context-update session params))

(defn receive
  "Registers a callback `(fn [edn-msg])` for incoming LiveServerMessage events."
  [^AsyncSession session f]
  (core/receive session f))

(defn close
  [^AsyncSession session]
  (core/close session))

(defn session-id
  [^AsyncSession session]
  (core/session-id session))

(defn setup-complete
  [^AsyncSession session]
  (core/setup-complete session))
