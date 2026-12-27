;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Image
  {:doc "An image."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.Image"
   :gcp.dev/certification
     {:base-seed 1798405479817
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405479817 :standard 1798405479818 :stress 1798405479819}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:04:42.589200399Z"}}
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