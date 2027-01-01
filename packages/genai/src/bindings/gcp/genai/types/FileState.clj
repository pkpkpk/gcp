;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FileState
  {:doc "State for the lifecycle of a File."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.FileState"
   :gcp.dev/certification
     {:base-seed 1798637229340
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637229340 :standard 1798637229341 :stress 1798637229342}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:09.343160213Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/FileState res :to-edn)
      res)))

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