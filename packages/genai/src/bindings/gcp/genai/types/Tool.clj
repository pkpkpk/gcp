;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Tool
  {:doc "Tool details of a tool that the model may use to generate a response."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.Tool"
   :gcp.dev/certification
     {:base-seed 1798842842728
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842842728 :standard 1798842842729 :stress 1798842842730}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:02.834437378Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.genai.types.ComputerUse :as ComputerUse]
            [gcp.genai.types.EnterpriseWebSearch :as EnterpriseWebSearch]
            [gcp.genai.types.FileSearch :as FileSearch]
            [gcp.genai.types.FunctionDeclaration :as FunctionDeclaration]
            [gcp.genai.types.GoogleMaps :as GoogleMaps]
            [gcp.genai.types.GoogleSearch :as GoogleSearch]
            [gcp.genai.types.GoogleSearchRetrieval :as GoogleSearchRetrieval]
            [gcp.genai.types.McpServer :as McpServer]
            [gcp.genai.types.Retrieval :as Retrieval]
            [gcp.genai.types.ToolCodeExecution :as ToolCodeExecution]
            [gcp.genai.types.ToolExaAiSearch :as ToolExaAiSearch]
            [gcp.genai.types.ToolParallelAiSearch :as ToolParallelAiSearch]
            [gcp.genai.types.UrlContext :as UrlContext]
            [gcp.global :as global])
  (:import [com.google.genai.types Tool Tool$Builder]))

(declare from-edn to-edn)

(defn ^Tool from-edn
  [arg]
  (global/strict! :gcp.genai.types/Tool arg :from-edn)
  (let [builder (Tool/builder)]
    (when (some? (get arg :codeExecution))
      (.codeExecution builder
                      (ToolCodeExecution/from-edn (get arg :codeExecution))))
    (when (some? (get arg :computerUse))
      (.computerUse builder (ComputerUse/from-edn (get arg :computerUse))))
    (when (some? (get arg :enterpriseWebSearch))
      (.enterpriseWebSearch builder
                            (EnterpriseWebSearch/from-edn
                              (get arg :enterpriseWebSearch))))
    (when (some? (get arg :exaAiSearch))
      (.exaAiSearch builder (ToolExaAiSearch/from-edn (get arg :exaAiSearch))))
    (when (some? (get arg :fileSearch))
      (.fileSearch builder (FileSearch/from-edn (get arg :fileSearch))))
    (when (seq (get arg :functionDeclarations))
      (.functionDeclarations builder
                             (mapv FunctionDeclaration/from-edn
                               (get arg :functionDeclarations))))
    (when (seq (get arg :functionInstances))
      (.functionInstances builder (get arg :functionInstances)))
    (when (seq (get arg :functions))
      (.functions builder (seq (get arg :functions))))
    (when (some? (get arg :googleMaps))
      (.googleMaps builder (GoogleMaps/from-edn (get arg :googleMaps))))
    (when (some? (get arg :googleSearch))
      (.googleSearch builder (GoogleSearch/from-edn (get arg :googleSearch))))
    (when (some? (get arg :googleSearchRetrieval))
      (.googleSearchRetrieval builder
                              (GoogleSearchRetrieval/from-edn
                                (get arg :googleSearchRetrieval))))
    (when (seq (get arg :mcpServers))
      (.mcpServers builder (mapv McpServer/from-edn (get arg :mcpServers))))
    (when (some? (get arg :parallelAiSearch))
      (.parallelAiSearch builder
                         (ToolParallelAiSearch/from-edn
                           (get arg :parallelAiSearch))))
    (when (some? (get arg :retrieval))
      (.retrieval builder (Retrieval/from-edn (get arg :retrieval))))
    (when (some? (get arg :urlContext))
      (.urlContext builder (UrlContext/from-edn (get arg :urlContext))))
    (.build builder)))

