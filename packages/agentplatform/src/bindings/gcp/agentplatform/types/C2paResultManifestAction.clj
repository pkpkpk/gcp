;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.C2paResultManifestAction
  {:doc "C2PA edit action recorded in the manifest history."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.C2paResultManifestAction"
   :gcp.dev/certification
     {:base-seed 1798888671495
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888671495 :standard 1798888671496 :stress 1798888671497}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:51.497787301Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types C2paResultManifestAction
            C2paResultManifestAction$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for C2paResultManifestAction.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.agentplatform.types/C2paResultManifestAction.Known}
   "ACTION_UNSPECIFIED" "ADJUSTED_COLOR_USING_GENAI_TOOLS"
   "ADJUSTED_COLOR_USING_NON_GENAI_TOOLS"
   "ADJUSTED_COLOR_USING_TOOLS_POSSIBLY_POWERED_BY_GENAI" "CHANGED_ORIENTATION"
   "CROPPED_USING_GENAI_TOOLS" "CROPPED_USING_NON_GENAI_TOOLS"
   "CROPPED_USING_TOOLS_POSSIBLY_POWERED_BY_GENAI"
   "DELETED_CONTENT_USING_GENAI_TOOLS" "DELETED_CONTENT_USING_NON_GENAI_TOOLS"
   "DELETED_CONTENT_USING_TOOLS_POSSIBLY_POWERED_BY_GENAI"
   "EDITED_USING_GENAI_TOOLS" "EDITED_USING_NON_GENAI_TOOLS"
   "EDITED_USING_TOOLS_POSSIBLY_POWERED_BY_GENAI" "EDITED_METADATA"
   "ENHANCED_WITHOUT_CHANGING_CONTENT" "STYLIZED_USING_GENAI_FILTERS"
   "STYLIZED_USING_NON_GENAI_FILTERS"
   "STYLIZED_USING_FILTERS_POSSIBLY_POWERED_BY_GENAI"
   "REMOVED_SENSITIVE_METADATA" "C2PA_RESULT_MANIFEST_ACTION_UNSPECIFIED"])

(defn ^C2paResultManifestAction from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/C2paResultManifestAction
                  arg
                  :from-edn)
  (C2paResultManifestAction. arg))

(defn to-edn
  [^C2paResultManifestAction arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.agentplatform.types/C2paResultManifestAction
                      res
                      :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "C2PA edit action recorded in the manifest history.",
    :gcp/category :string-enum,
    :gcp/key :gcp.agentplatform.types/C2paResultManifestAction}
   "ACTION_UNSPECIFIED" "ADJUSTED_COLOR_USING_GENAI_TOOLS"
   "ADJUSTED_COLOR_USING_NON_GENAI_TOOLS"
   "ADJUSTED_COLOR_USING_TOOLS_POSSIBLY_POWERED_BY_GENAI" "CHANGED_ORIENTATION"
   "CROPPED_USING_GENAI_TOOLS" "CROPPED_USING_NON_GENAI_TOOLS"
   "CROPPED_USING_TOOLS_POSSIBLY_POWERED_BY_GENAI"
   "DELETED_CONTENT_USING_GENAI_TOOLS" "DELETED_CONTENT_USING_NON_GENAI_TOOLS"
   "DELETED_CONTENT_USING_TOOLS_POSSIBLY_POWERED_BY_GENAI"
   "EDITED_USING_GENAI_TOOLS" "EDITED_USING_NON_GENAI_TOOLS"
   "EDITED_USING_TOOLS_POSSIBLY_POWERED_BY_GENAI" "EDITED_METADATA"
   "ENHANCED_WITHOUT_CHANGING_CONTENT" "STYLIZED_USING_GENAI_FILTERS"
   "STYLIZED_USING_NON_GENAI_FILTERS"
   "STYLIZED_USING_FILTERS_POSSIBLY_POWERED_BY_GENAI"
   "REMOVED_SENSITIVE_METADATA" "C2PA_RESULT_MANIFEST_ACTION_UNSPECIFIED"])

(global/include-registry!
  "gcp.agentplatform.types.C2paResultManifestAction"
  {:gcp.agentplatform.types/C2paResultManifestAction schema,
   :gcp.agentplatform.types/C2paResultManifestAction.Known Known-schema})