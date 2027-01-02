;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.GetSandboxEnvironmentTemplateConfig
  {:doc "Config for getting a Sandbox Template."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.GetSandboxEnvironmentTemplateConfig"
   :gcp.dev/certification
     {:base-seed 1798888671852
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888671852 :standard 1798888671853 :stress 1798888671854}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:51.864004754Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            GetSandboxEnvironmentTemplateConfig
            GetSandboxEnvironmentTemplateConfig$Builder]))

(declare from-edn to-edn)

(defn ^GetSandboxEnvironmentTemplateConfig from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/GetSandboxEnvironmentTemplateConfig
                  arg
                  :from-edn)
  (let [builder (GetSandboxEnvironmentTemplateConfig/builder)]
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^GetSandboxEnvironmentTemplateConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg))))))]
      (global/strict!
        :gcp.agentplatform.types/GetSandboxEnvironmentTemplateConfig
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for getting a Sandbox Template.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/GetSandboxEnvironmentTemplateConfig}
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry!
  "gcp.agentplatform.types.GetSandboxEnvironmentTemplateConfig"
  {:gcp.agentplatform.types/GetSandboxEnvironmentTemplateConfig schema})