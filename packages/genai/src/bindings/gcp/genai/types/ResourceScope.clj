;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ResourceScope
  {:doc "Resource scope."
   :file-git-sha "5b3872897a68d00f536b94bb11bb580c45e8cd55"
   :fqcn "com.google.genai.types.ResourceScope"
   :gcp.dev/certification
     {:base-seed 1798842836696
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842836696 :standard 1798842836697 :stress 1798842836698}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:56.699161635Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ResourceScope ResourceScope$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ResourceScope.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ResourceScope.Known} "COLLECTION"
   "RESOURCE_SCOPE_UNSPECIFIED"])

(defn ^ResourceScope from-edn
  [arg]
  (global/strict! :gcp.genai.types/ResourceScope arg :from-edn)
  (ResourceScope. arg))

(defn to-edn
  [^ResourceScope arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/ResourceScope res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "Resource scope.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ResourceScope} "COLLECTION"
   "RESOURCE_SCOPE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.ResourceScope"
                          {:gcp.genai.types/ResourceScope schema,
                           :gcp.genai.types/ResourceScope.Known Known-schema})