;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.SandboxEnvironmentSpecComputerUseEnvironment
  {:doc "The computer use environment with customized settings."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.SandboxEnvironmentSpecComputerUseEnvironment"
   :gcp.dev/certification
     {:base-seed 1798888671321
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888671321 :standard 1798888671322 :stress 1798888671323}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:51.324327367Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            SandboxEnvironmentSpecComputerUseEnvironment
            SandboxEnvironmentSpecComputerUseEnvironment$Builder]))

(declare from-edn to-edn)

(defn ^SandboxEnvironmentSpecComputerUseEnvironment from-edn
  [arg]
  (global/strict!
    :gcp.agentplatform.types/SandboxEnvironmentSpecComputerUseEnvironment
    arg
    :from-edn)
  (let [builder (SandboxEnvironmentSpecComputerUseEnvironment/builder)]
    (.build builder)))

(defn to-edn
  [^SandboxEnvironmentSpecComputerUseEnvironment arg]
  (when arg
    (let [res (cond-> {})]
      (global/strict!
        :gcp.agentplatform.types/SandboxEnvironmentSpecComputerUseEnvironment
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "The computer use environment with customized settings.",
    :gcp/category :accessor-with-builder,
    :gcp/key
      :gcp.agentplatform.types/SandboxEnvironmentSpecComputerUseEnvironment}])

(global/include-registry!
  "gcp.agentplatform.types.SandboxEnvironmentSpecComputerUseEnvironment"
  {:gcp.agentplatform.types/SandboxEnvironmentSpecComputerUseEnvironment
     schema})