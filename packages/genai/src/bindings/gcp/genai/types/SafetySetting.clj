;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SafetySetting
  {:doc
     "A safety setting that affects the safety-blocking behavior. A SafetySetting consists of a harm\ncategory and a threshold for that category."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.SafetySetting"
   :gcp.dev/certification
     {:base-seed 1797599859189
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599859189 :standard 1797599859190 :stress 1797599859191}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:17:40.040707185Z"}}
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
  {:post [(global/strict! :gcp.genai.types/SafetySetting % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.category arg)) (assoc :category
                                     (when (.isPresent (.category arg))
                                       (HarmCategory/to-edn (.get (.category
                                                                    arg)))))
      (.isPresent (.method arg)) (assoc :method
                                   (when (.isPresent (.method arg))
                                     (HarmBlockMethod/to-edn (.get (.method
                                                                     arg)))))
      (.isPresent (.threshold arg)) (assoc :threshold
                                      (when (.isPresent (.threshold arg))
                                        (HarmBlockThreshold/to-edn
                                          (.get (.threshold arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "A safety setting that affects the safety-blocking behavior. A SafetySetting consists of a harm\ncategory and a threshold for that category.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SafetySetting}
   [:category
    {:optional true,
     :getter-doc "Required. The harm category to be blocked.",
     :setter-doc
       "Setter for category.\n\n<p>category: Required. The harm category to be blocked."}
    :gcp.genai.types/HarmCategory]
   [:method
    {:optional true,
     :getter-doc
       "Optional. The method for blocking content. If not specified, the default behavior is to use the\nprobability score. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for method.\n\n<p>method: Optional. The method for blocking content. If not specified, the default behavior\nis to use the probability score. This field is not supported in Gemini API."}
    :gcp.genai.types/HarmBlockMethod]
   [:threshold
    {:optional true,
     :getter-doc
       "Required. The threshold for blocking content. If the harm probability exceeds this threshold,\nthe content will be blocked.",
     :setter-doc
       "Setter for threshold.\n\n<p>threshold: Required. The threshold for blocking content. If the harm probability exceeds\nthis threshold, the content will be blocked."}
    :gcp.genai.types/HarmBlockThreshold]])

(global/include-registry! "gcp.genai.types.SafetySetting"
                          {:gcp.genai.types/SafetySetting schema})