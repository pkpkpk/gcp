;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveServerToolCallCancellation
  {:doc
     "Notification for the client that a previously issued `ToolCallMessage` with the specified `id`s\nshould have been not executed and should be cancelled.\n\n<p>If there were side-effects to those tool calls, clients may attempt to undo the tool calls.\nThis message occurs only in cases where the clients interrupt server turns."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.LiveServerToolCallCancellation"
   :gcp.dev/certification
     {:base-seed 1798637242178
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637242178 :standard 1798637242179 :stress 1798637242180}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:22.183595309Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.ids arg)) (assoc :ids
                                          (when (.isPresent (.ids arg))
                                            (seq (.get (.ids arg))))))]
      (global/strict! :gcp.genai.types/LiveServerToolCallCancellation
                      res
                      :to-edn)
      res)))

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