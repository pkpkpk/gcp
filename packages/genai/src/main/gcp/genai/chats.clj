(ns gcp.genai.chats
  "Idiomatic Clojure facade for Google GenAI Chats (client.chats)."
  (:require
   [gcp.genai.chats.core :as core]
   [gcp.genai.core :as genai-core])
  (:import
   [com.google.genai Chat Client]))

(defn create
  "Creates a stateful multi-turn `com.google.genai.Chat` session bound to a model.

  Arities:
    [model]
    [model config]
    [cli model]
    [model config history]
    [cli model config]
    [cli model config history]

  Parameters:
    `config`  — optional `:gcp.genai.types/GenerateContentConfig` EDN map
    `history` — optional seq of `:gcp.genai.types/Content` EDN maps seeding conversation state

  Returns: mutable `com.google.genai.Chat` instance."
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
  "Sends a user message on a `Chat` session, appending both turn and reply to session history.

  Arities:
    [chat contents]
    [chat contents config]

  Parameters:
    `contents` — string message, `Content` map, or seq of `Content`
    `config`   — optional per-turn `:gcp.genai.types/GenerateContentConfig` EDN map

  Returns: `:gcp.genai.types/GenerateContentResponse` EDN map."
  ([^Chat chat contents]
   (core/send-message chat contents))
  ([^Chat chat contents config]
   (core/send-message chat contents config)))

(defn send-message-stream
  "Streams a reply for a message on a `Chat` session as a lazy eduction of response maps.

  Arities:
    [chat contents]
    [chat contents config]

  Returns: lazy eduction of `:gcp.genai.types/GenerateContentResponse` EDN maps."
  ([^Chat chat contents]
   (core/send-message-stream chat contents))
  ([^Chat chat contents config]
   (core/send-message-stream chat contents config)))

(defn get-history
  "Returns the `Chat` session history as a vector of `:gcp.genai.types/Content` EDN maps.

  Arities:
    [chat]          — full comprehensive history
    [chat curated?] — when true, returns only valid/curated turns (omitting invalid/blocked outputs)

  Returns: vector of `:gcp.genai.types/Content` EDN maps."
  ([^Chat chat]
   (core/get-history chat))
  ([^Chat chat curated?]
   (core/get-history chat curated?)))
