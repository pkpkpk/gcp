;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FileSource
  {:doc "Source of the File."
   :file-git-sha "10bfaecf4b100f16f2e7252b568aef346d9329de"
   :fqcn "com.google.genai.types.FileSource"
   :gcp.dev/certification
     {:base-seed 1798842849415
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842849415 :standard 1798842849416 :stress 1798842849417}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:09.417578342Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types FileSource FileSource$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for FileSource.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/FileSource.Known} "SOURCE_UNSPECIFIED" "UPLOADED"
   "GENERATED" "REGISTERED" "FILE_SOURCE_UNSPECIFIED"])

(defn ^FileSource from-edn
  [arg]
  (global/strict! :gcp.genai.types/FileSource arg :from-edn)
  (FileSource. arg))

(defn to-edn
  [^FileSource arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/FileSource res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "Source of the File.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/FileSource} "SOURCE_UNSPECIFIED" "UPLOADED"
   "GENERATED" "REGISTERED" "FILE_SOURCE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.FileSource"
                          {:gcp.genai.types/FileSource schema,
                           :gcp.genai.types/FileSource.Known Known-schema})