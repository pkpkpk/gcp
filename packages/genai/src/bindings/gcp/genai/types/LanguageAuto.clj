;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LanguageAuto
  {:doc
     "Deprecated: Language auto-detection is now the default when language_codes is omitted."
   :file-git-sha "b0712f63d8d91427e5c92c50162265757bff4b33"
   :fqcn "com.google.genai.types.LanguageAuto"
   :gcp.dev/certification
     {:base-seed 1798842838259
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842838259 :standard 1798842838260 :stress 1798842838261}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:58.262675037Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types LanguageAuto LanguageAuto$Builder]))

(declare from-edn to-edn)

(defn ^LanguageAuto from-edn
  [arg]
  (global/strict! :gcp.genai.types/LanguageAuto arg :from-edn)
  (let [builder (LanguageAuto/builder)] (.build builder)))

(defn to-edn
  [^LanguageAuto arg]
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.genai.types/LanguageAuto res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Deprecated: Language auto-detection is now the default when language_codes is omitted.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LanguageAuto}])

(global/include-registry! "gcp.genai.types.LanguageAuto"
                          {:gcp.genai.types/LanguageAuto schema})