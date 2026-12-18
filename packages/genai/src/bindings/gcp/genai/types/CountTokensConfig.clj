;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CountTokensConfig
  {:doc "Config for the count_tokens method."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CountTokensConfig"
   :gcp.dev/certification
     {:base-seed 1797600258464
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600258464 :standard 1797600258465 :stress 1797600258466}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:24:20.470952547Z"}}
  (:require [gcp.genai.types.Content :as Content]
            [gcp.genai.types.GenerationConfig :as GenerationConfig]
            [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.genai.types.Tool :as Tool]
            [gcp.global :as global])
  (:import [com.google.genai.types CountTokensConfig
            CountTokensConfig$Builder]))

(declare from-edn to-edn)

(defn ^CountTokensConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/CountTokensConfig arg :from-edn)
  (let [builder (CountTokensConfig/builder)]
    (when (some? (get arg :generationConfig))
      (.generationConfig builder
                         (GenerationConfig/from-edn (get arg
                                                         :generationConfig))))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :systemInstruction))
      (.systemInstruction builder
                          (Content/from-edn (get arg :systemInstruction))))
    (when (seq (get arg :tools))
      (.tools builder (mapv Tool/from-edn (get arg :tools))))
    (.build builder)))

(defn to-edn
  [^CountTokensConfig arg]
  {:post [(global/strict! :gcp.genai.types/CountTokensConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.generationConfig arg))
        (assoc :generationConfig
          (when (.isPresent (.generationConfig arg))
            (GenerationConfig/to-edn (.get (.generationConfig arg)))))
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg)))))
      (.isPresent (.systemInstruction arg))
        (assoc :systemInstruction
          (when (.isPresent (.systemInstruction arg))
            (Content/to-edn (.get (.systemInstruction arg)))))
      (.isPresent (.tools arg)) (assoc :tools
                                  (when (.isPresent (.tools arg))
                                    (mapv Tool/to-edn (.get (.tools arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Config for the count_tokens method.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CountTokensConfig}
   [:generationConfig
    {:optional true,
     :getter-doc
       "Configuration that the model uses to generate the response. Not supported by the Gemini\nDeveloper API.",
     :setter-doc
       "Setter for generationConfig.\n\n<p>generationConfig: Configuration that the model uses to generate the response. Not\nsupported by the Gemini Developer API."}
    :gcp.genai.types/GenerationConfig]
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:systemInstruction
    {:optional true,
     :getter-doc
       "Instructions for the model to steer it toward better performance.",
     :setter-doc
       "Setter for systemInstruction.\n\n<p>systemInstruction: Instructions for the model to steer it toward better performance."}
    :gcp.genai.types/Content]
   [:tools
    {:optional true,
     :getter-doc
       "Code that enables the system to interact with external systems to perform an action outside of\nthe knowledge and scope of the model.",
     :setter-doc
       "Setter for tools.\n\n<p>tools: Code that enables the system to interact with external systems to perform an action\noutside of the knowledge and scope of the model."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Tool]]])

(global/include-registry! "gcp.genai.types.CountTokensConfig"
                          {:gcp.genai.types/CountTokensConfig schema})