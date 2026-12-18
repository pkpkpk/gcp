;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ModelArmorConfig
  {:doc
     "Configuration for Model Armor. Model Armor is a Google Cloud service that provides safety and\nsecurity filtering for prompts and responses. It helps protect your AI applications from risks\nsuch as harmful content, sensitive data leakage, and prompt injection attacks. This data type is\nnot supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.ModelArmorConfig"
   :gcp.dev/certification
     {:base-seed 1797599844702
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599844702 :standard 1797599844703 :stress 1797599844704}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:17:25.523239205Z"}}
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
  {:post [(global/strict! :gcp.genai.types/ModelArmorConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.promptTemplateName arg))
        (assoc :promptTemplateName
          (when (.isPresent (.promptTemplateName arg))
            (.get (.promptTemplateName arg))))
      (.isPresent (.responseTemplateName arg))
        (assoc :responseTemplateName
          (when (.isPresent (.responseTemplateName arg))
            (.get (.responseTemplateName arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration for Model Armor. Model Armor is a Google Cloud service that provides safety and\nsecurity filtering for prompts and responses. It helps protect your AI applications from risks\nsuch as harmful content, sensitive data leakage, and prompt injection attacks. This data type is\nnot supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ModelArmorConfig}
   [:promptTemplateName
    {:optional true,
     :getter-doc
       "Optional. The resource name of the Model Armor template to use for prompt screening. A Model\nArmor template is a set of customized filters and thresholds that define how Model Armor\nscreens content. If specified, Model Armor will use this template to check the user's prompt\nfor safety and security risks before it is sent to the model. The name must be in the format\n`projects/{project}/locations/{location}/templates/{template}`.",
     :setter-doc
       "Setter for promptTemplateName.\n\n<p>promptTemplateName: Optional. The resource name of the Model Armor template to use for\nprompt screening. A Model Armor template is a set of customized filters and thresholds that\ndefine how Model Armor screens content. If specified, Model Armor will use this template to\ncheck the user's prompt for safety and security risks before it is sent to the model. The\nname must be in the format `projects/{project}/locations/{location}/templates/{template}`."}
    [:string {:min 1, :gen/max 1}]]
   [:responseTemplateName
    {:optional true,
     :getter-doc
       "Optional. The resource name of the Model Armor template to use for response screening. A Model\nArmor template is a set of customized filters and thresholds that define how Model Armor\nscreens content. If specified, Model Armor will use this template to check the model's response\nfor safety and security risks before it is returned to the user. The name must be in the format\n`projects/{project}/locations/{location}/templates/{template}`.",
     :setter-doc
       "Setter for responseTemplateName.\n\n<p>responseTemplateName: Optional. The resource name of the Model Armor template to use for\nresponse screening. A Model Armor template is a set of customized filters and thresholds that\ndefine how Model Armor screens content. If specified, Model Armor will use this template to\ncheck the model's response for safety and security risks before it is returned to the user.\nThe name must be in the format\n`projects/{project}/locations/{location}/templates/{template}`."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.ModelArmorConfig"
                          {:gcp.genai.types/ModelArmorConfig schema})