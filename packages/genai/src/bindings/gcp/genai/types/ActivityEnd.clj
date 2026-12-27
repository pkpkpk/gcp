;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ActivityEnd
  {:doc
     "Marks the end of user activity.\n\n<p>This can only be sent if automatic (i.e. server-side) activity detection is disabled."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ActivityEnd"
   :gcp.dev/certification
     {:base-seed 1798406285600
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406285600 :standard 1798406285601 :stress 1798406285602}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:18:07.924836789Z"}}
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