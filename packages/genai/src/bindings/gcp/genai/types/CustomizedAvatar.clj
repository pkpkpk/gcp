;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CustomizedAvatar
  {:doc "Configures the customized avatar to be used in the session."
   :file-git-sha "8e8146a3a8d6d37e8fe691a6f96e7fd2b055d988"
   :fqcn "com.google.genai.types.CustomizedAvatar"
   :gcp.dev/certification
     {:base-seed 1797534395713
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534395713 :standard 1797534395714 :stress 1797534395715}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:06:36.620305428Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types CustomizedAvatar CustomizedAvatar$Builder]))

(declare from-edn to-edn)

(defn ^CustomizedAvatar from-edn
  [arg]
  (global/strict! :gcp.genai.types/CustomizedAvatar arg :from-edn)
  (let [builder (CustomizedAvatar/builder)]
    (when (some? (get arg :imageData))
      (.imageData builder (byte-array (get arg :imageData))))
    (when (some? (get arg :imageMimeType))
      (.imageMimeType builder (get arg :imageMimeType)))
    (.build builder)))

(defn to-edn
  [^CustomizedAvatar arg]
  {:post [(global/strict! :gcp.genai.types/CustomizedAvatar % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.imageData arg)) (assoc :imageData
                                      (when (.isPresent (.imageData arg))
                                        (seq (.get (.imageData arg)))))
      (.isPresent (.imageMimeType arg)) (assoc :imageMimeType
                                          (when (.isPresent (.imageMimeType
                                                              arg))
                                            (.get (.imageMimeType arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Configures the customized avatar to be used in the session.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CustomizedAvatar}
   [:imageData
    {:optional true,
     :getter-doc
       "The data of the reference image. The dimensions of the reference image should be 9:16\n(portrait) with a minimum resolution of 704x1280.",
     :setter-doc
       "Setter for imageData.\n\n<p>imageData: The data of the reference image. The dimensions of the reference image should\nbe 9:16 (portrait) with a minimum resolution of 704x1280."}
    [:sequential {:min 1, :gen/max 2} :byte]]
   [:imageMimeType
    {:optional true,
     :getter-doc "The mime type of the reference image, e.g., \"image/jpeg\".",
     :setter-doc
       "Setter for imageMimeType.\n\n<p>imageMimeType: The mime type of the reference image, e.g., \"image/jpeg\"."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.CustomizedAvatar"
                          {:gcp.genai.types/CustomizedAvatar schema})