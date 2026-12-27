;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.StringList
  {:doc
     "User provided string values assigned to a single metadata key. This data type is not supported in\nGemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.StringList"
   :gcp.dev/certification
     {:base-seed 1798405895007
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405895007 :standard 1798405895008 :stress 1798405895009}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:11:37.275250257Z"}}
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
  {:post [(global/strict! :gcp.genai.types/StringList % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.values arg)) (assoc :values
                                   (when (.isPresent (.values arg))
                                     (seq (.get (.values arg))))))))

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