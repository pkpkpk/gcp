;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ToolCall
  {:doc
     "A predicted server-side `ToolCall` returned from the model. This message contains information\nabout a tool that the model wants to invoke. The client is NOT expected to execute this\n`ToolCall`. Instead, the client should pass this `ToolCall` back to the API in a subsequent turn\nwithin a `Content` message, along with the corresponding `ToolResponse`."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.ToolCall"
   :gcp.dev/certification
     {:base-seed 1798842840021
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842840021 :standard 1798842840022 :stress 1798842840023}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:00.034130062Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.genai.types.ToolType :as ToolType]
            [gcp.global :as global])
  (:import [com.google.genai.types ToolCall ToolCall$Builder]))

(declare from-edn to-edn)

(defn ^ToolCall from-edn
  [arg]
  (global/strict! :gcp.genai.types/ToolCall arg :from-edn)
  (let [builder (ToolCall/builder)]
    (when (seq (get arg :args))
      (.args builder (global/stringify-keys (get arg :args))))
    (when (some? (get arg :id)) (.id builder (get arg :id)))
    (when (some? (get arg :toolName)) (.toolName builder (get arg :toolName)))
    (when (some? (get arg :toolType))
      (.toolType builder (ToolType/from-edn (get arg :toolType))))
    (.build builder)))

(defn to-edn
  [^ToolCall arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.args arg)) (assoc :args
                                           (when (.isPresent (.args arg))
                                             (global/keywordize-keys
                                               (.get (.args arg)))))
                (.isPresent (.id arg))
                  (assoc :id (when (.isPresent (.id arg)) (.get (.id arg))))
                (.isPresent (.toolName arg))
                  (assoc :toolName
                    (when (.isPresent (.toolName arg)) (.get (.toolName arg))))
                (.isPresent (.toolType arg))
                  (assoc :toolType
                    (when (.isPresent (.toolType arg))
                      (ToolType/to-edn (.get (.toolType arg))))))]
      (global/strict! :gcp.genai.types/ToolCall res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A predicted server-side `ToolCall` returned from the model. This message contains information\nabout a tool that the model wants to invoke. The client is NOT expected to execute this\n`ToolCall`. Instead, the client should pass this `ToolCall` back to the API in a subsequent turn\nwithin a `Content` message, along with the corresponding `ToolResponse`.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ToolCall}
   [:args
    {:optional true,
     :doc
       "Setter for args.\n\nargs: Optional. The tool call arguments. Example: {\"arg1\" : \"value1\", \"arg2\" : \"value2\" ,\n...}"}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]
   [:id
    {:optional true,
     :doc
       "Setter for id.\n\nid: Optional. Unique identifier of the tool call. The server returns the tool response\nwith the matching `id`."}
    [:string {:min 1, :gen/max 1}]]
   [:toolName
    {:optional true,
     :doc
       "Setter for toolName.\n\ntoolName: Optional. The name of the tool that was called. This field is not supported in\nGemini platform."}
    [:string {:min 1, :gen/max 1}]]
   [:toolType
    {:optional true,
     :doc
       "Setter for toolType.\n\ntoolType: Optional. The type of tool that was called."}
    :gcp.genai.types/ToolType]])

(global/include-registry! "gcp.genai.types.ToolCall"
                          {:gcp.genai.types/ToolCall schema})