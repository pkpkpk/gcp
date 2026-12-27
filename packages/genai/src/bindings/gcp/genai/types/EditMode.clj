;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EditMode
  {:doc "Enum representing the editing mode."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.EditMode"
   :gcp.dev/certification
     {:base-seed 1798406439993
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406439993 :standard 1798406439994 :stress 1798406439995}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:20:42.314138450Z"}}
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
  {:post [(global/strict! :gcp.genai.types/EditMode % :to-edn)]}
  (when arg (.toString arg)))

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