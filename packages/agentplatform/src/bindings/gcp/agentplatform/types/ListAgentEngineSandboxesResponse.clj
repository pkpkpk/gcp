;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.ListAgentEngineSandboxesResponse
  {:doc "Response for listing agent engine sandboxes."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.ListAgentEngineSandboxesResponse"
   :gcp.dev/certification
     {:base-seed 1798888672651
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888672651 :standard 1798888672652 :stress 1798888672653}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:52.688128885Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.agentplatform.types.SandboxEnvironment :as SandboxEnvironment]
            [gcp.genai.types.HttpResponse :as HttpResponse]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            ListAgentEngineSandboxesResponse
            ListAgentEngineSandboxesResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListAgentEngineSandboxesResponse from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/ListAgentEngineSandboxesResponse
                  arg
                  :from-edn)
  (let [builder (ListAgentEngineSandboxesResponse/builder)]
    (when (some? (get arg :nextPageToken))
      (.nextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :sandboxEnvironments))
      (.sandboxEnvironments builder
                            (mapv SandboxEnvironment/from-edn
                              (get arg :sandboxEnvironments))))
    (when (some? (get arg :sdkHttpResponse))
      (.sdkHttpResponse builder
                        (HttpResponse/from-edn (get arg :sdkHttpResponse))))
    (.build builder)))

(defn to-edn
  [^ListAgentEngineSandboxesResponse arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.nextPageToken arg))
                  (assoc :nextPageToken
                    (when (.isPresent (.nextPageToken arg))
                      (.get (.nextPageToken arg))))
                (.isPresent (.sandboxEnvironments arg))
                  (assoc :sandboxEnvironments
                    (when (.isPresent (.sandboxEnvironments arg))
                      (mapv SandboxEnvironment/to-edn
                        (.get (.sandboxEnvironments arg)))))
                (.isPresent (.sdkHttpResponse arg))
                  (assoc :sdkHttpResponse
                    (when (.isPresent (.sdkHttpResponse arg))
                      (HttpResponse/to-edn (.get (.sdkHttpResponse arg))))))]
      (global/strict! :gcp.agentplatform.types/ListAgentEngineSandboxesResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Response for listing agent engine sandboxes.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/ListAgentEngineSandboxesResponse}
   [:nextPageToken
    {:optional true, :doc "Setter for nextPageToken.\n\nnextPageToken:"}
    [:string {:min 1, :gen/max 1}]]
   [:sandboxEnvironments
    {:optional true,
     :doc
       "Setter for sandboxEnvironments.\n\nsandboxEnvironments: List of agent engine sandboxes."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.agentplatform.types/SandboxEnvironment]]
   [:sdkHttpResponse
    {:optional true,
     :doc
       "Setter for sdkHttpResponse.\n\nsdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]])

(global/include-registry!
  "gcp.agentplatform.types.ListAgentEngineSandboxesResponse"
  {:gcp.agentplatform.types/ListAgentEngineSandboxesResponse schema})