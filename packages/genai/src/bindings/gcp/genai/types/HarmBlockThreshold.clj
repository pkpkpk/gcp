;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HarmBlockThreshold
  {:doc
     "The threshold for blocking content. If the harm probability exceeds this threshold, the content\nwill be blocked."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.HarmBlockThreshold"
   :gcp.dev/certification
     {:base-seed 1798842845252
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842845252 :standard 1798842845253 :stress 1798842845254}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:05.254996297Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types HarmBlockThreshold
            HarmBlockThreshold$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for HarmBlockThreshold.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/HarmBlockThreshold.Known}
   "HARM_BLOCK_THRESHOLD_UNSPECIFIED" "BLOCK_LOW_AND_ABOVE"
   "BLOCK_MEDIUM_AND_ABOVE" "BLOCK_ONLY_HIGH" "BLOCK_NONE" "OFF"])

(defn ^HarmBlockThreshold from-edn
  [arg]
  (global/strict! :gcp.genai.types/HarmBlockThreshold arg :from-edn)
  (HarmBlockThreshold. arg))

(defn to-edn
  [^HarmBlockThreshold arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/HarmBlockThreshold res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc
      "The threshold for blocking content. If the harm probability exceeds this threshold, the content\nwill be blocked.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/HarmBlockThreshold}
   "HARM_BLOCK_THRESHOLD_UNSPECIFIED" "BLOCK_LOW_AND_ABOVE"
   "BLOCK_MEDIUM_AND_ABOVE" "BLOCK_ONLY_HIGH" "BLOCK_NONE" "OFF"])

(global/include-registry! "gcp.genai.types.HarmBlockThreshold"
                          {:gcp.genai.types/HarmBlockThreshold schema,
                           :gcp.genai.types/HarmBlockThreshold.Known
                             Known-schema})