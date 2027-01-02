;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SafetySetting
  {:doc
     "A safety setting that affects the safety-blocking behavior. A SafetySetting consists of a harm\ncategory and a threshold for that category."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.SafetySetting"
   :gcp.dev/certification
     {:base-seed 1798842845325
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842845325 :standard 1798842845326 :stress 1798842845327}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:05.331181932Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.HarmBlockMethod :as HarmBlockMethod]
            [gcp.genai.types.HarmBlockThreshold :as HarmBlockThreshold]
            [gcp.genai.types.HarmCategory :as HarmCategory]
            [gcp.global :as global])
  (:import [com.google.genai.types SafetySetting SafetySetting$Builder]))

(declare from-edn to-edn)

(defn ^SafetySetting from-edn
  [arg]
  (global/strict! :gcp.genai.types/SafetySetting arg :from-edn)
  (let [builder (SafetySetting/builder)]
    (when (some? (get arg :category))
      (.category builder (HarmCategory/from-edn (get arg :category))))
    (when (some? (get arg :method))
      (.method builder (HarmBlockMethod/from-edn (get arg :method))))
    (when (some? (get arg :threshold))
      (.threshold builder (HarmBlockThreshold/from-edn (get arg :threshold))))
    (.build builder)))

(defn to-edn
  [^SafetySetting arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.category arg))
                  (assoc :category
                    (when (.isPresent (.category arg))
                      (HarmCategory/to-edn (.get (.category arg)))))
                (.isPresent (.method arg)) (assoc :method
                                             (when (.isPresent (.method arg))
                                               (HarmBlockMethod/to-edn
                                                 (.get (.method arg)))))
                (.isPresent (.threshold arg))
                  (assoc :threshold
                    (when (.isPresent (.threshold arg))
                      (HarmBlockThreshold/to-edn (.get (.threshold arg))))))]
      (global/strict! :gcp.genai.types/SafetySetting res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A safety setting that affects the safety-blocking behavior. A SafetySetting consists of a harm\ncategory and a threshold for that category.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SafetySetting}
   [:category
    {:optional true,
     :doc
       "Setter for category.\n\ncategory: Required. The harm category to be blocked."}
    :gcp.genai.types/HarmCategory]
   [:method
    {:optional true,
     :doc
       "Setter for method.\n\nmethod: Optional. The method for blocking content. If not specified, the default behavior\nis to use the probability score. This field is not supported in Gemini API."}
    :gcp.genai.types/HarmBlockMethod]
   [:threshold
    {:optional true,
     :doc
       "Setter for threshold.\n\nthreshold: Required. The threshold for blocking content. If the harm probability exceeds\nthis threshold, the content will be blocked."}
    :gcp.genai.types/HarmBlockThreshold]])

(global/include-registry! "gcp.genai.types.SafetySetting"
                          {:gcp.genai.types/SafetySetting schema})