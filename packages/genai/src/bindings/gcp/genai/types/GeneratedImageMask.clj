;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GeneratedImageMask
  {:doc "A generated image mask."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GeneratedImageMask"
   :gcp.dev/certification
     {:base-seed 1798405483527
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405483527 :standard 1798405483528 :stress 1798405483529}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:04:45.829832792Z"}}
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