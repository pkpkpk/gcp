;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ActivityStart
  {:doc
     "Marks the start of user activity.\n\n<p>This can only be sent if automatic (i.e. server-side) activity detection is disabled."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ActivityStart"
   :gcp.dev/certification
     {:base-seed 1798637240509
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637240509 :standard 1798637240510 :stress 1798637240511}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:20.511333215Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ActivityStart ActivityStart$Builder]))

(declare from-edn to-edn)

(defn ^ActivityStart from-edn
  [arg]
  (global/strict! :gcp.genai.types/ActivityStart arg :from-edn)
  (let [builder (ActivityStart/builder)] (.build builder)))

(defn to-edn
  [^ActivityStart arg]
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.genai.types/ActivityStart res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Marks the start of user activity.\n\n<p>This can only be sent if automatic (i.e. server-side) activity detection is disabled.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ActivityStart}])

(global/include-registry! "gcp.genai.types.ActivityStart"
                          {:gcp.genai.types/ActivityStart schema})