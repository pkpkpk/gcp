;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveSendToolResponseParameters
  {:doc "Parameters for sending tool responses to the live API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.LiveSendToolResponseParameters"
   :gcp.dev/certification
     {:base-seed 1797600188509
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600188509 :standard 1797600188510 :stress 1797600188511}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:23:09.619694956Z"}}
  (:require [gcp.genai.types.FunctionResponse :as FunctionResponse]
            [gcp.global :as global])
  (:import [com.google.genai.types LiveSendToolResponseParameters
            LiveSendToolResponseParameters$Builder]))

(declare from-edn to-edn)

(defn ^LiveSendToolResponseParameters from-edn
  [arg]
  (global/strict! :gcp.genai.types/LiveSendToolResponseParameters arg :from-edn)
  (let [builder (LiveSendToolResponseParameters/builder)]
    (when (seq (get arg :functionResponses))
      (.functionResponses builder
                          (mapv FunctionResponse/from-edn
                            (get arg :functionResponses))))
    (.build builder)))

(defn to-edn
  [^LiveSendToolResponseParameters arg]
  {:post [(global/strict! :gcp.genai.types/LiveSendToolResponseParameters
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.functionResponses arg))
        (assoc :functionResponses
          (when (.isPresent (.functionResponses arg))
            (mapv FunctionResponse/to-edn (.get (.functionResponses arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Parameters for sending tool responses to the live API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LiveSendToolResponseParameters}
   [:functionResponses
    {:optional true,
     :getter-doc "Tool responses to send to the session.",
     :setter-doc
       "Setter for functionResponses.\n\n<p>functionResponses: Tool responses to send to the session."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/FunctionResponse]]])

(global/include-registry! "gcp.genai.types.LiveSendToolResponseParameters"
                          {:gcp.genai.types/LiveSendToolResponseParameters
                             schema})