;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.C2paResultManifestCreationType
  {:doc
     "IPTC Digital Source Type creation classification recorded in the C2PA manifest."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.C2paResultManifestCreationType"
   :gcp.dev/certification
     {:base-seed 1798888671519
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888671519 :standard 1798888671520 :stress 1798888671521}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:51.521807242Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types C2paResultManifestCreationType
            C2paResultManifestCreationType$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc
      "Enum representing the known values for C2paResultManifestCreationType.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.agentplatform.types/C2paResultManifestCreationType.Known}
   "CREATION_TYPE_UNSPECIFIED" "MEDIA_OF_UNKNOWN_PROVENANCE" "BLANK_FILE"
   "REAL_LIFE_CAPTURE" "REAL_LIFE_CAPTURE_WITH_IN_LINE_NON_GENAI_ENHANCEMENTS"
   "REAL_LIFE_STITCHED_CAPTURE" "PARTLY_GENAI_CREATION" "FULLY_GENAI_CREATION"
   "NON_GENAI_DIGITAL_CREATION" "COMPOSITION_WHICH_MAY_CONTAIN_GENAI_CONTENT"
   "DIGITAL_ART_WHICH_MAY_CONTAIN_GENAI_CONTENT"
   "SCREEN_CAPTURE_WHICH_MAY_CONTAIN_GENAI_CONTENT"
   "C2PA_RESULT_MANIFEST_CREATION_TYPE_UNSPECIFIED"])

(defn ^C2paResultManifestCreationType from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/C2paResultManifestCreationType
                  arg
                  :from-edn)
  (C2paResultManifestCreationType. arg))

(defn to-edn
  [^C2paResultManifestCreationType arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.agentplatform.types/C2paResultManifestCreationType
                      res
                      :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc
      "IPTC Digital Source Type creation classification recorded in the C2PA manifest.",
    :gcp/category :string-enum,
    :gcp/key :gcp.agentplatform.types/C2paResultManifestCreationType}
   "CREATION_TYPE_UNSPECIFIED" "MEDIA_OF_UNKNOWN_PROVENANCE" "BLANK_FILE"
   "REAL_LIFE_CAPTURE" "REAL_LIFE_CAPTURE_WITH_IN_LINE_NON_GENAI_ENHANCEMENTS"
   "REAL_LIFE_STITCHED_CAPTURE" "PARTLY_GENAI_CREATION" "FULLY_GENAI_CREATION"
   "NON_GENAI_DIGITAL_CREATION" "COMPOSITION_WHICH_MAY_CONTAIN_GENAI_CONTENT"
   "DIGITAL_ART_WHICH_MAY_CONTAIN_GENAI_CONTENT"
   "SCREEN_CAPTURE_WHICH_MAY_CONTAIN_GENAI_CONTENT"
   "C2PA_RESULT_MANIFEST_CREATION_TYPE_UNSPECIFIED"])

(global/include-registry!
  "gcp.agentplatform.types.C2paResultManifestCreationType"
  {:gcp.agentplatform.types/C2paResultManifestCreationType schema,
   :gcp.agentplatform.types/C2paResultManifestCreationType.Known Known-schema})