(ns gcp.genai.chats
  "Idiomatic Clojure facade for Google GenAI Chats (client.chats)."
  (:require
   [gcp.genai.chats.core :as core]
   [gcp.genai.core :as genai-core])
  (:import
   [com.google.genai Chat Client]))

(defn create
  "Creates a stateful Chat session."
  ([model]
   (core/create (genai-core/client) model))
  ([a b]
   (if (instance? Client a)
     (core/create a b)
     (core/create (genai-core/client) a b)))
  ([a b c]
   (if (instance? Client a)
     (core/create a b c)
     (core/create (genai-core/client) a b c)))
  ([^Client cli model config history]
   (core/create cli model config history)))

(defn send-message
  "Sends a message on a Chat session."
  ([^Chat chat contents]
   (core/send-message chat contents))
  ([^Chat chat contents config]
   (core/send-message chat contents config)))

(defn send-message-stream
  "Streams a message response on a Chat session as a lazy eduction."
  ([^Chat chat contents]
   (core/send-message-stream chat contents))
  ([^Chat chat contents config]
   (core/send-message-stream chat contents config)))

(defn get-history
  "Returns the Chat history as a vector of Content EDN maps."
  ([^Chat chat]
   (core/get-history chat))
  ([^Chat chat curated?]
   (core/get-history chat curated?)))
