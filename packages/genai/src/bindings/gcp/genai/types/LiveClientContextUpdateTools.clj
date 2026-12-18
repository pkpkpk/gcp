;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveClientContextUpdateTools
  {:doc
     "A wrapper around the list of tools.\n\n<p>This wrapper exists because a bare `repeated Tool` field cannot tell apart \"not sending a\ntools update\" from \"clearing all tools\": an unset repeated field and an empty repeated field look\nidentical on the wire. Wrapping the list in a message adds a presence bit, so the two cases\nbecome: - `tools` field unset: no update; keep the previously provided tools. - `tools` field set\n(even with an empty list): replace the current tools with the provided list, which may be empty\nto clear all tools."
   :file-git-sha "89ef7e58d273fb42c02593e57ed60f98d2fe35c5"
   :fqcn "com.google.genai.types.LiveClientContextUpdateTools"
   :gcp.dev/certification
     {:base-seed 1797534582666
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534582666 :standard 1797534582667 :stress 1797534582668}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:09:43.772305652Z"}}
  (:require [gcp.genai.types.Tool :as Tool]
            [gcp.global :as global])
  (:import [com.google.genai.types LiveClientContextUpdateTools
            LiveClientContextUpdateTools$Builder]))

(declare from-edn to-edn)

(defn ^LiveClientContextUpdateTools from-edn
  [arg]
  (global/strict! :gcp.genai.types/LiveClientContextUpdateTools arg :from-edn)
  (let [builder (LiveClientContextUpdateTools/builder)]
    (when (seq (get arg :tools))
      (.tools builder (mapv Tool/from-edn (get arg :tools))))
    (.build builder)))

(defn to-edn
  [^LiveClientContextUpdateTools arg]
  {:post
     [(global/strict! :gcp.genai.types/LiveClientContextUpdateTools % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.tools arg)) (assoc :tools
                                  (when (.isPresent (.tools arg))
                                    (mapv Tool/to-edn (.get (.tools arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "A wrapper around the list of tools.\n\n<p>This wrapper exists because a bare `repeated Tool` field cannot tell apart \"not sending a\ntools update\" from \"clearing all tools\": an unset repeated field and an empty repeated field look\nidentical on the wire. Wrapping the list in a message adds a presence bit, so the two cases\nbecome: - `tools` field unset: no update; keep the previously provided tools. - `tools` field set\n(even with an empty list): replace the current tools with the provided list, which may be empty\nto clear all tools.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LiveClientContextUpdateTools}
   [:tools
    {:optional true,
     :getter-doc
       "The list of tools the model may use to generate the next response.",
     :setter-doc
       "Setter for tools.\n\n<p>tools: The list of tools the model may use to generate the next response."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Tool]]])

(global/include-registry! "gcp.genai.types.LiveClientContextUpdateTools"
                          {:gcp.genai.types/LiveClientContextUpdateTools
                             schema})