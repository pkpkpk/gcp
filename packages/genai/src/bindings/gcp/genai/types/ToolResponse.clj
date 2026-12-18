;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ToolResponse
  {:doc
     "The output from a server-side `ToolCall` execution. This message contains the results of a tool\ninvocation that was initiated by a `ToolCall` from the model. The client should pass this\n`ToolResponse` back to the API in a subsequent turn within a `Content` message, along with the\ncorresponding `ToolCall`."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.ToolResponse"
   :gcp.dev/certification
     {:base-seed 1797534317322
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534317322 :standard 1797534317323 :stress 1797534317324}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:05:18.202567517Z"}}
  (:require [gcp.genai.types.ToolType :as ToolType]
            [gcp.global :as global])
  (:import [com.google.genai.types ToolResponse ToolResponse$Builder]))

(declare from-edn to-edn)

(defn ^ToolResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/ToolResponse arg :from-edn)
  (let [builder (ToolResponse/builder)]
    (when (some? (get arg :id)) (.id builder (get arg :id)))
    (when (seq (get arg :response))
      (.response builder
                 (into {} (map (fn [[k v]] [(name k) v])) (get arg :response))))
    (when (some? (get arg :toolType))
      (.toolType builder (ToolType/from-edn (get arg :toolType))))
    (.build builder)))

(defn to-edn
  [^ToolResponse arg]
  {:post [(global/strict! :gcp.genai.types/ToolResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.id arg)) (assoc :id
                               (when (.isPresent (.id arg)) (.get (.id arg))))
      (.isPresent (.response arg)) (assoc :response
                                     (when (.isPresent (.response arg))
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.get (.response arg)))))
      (.isPresent (.toolType arg)) (assoc :toolType
                                     (when (.isPresent (.toolType arg))
                                       (ToolType/to-edn (.get (.toolType
                                                                arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "The output from a server-side `ToolCall` execution. This message contains the results of a tool\ninvocation that was initiated by a `ToolCall` from the model. The client should pass this\n`ToolResponse` back to the API in a subsequent turn within a `Content` message, along with the\ncorresponding `ToolCall`.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ToolResponse}
   [:id
    {:optional true,
     :getter-doc
       "Optional. The identifier of the tool call this response is for.",
     :setter-doc
       "Setter for id.\n\n<p>id: Optional. The identifier of the tool call this response is for."}
    [:string {:min 1, :gen/max 1}]]
   [:response
    {:optional true,
     :getter-doc "Optional. The tool response.",
     :setter-doc
       "Setter for response.\n\n<p>response: Optional. The tool response."}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]
   [:toolType
    {:optional true,
     :getter-doc
       "Optional. The type of tool that was called, matching the `tool_type` in the corresponding\n`ToolCall`.",
     :setter-doc
       "Setter for toolType.\n\n<p>toolType: Optional. The type of tool that was called, matching the `tool_type` in the\ncorresponding `ToolCall`."}
    :gcp.genai.types/ToolType]])

(global/include-registry! "gcp.genai.types.ToolResponse"
                          {:gcp.genai.types/ToolResponse schema})