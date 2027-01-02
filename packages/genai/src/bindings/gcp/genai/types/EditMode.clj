;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EditMode
  {:doc "Enum representing the editing mode."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.EditMode"
   :gcp.dev/certification
     {:base-seed 1798842864931
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842864931 :standard 1798842864932 :stress 1798842864933}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:24.933730395Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types EditMode EditMode$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for EditMode.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/EditMode.Known} "EDIT_MODE_DEFAULT"
   "EDIT_MODE_INPAINT_REMOVAL" "EDIT_MODE_INPAINT_INSERTION"
   "EDIT_MODE_OUTPAINT" "EDIT_MODE_CONTROLLED_EDITING" "EDIT_MODE_STYLE"
   "EDIT_MODE_BGSWAP" "EDIT_MODE_PRODUCT_IMAGE" "EDIT_MODE_UNSPECIFIED"])

(defn ^EditMode from-edn
  [arg]
  (global/strict! :gcp.genai.types/EditMode arg :from-edn)
  (EditMode. arg))

(defn to-edn
  [^EditMode arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/EditMode res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "Enum representing the editing mode.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/EditMode} "EDIT_MODE_DEFAULT"
   "EDIT_MODE_INPAINT_REMOVAL" "EDIT_MODE_INPAINT_INSERTION"
   "EDIT_MODE_OUTPAINT" "EDIT_MODE_CONTROLLED_EDITING" "EDIT_MODE_STYLE"
   "EDIT_MODE_BGSWAP" "EDIT_MODE_PRODUCT_IMAGE" "EDIT_MODE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.EditMode"
                          {:gcp.genai.types/EditMode schema,
                           :gcp.genai.types/EditMode.Known Known-schema})