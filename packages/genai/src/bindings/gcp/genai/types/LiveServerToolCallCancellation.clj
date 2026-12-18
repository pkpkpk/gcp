;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveServerToolCallCancellation
  {:doc
     "Notification for the client that a previously issued `ToolCallMessage` with the specified `id`s\nshould have been not executed and should be cancelled.\n\n<p>If there were side-effects to those tool calls, clients may attempt to undo the tool calls.\nThis message occurs only in cases where the clients interrupt server turns."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.LiveServerToolCallCancellation"
   :gcp.dev/certification
     {:base-seed 1797534689854
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534689854 :standard 1797534689855 :stress 1797534689856}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:11:30.768377673Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types LiveServerToolCallCancellation
            LiveServerToolCallCancellation$Builder]))

(declare from-edn to-edn)

(defn ^LiveServerToolCallCancellation from-edn
  [arg]
  (global/strict! :gcp.genai.types/LiveServerToolCallCancellation arg :from-edn)
  (let [builder (LiveServerToolCallCancellation/builder)]
    (when (seq (get arg :ids)) (.ids builder (seq (get arg :ids))))
    (.build builder)))

(defn to-edn
  [^LiveServerToolCallCancellation arg]
  {:post [(global/strict! :gcp.genai.types/LiveServerToolCallCancellation
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.ids arg))
        (assoc :ids (when (.isPresent (.ids arg)) (seq (.get (.ids arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Notification for the client that a previously issued `ToolCallMessage` with the specified `id`s\nshould have been not executed and should be cancelled.\n\n<p>If there were side-effects to those tool calls, clients may attempt to undo the tool calls.\nThis message occurs only in cases where the clients interrupt server turns.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LiveServerToolCallCancellation}
   [:ids
    {:optional true,
     :getter-doc "The ids of the tool calls to be cancelled.",
     :setter-doc
       "Setter for ids.\n\n<p>ids: The ids of the tool calls to be cancelled."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.genai.types.LiveServerToolCallCancellation"
                          {:gcp.genai.types/LiveServerToolCallCancellation
                             schema})