;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Segment
  {:doc "Segment of the content this support belongs to."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.Segment"
   :gcp.dev/certification
     {:base-seed 1798637228441
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637228441 :standard 1798637228442 :stress 1798637228443}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:08.446066328Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.endIndex arg))
                  (assoc :endIndex
                    (when (.isPresent (.endIndex arg)) (.get (.endIndex arg))))
                (.isPresent (.partIndex arg)) (assoc :partIndex
                                                (when (.isPresent (.partIndex
                                                                    arg))
                                                  (.get (.partIndex arg))))
                (.isPresent (.startIndex arg)) (assoc :startIndex
                                                 (when (.isPresent (.startIndex
                                                                     arg))
                                                   (.get (.startIndex arg))))
                (.isPresent (.text arg)) (assoc :text
                                           (when (.isPresent (.text arg))
                                             (.get (.text arg)))))]
      (global/strict! :gcp.genai.types/Segment res :to-edn)
      res)))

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