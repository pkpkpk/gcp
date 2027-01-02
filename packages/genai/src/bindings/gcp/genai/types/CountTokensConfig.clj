;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CountTokensConfig
  {:doc "Config for the count_tokens method."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CountTokensConfig"
   :gcp.dev/certification
     {:base-seed 1798842867633
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842867633 :standard 1798842867634 :stress 1798842867635}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:28.080063272Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.generationConfig arg))
                  (assoc :generationConfig
                    (when (.isPresent (.generationConfig arg))
                      (GenerationConfig/to-edn (.get (.generationConfig arg)))))
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg)))))
                (.isPresent (.systemInstruction arg))
                  (assoc :systemInstruction
                    (when (.isPresent (.systemInstruction arg))
                      (Content/to-edn (.get (.systemInstruction arg)))))
                (.isPresent (.tools arg)) (assoc :tools
                                            (when (.isPresent (.tools arg))
                                              (mapv Tool/to-edn
                                                (.get (.tools arg))))))]
      (global/strict! :gcp.genai.types/CountTokensConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for the count_tokens method.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CountTokensConfig}
   [:generationConfig
    {:optional true,
     :doc
       "Setter for generationConfig.\n\ngenerationConfig: Configuration that the model uses to generate the response. Not\nsupported by the Gemini Developer API."}
    :gcp.genai.types/GenerationConfig]
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:systemInstruction
    {:optional true,
     :doc
       "Setter for systemInstruction.\n\nsystemInstruction: Instructions for the model to steer it toward better performance."}
    :gcp.genai.types/Content]
   [:tools
    {:optional true,
     :doc
       "Setter for tools.\n\ntools: Code that enables the system to interact with external systems to perform an action\noutside of the knowledge and scope of the model."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Tool]]])

(global/include-registry! "gcp.genai.types.CountTokensConfig"
                          {:gcp.genai.types/CountTokensConfig schema})