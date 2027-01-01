;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingChunkStringList
  {:doc
     "A list of string values. This data type is not supported in Gemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.GroundingChunkStringList"
   :gcp.dev/certification
     {:base-seed 1798637228101
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637228101 :standard 1798637228102 :stress 1798637228103}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:08.104829273Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types GroundingChunkStringList
            GroundingChunkStringList$Builder]))

(declare from-edn to-edn)

(defn ^GroundingChunkStringList from-edn
  [arg]
  (global/strict! :gcp.genai.types/GroundingChunkStringList arg :from-edn)
  (let [builder (GroundingChunkStringList/builder)]
    (when (seq (get arg :values)) (.values builder (seq (get arg :values))))
    (.build builder)))

(defn to-edn
  [^GroundingChunkStringList arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.values arg)) (assoc :values
                                             (when (.isPresent (.values arg))
                                               (seq (.get (.values arg))))))]
      (global/strict! :gcp.genai.types/GroundingChunkStringList res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A list of string values. This data type is not supported in Gemini platform.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GroundingChunkStringList}
   [:values
    {:optional true,
     :getter-doc "The string values of the list.",
     :setter-doc
       "Setter for values.\n\n<p>values: The string values of the list."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.genai.types.GroundingChunkStringList"
                          {:gcp.genai.types/GroundingChunkStringList schema})