;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveClientContextUpdate
  {:doc
     "Updates to the context of the current session.\n\n<p>Only fields that are set will be updated. Updates are guaranteed to be processed *in order*\nwith the rest of the inputs."
   :file-git-sha "89ef7e58d273fb42c02593e57ed60f98d2fe35c5"
   :fqcn "com.google.genai.types.LiveClientContextUpdate"
   :gcp.dev/certification
     {:base-seed 1798637236827
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637236827 :standard 1798637236828 :stress 1798637236829}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:17.086374708Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.Content :as Content]
            [gcp.genai.types.LiveClientContextUpdateTools :as
             LiveClientContextUpdateTools]
            [gcp.global :as global])
  (:import [com.google.genai.types LiveClientContextUpdate
            LiveClientContextUpdate$Builder]))

(declare from-edn to-edn)

(defn ^LiveClientContextUpdate from-edn
  [arg]
  (global/strict! :gcp.genai.types/LiveClientContextUpdate arg :from-edn)
  (let [builder (LiveClientContextUpdate/builder)]
    (when (some? (get arg :systemInstruction))
      (.systemInstruction builder
                          (Content/from-edn (get arg :systemInstruction))))
    (when (some? (get arg :tools))
      (.tools builder (LiveClientContextUpdateTools/from-edn (get arg :tools))))
    (.build builder)))

(defn to-edn
  [^LiveClientContextUpdate arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.systemInstruction arg))
                  (assoc :systemInstruction
                    (when (.isPresent (.systemInstruction arg))
                      (Content/to-edn (.get (.systemInstruction arg)))))
                (.isPresent (.tools arg))
                  (assoc :tools
                    (when (.isPresent (.tools arg))
                      (LiveClientContextUpdateTools/to-edn (.get (.tools
                                                                   arg))))))]
      (global/strict! :gcp.genai.types/LiveClientContextUpdate res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Updates to the context of the current session.\n\n<p>Only fields that are set will be updated. Updates are guaranteed to be processed *in order*\nwith the rest of the inputs.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LiveClientContextUpdate}
   [:systemInstruction
    {:optional true,
     :getter-doc
       "Updated system instruction for the model. If set, overrides\n`BidiGenerateContentSetup.system_instruction`. The system instructions are part of the model\npreamble, so updating them invalidates the prefix cache. Clients should only update this field\nwhen strictly necessary as it might have a performance impact on the model generation.",
     :setter-doc
       "Setter for systemInstruction.\n\n<p>systemInstruction: Updated system instruction for the model. If set, overrides\n`BidiGenerateContentSetup.system_instruction`. The system instructions are part of the model\npreamble, so updating them invalidates the prefix cache. Clients should only update this\nfield when strictly necessary as it might have a performance impact on the model generation."}
    :gcp.genai.types/Content]
   [:tools
    {:optional true,
     :getter-doc
       "An updated list of tools the model may use to generate the subsequent responses. If set, this\nlist replaces the previously provided tools. The tools are part of the model preamble, so\nupdating them invalidates the prefix cache. Clients should only update this field when strictly\nnecessary as it might have a performance impact on the model generation.",
     :setter-doc
       "Setter for tools.\n\n<p>tools: An updated list of tools the model may use to generate the subsequent responses. If\nset, this list replaces the previously provided tools. The tools are part of the model\npreamble, so updating them invalidates the prefix cache. Clients should only update this\nfield when strictly necessary as it might have a performance impact on the model generation."}
    :gcp.genai.types/LiveClientContextUpdateTools]])

(global/include-registry! "gcp.genai.types.LiveClientContextUpdate"
                          {:gcp.genai.types/LiveClientContextUpdate schema})