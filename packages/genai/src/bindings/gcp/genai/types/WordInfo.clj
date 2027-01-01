;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.WordInfo
  {:doc "Information about a single recognized word."
   :file-git-sha "19c39fc2f01ecca870e7ddc0940c6fc8ce2cbabd"
   :fqcn "com.google.genai.types.WordInfo"
   :gcp.dev/certification
     {:base-seed 1798637221783
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637221783 :standard 1798637221784 :stress 1798637221785}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:01.787773234Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types WordInfo WordInfo$Builder]))

(declare from-edn to-edn)

(defn ^WordInfo from-edn
  [arg]
  (global/strict! :gcp.genai.types/WordInfo arg :from-edn)
  (let [builder (WordInfo/builder)]
    (when (some? (get arg :endOffset))
      (.endOffset builder (get arg :endOffset)))
    (when (some? (get arg :startOffset))
      (.startOffset builder (get arg :startOffset)))
    (when (some? (get arg :word)) (.word builder (get arg :word)))
    (.build builder)))

(defn to-edn
  [^WordInfo arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.endOffset arg)) (assoc :endOffset
                                                (when (.isPresent (.endOffset
                                                                    arg))
                                                  (.get (.endOffset arg))))
                (.isPresent (.startOffset arg)) (assoc :startOffset
                                                  (when (.isPresent
                                                          (.startOffset arg))
                                                    (.get (.startOffset arg))))
                (.isPresent (.word arg)) (assoc :word
                                           (when (.isPresent (.word arg))
                                             (.get (.word arg)))))]
      (global/strict! :gcp.genai.types/WordInfo res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Information about a single recognized word.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/WordInfo}
   [:endOffset
    {:optional true,
     :getter-doc
       "End offset in time of the word relative to the start of the audio.",
     :setter-doc
       "Setter for endOffset.\n\n<p>endOffset: End offset in time of the word relative to the start of the audio."}
    [:string {:min 1, :gen/max 1}]]
   [:startOffset
    {:optional true,
     :getter-doc
       "Start offset in time of the word relative to the start of the audio.",
     :setter-doc
       "Setter for startOffset.\n\n<p>startOffset: Start offset in time of the word relative to the start of the audio."}
    [:string {:min 1, :gen/max 1}]]
   [:word
    {:optional true,
     :getter-doc "Transcript of the word.",
     :setter-doc "Setter for word.\n\n<p>word: Transcript of the word."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.WordInfo"
                          {:gcp.genai.types/WordInfo schema})