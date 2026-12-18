;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.McpServer
  {:doc
     "A MCPServer is a server that can be called by the model to perform actions. It is a server that\nimplements the MCP protocol. This data type is not supported in Gemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.McpServer"
   :gcp.dev/certification
     {:base-seed 1797599774362
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599774362 :standard 1797599774363 :stress 1797599774364}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:16:15.259802837Z"}}
  (:require [gcp.genai.types.StreamableHttpTransport :as
             StreamableHttpTransport]
            [gcp.global :as global])
  (:import [com.google.genai.types McpServer McpServer$Builder]))

(declare from-edn to-edn)

(defn ^McpServer from-edn
  [arg]
  (global/strict! :gcp.genai.types/McpServer arg :from-edn)
  (let [builder (McpServer/builder)]
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :streamableHttpTransport))
      (.streamableHttpTransport builder
                                (StreamableHttpTransport/from-edn
                                  (get arg :streamableHttpTransport))))
    (.build builder)))

(defn to-edn
  [^McpServer arg]
  {:post [(global/strict! :gcp.genai.types/McpServer % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.name arg))
        (assoc :name (when (.isPresent (.name arg)) (.get (.name arg))))
      (.isPresent (.streamableHttpTransport arg))
        (assoc :streamableHttpTransport
          (when (.isPresent (.streamableHttpTransport arg))
            (StreamableHttpTransport/to-edn (.get (.streamableHttpTransport
                                                    arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "A MCPServer is a server that can be called by the model to perform actions. It is a server that\nimplements the MCP protocol. This data type is not supported in Gemini platform.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/McpServer}
   [:name
    {:optional true,
     :getter-doc "The name of the MCPServer.",
     :setter-doc "Setter for name.\n\n<p>name: The name of the MCPServer."}
    [:string {:min 1, :gen/max 1}]]
   [:streamableHttpTransport
    {:optional true,
     :getter-doc "A transport that can stream HTTP requests and responses.",
     :setter-doc
       "Setter for streamableHttpTransport.\n\n<p>streamableHttpTransport: A transport that can stream HTTP requests and responses."}
    :gcp.genai.types/StreamableHttpTransport]])

(global/include-registry! "gcp.genai.types.McpServer"
                          {:gcp.genai.types/McpServer schema})