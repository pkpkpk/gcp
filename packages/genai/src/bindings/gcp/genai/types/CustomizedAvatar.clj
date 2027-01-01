;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CustomizedAvatar
  {:doc "Configures the customized avatar to be used in the session."
   :file-git-sha "8e8146a3a8d6d37e8fe691a6f96e7fd2b055d988"
   :fqcn "com.google.genai.types.CustomizedAvatar"
   :gcp.dev/certification
     {:base-seed 1798637225064
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225064 :standard 1798637225065 :stress 1798637225066}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.079512910Z"}}
  (:refer-clojure :only
                  [assoc byte-array cond-> declare defn get let seq some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.imageData arg))
                  (assoc :imageData
                    (when (.isPresent (.imageData arg))
                      (seq (.get (.imageData arg)))))
                (.isPresent (.imageMimeType arg))
                  (assoc :imageMimeType
                    (when (.isPresent (.imageMimeType arg))
                      (.get (.imageMimeType arg)))))]
      (global/strict! :gcp.genai.types/CustomizedAvatar res :to-edn)
      res)))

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