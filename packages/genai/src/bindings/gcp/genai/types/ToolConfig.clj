;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ToolConfig
  {:doc
     "Tool config. This config is shared for all tools provided in the request."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.ToolConfig"
   :gcp.dev/certification
     {:base-seed 1798637224063
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637224063 :standard 1798637224064 :stress 1798637224065}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:04.071125359Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.FunctionCallingConfig :as FunctionCallingConfig]
            [gcp.genai.types.RetrievalConfig :as RetrievalConfig]
            [gcp.global :as global])
  (:import [com.google.genai.types ToolConfig ToolConfig$Builder]))

(declare from-edn to-edn)

(defn ^ToolConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/ToolConfig arg :from-edn)
  (let [builder (ToolConfig/builder)]
    (when (some? (get arg :functionCallingConfig))
      (.functionCallingConfig builder
                              (FunctionCallingConfig/from-edn
                                (get arg :functionCallingConfig))))
    (when (some? (get arg :includeServerSideToolInvocations))
      (.includeServerSideToolInvocations
        builder
        (get arg :includeServerSideToolInvocations)))
    (when (some? (get arg :retrievalConfig))
      (.retrievalConfig builder
                        (RetrievalConfig/from-edn (get arg :retrievalConfig))))
    (.build builder)))

(defn to-edn
  [^ToolConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.functionCallingConfig arg))
                  (assoc :functionCallingConfig
                    (when (.isPresent (.functionCallingConfig arg))
                      (FunctionCallingConfig/to-edn
                        (.get (.functionCallingConfig arg)))))
                (.isPresent (.includeServerSideToolInvocations arg))
                  (assoc :includeServerSideToolInvocations
                    (when (.isPresent (.includeServerSideToolInvocations arg))
                      (.get (.includeServerSideToolInvocations arg))))
                (.isPresent (.retrievalConfig arg))
                  (assoc :retrievalConfig
                    (when (.isPresent (.retrievalConfig arg))
                      (RetrievalConfig/to-edn (.get (.retrievalConfig arg))))))]
      (global/strict! :gcp.genai.types/ToolConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Tool config. This config is shared for all tools provided in the request.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ToolConfig}
   [:functionCallingConfig
    {:optional true,
     :getter-doc "Optional. Function calling config.",
     :setter-doc
       "Setter for functionCallingConfig.\n\n<p>functionCallingConfig: Optional. Function calling config."}
    :gcp.genai.types/FunctionCallingConfig]
   [:includeServerSideToolInvocations
    {:optional true,
     :getter-doc
       "Optional. If true, the API response will include the server-side tool calls and responses\nwithin the `Content` message. This allows clients to observe the server's tool interactions.",
     :setter-doc
       "Setter for includeServerSideToolInvocations.\n\n<p>includeServerSideToolInvocations: Optional. If true, the API response will include the\nserver-side tool calls and responses within the `Content` message. This allows clients to\nobserve the server's tool interactions."}
    :boolean]
   [:retrievalConfig
    {:optional true,
     :getter-doc "Optional. Retrieval config.",
     :setter-doc
       "Setter for retrievalConfig.\n\n<p>retrievalConfig: Optional. Retrieval config."}
    :gcp.genai.types/RetrievalConfig]])

(global/include-registry! "gcp.genai.types.ToolConfig"
                          {:gcp.genai.types/ToolConfig schema})