;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.ExecuteSandboxEnvironmentResponse
  {:doc "The response for executing a sandbox environment."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.ExecuteSandboxEnvironmentResponse"
   :gcp.dev/certification
     {:base-seed 1798888672423
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888672423 :standard 1798888672424 :stress 1798888672425}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:52.456472945Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.agentplatform.types.Chunk :as Chunk]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            ExecuteSandboxEnvironmentResponse
            ExecuteSandboxEnvironmentResponse$Builder]))

(declare from-edn to-edn)

(defn ^ExecuteSandboxEnvironmentResponse from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/ExecuteSandboxEnvironmentResponse
                  arg
                  :from-edn)
  (let [builder (ExecuteSandboxEnvironmentResponse/builder)]
    (when (seq (get arg :outputs))
      (.outputs builder (mapv Chunk/from-edn (get arg :outputs))))
    (.build builder)))

(defn to-edn
  [^ExecuteSandboxEnvironmentResponse arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.outputs arg)) (assoc :outputs
                                              (when (.isPresent (.outputs arg))
                                                (mapv Chunk/to-edn
                                                  (.get (.outputs arg))))))]
      (global/strict! :gcp.agentplatform.types/ExecuteSandboxEnvironmentResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "The response for executing a sandbox environment.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/ExecuteSandboxEnvironmentResponse}
   [:outputs
    {:optional true,
     :doc
       "Setter for outputs.\n\noutputs: The outputs from the sandbox environment."}
    [:sequential {:min 1, :gen/max 2} :gcp.agentplatform.types/Chunk]]])

(global/include-registry!
  "gcp.agentplatform.types.ExecuteSandboxEnvironmentResponse"
  {:gcp.agentplatform.types/ExecuteSandboxEnvironmentResponse schema})