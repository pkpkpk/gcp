;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GetModelConfig
  {:doc "Optional parameters for models.get method."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GetModelConfig"
   :gcp.dev/certification
     {:base-seed 1798406394625
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406394625 :standard 1798406394626 :stress 1798406394627}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:19:56.996567548Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types GetModelConfig GetModelConfig$Builder]))

(declare from-edn to-edn)

(defn ^GetModelConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/GetModelConfig arg :from-edn)
  (let [builder (GetModelConfig/builder)]
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^GetModelConfig arg]
  {:post [(global/strict! :gcp.genai.types/GetModelConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Optional parameters for models.get method.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GetModelConfig}
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.GetModelConfig"
                          {:gcp.genai.types/GetModelConfig schema})