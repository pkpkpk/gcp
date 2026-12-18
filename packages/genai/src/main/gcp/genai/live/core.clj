(ns gcp.genai.live.core
  "Core execution helpers for gcp.genai.live (client.async.live)."
  (:require
   [gcp.genai.types.LiveClientContextUpdate :as LiveClientContextUpdate]
   [gcp.genai.types.LiveConnectConfig :as LiveConnectConfig]
   [gcp.genai.types.LiveSendClientContentParameters :as LiveSendClientContentParameters]
   [gcp.genai.types.LiveSendRealtimeInputParameters :as LiveSendRealtimeInputParameters]
   [gcp.genai.types.LiveSendToolResponseParameters :as LiveSendToolResponseParameters]
   [gcp.genai.types.LiveServerMessage :as LiveServerMessage]
   [gcp.genai.types.LiveServerSetupComplete :as LiveServerSetupComplete])
  (:import
   [com.google.genai AsyncSession Client]
   [java.util.concurrent CompletableFuture]
   [java.util.function Consumer]))

(defn ^CompletableFuture connect
  [^Client cli ^String model config]
  (let [cfg (when config (LiveConnectConfig/from-edn config))]
    (.connect (.live (.async cli)) model cfg)))

(defn ^CompletableFuture send-client-content
  [^AsyncSession session params]
  (let [p (if (map? params) (LiveSendClientContentParameters/from-edn params) params)]
    (.sendClientContent session ^com.google.genai.types.LiveSendClientContentParameters p)))

(defn ^CompletableFuture send-realtime-input
  [^AsyncSession session params]
  (let [p (if (map? params) (LiveSendRealtimeInputParameters/from-edn params) params)]
    (.sendRealtimeInput session ^com.google.genai.types.LiveSendRealtimeInputParameters p)))

(defn ^CompletableFuture send-tool-response
  [^AsyncSession session params]
  (let [p (if (map? params) (LiveSendToolResponseParameters/from-edn params) params)]
    (.sendToolResponse session ^com.google.genai.types.LiveSendToolResponseParameters p)))

(defn ^CompletableFuture send-context-update
  [^AsyncSession session params]
  (let [p (if (map? params) (LiveClientContextUpdate/from-edn params) params)]
    (.sendContextUpdate session ^com.google.genai.types.LiveClientContextUpdate p)))

(defn ^CompletableFuture receive
  [^AsyncSession session f]
  (.receive session
            (reify Consumer
              (accept [_ msg]
                (f (LiveServerMessage/to-edn msg))))))

(defn ^CompletableFuture close
  [^AsyncSession session]
  (.close session))

(defn session-id
  [^AsyncSession session]
  (.sessionId session))

(defn setup-complete
  [^AsyncSession session]
  (some-> (.setupComplete session) LiveServerSetupComplete/to-edn))
