;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionCallingConfig
  {:doc "Function calling config."
   :file-git-sha "d4b0867de323902cad5e8c7e4085a937f6c4aa25"
   :fqcn "com.google.genai.types.FunctionCallingConfig"
   :gcp.dev/certification
     {:base-seed 1797534377722
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534377722 :standard 1797534377723 :stress 1797534377724}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:06:18.623070780Z"}}
  (:require [gcp.genai.types.FunctionCallingConfigMode :as
             FunctionCallingConfigMode]
            [gcp.global :as global])
  (:import [com.google.genai.types FunctionCallingConfig
            FunctionCallingConfig$Builder]))

(declare from-edn to-edn)

(defn ^FunctionCallingConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/FunctionCallingConfig arg :from-edn)
  (let [builder (FunctionCallingConfig/builder)]
    (when (seq (get arg :allowedFunctionNames))
      (.allowedFunctionNames builder (seq (get arg :allowedFunctionNames))))
    (when (some? (get arg :mode))
      (.mode builder (FunctionCallingConfigMode/from-edn (get arg :mode))))
    (when (some? (get arg :streamFunctionCallArguments))
      (.streamFunctionCallArguments builder
                                    (get arg :streamFunctionCallArguments)))
    (.build builder)))

(defn to-edn
  [^FunctionCallingConfig arg]
  {:post [(global/strict! :gcp.genai.types/FunctionCallingConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.allowedFunctionNames arg))
        (assoc :allowedFunctionNames
          (when (.isPresent (.allowedFunctionNames arg))
            (seq (.get (.allowedFunctionNames arg)))))
      (.isPresent (.mode arg)) (assoc :mode
                                 (when (.isPresent (.mode arg))
                                   (FunctionCallingConfigMode/to-edn
                                     (.get (.mode arg)))))
      (.isPresent (.streamFunctionCallArguments arg))
        (assoc :streamFunctionCallArguments
          (when (.isPresent (.streamFunctionCallArguments arg))
            (.get (.streamFunctionCallArguments arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Function calling config.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/FunctionCallingConfig}
   [:allowedFunctionNames
    {:optional true,
     :getter-doc
       "Optional. Function names to call. Only set when the Mode is ANY. Function names should match\nFunctionDeclaration.name. With mode set to ANY, model will predict a function call from the set\nof function names provided.",
     :setter-doc
       "Setter for allowedFunctionNames.\n\n<p>allowedFunctionNames: Optional. Function names to call. Only set when the Mode is ANY.\nFunction names should match FunctionDeclaration.name. With mode set to ANY, model will\npredict a function call from the set of function names provided."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:mode
    {:optional true,
     :getter-doc "Optional. Function calling mode.",
     :setter-doc
       "Setter for mode.\n\n<p>mode: Optional. Function calling mode."}
    :gcp.genai.types/FunctionCallingConfigMode]
   [:streamFunctionCallArguments
    {:optional true,
     :getter-doc
       "Optional. When set to true, arguments of a single function call will be streamed out in\nmultiple parts/contents/responses. Partial parameter results will be returned in the\n`FunctionCall.partial_args` field. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for streamFunctionCallArguments.\n\n<p>streamFunctionCallArguments: Optional. When set to true, arguments of a single function\ncall will be streamed out in multiple parts/contents/responses. Partial parameter results\nwill be returned in the `FunctionCall.partial_args` field. This field is not supported in\nGemini API."}
    :boolean]])

(global/include-registry! "gcp.genai.types.FunctionCallingConfig"
                          {:gcp.genai.types/FunctionCallingConfig schema})