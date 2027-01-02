;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.ListAgentEngineSandboxesConfig
  {:doc "Config for listing agent engine sandboxes."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.ListAgentEngineSandboxesConfig"
   :gcp.dev/certification
     {:base-seed 1798888672988
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888672988 :standard 1798888672989 :stress 1798888672990}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:53.000108198Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types ListAgentEngineSandboxesConfig
            ListAgentEngineSandboxesConfig$Builder]))

(declare from-edn to-edn)

(defn ^ListAgentEngineSandboxesConfig from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/ListAgentEngineSandboxesConfig
                  arg
                  :from-edn)
  (let [builder (ListAgentEngineSandboxesConfig/builder)]
    (when (some? (get arg :filter)) (.filter builder (get arg :filter)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :pageSize))
      (.pageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.pageToken builder (get arg :pageToken)))
    (.build builder)))

(defn to-edn
  [^ListAgentEngineSandboxesConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.filter arg)) (assoc :filter
                                             (when (.isPresent (.filter arg))
                                               (.get (.filter arg))))
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg)))))
                (.isPresent (.pageSize arg))
                  (assoc :pageSize
                    (when (.isPresent (.pageSize arg)) (.get (.pageSize arg))))
                (.isPresent (.pageToken arg)) (assoc :pageToken
                                                (when (.isPresent (.pageToken
                                                                    arg))
                                                  (.get (.pageToken arg)))))]
      (global/strict! :gcp.agentplatform.types/ListAgentEngineSandboxesConfig
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for listing agent engine sandboxes.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/ListAgentEngineSandboxesConfig}
   [:filter
    {:optional true,
     :doc
       "Setter for filter.\n\nfilter: An expression for filtering the results of the request. For field names both\nsnake_case and camelCase are supported."}
    [:string {:min 1, :gen/max 1}]]
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:pageSize {:optional true, :doc "Setter for pageSize.\n\npageSize:"} :i32]
   [:pageToken {:optional true, :doc "Setter for pageToken.\n\npageToken:"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.agentplatform.types.ListAgentEngineSandboxesConfig"
  {:gcp.agentplatform.types/ListAgentEngineSandboxesConfig schema})