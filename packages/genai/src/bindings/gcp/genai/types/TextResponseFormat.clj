;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TextResponseFormat
  {:doc "Configuration for text-specific output formatting."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.TextResponseFormat"
   :gcp.dev/certification
     {:base-seed 1797600082796
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600082796 :standard 1797600082797 :stress 1797600082798}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:21:23.747556643Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types TextResponseFormat
            TextResponseFormat$Builder]))

(declare from-edn to-edn)

(defn ^TextResponseFormat from-edn
  [arg]
  (global/strict! :gcp.genai.types/TextResponseFormat arg :from-edn)
  (let [builder (TextResponseFormat/builder)]
    (when (some? (get arg :mimeType)) (.mimeType builder (get arg :mimeType)))
    (when (some? (get arg :schema)) (.schema builder (get arg :schema)))
    (.build builder)))

(defn to-edn
  [^TextResponseFormat arg]
  {:post [(global/strict! :gcp.genai.types/TextResponseFormat % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.mimeType arg)) (assoc :mimeType
                                     (when (.isPresent (.mimeType arg))
                                       (.get (.mimeType arg))))
      (.isPresent (.schema arg)) (assoc :schema
                                   (when (.isPresent (.schema arg))
                                     (.get (.schema arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for text-specific output formatting.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/TextResponseFormat}
   [:mimeType
    {:optional true,
     :getter-doc "Optional. The IANA standard MIME type of the response.",
     :setter-doc
       "Setter for mimeType.\n\n<p>mimeType: Optional. The IANA standard MIME type of the response."}
    [:string {:min 1, :gen/max 1}]]
   [:schema
    {:optional true,
     :getter-doc
       "Optional. The JSON schema that the output should conform to. Only applicable when mime_type is\nAPPLICATION_JSON.",
     :setter-doc
       "Setter for schema.\n\n<p>schema: Optional. The JSON schema that the output should conform to. Only applicable when\nmime_type is APPLICATION_JSON."}
    :any]])

(global/include-registry! "gcp.genai.types.TextResponseFormat"
                          {:gcp.genai.types/TextResponseFormat schema})