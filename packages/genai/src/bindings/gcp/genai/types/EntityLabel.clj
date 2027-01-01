;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EntityLabel
  {:doc "An entity representing the segmented area."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.EntityLabel"
   :gcp.dev/certification
     {:base-seed 1798637222440
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637222440 :standard 1798637222441 :stress 1798637222442}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:02.456640874Z"}}
  (:refer-clojure :only [assoc cond-> declare defn float get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types EntityLabel EntityLabel$Builder]))

(declare from-edn to-edn)

(defn ^EntityLabel from-edn
  [arg]
  (global/strict! :gcp.genai.types/EntityLabel arg :from-edn)
  (let [builder (EntityLabel/builder)]
    (when (some? (get arg :label)) (.label builder (get arg :label)))
    (when (some? (get arg :score)) (.score builder (float (get arg :score))))
    (.build builder)))

(defn to-edn
  [^EntityLabel arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.label arg)) (assoc :label
                                            (when (.isPresent (.label arg))
                                              (.get (.label arg))))
                (.isPresent (.score arg)) (assoc :score
                                            (when (.isPresent (.score arg))
                                              (.get (.score arg)))))]
      (global/strict! :gcp.genai.types/EntityLabel res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "An entity representing the segmented area.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/EntityLabel}
   [:label
    {:optional true,
     :getter-doc "The label of the segmented entity.",
     :setter-doc
       "Setter for label.\n\n<p>label: The label of the segmented entity."}
    [:string {:min 1, :gen/max 1}]]
   [:score
    {:optional true,
     :getter-doc "The confidence score of the detected label.",
     :setter-doc
       "Setter for score.\n\n<p>score: The confidence score of the detected label."}
    :f32]])

(global/include-registry! "gcp.genai.types.EntityLabel"
                          {:gcp.genai.types/EntityLabel schema})