;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingChunkStringList
  {:doc
     "A list of string values. This data type is not supported in Gemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.GroundingChunkStringList"
   :gcp.dev/certification
     {:base-seed 1798405788985
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405788985 :standard 1798405788986 :stress 1798405788987}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:09:51.247400877Z"}}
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
  {:post [(global/strict! :gcp.genai.types/GroundingChunkStringList % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.values arg)) (assoc :values
                                   (when (.isPresent (.values arg))
                                     (seq (.get (.values arg))))))))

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