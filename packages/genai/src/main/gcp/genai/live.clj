(ns gcp.genai.live
  "Idiomatic Clojure facade for Google GenAI Live WebSocket (client.async.live)."
  (:require
   [gcp.genai.core :as genai-core]
   [gcp.genai.live.core :as core])
  (:import
   [com.google.genai AsyncSession Client]))

(defn connect
  "Opens a bidirectional Live API WebSocket session, returning a `CompletableFuture<AsyncSession>`.

  Arities:
    [model]
    [model config]
    [cli model]
    [cli model config]

  Parameters:
    `config` — optional `:gcp.genai.types/LiveConnectConfig` EDN map"
  ([model]
   (core/connect (genai-core/client) model nil))
  ([a b]
   (if (instance? Client a)
     (core/connect a b nil)
     (core/connect (genai-core/client) a b)))
  ([^Client cli model config]
   (core/connect cli model config)))

(defn send-client-content
  "Sends incremental client conversation turns (`:gcp.genai.types/LiveSendClientContentParameters`) on an open `AsyncSession`."
  [^AsyncSession session params]
  (core/send-client-content session params))

(defn send-realtime-input
  "Sends streaming audio/video/text input (`:gcp.genai.types/LiveSendRealtimeInputParameters`) on an open `AsyncSession`."
  [^AsyncSession session params]
  (core/send-realtime-input session params))

(defn send-tool-response
  "Sends function/tool call responses (`:gcp.genai.types/LiveSendToolResponseParameters`) on an open `AsyncSession`."
  [^AsyncSession session params]
  (core/send-tool-response session params))

(defn send-context-update
  "Updates live session context (`:gcp.genai.types/LiveClientContextUpdate`) on an open `AsyncSession`."
  [^AsyncSession session params]
  (core/send-context-update session params))

(defn receive
  "Registers a callback `(fn [edn-msg])` receiving decoded `:gcp.genai.types/LiveServerMessage` EDN maps."
  [^AsyncSession session f]
  (core/receive session f))

(defn close
  "Closes an open Live API `AsyncSession` WebSocket connection."
  [^AsyncSession session]
  (core/close session))

(defn session-id
  "Returns the server-assigned session ID string for an open `AsyncSession`."
  [^AsyncSession session]
  (core/session-id session))

(defn setup-complete
  "Returns the decoded `:gcp.genai.types/LiveServerSetupComplete` EDN map received after session handshake."
  [^AsyncSession session]
  (core/setup-complete session))
