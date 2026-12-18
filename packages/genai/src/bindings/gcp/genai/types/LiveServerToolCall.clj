;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveServerToolCall
  {:doc
     "Request for the client to execute the `function_calls` and return the responses with the matching\n`id`s."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.LiveServerToolCall"
   :gcp.dev/certification
     {:base-seed 1797600293038
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600293038 :standard 1797600293039 :stress 1797600293040}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:24:53.995023417Z"}}
  (:require [gcp.genai.types.FunctionCall :as FunctionCall]
            [gcp.global :as global])
  (:import [com.google.genai.types LiveServerToolCall
            LiveServerToolCall$Builder]))

(declare from-edn to-edn)

(defn ^LiveServerToolCall from-edn
  [arg]
  (global/strict! :gcp.genai.types/LiveServerToolCall arg :from-edn)
  (let [builder (LiveServerToolCall/builder)]
    (when (seq (get arg :functionCalls))
      (.functionCalls builder
                      (mapv FunctionCall/from-edn (get arg :functionCalls))))
    (.build builder)))

(defn to-edn
  [^LiveServerToolCall arg]
  {:post [(global/strict! :gcp.genai.types/LiveServerToolCall % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.functionCalls arg))
        (assoc :functionCalls
          (when (.isPresent (.functionCalls arg))
            (mapv FunctionCall/to-edn (.get (.functionCalls arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for the client to execute the `function_calls` and return the responses with the matching\n`id`s.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LiveServerToolCall}
   [:functionCalls
    {:optional true,
     :getter-doc "The function call to be executed.",
     :setter-doc
       "Setter for functionCalls.\n\n<p>functionCalls: The function call to be executed."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/FunctionCall]]])

(global/include-registry! "gcp.genai.types.LiveServerToolCall"
                          {:gcp.genai.types/LiveServerToolCall schema})