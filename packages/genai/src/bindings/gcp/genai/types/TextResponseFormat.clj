;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TextResponseFormat
  {:doc "Configuration for text-specific output formatting."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.TextResponseFormat"
   :gcp.dev/certification
     {:base-seed 1798842859243
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842859243 :standard 1798842859244 :stress 1798842859245}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:19.247837477Z"}}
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
     :doc
       "Setter for mimeType.\n\nmimeType: Optional. The IANA standard MIME type of the response."}
    [:string {:min 1, :gen/max 1}]]
   [:schema
    {:optional true,
     :doc
       "Setter for schema.\n\nschema: Optional. The JSON schema that the output should conform to. Only applicable when\nmime_type is APPLICATION_JSON."}
    :any]])

(global/include-registry! "gcp.genai.types.TextResponseFormat"
                          {:gcp.genai.types/TextResponseFormat schema})