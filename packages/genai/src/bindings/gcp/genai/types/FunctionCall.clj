;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionCall
  {:doc
     "A predicted FunctionCall returned from the model that contains a string representing the\nFunctionDeclaration.name and a structured JSON object containing the parameters and their values."
   :file-git-sha "bf99a9215fe6035a702091263ab89bdea204f77e"
   :fqcn "com.google.genai.types.FunctionCall"
   :gcp.dev/certification
     {:base-seed 1798637221021
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637221021 :standard 1798637221022 :stress 1798637221023}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:01.035555900Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv seq simple-keyword?
                   some? when])
  (:require [gcp.genai.types.PartialArg :as PartialArg]
            [gcp.global :as global])
  (:import [com.google.genai.types FunctionCall FunctionCall$Builder]))

(declare from-edn to-edn)

(defn ^FunctionCall from-edn
  [arg]
  (global/strict! :gcp.genai.types/FunctionCall arg :from-edn)
  (let [builder (FunctionCall/builder)]
    (when (seq (get arg :args))
      (.args builder (global/stringify-keys (get arg :args))))
    (when (some? (get arg :id)) (.id builder (get arg :id)))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (seq (get arg :partialArgs))
      (.partialArgs builder (mapv PartialArg/from-edn (get arg :partialArgs))))
    (when (some? (get arg :willContinue))
      (.willContinue builder (get arg :willContinue)))
    (.build builder)))

(defn to-edn
  [^FunctionCall arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.args arg)) (assoc :args
                                           (when (.isPresent (.args arg))
                                             (global/keywordize-keys
                                               (.get (.args arg)))))
                (.isPresent (.id arg))
                  (assoc :id (when (.isPresent (.id arg)) (.get (.id arg))))
                (.isPresent (.name arg)) (assoc :name
                                           (when (.isPresent (.name arg))
                                             (.get (.name arg))))
                (.isPresent (.partialArgs arg))
                  (assoc :partialArgs
                    (when (.isPresent (.partialArgs arg))
                      (mapv PartialArg/to-edn (.get (.partialArgs arg)))))
                (.isPresent (.willContinue arg))
                  (assoc :willContinue
                    (when (.isPresent (.willContinue arg))
                      (.get (.willContinue arg)))))]
      (global/strict! :gcp.genai.types/FunctionCall res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A predicted FunctionCall returned from the model that contains a string representing the\nFunctionDeclaration.name and a structured JSON object containing the parameters and their values.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/FunctionCall}
   [:args
    {:optional true,
     :getter-doc
       "Optional. The function parameters and values in JSON object format. See\nFunctionDeclaration.parameters for parameter details.",
     :setter-doc
       "Setter for args.\n\n<p>args: Optional. The function parameters and values in JSON object format. See\nFunctionDeclaration.parameters for parameter details."}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]
   [:id
    {:optional true,
     :getter-doc
       "Optional. The unique id of the function call. If populated, the client to execute the\n`function_call` and return the response with the matching `id`.",
     :setter-doc
       "Setter for id.\n\n<p>id: Optional. The unique id of the function call. If populated, the client to execute the\n`function_call` and return the response with the matching `id`."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc
       "Optional. The name of the function to call. Matches FunctionDeclaration.name.",
     :setter-doc
       "Setter for name.\n\n<p>name: Optional. The name of the function to call. Matches FunctionDeclaration.name."}
    [:string {:min 1, :gen/max 1}]]
   [:partialArgs
    {:optional true,
     :getter-doc
       "Optional. The partial argument value of the function call. If provided, represents the\narguments/fields that are streamed incrementally. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for partialArgs.\n\n<p>partialArgs: Optional. The partial argument value of the function call. If provided,\nrepresents the arguments/fields that are streamed incrementally. This field is not supported\nin Gemini API."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/PartialArg]]
   [:willContinue
    {:optional true,
     :getter-doc
       "Optional. Whether this is the last part of the FunctionCall. If true, another partial message\nfor the current FunctionCall is expected to follow. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for willContinue.\n\n<p>willContinue: Optional. Whether this is the last part of the FunctionCall. If true,\nanother partial message for the current FunctionCall is expected to follow. This field is not\nsupported in Gemini API."}
    :boolean]])

(global/include-registry! "gcp.genai.types.FunctionCall"
                          {:gcp.genai.types/FunctionCall schema})