;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.StringList
  {:doc
     "User provided string values assigned to a single metadata key. This data type is not supported in\nGemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.StringList"
   :gcp.dev/certification
     {:base-seed 1798637229732
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637229732 :standard 1798637229733 :stress 1798637229734}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:09.735882036Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types StringList StringList$Builder]))

(declare from-edn to-edn)

(defn ^StringList from-edn
  [arg]
  (global/strict! :gcp.genai.types/StringList arg :from-edn)
  (let [builder (StringList/builder)]
    (when (seq (get arg :values)) (.values builder (seq (get arg :values))))
    (.build builder)))

(defn to-edn
  [^StringList arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.values arg)) (assoc :values
                                             (when (.isPresent (.values arg))
                                               (seq (.get (.values arg))))))]
      (global/strict! :gcp.genai.types/StringList res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "User provided string values assigned to a single metadata key. This data type is not supported in\nGemini platform.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/StringList}
   [:values
    {:optional true,
     :getter-doc "The string values of the metadata to store.",
     :setter-doc
       "Setter for values.\n\n<p>values: The string values of the metadata to store."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.genai.types.StringList"
                          {:gcp.genai.types/StringList schema})