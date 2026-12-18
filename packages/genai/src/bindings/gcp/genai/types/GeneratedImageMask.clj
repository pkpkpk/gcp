;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GeneratedImageMask
  {:doc "A generated image mask."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GeneratedImageMask"
   :gcp.dev/certification
     {:base-seed 1797599729424
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599729424 :standard 1797599729425 :stress 1797599729426}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:15:30.297204152Z"}}
  (:require [gcp.genai.types.EntityLabel :as EntityLabel]
            [gcp.genai.types.Image :as Image]
            [gcp.global :as global])
  (:import [com.google.genai.types GeneratedImageMask
            GeneratedImageMask$Builder]))

(declare from-edn to-edn)

(defn ^GeneratedImageMask from-edn
  [arg]
  (global/strict! :gcp.genai.types/GeneratedImageMask arg :from-edn)
  (let [builder (GeneratedImageMask/builder)]
    (when (seq (get arg :labels))
      (.labels builder (mapv EntityLabel/from-edn (get arg :labels))))
    (when (some? (get arg :mask))
      (.mask builder (Image/from-edn (get arg :mask))))
    (.build builder)))

(defn to-edn
  [^GeneratedImageMask arg]
  {:post [(global/strict! :gcp.genai.types/GeneratedImageMask % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.labels arg)) (assoc :labels
                                   (when (.isPresent (.labels arg))
                                     (mapv EntityLabel/to-edn
                                       (.get (.labels arg)))))
      (.isPresent (.mask arg)) (assoc :mask
                                 (when (.isPresent (.mask arg))
                                   (Image/to-edn (.get (.mask arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "A generated image mask.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GeneratedImageMask}
   [:labels
    {:optional true,
     :getter-doc "The detected entities on the segmented area.",
     :setter-doc
       "Setter for labels.\n\n<p>labels: The detected entities on the segmented area."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/EntityLabel]]
   [:mask
    {:optional true,
     :getter-doc "The generated image mask.",
     :setter-doc "Setter for mask.\n\n<p>mask: The generated image mask."}
    :gcp.genai.types/Image]])

(global/include-registry! "gcp.genai.types.GeneratedImageMask"
                          {:gcp.genai.types/GeneratedImageMask schema})