;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingChunkImage
  {:doc
     "An `Image` chunk is a piece of evidence that comes from an image search result. It contains the\nURI of the image search result and the URI of the image. This is used to provide the user with a\nlink to the source of the information."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.GroundingChunkImage"
   :gcp.dev/certification
     {:base-seed 1797534460627
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534460627 :standard 1797534460628 :stress 1797534460629}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:41.526412318Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types GroundingChunkImage
            GroundingChunkImage$Builder]))

(declare from-edn to-edn)

(defn ^GroundingChunkImage from-edn
  [arg]
  (global/strict! :gcp.genai.types/GroundingChunkImage arg :from-edn)
  (let [builder (GroundingChunkImage/builder)]
    (when (some? (get arg :domain)) (.domain builder (get arg :domain)))
    (when (some? (get arg :imageUri)) (.imageUri builder (get arg :imageUri)))
    (when (some? (get arg :sourceUri))
      (.sourceUri builder (get arg :sourceUri)))
    (when (some? (get arg :title)) (.title builder (get arg :title)))
    (.build builder)))

(defn to-edn
  [^GroundingChunkImage arg]
  {:post [(global/strict! :gcp.genai.types/GroundingChunkImage % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.domain arg))
        (assoc :domain (when (.isPresent (.domain arg)) (.get (.domain arg))))
      (.isPresent (.imageUri arg)) (assoc :imageUri
                                     (when (.isPresent (.imageUri arg))
                                       (.get (.imageUri arg))))
      (.isPresent (.sourceUri arg)) (assoc :sourceUri
                                      (when (.isPresent (.sourceUri arg))
                                        (.get (.sourceUri arg))))
      (.isPresent (.title arg))
        (assoc :title (when (.isPresent (.title arg)) (.get (.title arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "An `Image` chunk is a piece of evidence that comes from an image search result. It contains the\nURI of the image search result and the URI of the image. This is used to provide the user with a\nlink to the source of the information.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GroundingChunkImage}
   [:domain
    {:optional true,
     :getter-doc "The domain of the image search result page.",
     :setter-doc
       "Setter for domain.\n\n<p>domain: The domain of the image search result page."}
    [:string {:min 1, :gen/max 1}]]
   [:imageUri
    {:optional true,
     :getter-doc "The URI of the image.",
     :setter-doc "Setter for imageUri.\n\n<p>imageUri: The URI of the image."}
    [:string {:min 1, :gen/max 1}]]
   [:sourceUri
    {:optional true,
     :getter-doc "The URI of the image search result page.",
     :setter-doc
       "Setter for sourceUri.\n\n<p>sourceUri: The URI of the image search result page."}
    [:string {:min 1, :gen/max 1}]]
   [:title
    {:optional true,
     :getter-doc "The title of the image search result page.",
     :setter-doc
       "Setter for title.\n\n<p>title: The title of the image search result page."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.GroundingChunkImage"
                          {:gcp.genai.types/GroundingChunkImage schema})