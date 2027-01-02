;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ModelArmorConfig
  {:doc
     "Configuration for Model Armor. Model Armor is a Google Cloud service that provides safety and\nsecurity filtering for prompts and responses. It helps protect your AI applications from risks\nsuch as harmful content, sensitive data leakage, and prompt injection attacks. This data type is\nnot supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.ModelArmorConfig"
   :gcp.dev/certification
     {:base-seed 1798842845076
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842845076 :standard 1798842845077 :stress 1798842845078}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:05.080784692Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ModelArmorConfig ModelArmorConfig$Builder]))

(declare from-edn to-edn)

(defn ^ModelArmorConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/ModelArmorConfig arg :from-edn)
  (let [builder (ModelArmorConfig/builder)]
    (when (some? (get arg :promptTemplateName))
      (.promptTemplateName builder (get arg :promptTemplateName)))
    (when (some? (get arg :responseTemplateName))
      (.responseTemplateName builder (get arg :responseTemplateName)))
    (.build builder)))

(defn to-edn
  [^ModelArmorConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.promptTemplateName arg))
                  (assoc :promptTemplateName
                    (when (.isPresent (.promptTemplateName arg))
                      (.get (.promptTemplateName arg))))
                (.isPresent (.responseTemplateName arg))
                  (assoc :responseTemplateName
                    (when (.isPresent (.responseTemplateName arg))
                      (.get (.responseTemplateName arg)))))]
      (global/strict! :gcp.genai.types/ModelArmorConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration for Model Armor. Model Armor is a Google Cloud service that provides safety and\nsecurity filtering for prompts and responses. It helps protect your AI applications from risks\nsuch as harmful content, sensitive data leakage, and prompt injection attacks. This data type is\nnot supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ModelArmorConfig}
   [:promptTemplateName
    {:optional true,
     :doc
       "Setter for promptTemplateName.\n\npromptTemplateName: Optional. The resource name of the Model Armor template to use for\nprompt screening. A Model Armor template is a set of customized filters and thresholds that\ndefine how Model Armor screens content. If specified, Model Armor will use this template to\ncheck the user's prompt for safety and security risks before it is sent to the model. The\nname must be in the format `projects/{project}/locations/{location}/templates/{template}`."}
    [:string {:min 1, :gen/max 1}]]
   [:responseTemplateName
    {:optional true,
     :doc
       "Setter for responseTemplateName.\n\nresponseTemplateName: Optional. The resource name of the Model Armor template to use for\nresponse screening. A Model Armor template is a set of customized filters and thresholds that\ndefine how Model Armor screens content. If specified, Model Armor will use this template to\ncheck the model's response for safety and security risks before it is returned to the user.\nThe name must be in the format\n`projects/{project}/locations/{location}/templates/{template}`."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.ModelArmorConfig"
                          {:gcp.genai.types/ModelArmorConfig schema})