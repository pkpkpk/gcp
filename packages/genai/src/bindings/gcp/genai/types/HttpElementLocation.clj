;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HttpElementLocation
  {:doc "The location of the API key. This enum is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.HttpElementLocation"
   :gcp.dev/certification
     {:base-seed 1798842836940
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842836940 :standard 1798842836941 :stress 1798842836942}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:56.943300970Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types HttpElementLocation
            HttpElementLocation$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for HttpElementLocation.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/HttpElementLocation.Known} "HTTP_IN_UNSPECIFIED"
   "HTTP_IN_QUERY" "HTTP_IN_HEADER" "HTTP_IN_PATH" "HTTP_IN_BODY"
   "HTTP_IN_COOKIE" "HTTP_ELEMENT_LOCATION_UNSPECIFIED"])

(defn ^HttpElementLocation from-edn
  [arg]
  (global/strict! :gcp.genai.types/HttpElementLocation arg :from-edn)
  (HttpElementLocation. arg))

(defn to-edn
  [^HttpElementLocation arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/HttpElementLocation res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc
      "The location of the API key. This enum is not supported in Gemini API.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/HttpElementLocation} "HTTP_IN_UNSPECIFIED"
   "HTTP_IN_QUERY" "HTTP_IN_HEADER" "HTTP_IN_PATH" "HTTP_IN_BODY"
   "HTTP_IN_COOKIE" "HTTP_ELEMENT_LOCATION_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.HttpElementLocation"
                          {:gcp.genai.types/HttpElementLocation schema,
                           :gcp.genai.types/HttpElementLocation.Known
                             Known-schema})