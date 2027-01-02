;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.C2paResultOutcome
  {:doc "Outcome of C2PA Content Credentials verification."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.C2paResultOutcome"
   :gcp.dev/certification
     {:base-seed 1798888671707
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888671707 :standard 1798888671708 :stress 1798888671709}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:51.709709635Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types C2paResultOutcome
            C2paResultOutcome$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for C2paResultOutcome.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.agentplatform.types/C2paResultOutcome.Known}
   "OUTCOME_UNSPECIFIED" "VALID_MANIFEST" "NOT_DETECTED" "INVALID_MANIFEST"
   "UNSUPPORTED_FORMAT" "C2PA_RESULT_OUTCOME_UNSPECIFIED"])

(defn ^C2paResultOutcome from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/C2paResultOutcome arg :from-edn)
  (C2paResultOutcome. arg))

(defn to-edn
  [^C2paResultOutcome arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.agentplatform.types/C2paResultOutcome res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "Outcome of C2PA Content Credentials verification.",
    :gcp/category :string-enum,
    :gcp/key :gcp.agentplatform.types/C2paResultOutcome} "OUTCOME_UNSPECIFIED"
   "VALID_MANIFEST" "NOT_DETECTED" "INVALID_MANIFEST" "UNSUPPORTED_FORMAT"
   "C2PA_RESULT_OUTCOME_UNSPECIFIED"])

(global/include-registry! "gcp.agentplatform.types.C2paResultOutcome"
                          {:gcp.agentplatform.types/C2paResultOutcome schema,
                           :gcp.agentplatform.types/C2paResultOutcome.Known
                             Known-schema})