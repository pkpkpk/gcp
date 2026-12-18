;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ToolCall
  {:doc
     "A predicted server-side `ToolCall` returned from the model. This message contains information\nabout a tool that the model wants to invoke. The client is NOT expected to execute this\n`ToolCall`. Instead, the client should pass this `ToolCall` back to the API in a subsequent turn\nwithin a `Content` message, along with the corresponding `ToolResponse`."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.ToolCall"
   :gcp.dev/certification
     {:base-seed 1797534315793
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534315793 :standard 1797534315794 :stress 1797534315795}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:05:16.738890849Z"}}
  (:require [gcp.genai.types.ToolType :as ToolType]
            [gcp.global :as global])
  (:import [com.google.genai.types ToolCall ToolCall$Builder]))

(declare from-edn to-edn)

(defn ^ToolCall from-edn
  [arg]
  (global/strict! :gcp.genai.types/ToolCall arg :from-edn)
  (let [builder (ToolCall/builder)]
    (when (seq (get arg :args))
      (.args builder (into {} (map (fn [[k v]] [(name k) v])) (get arg :args))))
    (when (some? (get arg :id)) (.id builder (get arg :id)))
    (when (some? (get arg :toolName)) (.toolName builder (get arg :toolName)))
    (when (some? (get arg :toolType))
      (.toolType builder (ToolType/from-edn (get arg :toolType))))
    (.build builder)))

(defn to-edn
  [^ToolCall arg]
  {:post [(global/strict! :gcp.genai.types/ToolCall % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.args arg))
        (assoc :args
          (when (.isPresent (.args arg))
            (into {} (map (fn [[k v]] [(keyword k) v])) (.get (.args arg)))))
      (.isPresent (.id arg)) (assoc :id
                               (when (.isPresent (.id arg)) (.get (.id arg))))
      (.isPresent (.toolName arg)) (assoc :toolName
                                     (when (.isPresent (.toolName arg))
                                       (.get (.toolName arg))))
      (.isPresent (.toolType arg)) (assoc :toolType
                                     (when (.isPresent (.toolType arg))
                                       (ToolType/to-edn (.get (.toolType
                                                                arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "A predicted server-side `ToolCall` returned from the model. This message contains information\nabout a tool that the model wants to invoke. The client is NOT expected to execute this\n`ToolCall`. Instead, the client should pass this `ToolCall` back to the API in a subsequent turn\nwithin a `Content` message, along with the corresponding `ToolResponse`.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ToolCall}
   [:args
    {:optional true,
     :getter-doc
       "Optional. The tool call arguments. Example: {\"arg1\" : \"value1\", \"arg2\" : \"value2\" , ...}",
     :setter-doc
       "Setter for args.\n\n<p>args: Optional. The tool call arguments. Example: {\"arg1\" : \"value1\", \"arg2\" : \"value2\" ,\n...}"}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]
   [:id
    {:optional true,
     :getter-doc
       "Optional. Unique identifier of the tool call. The server returns the tool response with the\nmatching `id`.",
     :setter-doc
       "Setter for id.\n\n<p>id: Optional. Unique identifier of the tool call. The server returns the tool response\nwith the matching `id`."}
    [:string {:min 1, :gen/max 1}]]
   [:toolName
    {:optional true,
     :getter-doc
       "Optional. The name of the tool that was called. This field is not supported in Gemini platform.",
     :setter-doc
       "Setter for toolName.\n\n<p>toolName: Optional. The name of the tool that was called. This field is not supported in\nGemini platform."}
    [:string {:min 1, :gen/max 1}]]
   [:toolType
    {:optional true,
     :getter-doc "Optional. The type of tool that was called.",
     :setter-doc
       "Setter for toolType.\n\n<p>toolType: Optional. The type of tool that was called."}
    :gcp.genai.types/ToolType]])

(global/include-registry! "gcp.genai.types.ToolCall"
                          {:gcp.genai.types/ToolCall schema})