(ns gcp.agentplatform.detections
  "Idiomatic Clojure facade for Agent Platform Content Provenance & Detections (`client.detections`)."
  (:require
   [gcp.agentplatform.core :as core]
   [gcp.agentplatform.types.DetectContentConfig :as DetectConfig]
   [gcp.agentplatform.types.DetectContentResponse :as DetectResp]
   [gcp.genai.types.Content :as Content]
   [gcp.global :as g])
  (:import
   (com.google.cloud.agentplatform Client Detections)
   (com.google.cloud.agentplatform.types DetectContentConfig)
   (com.google.genai.types Content)))

(defn- ^Detections svc [^Client cli]
  (.detections cli))

(defn detect-content
  "Analyzes content for AI-generated likelihood and C2PA provenance metadata.
   `content` may be a `:gcp.genai.types/Content` EDN map or Java `Content` instance."
  {:gcp/contract {:args    [:or
                            [:cat :string [:or (gcp.global/instance-schema com.google.genai.types.Content) :gcp.genai.types/Content]]
                            [:cat :string [:or (gcp.global/instance-schema com.google.genai.types.Content) :gcp.genai.types/Content] [:maybe :gcp.agentplatform.types/DetectContentConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:or (gcp.global/instance-schema com.google.genai.types.Content) :gcp.genai.types/Content] [:maybe :gcp.agentplatform.types/DetectContentConfig]]]
                  :returns :gcp.agentplatform.types/DetectContentResponse}}
  ([^String model content]
   (detect-content (core/client) model content nil))
  ([a b c]
   (if (instance? Client a)
     (detect-content a b c nil)
     (detect-content (core/client) a b c)))
  ([cli ^String model content config]
   (let [^Client c (core/client cli)
         ^Content ct (if (instance? Content content) content (Content/from-edn content))
         ^DetectContentConfig cfg (when config (DetectConfig/from-edn config))]
     (DetectResp/to-edn (.detectContent (svc c) model ct cfg)))))
