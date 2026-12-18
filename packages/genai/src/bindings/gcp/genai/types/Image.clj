;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Image
  {:doc "An image."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.Image"
   :gcp.dev/certification
     {:base-seed 1797534328713
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534328713 :standard 1797534328714 :stress 1797534328715}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:05:29.717488203Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Image Image$Builder]))

(declare from-edn to-edn)

(defn ^Image from-edn
  [arg]
  (global/strict! :gcp.genai.types/Image arg :from-edn)
  (let [builder (Image/builder)]
    (when (some? (get arg :gcsUri)) (.gcsUri builder (get arg :gcsUri)))
    (when (some? (get arg :imageBytes))
      (.imageBytes builder (byte-array (get arg :imageBytes))))
    (when (some? (get arg :mimeType)) (.mimeType builder (get arg :mimeType)))
    (.build builder)))

(defn to-edn
  [^Image arg]
  {:post [(global/strict! :gcp.genai.types/Image % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.gcsUri arg))
        (assoc :gcsUri (when (.isPresent (.gcsUri arg)) (.get (.gcsUri arg))))
      (.isPresent (.imageBytes arg)) (assoc :imageBytes
                                       (when (.isPresent (.imageBytes arg))
                                         (seq (.get (.imageBytes arg)))))
      (.isPresent (.mimeType arg)) (assoc :mimeType
                                     (when (.isPresent (.mimeType arg))
                                       (.get (.mimeType arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "An image.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Image}
   [:gcsUri
    {:optional true,
     :getter-doc
       "The Cloud Storage URI of the image. ``Image`` can contain a value for this field or the\n``image_bytes`` field but not both.",
     :setter-doc
       "Setter for gcsUri.\n\n<p>gcsUri: The Cloud Storage URI of the image. ``Image`` can contain a value for this field\nor the ``image_bytes`` field but not both."}
    [:string {:min 1, :gen/max 1}]]
   [:imageBytes
    {:optional true,
     :getter-doc
       "The image bytes data. ``Image`` can contain a value for this field or the ``gcs_uri`` field but\nnot both.",
     :setter-doc
       "Setter for imageBytes.\n\n<p>imageBytes: The image bytes data. ``Image`` can contain a value for this field or the\n``gcs_uri`` field but not both."}
    [:sequential {:min 1, :gen/max 2} :byte]]
   [:mimeType
    {:optional true,
     :getter-doc "The MIME type of the image.",
     :setter-doc
       "Setter for mimeType.\n\n<p>mimeType: The MIME type of the image."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.Image"
                          {:gcp.genai.types/Image schema})