;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveSendToolResponseParameters
  {:doc "Parameters for sending tool responses to the live API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.LiveSendToolResponseParameters"
   :gcp.dev/certification
     {:base-seed 1798406402184
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406402184 :standard 1798406402185 :stress 1798406402186}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:20:04.722082361Z"}}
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