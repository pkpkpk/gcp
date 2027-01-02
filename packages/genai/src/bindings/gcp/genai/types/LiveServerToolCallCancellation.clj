;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveServerToolCallCancellation
  {:doc
     "Notification for the client that a previously issued `ToolCallMessage` with the specified `id`s\nshould have been not executed and should be cancelled.\n\nIf there were side-effects to those tool calls, clients may attempt to undo the tool calls.\nThis message occurs only in cases where the clients interrupt server turns."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.LiveServerToolCallCancellation"
   :gcp.dev/certification
     {:base-seed 1798842864205
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842864205 :standard 1798842864206 :stress 1798842864207}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:24.209025385Z"}}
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
      "Notification for the client that a previously issued `ToolCallMessage` with the specified `id`s\nshould have been not executed and should be cancelled.\n\nIf there were side-effects to those tool calls, clients may attempt to undo the tool calls.\nThis message occurs only in cases where the clients interrupt server turns.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LiveServerToolCallCancellation}
   [:ids
    {:optional true,
     :doc "Setter for ids.\n\nids: The ids of the tool calls to be cancelled."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.genai.types.LiveServerToolCallCancellation"
                          {:gcp.genai.types/LiveServerToolCallCancellation
                             schema})