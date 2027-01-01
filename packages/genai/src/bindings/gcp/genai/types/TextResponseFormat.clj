;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TextResponseFormat
  {:doc "Configuration for text-specific output formatting."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.TextResponseFormat"
   :gcp.dev/certification
     {:base-seed 1798637238217
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238217 :standard 1798637238218 :stress 1798637238219}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:18.221050183Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.mimeType arg))
                  (assoc :mimeType
                    (when (.isPresent (.mimeType arg)) (.get (.mimeType arg))))
                (.isPresent (.schema arg)) (assoc :schema
                                             (when (.isPresent (.schema arg))
                                               (.get (.schema arg)))))]
      (global/strict! :gcp.genai.types/TextResponseFormat res :to-edn)
      res)))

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