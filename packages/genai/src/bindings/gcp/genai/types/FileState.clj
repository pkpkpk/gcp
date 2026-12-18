;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FileState
  {:doc "State for the lifecycle of a File."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.FileState"
   :gcp.dev/certification
     {:base-seed 1797534502245
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534502245 :standard 1797534502246 :stress 1797534502247}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:08:23.130729379Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types FileState FileState$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for FileState.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/FileState.Known} "STATE_UNSPECIFIED" "PROCESSING"
   "ACTIVE" "FAILED" "FILE_STATE_UNSPECIFIED"])

(defn ^FileState from-edn
  [arg]
  (global/strict! :gcp.genai.types/FileState arg :from-edn)
  (FileState. arg))

(defn to-edn
  [^FileState arg]
  {:post [(global/strict! :gcp.genai.types/FileState % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "State for the lifecycle of a File.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/FileState} "STATE_UNSPECIFIED" "PROCESSING"
   "ACTIVE" "FAILED" "FILE_STATE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.FileState"
                          {:gcp.genai.types/FileState schema,
                           :gcp.genai.types/FileState.Known Known-schema})