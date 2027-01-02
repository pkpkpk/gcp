;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Delivery
  {:doc "Delivery mode for the generated content."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.Delivery"
   :gcp.dev/certification
     {:base-seed 1798842859065
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842859065 :standard 1798842859066 :stress 1798842859067}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:19.068723383Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Delivery Delivery$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for Delivery.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/Delivery.Known} "DELIVERY_UNSPECIFIED" "INLINE"
   "URI"])

(defn ^Delivery from-edn
  [arg]
  (global/strict! :gcp.genai.types/Delivery arg :from-edn)
  (Delivery. arg))

(defn to-edn
  [^Delivery arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/Delivery res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "Delivery mode for the generated content.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/Delivery} "DELIVERY_UNSPECIFIED" "INLINE" "URI"])

(global/include-registry! "gcp.genai.types.Delivery"
                          {:gcp.genai.types/Delivery schema,
                           :gcp.genai.types/Delivery.Known Known-schema})