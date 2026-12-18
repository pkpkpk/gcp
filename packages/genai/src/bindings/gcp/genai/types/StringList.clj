;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.StringList
  {:doc
     "User provided string values assigned to a single metadata key. This data type is not supported in\nGemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.StringList"
   :gcp.dev/certification
     {:base-seed 1797534511433
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534511433 :standard 1797534511434 :stress 1797534511435}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:08:32.397694374Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types StringList StringList$Builder]))

(declare from-edn to-edn)

(defn ^StringList from-edn
  [arg]
  (global/strict! :gcp.genai.types/StringList arg :from-edn)
  (let [builder (StringList/builder)]
    (when (seq (get arg :values)) (.values builder (seq (get arg :values))))
    (.build builder)))

(defn to-edn
  [^StringList arg]
  {:post [(global/strict! :gcp.genai.types/StringList % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.values arg)) (assoc :values
                                   (when (.isPresent (.values arg))
                                     (seq (.get (.values arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "User provided string values assigned to a single metadata key. This data type is not supported in\nGemini platform.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/StringList}
   [:values
    {:optional true,
     :getter-doc "The string values of the metadata to store.",
     :setter-doc
       "Setter for values.\n\n<p>values: The string values of the metadata to store."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.genai.types.StringList"
                          {:gcp.genai.types/StringList schema})