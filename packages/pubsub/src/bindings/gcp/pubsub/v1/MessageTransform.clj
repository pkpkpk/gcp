;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.MessageTransform
  {:doc
     "All supported message transforms types.\n\nProtobuf type `google.pubsub.v1.MessageTransform`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.pubsub.v1.MessageTransform"
   :gcp.dev/certification
     {:base-seed 1798842877643
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842877643 :standard 1798842877644 :stress 1798842877645}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:37.682688825Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let some?
                   when])
  (:require [gcp.global :as global]
            [gcp.pubsub.v1.AIInference :as AIInference]
            [gcp.pubsub.v1.Compression :as Compression]
            [gcp.pubsub.v1.JavaScriptUDF :as JavaScriptUDF])
  (:import [com.google.pubsub.v1 MessageTransform MessageTransform$Builder
            MessageTransform$TransformCase]))

(declare from-edn to-edn TransformCase-from-edn TransformCase-to-edn)

(def TransformCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.pubsub.v1/MessageTransform.TransformCase} "JAVASCRIPT_UDF"
   "COMPRESSION" "AI_INFERENCE" "TRANSFORM_NOT_SET"])

(defn ^MessageTransform from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/MessageTransform arg :from-edn)
  (let [builder (MessageTransform/newBuilder)]
    (when (some? (get arg :disabled))
      (.setDisabled builder (get arg :disabled)))
    (cond
      (contains? arg :aiInference)
        (.setAiInference builder (AIInference/from-edn (get arg :aiInference)))
      (contains? arg :compression)
        (.setCompression builder (Compression/from-edn (get arg :compression)))
      (contains? arg :javascriptUdf)
        (.setJavascriptUdf builder
                           (JavaScriptUDF/from-edn (get arg :javascriptUdf))))
    (.build builder)))

(defn to-edn
  [^MessageTransform arg]
  (when arg
    (let [res
            (let [res (cond-> {}
                        (.getDisabled arg) (assoc :disabled (.getDisabled arg)))
                  res (case (.name (.getTransformCase arg))
                        "AI_INFERENCE" (assoc res
                                         :aiInference (AIInference/to-edn
                                                        (.getAiInference arg)))
                        "COMPRESSION" (assoc res
                                        :compression (Compression/to-edn
                                                       (.getCompression arg)))
                        "JAVASCRIPT_UDF" (assoc res
                                           :javascriptUdf (JavaScriptUDF/to-edn
                                                            (.getJavascriptUdf
                                                              arg)))
                        res)]
              res)]
      (global/strict! :gcp.pubsub.v1/MessageTransform res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "All supported message transforms types.\n\nProtobuf type `google.pubsub.v1.MessageTransform`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.pubsub.v1/MessageTransform}
   [:map {:closed true}
    [:aiInference
     {:optional true,
      :doc
        "Optional. AI Inference. Specifies the Vertex AI endpoint that inference\nrequests built from the Pub/Sub message data and provided parameters will\nbe sent to.\n\n`.google.pubsub.v1.AIInference ai_inference = 6 [(.google.api.field_behavior) = OPTIONAL];`"}
     :gcp.pubsub.v1/AIInference]
    [:compression
     {:optional true,
      :doc
        "Optional. Compression/Decompression.\n\n`.google.pubsub.v1.Compression compression = 7 [(.google.api.field_behavior) = OPTIONAL];`"}
     :gcp.pubsub.v1/Compression]
    [:disabled
     {:optional true,
      :doc
        "Optional. If true, the transform is disabled and will not be applied to\nmessages. Defaults to `false`.\n\n`bool disabled = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
     :boolean]
    [:javascriptUdf
     {:optional true,
      :doc
        "Optional. JavaScript User Defined Function. If multiple JavaScriptUDF's\nare specified on a resource, each must have a unique `function_name`.\n\n`.google.pubsub.v1.JavaScriptUDF javascript_udf = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
     :gcp.pubsub.v1/JavaScriptUDF]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:javascriptUdf :compression :aiInference}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:javascriptUdf :compression :aiInference}))
                 1)))]])

(global/include-registry! "gcp.pubsub.v1.MessageTransform"
                          {:gcp.pubsub.v1/MessageTransform schema,
                           :gcp.pubsub.v1/MessageTransform.TransformCase
                             TransformCase-schema})