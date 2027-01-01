;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.McpServer
  {:doc
     "A MCPServer is a server that can be called by the model to perform actions. It is a server that\nimplements the MCP protocol. This data type is not supported in Gemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.McpServer"
   :gcp.dev/certification
     {:base-seed 1798637223691
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637223691 :standard 1798637223692 :stress 1798637223693}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:03.720348373Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.name arg)) (assoc :name
                                           (when (.isPresent (.name arg))
                                             (.get (.name arg))))
                (.isPresent (.streamableHttpTransport arg))
                  (assoc :streamableHttpTransport
                    (when (.isPresent (.streamableHttpTransport arg))
                      (StreamableHttpTransport/to-edn
                        (.get (.streamableHttpTransport arg))))))]
      (global/strict! :gcp.genai.types/McpServer res :to-edn)
      res)))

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