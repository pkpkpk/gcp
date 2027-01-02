;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionResponse
  {:doc
     "The result output from a FunctionCall that contains a string representing the\nFunctionDeclaration.name and a structured JSON object containing any output from the function is\nused as context to the model. This should contain the result of a `FunctionCall` made based on\nmodel prediction."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.FunctionResponse"
   :gcp.dev/certification
     {:base-seed 1798842839766
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842839766 :standard 1798842839767 :stress 1798842839768}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:59.853177296Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv seq simple-keyword?
                   some? when])
  (:require [gcp.genai.types.FunctionResponsePart :as FunctionResponsePart]
            [gcp.genai.types.FunctionResponseScheduling :as
             FunctionResponseScheduling]
            [gcp.global :as global])
  (:import [com.google.genai.types FunctionResponse FunctionResponse$Builder]))

(declare from-edn to-edn)

(defn ^FunctionResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/FunctionResponse arg :from-edn)
  (let [builder (FunctionResponse/builder)]
    (when (some? (get arg :id)) (.id builder (get arg :id)))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (seq (get arg :parts))
      (.parts builder (mapv FunctionResponsePart/from-edn (get arg :parts))))
    (when (seq (get arg :response))
      (.response builder (global/stringify-keys (get arg :response))))
    (when (some? (get arg :scheduling))
      (.scheduling builder
                   (FunctionResponseScheduling/from-edn (get arg :scheduling))))
    (when (some? (get arg :willContinue))
      (.willContinue builder (get arg :willContinue)))
    (.build builder)))

(defn to-edn
  [^FunctionResponse arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.id arg))
                  (assoc :id (when (.isPresent (.id arg)) (.get (.id arg))))
                (.isPresent (.name arg)) (assoc :name
                                           (when (.isPresent (.name arg))
                                             (.get (.name arg))))
                (.isPresent (.parts arg)) (assoc :parts
                                            (when (.isPresent (.parts arg))
                                              (mapv FunctionResponsePart/to-edn
                                                (.get (.parts arg)))))
                (.isPresent (.response arg))
                  (assoc :response
                    (when (.isPresent (.response arg))
                      (global/keywordize-keys (.get (.response arg)))))
                (.isPresent (.scheduling arg))
                  (assoc :scheduling
                    (when (.isPresent (.scheduling arg))
                      (FunctionResponseScheduling/to-edn (.get (.scheduling
                                                                 arg)))))
                (.isPresent (.willContinue arg))
                  (assoc :willContinue
                    (when (.isPresent (.willContinue arg))
                      (.get (.willContinue arg)))))]
      (global/strict! :gcp.genai.types/FunctionResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The result output from a FunctionCall that contains a string representing the\nFunctionDeclaration.name and a structured JSON object containing any output from the function is\nused as context to the model. This should contain the result of a `FunctionCall` made based on\nmodel prediction.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/FunctionResponse}
   [:id
    {:optional true,
     :doc
       "Setter for id.\n\nid: Optional. The id of the function call this response is for. Populated by the client to\nmatch the corresponding function call `id`."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "Setter for name.\n\nname: Required. The name of the function to call. Matches FunctionDeclaration.name and\nFunctionCall.name."}
    [:string {:min 1, :gen/max 1}]]
   [:parts
    {:optional true,
     :doc
       "Setter for parts.\n\nparts: Optional. Ordered `Parts` that constitute a function response. Parts may have\ndifferent IANA MIME types."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/FunctionResponsePart]]
   [:response
    {:optional true,
     :doc
       "Setter for response.\n\nresponse: Required. The function response in JSON object format. Use \"output\" key to\nspecify function output and \"error\" key to specify error details (if any). If \"output\" and\n\"error\" keys are not specified, then whole \"response\" is treated as function output."}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]
   [:scheduling
    {:optional true,
     :doc
       "Setter for scheduling.\n\nscheduling: Optional. Specifies how the response should be scheduled in the conversation.\nOnly applicable to NON_BLOCKING function calls, is ignored otherwise. Defaults to WHEN_IDLE."}
    :gcp.genai.types/FunctionResponseScheduling]
   [:willContinue
    {:optional true,
     :doc
       "Setter for willContinue.\n\nwillContinue: Optional. Signals that function call continues, and more responses will be\nreturned, turning the function call into a generator. Is only applicable to NON_BLOCKING\nfunction calls, is ignored otherwise. If set to false, future responses will not be\nconsidered. It is allowed to return empty `response` with `will_continue=False` to signal\nthat the function call is finished. This may still trigger the model generation. To avoid\ntriggering the generation and finish the function call, additionally set `scheduling` to\n`SILENT`. This field is not supported in Gemini platform."}
    :boolean]])

(global/include-registry! "gcp.genai.types.FunctionResponse"
                          {:gcp.genai.types/FunctionResponse schema})