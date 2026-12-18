;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveClientContextUpdate
  {:doc
     "Updates to the context of the current session.\n\n<p>Only fields that are set will be updated. Updates are guaranteed to be processed *in order*\nwith the rest of the inputs."
   :file-git-sha "89ef7e58d273fb42c02593e57ed60f98d2fe35c5"
   :fqcn "com.google.genai.types.LiveClientContextUpdate"
   :gcp.dev/certification
     {:base-seed 1797600066797
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600066797 :standard 1797600066798 :stress 1797600066799}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:21:08.542089786Z"}}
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
  {:post [(global/strict! :gcp.genai.types/LiveClientContextUpdate % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.systemInstruction arg))
        (assoc :systemInstruction
          (when (.isPresent (.systemInstruction arg))
            (Content/to-edn (.get (.systemInstruction arg)))))
      (.isPresent (.tools arg)) (assoc :tools
                                  (when (.isPresent (.tools arg))
                                    (LiveClientContextUpdateTools/to-edn
                                      (.get (.tools arg))))))))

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