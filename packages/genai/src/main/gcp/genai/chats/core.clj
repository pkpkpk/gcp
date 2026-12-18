(ns gcp.genai.chats.core
  "Core execution helpers for gcp.genai.chats."
  (:require
   [gcp.genai.types.Content :as Content]
   [gcp.genai.types.GenerateContentConfig :as GenerateContentConfig]
   [gcp.genai.types.GenerateContentResponse :as GenerateContentResponse])
  (:import
   [com.google.genai Chat Client ResponseStream]
   [com.google.genai.types Content GenerateContentConfig]
   [java.util List]))

(defn- ->contents
  [contents]
  (cond
    (string? contents) contents
    (map? contents) (Content/from-edn contents)
    (sequential? contents) (mapv #(if (instance? Content %) % (Content/from-edn %)) contents)
    :else contents))

(defn create
  ([^Client cli ^String model]
   (.create (.chats cli) model))
  ([^Client cli ^String model config]
   (let [cfg (when config (GenerateContentConfig/from-edn config))]
     (.create (.chats cli) model ^GenerateContentConfig cfg)))
  ([^Client cli ^String model config history]
   (let [cfg  (when config (GenerateContentConfig/from-edn config))
         hist (mapv #(if (instance? Content %) % (Content/from-edn %)) history)]
     (.create (.chats cli) model ^GenerateContentConfig cfg ^List hist))))

(defn send-message
  ([^Chat chat contents]
   (send-message chat contents nil))
  ([^Chat chat contents config]
   (let [cfg (when config (GenerateContentConfig/from-edn config))
         c   (->contents contents)
         resp (cond
                (and (string? c) cfg) (.sendMessage chat ^String c ^GenerateContentConfig cfg)
                (string? c) (.sendMessage chat ^String c)
                (and (instance? Content c) cfg) (.sendMessage chat ^Content c ^GenerateContentConfig cfg)
                (instance? Content c) (.sendMessage chat ^Content c)
                cfg (.sendMessage chat ^List c ^GenerateContentConfig cfg)
                :else (.sendMessage chat ^List c))]
     (GenerateContentResponse/to-edn resp))))

(defn send-message-stream
  ([^Chat chat contents]
   (send-message-stream chat contents nil))
  ([^Chat chat contents config]
   (let [cfg (when config (GenerateContentConfig/from-edn config))
         c   (->contents contents)
         ^ResponseStream stream
         (cond
           (and (string? c) cfg) (.sendMessageStream chat ^String c ^GenerateContentConfig cfg)
           (string? c) (.sendMessageStream chat ^String c)
           (and (instance? Content c) cfg) (.sendMessageStream chat ^Content c ^GenerateContentConfig cfg)
           (instance? Content c) (.sendMessageStream chat ^Content c)
           cfg (.sendMessageStream chat ^List c ^GenerateContentConfig cfg)
           :else (.sendMessageStream chat ^List c))]
     (eduction (map GenerateContentResponse/to-edn) stream))))

(defn get-history
  ([^Chat chat]
   (get-history chat false))
  ([^Chat chat curated?]
   (mapv Content/to-edn (.getHistory chat (boolean curated?)))))
