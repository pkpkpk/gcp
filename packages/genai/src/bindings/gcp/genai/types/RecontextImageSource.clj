;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RecontextImageSource
  {:doc "A set of source input(s) for image recontextualization."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RecontextImageSource"
   :gcp.dev/certification
     {:base-seed 1797599807392
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599807392 :standard 1797599807393 :stress 1797599807394}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:16:48.363335890Z"}}
  (:require [gcp.genai.types.Image :as Image]
            [gcp.genai.types.ProductImage :as ProductImage]
            [gcp.global :as global])
  (:import [com.google.genai.types RecontextImageSource
            RecontextImageSource$Builder]))

(declare from-edn to-edn)

(defn ^RecontextImageSource from-edn
  [arg]
  (global/strict! :gcp.genai.types/RecontextImageSource arg :from-edn)
  (let [builder (RecontextImageSource/builder)]
    (when (some? (get arg :personImage))
      (.personImage builder (Image/from-edn (get arg :personImage))))
    (when (seq (get arg :productImages))
      (.productImages builder
                      (mapv ProductImage/from-edn (get arg :productImages))))
    (when (some? (get arg :prompt)) (.prompt builder (get arg :prompt)))
    (.build builder)))

(defn to-edn
  [^RecontextImageSource arg]
  {:post [(global/strict! :gcp.genai.types/RecontextImageSource % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.personImage arg)) (assoc :personImage
                                        (when (.isPresent (.personImage arg))
                                          (Image/to-edn (.get (.personImage
                                                                arg)))))
      (.isPresent (.productImages arg))
        (assoc :productImages
          (when (.isPresent (.productImages arg))
            (mapv ProductImage/to-edn (.get (.productImages arg)))))
      (.isPresent (.prompt arg)) (assoc :prompt
                                   (when (.isPresent (.prompt arg))
                                     (.get (.prompt arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "A set of source input(s) for image recontextualization.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RecontextImageSource}
   [:personImage
    {:optional true,
     :getter-doc
       "Image of the person or subject who will be wearing the product(s).",
     :setter-doc
       "Setter for personImage.\n\n<p>personImage: Image of the person or subject who will be wearing the product(s)."}
    :gcp.genai.types/Image]
   [:productImages
    {:optional true,
     :getter-doc "A list of product images.",
     :setter-doc
       "Setter for productImages.\n\n<p>productImages: A list of product images."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/ProductImage]]
   [:prompt
    {:optional true,
     :getter-doc
       "A text prompt for guiding the model during image recontextualization. Not supported for Virtual\nTry-On.",
     :setter-doc
       "Setter for prompt.\n\n<p>prompt: A text prompt for guiding the model during image recontextualization. Not\nsupported for Virtual Try-On."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.RecontextImageSource"
                          {:gcp.genai.types/RecontextImageSource schema})