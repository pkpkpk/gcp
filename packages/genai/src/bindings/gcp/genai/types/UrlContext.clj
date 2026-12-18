;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UrlContext
  {:doc "Tool to support URL context."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.UrlContext"
   :gcp.dev/certification
     {:base-seed 1797599781711
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599781711 :standard 1797599781712 :stress 1797599781713}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:16:22.535344646Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types UrlContext UrlContext$Builder]))

(declare from-edn to-edn)

(defn ^UrlContext from-edn
  [arg]
  (global/strict! :gcp.genai.types/UrlContext arg :from-edn)
  (let [builder (UrlContext/builder)] (.build builder)))

(defn to-edn
  [^UrlContext arg]
  {:post [(global/strict! :gcp.genai.types/UrlContext % :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc "Tool to support URL context.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/UrlContext}])

(global/include-registry! "gcp.genai.types.UrlContext"
                          {:gcp.genai.types/UrlContext schema})