;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UrlContext
  {:doc "Tool to support URL context."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.UrlContext"
   :gcp.dev/certification
     {:base-seed 1798842842649
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842842649 :standard 1798842842650 :stress 1798842842651}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:02.653107225Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types UrlContext UrlContext$Builder]))

(declare from-edn to-edn)

(defn ^UrlContext from-edn
  [arg]
  (global/strict! :gcp.genai.types/UrlContext arg :from-edn)
  (let [builder (UrlContext/builder)] (.build builder)))

(defn to-edn
  [^UrlContext arg]
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.genai.types/UrlContext res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Tool to support URL context.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/UrlContext}])

(global/include-registry! "gcp.genai.types.UrlContext"
                          {:gcp.genai.types/UrlContext schema})