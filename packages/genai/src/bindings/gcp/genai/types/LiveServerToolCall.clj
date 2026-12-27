;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveServerToolCall
  {:doc
     "Request for the client to execute the `function_calls` and return the responses with the matching\n`id`s."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.LiveServerToolCall"
   :gcp.dev/certification
     {:base-seed 1798406605303
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406605303 :standard 1798406605304 :stress 1798406605305}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:23:27.682328099Z"}}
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