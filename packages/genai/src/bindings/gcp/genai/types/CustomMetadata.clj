;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CustomMetadata
  {:doc
     "User provided metadata stored as key-value pairs. This data type is not supported in Gemini\nplatform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.CustomMetadata"
   :gcp.dev/certification
     {:base-seed 1798637229767
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637229767 :standard 1798637229768 :stress 1798637229769}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:09.785422677Z"}}
  (:refer-clojure :only [assoc cond-> declare defn float get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.key arg))
                  (assoc :key (when (.isPresent (.key arg)) (.get (.key arg))))
                (.isPresent (.numericValue arg))
                  (assoc :numericValue
                    (when (.isPresent (.numericValue arg))
                      (.get (.numericValue arg))))
                (.isPresent (.stringListValue arg))
                  (assoc :stringListValue
                    (when (.isPresent (.stringListValue arg))
                      (StringList/to-edn (.get (.stringListValue arg)))))
                (.isPresent (.stringValue arg))
                  (assoc :stringValue
                    (when (.isPresent (.stringValue arg))
                      (.get (.stringValue arg)))))]
      (global/strict! :gcp.genai.types/CustomMetadata res :to-edn)
      res)))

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