;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UpdateModelConfig
  {:doc "Configuration for updating a tuned model."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.UpdateModelConfig"
   :gcp.dev/certification
     {:base-seed 1797534703269
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534703269 :standard 1797534703270 :stress 1797534703271}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:11:44.178893529Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types UpdateModelConfig
            UpdateModelConfig$Builder]))

(declare from-edn to-edn)

(defn ^UpdateModelConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/UpdateModelConfig arg :from-edn)
  (let [builder (UpdateModelConfig/builder)]
    (when (some? (get arg :defaultCheckpointId))
      (.defaultCheckpointId builder (get arg :defaultCheckpointId)))
    (when (some? (get arg :description))
      (.description builder (get arg :description)))
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^UpdateModelConfig arg]
  {:post [(global/strict! :gcp.genai.types/UpdateModelConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.defaultCheckpointId arg))
        (assoc :defaultCheckpointId
          (when (.isPresent (.defaultCheckpointId arg))
            (.get (.defaultCheckpointId arg))))
      (.isPresent (.description arg)) (assoc :description
                                        (when (.isPresent (.description arg))
                                          (.get (.description arg))))
      (.isPresent (.displayName arg)) (assoc :displayName
                                        (when (.isPresent (.displayName arg))
                                          (.get (.displayName arg))))
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for updating a tuned model.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/UpdateModelConfig}
   [:defaultCheckpointId
    {:optional true,
     :getter-doc "",
     :setter-doc "Setter for defaultCheckpointId.\n\n<p>defaultCheckpointId:"}
    [:string {:min 1, :gen/max 1}]]
   [:description
    {:optional true,
     :getter-doc "",
     :setter-doc "Setter for description.\n\n<p>description:"}
    [:string {:min 1, :gen/max 1}]]
   [:displayName
    {:optional true,
     :getter-doc "",
     :setter-doc "Setter for displayName.\n\n<p>displayName:"}
    [:string {:min 1, :gen/max 1}]]
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.UpdateModelConfig"
                          {:gcp.genai.types/UpdateModelConfig schema})