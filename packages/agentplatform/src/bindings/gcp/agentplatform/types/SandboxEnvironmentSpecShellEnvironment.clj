;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.SandboxEnvironmentSpecShellEnvironment
  {:doc "The shell environment."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.SandboxEnvironmentSpecShellEnvironment"
   :gcp.dev/certification
     {:base-seed 1798888672206
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888672206 :standard 1798888672207 :stress 1798888672208}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:52.209066758Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            SandboxEnvironmentSpecShellEnvironment
            SandboxEnvironmentSpecShellEnvironment$Builder]))

(declare from-edn to-edn)

(defn ^SandboxEnvironmentSpecShellEnvironment from-edn
  [arg]
  (global/strict!
    :gcp.agentplatform.types/SandboxEnvironmentSpecShellEnvironment
    arg
    :from-edn)
  (let [builder (SandboxEnvironmentSpecShellEnvironment/builder)]
    (.build builder)))

(defn to-edn
  [^SandboxEnvironmentSpecShellEnvironment arg]
  (when arg
    (let [res (cond-> {})]
      (global/strict!
        :gcp.agentplatform.types/SandboxEnvironmentSpecShellEnvironment
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "The shell environment.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/SandboxEnvironmentSpecShellEnvironment}])

(global/include-registry!
  "gcp.agentplatform.types.SandboxEnvironmentSpecShellEnvironment"
  {:gcp.agentplatform.types/SandboxEnvironmentSpecShellEnvironment schema})