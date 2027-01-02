;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.DeleteSandboxEnvironmentTemplateConfig
  {:doc "Config for deleting a Sandbox Template."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.DeleteSandboxEnvironmentTemplateConfig"
   :gcp.dev/certification
     {:base-seed 1798888673031
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888673031 :standard 1798888673032 :stress 1798888673033}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:53.041693576Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            DeleteSandboxEnvironmentTemplateConfig
            DeleteSandboxEnvironmentTemplateConfig$Builder]))

(declare from-edn to-edn)

(defn ^DeleteSandboxEnvironmentTemplateConfig from-edn
  [arg]
  (global/strict!
    :gcp.agentplatform.types/DeleteSandboxEnvironmentTemplateConfig
    arg
    :from-edn)
  (let [builder (DeleteSandboxEnvironmentTemplateConfig/builder)]
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^DeleteSandboxEnvironmentTemplateConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg))))))]
      (global/strict!
        :gcp.agentplatform.types/DeleteSandboxEnvironmentTemplateConfig
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for deleting a Sandbox Template.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/DeleteSandboxEnvironmentTemplateConfig}
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry!
  "gcp.agentplatform.types.DeleteSandboxEnvironmentTemplateConfig"
  {:gcp.agentplatform.types/DeleteSandboxEnvironmentTemplateConfig schema})