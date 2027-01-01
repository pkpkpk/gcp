;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ProductImage
  {:doc "An image of the product."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ProductImage"
   :gcp.dev/certification
     {:base-seed 1798637224952
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637224952 :standard 1798637224953 :stress 1798637224954}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:04.969241236Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.productImage arg))
                  (assoc :productImage
                    (when (.isPresent (.productImage arg))
                      (Image/to-edn (.get (.productImage arg))))))]
      (global/strict! :gcp.genai.types/ProductImage res :to-edn)
      res)))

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