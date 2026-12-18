;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ActivityEnd
  {:doc
     "Marks the end of user activity.\n\n<p>This can only be sent if automatic (i.e. server-side) activity detection is disabled."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ActivityEnd"
   :gcp.dev/certification
     {:base-seed 1797600130956
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600130956 :standard 1797600130957 :stress 1797600130958}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:22:11.913110776Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ActivityEnd ActivityEnd$Builder]))

(declare from-edn to-edn)

(defn ^ActivityEnd from-edn
  [arg]
  (global/strict! :gcp.genai.types/ActivityEnd arg :from-edn)
  (let [builder (ActivityEnd/builder)] (.build builder)))

(defn to-edn
  [^ActivityEnd arg]
  {:post [(global/strict! :gcp.genai.types/ActivityEnd % :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "Marks the end of user activity.\n\n<p>This can only be sent if automatic (i.e. server-side) activity detection is disabled.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ActivityEnd}])

(global/include-registry! "gcp.genai.types.ActivityEnd"
                          {:gcp.genai.types/ActivityEnd schema})