(defn to-edn
  [^Tool arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.codeExecution arg))
                  (assoc :codeExecution
                    (when (.isPresent (.codeExecution arg))
                      (ToolCodeExecution/to-edn (.get (.codeExecution arg)))))
                (.isPresent (.computerUse arg))
                  (assoc :computerUse
                    (when (.isPresent (.computerUse arg))
                      (ComputerUse/to-edn (.get (.computerUse arg)))))
                (.isPresent (.enterpriseWebSearch arg))
                  (assoc :enterpriseWebSearch
                    (when (.isPresent (.enterpriseWebSearch arg))
                      (EnterpriseWebSearch/to-edn (.get (.enterpriseWebSearch
                                                          arg)))))
                (.isPresent (.exaAiSearch arg))
                  (assoc :exaAiSearch
                    (when (.isPresent (.exaAiSearch arg))
                      (ToolExaAiSearch/to-edn (.get (.exaAiSearch arg)))))
                (.isPresent (.fileSearch arg))
                  (assoc :fileSearch
                    (when (.isPresent (.fileSearch arg))
                      (FileSearch/to-edn (.get (.fileSearch arg)))))
                (.isPresent (.functionDeclarations arg))
                  (assoc :functionDeclarations
                    (when (.isPresent (.functionDeclarations arg))
                      (mapv FunctionDeclaration/to-edn
                        (.get (.functionDeclarations arg)))))
                (.isPresent (.functionInstances arg))
                  (assoc :functionInstances
                    (when (.isPresent (.functionInstances arg))
                      (.get (.functionInstances arg))))
                (.isPresent (.functions arg))
                  (assoc :functions
                    (when (.isPresent (.functions arg))
                      (seq (.get (.functions arg)))))
                (.isPresent (.googleMaps arg))
                  (assoc :googleMaps
                    (when (.isPresent (.googleMaps arg))
                      (GoogleMaps/to-edn (.get (.googleMaps arg)))))
                (.isPresent (.googleSearch arg))
                  (assoc :googleSearch
                    (when (.isPresent (.googleSearch arg))
                      (GoogleSearch/to-edn (.get (.googleSearch arg)))))
                (.isPresent (.googleSearchRetrieval arg))
                  (assoc :googleSearchRetrieval
                    (when (.isPresent (.googleSearchRetrieval arg))
                      (GoogleSearchRetrieval/to-edn
                        (.get (.googleSearchRetrieval arg)))))
                (.isPresent (.mcpServers arg))
                  (assoc :mcpServers
                    (when (.isPresent (.mcpServers arg))
                      (mapv McpServer/to-edn (.get (.mcpServers arg)))))
                (.isPresent (.parallelAiSearch arg))
                  (assoc :parallelAiSearch
                    (when (.isPresent (.parallelAiSearch arg))
                      (ToolParallelAiSearch/to-edn (.get (.parallelAiSearch
                                                           arg)))))
                (.isPresent (.retrieval arg))
                  (assoc :retrieval
                    (when (.isPresent (.retrieval arg))
                      (Retrieval/to-edn (.get (.retrieval arg)))))
                (.isPresent (.urlContext arg))
                  (assoc :urlContext
                    (when (.isPresent (.urlContext arg))
                      (UrlContext/to-edn (.get (.urlContext arg))))))]
      (global/strict! :gcp.genai.types/Tool res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Tool details of a tool that the model may use to generate a response.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Tool}
   [:codeExecution
    {:optional true,
     :doc
       "Setter for codeExecution.\n\ncodeExecution: Optional. CodeExecution tool type. Enables the model to execute code as\npart of generation."}
    :gcp.genai.types/ToolCodeExecution]
   [:computerUse
    {:optional true,
     :doc
       "Setter for computerUse.\n\ncomputerUse: Optional. Tool to support the model interacting directly with the computer.\nIf enabled, it automatically populates computer-use specific Function Declarations."}
    :gcp.genai.types/ComputerUse]
   [:enterpriseWebSearch
    {:optional true,
     :doc
       "Setter for enterpriseWebSearch.\n\nenterpriseWebSearch: Optional. Tool to support searching public web data, powered by\nVertex AI Search and Sec4 compliance. This field is not supported in Gemini API."}
    :gcp.genai.types/EnterpriseWebSearch]
   [:exaAiSearch
    {:optional true,
     :doc
       "Setter for exaAiSearch.\n\nexaAiSearch: Optional. Uses Exa.ai to search for information to answer user queries. The\nsearch results will be grounded on Exa.ai and presented to the model for response generation.\nThis field is not supported in Gemini API."}
    :gcp.genai.types/ToolExaAiSearch]
   [:fileSearch
    {:optional true,
     :doc
       "Setter for fileSearch.\n\nfileSearch: Optional. FileSearch tool type. Tool to retrieve knowledge from Semantic\nRetrieval corpora. This field is not supported in Gemini platform."}
    :gcp.genai.types/FileSearch]
   [:functionDeclarations
    {:optional true,
     :doc
       "Setter for functionDeclarations.\n\nfunctionDeclarations: Optional. Function tool type. One or more function declarations to\nbe passed to the model along with the current user query. Model may decide to call a subset\nof these functions by populating FunctionCall in the response. User should provide a\nFunctionResponse for each function call in the next turn. Based on the function responses,\nModel will generate the final response back to the user. Maximum 512 function declarations\ncan be provided."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/FunctionDeclaration]]
   [:functionInstances
    {:optional true,
     :doc
       "Setter for functionInstances.\n\nfunctionInstances: The java.lang.reflect.Method instance to target instance mapping. If\nprovided, it will be used to invoke instance methods during automatic function calling."}
    [:map-of (gcp.global/instance-schema java.lang.reflect.Method) :any]]
   [:functions
    {:optional true,
     :doc
       "Setter for functions.\n\nfunctions: The java.lang.reflect.Method instance. If provided, it will to be parsed into a\nlist of FunctionDeclaration instances, and be assigned to the functionDeclarations field."}
    [:sequential {:min 1, :gen/max 2}
     (gcp.global/instance-schema java.lang.reflect.Method)]]
   [:googleMaps
    {:optional true,
     :doc
       "Setter for googleMaps.\n\ngoogleMaps: Optional. Tool that allows grounding the model's response with geospatial\ncontext related to the user's query."}
    :gcp.genai.types/GoogleMaps]
   [:googleSearch
    {:optional true,
     :doc
       "Setter for googleSearch.\n\ngoogleSearch: Optional. GoogleSearch tool type. Tool to support Google Search in Model.\nPowered by Google."}
    :gcp.genai.types/GoogleSearch]
   [:googleSearchRetrieval
    {:optional true,
     :doc
       "Setter for googleSearchRetrieval.\n\ngoogleSearchRetrieval: Optional. Specialized retrieval tool that is powered by Google\nSearch."}
    :gcp.genai.types/GoogleSearchRetrieval]
   [:mcpServers
    {:optional true,
     :doc
       "Setter for mcpServers.\n\nmcpServers: Optional. MCP Servers to connect to. This field is not supported in Gemini\nplatform."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/McpServer]]
   [:parallelAiSearch
    {:optional true,
     :doc
       "Setter for parallelAiSearch.\n\nparallelAiSearch: Optional. If specified, Vertex AI will use Parallel.ai to search for\ninformation to answer user queries. The search results will be grounded on Parallel.ai and\npresented to the model for response generation. This field is not supported in Gemini API."}
    :gcp.genai.types/ToolParallelAiSearch]
   [:retrieval
    {:optional true,
     :doc
       "Setter for retrieval.\n\nretrieval: Optional. Retrieval tool type. System will always execute the provided\nretrieval tool(s) to get external knowledge to answer the prompt. Retrieval results are\npresented to the model for generation. This field is not supported in Gemini API."}
    :gcp.genai.types/Retrieval]
   [:urlContext
    {:optional true,
     :doc
       "Setter for urlContext.\n\nurlContext: Optional. Tool to support URL context retrieval."}
    :gcp.genai.types/UrlContext]])

(global/include-registry! "gcp.genai.types.Tool" {:gcp.genai.types/Tool schema})