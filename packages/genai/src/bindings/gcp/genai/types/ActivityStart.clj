;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ActivityStart
  {:doc
     "Marks the start of user activity.\n\n<p>This can only be sent if automatic (i.e. server-side) activity detection is disabled."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ActivityStart"
   :gcp.dev/certification
     {:base-seed 1798406289011
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406289011 :standard 1798406289012 :stress 1798406289013}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:18:11.444797972Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ActivityStart ActivityStart$Builder]))

(declare from-edn to-edn)

(defn ^ActivityStart from-edn
  [arg]
  (global/strict! :gcp.genai.types/ActivityStart arg :from-edn)
  (let [builder (ActivityStart/builder)] (.build builder)))

(defn to-edn
  [^ActivityStart arg]
  {:post [(global/strict! :gcp.genai.types/ActivityStart % :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "Marks the start of user activity.\n\n<p>This can only be sent if automatic (i.e. server-side) activity detection is disabled.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ActivityStart}])

(global/include-registry! "gcp.genai.types.ActivityStart"
                          {:gcp.genai.types/ActivityStart schema})