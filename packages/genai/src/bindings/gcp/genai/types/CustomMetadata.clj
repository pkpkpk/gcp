;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CustomMetadata
  {:doc
     "User provided metadata stored as key-value pairs. This data type is not supported in Gemini\nplatform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.CustomMetadata"
   :gcp.dev/certification
     {:base-seed 1797599975931
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599975931 :standard 1797599975932 :stress 1797599975933}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:19:36.930813454Z"}}
  (:require [gcp.genai.types.StringList :as StringList]
            [gcp.global :as global])
  (:import [com.google.genai.types CustomMetadata CustomMetadata$Builder]))

(declare from-edn to-edn)

(defn ^CustomMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.types/CustomMetadata arg :from-edn)
  (let [builder (CustomMetadata/builder)]
    (when (some? (get arg :key)) (.key builder (get arg :key)))
    (when (some? (get arg :numericValue))
      (.numericValue builder (float (get arg :numericValue))))
    (when (some? (get arg :stringListValue))
      (.stringListValue builder
                        (StringList/from-edn (get arg :stringListValue))))
    (when (some? (get arg :stringValue))
      (.stringValue builder (get arg :stringValue)))
    (.build builder)))

(defn to-edn
  [^CustomMetadata arg]
  {:post [(global/strict! :gcp.genai.types/CustomMetadata % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.key arg))
        (assoc :key (when (.isPresent (.key arg)) (.get (.key arg))))
      (.isPresent (.numericValue arg)) (assoc :numericValue
                                         (when (.isPresent (.numericValue arg))
                                           (.get (.numericValue arg))))
      (.isPresent (.stringListValue arg))
        (assoc :stringListValue
          (when (.isPresent (.stringListValue arg))
            (StringList/to-edn (.get (.stringListValue arg)))))
      (.isPresent (.stringValue arg)) (assoc :stringValue
                                        (when (.isPresent (.stringValue arg))
                                          (.get (.stringValue arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "User provided metadata stored as key-value pairs. This data type is not supported in Gemini\nplatform.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CustomMetadata}
   [:key
    {:optional true,
     :getter-doc "Required. The key of the metadata to store.",
     :setter-doc
       "Setter for key.\n\n<p>key: Required. The key of the metadata to store."}
    [:string {:min 1, :gen/max 1}]]
   [:numericValue
    {:optional true,
     :getter-doc "The numeric value of the metadata to store.",
     :setter-doc
       "Setter for numericValue.\n\n<p>numericValue: The numeric value of the metadata to store."}
    :f32]
   [:stringListValue
    {:optional true,
     :getter-doc "The StringList value of the metadata to store.",
     :setter-doc
       "Setter for stringListValue.\n\n<p>stringListValue: The StringList value of the metadata to store."}
    :gcp.genai.types/StringList]
   [:stringValue
    {:optional true,
     :getter-doc "The string value of the metadata to store.",
     :setter-doc
       "Setter for stringValue.\n\n<p>stringValue: The string value of the metadata to store."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.CustomMetadata"
                          {:gcp.genai.types/CustomMetadata schema})