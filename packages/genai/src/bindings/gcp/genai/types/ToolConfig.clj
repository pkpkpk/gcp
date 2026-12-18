;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ToolConfig
  {:doc
     "Tool config. This config is shared for all tools provided in the request."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.ToolConfig"
   :gcp.dev/certification
     {:base-seed 1797534379207
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534379207 :standard 1797534379208 :stress 1797534379209}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:06:20.085072220Z"}}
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
  {:post [(global/strict! :gcp.genai.types/ToolConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.functionCallingConfig arg))
        (assoc :functionCallingConfig
          (when (.isPresent (.functionCallingConfig arg))
            (FunctionCallingConfig/to-edn (.get (.functionCallingConfig arg)))))
      (.isPresent (.includeServerSideToolInvocations arg))
        (assoc :includeServerSideToolInvocations
          (when (.isPresent (.includeServerSideToolInvocations arg))
            (.get (.includeServerSideToolInvocations arg))))
      (.isPresent (.retrievalConfig arg))
        (assoc :retrievalConfig
          (when (.isPresent (.retrievalConfig arg))
            (RetrievalConfig/to-edn (.get (.retrievalConfig arg))))))))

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