;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ProductImage
  {:doc "An image of the product."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ProductImage"
   :gcp.dev/certification
     {:base-seed 1797599805471
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599805471 :standard 1797599805472 :stress 1797599805473}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:16:46.426468855Z"}}
  (:require [gcp.genai.types.Image :as Image]
            [gcp.global :as global])
  (:import [com.google.genai.types ProductImage ProductImage$Builder]))

(declare from-edn to-edn)

(defn ^ProductImage from-edn
  [arg]
  (global/strict! :gcp.genai.types/ProductImage arg :from-edn)
  (let [builder (ProductImage/builder)]
    (when (some? (get arg :productImage))
      (.productImage builder (Image/from-edn (get arg :productImage))))
    (.build builder)))

(defn to-edn
  [^ProductImage arg]
  {:post [(global/strict! :gcp.genai.types/ProductImage % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.productImage arg)) (assoc :productImage
                                         (when (.isPresent (.productImage arg))
                                           (Image/to-edn (.get (.productImage
                                                                 arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "An image of the product.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ProductImage}
   [:productImage
    {:optional true,
     :getter-doc "An image of the product to be recontextualized.",
     :setter-doc
       "Setter for productImage.\n\n<p>productImage: An image of the product to be recontextualized."}
    :gcp.genai.types/Image]])

(global/include-registry! "gcp.genai.types.ProductImage"
                          {:gcp.genai.types/ProductImage schema})