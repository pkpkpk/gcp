;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Segment
  {:doc "Segment of the content this support belongs to."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.Segment"
   :gcp.dev/certification
     {:base-seed 1797534482418
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534482418 :standard 1797534482419 :stress 1797534482420}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:08:03.340649128Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Segment Segment$Builder]))

(declare from-edn to-edn)

(defn ^Segment from-edn
  [arg]
  (global/strict! :gcp.genai.types/Segment arg :from-edn)
  (let [builder (Segment/builder)]
    (when (some? (get arg :endIndex))
      (.endIndex builder (int (get arg :endIndex))))
    (when (some? (get arg :partIndex))
      (.partIndex builder (int (get arg :partIndex))))
    (when (some? (get arg :startIndex))
      (.startIndex builder (int (get arg :startIndex))))
    (when (some? (get arg :text)) (.text builder (get arg :text)))
    (.build builder)))

(defn to-edn
  [^Segment arg]
  {:post [(global/strict! :gcp.genai.types/Segment % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.endIndex arg)) (assoc :endIndex
                                     (when (.isPresent (.endIndex arg))
                                       (.get (.endIndex arg))))
      (.isPresent (.partIndex arg)) (assoc :partIndex
                                      (when (.isPresent (.partIndex arg))
                                        (.get (.partIndex arg))))
      (.isPresent (.startIndex arg)) (assoc :startIndex
                                       (when (.isPresent (.startIndex arg))
                                         (.get (.startIndex arg))))
      (.isPresent (.text arg))
        (assoc :text (when (.isPresent (.text arg)) (.get (.text arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Segment of the content this support belongs to.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Segment}
   [:endIndex
    {:optional true,
     :getter-doc
       "Output only. End index in the given Part, measured in bytes.\n\n<p>Offset from the start of the Part, exclusive, starting at zero.",
     :setter-doc
       "Setter for endIndex.\n\n<p>endIndex: Output only. End index in the given Part, measured in bytes.\n\n<p>Offset from the start of the Part, exclusive, starting at zero."}
    :i32]
   [:partIndex
    {:optional true,
     :getter-doc
       "Output only. The index of a Part object within its parent Content object.",
     :setter-doc
       "Setter for partIndex.\n\n<p>partIndex: Output only. The index of a Part object within its parent Content object."}
    :i32]
   [:startIndex
    {:optional true,
     :getter-doc
       "Output only. Start index in the given Part, measured in bytes.\n\n<p>Offset from the start of the Part, inclusive, starting at zero.",
     :setter-doc
       "Setter for startIndex.\n\n<p>startIndex: Output only. Start index in the given Part, measured in bytes.\n\n<p>Offset from the start of the Part, inclusive, starting at zero."}
    :i32]
   [:text
    {:optional true,
     :getter-doc
       "Output only. The text corresponding to the segment from the response.",
     :setter-doc
       "Setter for text.\n\n<p>text: Output only. The text corresponding to the segment from the response."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.Segment"
                          {:gcp.genai.types/Segment schema})