;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UrlContext
  {:doc "Tool to support URL context."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.UrlContext"
   :gcp.dev/certification
     {:base-seed 1798405575320
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405575320 :standard 1798405575321 :stress 1798405575322}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:06:17.682269558Z"}}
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