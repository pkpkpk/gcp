;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Segment
  {:doc "Segment of the content this support belongs to."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.Segment"
   :gcp.dev/certification
     {:base-seed 1798842848398
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842848398 :standard 1798842848399 :stress 1798842848400}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:08.403671315Z"}}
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
     :doc
       "Setter for endIndex.\n\nendIndex: Output only. End index in the given Part, measured in bytes.\n\nOffset from the start of the Part, exclusive, starting at zero."}
    :i32]
   [:partIndex
    {:optional true,
     :doc
       "Setter for partIndex.\n\npartIndex: Output only. The index of a Part object within its parent Content object."}
    :i32]
   [:startIndex
    {:optional true,
     :doc
       "Setter for startIndex.\n\nstartIndex: Output only. Start index in the given Part, measured in bytes.\n\nOffset from the start of the Part, inclusive, starting at zero."}
    :i32]
   [:text
    {:optional true,
     :doc
       "Setter for text.\n\ntext: Output only. The text corresponding to the segment from the response."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.Segment"
                          {:gcp.genai.types/Segment schema})