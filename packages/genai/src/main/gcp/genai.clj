(ns gcp.genai
  "Idiomatic Clojure facade for Google GenAI (com.google.genai)."
  (:require
   [gcp.dwim :as dwim]
   [gcp.genai.core :as core]
   [gcp.genai.types.ComputeTokensConfig :as ComputeTokensConfig]
   [gcp.genai.types.Content :as Content]
   [gcp.genai.types.CountTokensConfig :as CountTokensConfig]
   [gcp.genai.types.EmbedContentConfig :as EmbedContentConfig]
   [gcp.genai.types.GenerateContentConfig :as GenerateContentConfig])
  (:import
   [com.google.genai Client]))

(defn ^Client client
  "Returns a cached or default com.google.genai.Client."
  ([] (core/client))
  ([arg] (core/client arg)))

(def ^:private contents-schema
  [:or :string :gcp.genai.types/Content [:sequential :gcp.genai.types/Content]])

(dwim/defdwim generate-content
  "Generates model content for a model, contents (string, Content, or seq of Content), and optional config."
  {:client   core/client
   :execute! (fn [{:keys [client model contents config]}]
               (core/generate-content client model contents config))}
  [:altn
   [:cmd [:catn [:cmd [:map
                       [:model :string]
                       [:contents contents-schema]
                       [:config {:optional true} :gcp.genai.types/GenerateContentConfig]]]]]
   [:pos-2 [:catn [:model :string] [:contents contents-schema]]]
   [:pos-3 [:catn [:model :string] [:contents contents-schema] [:config :gcp.genai.types/GenerateContentConfig]]]
   [:cli-cmd [:catn [:client [:fn #(instance? Client %)]]
              [:cmd [:map
                     [:model :string]
                     [:contents contents-schema]
                     [:config {:optional true} :gcp.genai.types/GenerateContentConfig]]]]]
   [:cli-pos-2 [:catn [:client [:fn #(instance? Client %)]] [:model :string] [:contents contents-schema]]]
   [:cli-pos-3 [:catn [:client [:fn #(instance? Client %)]] [:model :string] [:contents contents-schema] [:config :gcp.genai.types/GenerateContentConfig]]]])

(dwim/defdwim generate-content-stream
  "Streams model content as a lazy eduction of GenerateContentResponse EDN maps."
  {:client   core/client
   :execute! (fn [{:keys [client model contents config]}]
               (core/generate-content-stream client model contents config))}
  [:altn
   [:pos-2 [:catn [:model :string] [:contents contents-schema]]]
   [:pos-3 [:catn [:model :string] [:contents contents-schema] [:config :gcp.genai.types/GenerateContentConfig]]]
   [:cli-pos-2 [:catn [:client [:fn #(instance? Client %)]] [:model :string] [:contents contents-schema]]]
   [:cli-pos-3 [:catn [:client [:fn #(instance? Client %)]] [:model :string] [:contents contents-schema] [:config :gcp.genai.types/GenerateContentConfig]]]])

(dwim/defdwim embed-content
  "Generates embeddings for a model and contents."
  {:client   core/client
   :execute! (fn [{:keys [client model contents config]}]
               (core/embed-content client model contents config))}
  [:altn
   [:pos-2 [:catn [:model :string] [:contents contents-schema]]]
   [:pos-3 [:catn [:model :string] [:contents contents-schema] [:config :gcp.genai.types/EmbedContentConfig]]]
   [:cli-pos-2 [:catn [:client [:fn #(instance? Client %)]] [:model :string] [:contents contents-schema]]]
   [:cli-pos-3 [:catn [:client [:fn #(instance? Client %)]] [:model :string] [:contents contents-schema] [:config :gcp.genai.types/EmbedContentConfig]]]])

(dwim/defdwim count-tokens
  "Counts tokens for a model and contents."
  {:client   core/client
   :execute! (fn [{:keys [client model contents config]}]
               (core/count-tokens client model contents config))}
  [:altn
   [:pos-2 [:catn [:model :string] [:contents contents-schema]]]
   [:pos-3 [:catn [:model :string] [:contents contents-schema] [:config :gcp.genai.types/CountTokensConfig]]]
   [:cli-pos-2 [:catn [:client [:fn #(instance? Client %)]] [:model :string] [:contents contents-schema]]]
   [:cli-pos-3 [:catn [:client [:fn #(instance? Client %)]] [:model :string] [:contents contents-schema] [:config :gcp.genai.types/CountTokensConfig]]]])

(dwim/defdwim compute-tokens
  "Computes tokens for a model and contents."
  {:client   core/client
   :execute! (fn [{:keys [client model contents config]}]
               (core/compute-tokens client model contents config))}
  [:altn
   [:pos-2 [:catn [:model :string] [:contents contents-schema]]]
   [:pos-3 [:catn [:model :string] [:contents contents-schema] [:config :gcp.genai.types/ComputeTokensConfig]]]
   [:cli-pos-2 [:catn [:client [:fn #(instance? Client %)]] [:model :string] [:contents contents-schema]]]
   [:cli-pos-3 [:catn [:client [:fn #(instance? Client %)]] [:model :string] [:contents contents-schema] [:config :gcp.genai.types/ComputeTokensConfig]]]])

(defn discovery
  "Returns discovery metadata for gcp.genai."
  []
  {:name 'gcp.genai
   :discovery-url "https://generativelanguage.googleapis.com/$discovery/rest?version=v1beta"})

(defn build-info
  "Returns build metadata for gcp.genai."
  []
  {:name 'gcp.genai
   :version "2.10.0"})
