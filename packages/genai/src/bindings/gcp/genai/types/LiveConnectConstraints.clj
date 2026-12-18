;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveConnectConstraints
  {:doc "Config for LiveConnectConstraints for Auth Token creation."
   :file-git-sha "8d80f7ec6f68c08327661b5ee3635c26f5d87754"
   :fqcn "com.google.genai.types.LiveConnectConstraints"
   :gcp.dev/certification
     {:base-seed 1797600124181
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600124181 :standard 1797600124182 :stress 1797600124183}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:22:05.976306231Z"}}
  (:require [gcp.genai.types.LiveConnectConfig :as LiveConnectConfig]
            [gcp.global :as global])
  (:import [com.google.genai.types LiveConnectConstraints
            LiveConnectConstraints$Builder]))

(declare from-edn to-edn)

(defn ^LiveConnectConstraints from-edn
  [arg]
  (global/strict! :gcp.genai.types/LiveConnectConstraints arg :from-edn)
  (let [builder (LiveConnectConstraints/builder)]
    (when (some? (get arg :config))
      (.config builder (LiveConnectConfig/from-edn (get arg :config))))
    (when (some? (get arg :model)) (.model builder (get arg :model)))
    (.build builder)))

(defn to-edn
  [^LiveConnectConstraints arg]
  {:post [(global/strict! :gcp.genai.types/LiveConnectConstraints % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.config arg)) (assoc :config
                                   (when (.isPresent (.config arg))
                                     (LiveConnectConfig/to-edn (.get (.config
                                                                       arg)))))
      (.isPresent (.model arg))
        (assoc :model (when (.isPresent (.model arg)) (.get (.model arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Config for LiveConnectConstraints for Auth Token creation.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LiveConnectConstraints}
   [:config
    {:optional true,
     :getter-doc
       "Configuration specific to Live API connections created using this token.",
     :setter-doc
       "Setter for config.\n\n<p>config: Configuration specific to Live API connections created using this token."}
    :gcp.genai.types/LiveConnectConfig]
   [:model
    {:optional true,
     :getter-doc
       "ID of the model to configure in the ephemeral token for Live API. For a list of models, see\n`Gemini models &lt;https://aistudio.google.com/docs/models&gt;`.",
     :setter-doc
       "Setter for model.\n\n<p>model: ID of the model to configure in the ephemeral token for Live API. For a list of\nmodels, see `Gemini models &lt;https://aistudio.google.com/docs/models&gt;`."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.LiveConnectConstraints"
                          {:gcp.genai.types/LiveConnectConstraints schema})