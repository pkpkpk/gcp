;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionCallingConfig
  {:doc "Function calling config."
   :file-git-sha "d4b0867de323902cad5e8c7e4085a937f6c4aa25"
   :fqcn "com.google.genai.types.FunctionCallingConfig"
   :gcp.dev/certification
     {:base-seed 1798842842900
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842842900 :standard 1798842842901 :stress 1798842842902}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:02.907742757Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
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
  (when arg
    (let [res (cond-> {}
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
                      (.get (.streamFunctionCallArguments arg)))))]
      (global/strict! :gcp.genai.types/FunctionCallingConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Function calling config.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/FunctionCallingConfig}
   [:allowedFunctionNames
    {:optional true,
     :doc
       "Setter for allowedFunctionNames.\n\nallowedFunctionNames: Optional. Function names to call. Only set when the Mode is ANY.\nFunction names should match FunctionDeclaration.name. With mode set to ANY, model will\npredict a function call from the set of function names provided."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:mode
    {:optional true,
     :doc "Setter for mode.\n\nmode: Optional. Function calling mode."}
    :gcp.genai.types/FunctionCallingConfigMode]
   [:streamFunctionCallArguments
    {:optional true,
     :doc
       "Setter for streamFunctionCallArguments.\n\nstreamFunctionCallArguments: Optional. When set to true, arguments of a single function\ncall will be streamed out in multiple parts/contents/responses. Partial parameter results\nwill be returned in the `FunctionCall.partial_args` field. This field is not supported in\nGemini API."}
    :boolean]])

(global/include-registry! "gcp.genai.types.FunctionCallingConfig"
                          {:gcp.genai.types/FunctionCallingConfig schema})