;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveServerToolCallCancellation
  {:doc
     "Notification for the client that a previously issued `ToolCallMessage` with the specified `id`s\nshould have been not executed and should be cancelled.\n\n<p>If there were side-effects to those tool calls, clients may attempt to undo the tool calls.\nThis message occurs only in cases where the clients interrupt server turns."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.LiveServerToolCallCancellation"
   :gcp.dev/certification
     {:base-seed 1798406420694
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406420694 :standard 1798406420695 :stress 1798406420696}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:20:23.037724709Z"}}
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