;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EntityLabel
  {:doc "An entity representing the segmented area."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.EntityLabel"
   :gcp.dev/certification
     {:base-seed 1797534327180
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534327180 :standard 1797534327181 :stress 1797534327182}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:05:28.139782068Z"}}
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
  {:post [(global/strict! :gcp.genai.types/EntityLabel % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.label arg))
        (assoc :label (when (.isPresent (.label arg)) (.get (.label arg))))
      (.isPresent (.score arg))
        (assoc :score (when (.isPresent (.score arg)) (.get (.score arg)))))))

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