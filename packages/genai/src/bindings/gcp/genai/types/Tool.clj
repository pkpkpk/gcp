;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Tool
  {:doc "Tool details of a tool that the model may use to generate a response."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.Tool"
   :gcp.dev/certification
     {:base-seed 1797599783560
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599783560 :standard 1797599783561 :stress 1797599783562}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:16:24.609771331Z"}}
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
  {:post [(global/strict! :gcp.genai.types/Tool % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.codeExecution arg))
        (assoc :codeExecution
          (when (.isPresent (.codeExecution arg))
            (ToolCodeExecution/to-edn (.get (.codeExecution arg)))))
      (.isPresent (.computerUse arg)) (assoc :computerUse
                                        (when (.isPresent (.computerUse arg))
                                          (ComputerUse/to-edn
                                            (.get (.computerUse arg)))))
      (.isPresent (.enterpriseWebSearch arg))
        (assoc :enterpriseWebSearch
          (when (.isPresent (.enterpriseWebSearch arg))
            (EnterpriseWebSearch/to-edn (.get (.enterpriseWebSearch arg)))))
      (.isPresent (.exaAiSearch arg)) (assoc :exaAiSearch
                                        (when (.isPresent (.exaAiSearch arg))
                                          (ToolExaAiSearch/to-edn
                                            (.get (.exaAiSearch arg)))))
      (.isPresent (.fileSearch arg)) (assoc :fileSearch
                                       (when (.isPresent (.fileSearch arg))
                                         (FileSearch/to-edn (.get (.fileSearch
                                                                    arg)))))
      (.isPresent (.functionDeclarations arg))
        (assoc :functionDeclarations
          (when (.isPresent (.functionDeclarations arg))
            (mapv FunctionDeclaration/to-edn
              (.get (.functionDeclarations arg)))))
      (.isPresent (.functionInstances arg))
        (assoc :functionInstances
          (when (.isPresent (.functionInstances arg))
            (.get (.functionInstances arg))))
      (.isPresent (.functions arg)) (assoc :functions
                                      (when (.isPresent (.functions arg))
                                        (seq (.get (.functions arg)))))
      (.isPresent (.googleMaps arg)) (assoc :googleMaps
                                       (when (.isPresent (.googleMaps arg))
                                         (GoogleMaps/to-edn (.get (.googleMaps
                                                                    arg)))))
      (.isPresent (.googleSearch arg)) (assoc :googleSearch
                                         (when (.isPresent (.googleSearch arg))
                                           (GoogleSearch/to-edn
                                             (.get (.googleSearch arg)))))
      (.isPresent (.googleSearchRetrieval arg))
        (assoc :googleSearchRetrieval
          (when (.isPresent (.googleSearchRetrieval arg))
            (GoogleSearchRetrieval/to-edn (.get (.googleSearchRetrieval arg)))))
      (.isPresent (.mcpServers arg)) (assoc :mcpServers
                                       (when (.isPresent (.mcpServers arg))
                                         (mapv McpServer/to-edn
                                           (.get (.mcpServers arg)))))
      (.isPresent (.parallelAiSearch arg))
        (assoc :parallelAiSearch
          (when (.isPresent (.parallelAiSearch arg))
            (ToolParallelAiSearch/to-edn (.get (.parallelAiSearch arg)))))
      (.isPresent (.retrieval arg)) (assoc :retrieval
                                      (when (.isPresent (.retrieval arg))
                                        (Retrieval/to-edn (.get (.retrieval
                                                                  arg)))))
      (.isPresent (.urlContext arg)) (assoc :urlContext
                                       (when (.isPresent (.urlContext arg))
                                         (UrlContext/to-edn (.get (.urlContext
                                                                    arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Tool details of a tool that the model may use to generate a response.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Tool}
   [:codeExecution
    {:optional true,
     :getter-doc
       "Optional. CodeExecution tool type. Enables the model to execute code as part of generation.",
     :setter-doc
       "Setter for codeExecution.\n\n<p>codeExecution: Optional. CodeExecution tool type. Enables the model to execute code as\npart of generation."}
    :gcp.genai.types/ToolCodeExecution]
   [:computerUse
    {:optional true,
     :getter-doc
       "Optional. Tool to support the model interacting directly with the computer. If enabled, it\nautomatically populates computer-use specific Function Declarations.",
     :setter-doc
       "Setter for computerUse.\n\n<p>computerUse: Optional. Tool to support the model interacting directly with the computer.\nIf enabled, it automatically populates computer-use specific Function Declarations."}
    :gcp.genai.types/ComputerUse]
   [:enterpriseWebSearch
    {:optional true,
     :getter-doc
       "Optional. Tool to support searching public web data, powered by Vertex AI Search and Sec4\ncompliance. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for enterpriseWebSearch.\n\n<p>enterpriseWebSearch: Optional. Tool to support searching public web data, powered by\nVertex AI Search and Sec4 compliance. This field is not supported in Gemini API."}
    :gcp.genai.types/EnterpriseWebSearch]
   [:exaAiSearch
    {:optional true,
     :getter-doc
       "Optional. Uses Exa.ai to search for information to answer user queries. The search results will\nbe grounded on Exa.ai and presented to the model for response generation. This field is not\nsupported in Gemini API.",
     :setter-doc
       "Setter for exaAiSearch.\n\n<p>exaAiSearch: Optional. Uses Exa.ai to search for information to answer user queries. The\nsearch results will be grounded on Exa.ai and presented to the model for response generation.\nThis field is not supported in Gemini API."}
    :gcp.genai.types/ToolExaAiSearch]
   [:fileSearch
    {:optional true,
     :getter-doc
       "Optional. FileSearch tool type. Tool to retrieve knowledge from Semantic Retrieval corpora.\nThis field is not supported in Gemini platform.",
     :setter-doc
       "Setter for fileSearch.\n\n<p>fileSearch: Optional. FileSearch tool type. Tool to retrieve knowledge from Semantic\nRetrieval corpora. This field is not supported in Gemini platform."}
    :gcp.genai.types/FileSearch]
   [:functionDeclarations
    {:optional true,
     :getter-doc
       "Optional. Function tool type. One or more function declarations to be passed to the model along\nwith the current user query. Model may decide to call a subset of these functions by populating\nFunctionCall in the response. User should provide a FunctionResponse for each function call in\nthe next turn. Based on the function responses, Model will generate the final response back to\nthe user. Maximum 512 function declarations can be provided.",
     :setter-doc
       "Setter for functionDeclarations.\n\n<p>functionDeclarations: Optional. Function tool type. One or more function declarations to\nbe passed to the model along with the current user query. Model may decide to call a subset\nof these functions by populating FunctionCall in the response. User should provide a\nFunctionResponse for each function call in the next turn. Based on the function responses,\nModel will generate the final response back to the user. Maximum 512 function declarations\ncan be provided."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/FunctionDeclaration]]
   [:functionInstances
    {:optional true,
     :getter-doc
       "The java.lang.reflect.Method instance to target instance mapping. If provided, it will be used\nto invoke instance methods during automatic function calling.",
     :setter-doc
       "Setter for functionInstances.\n\n<p>functionInstances: The java.lang.reflect.Method instance to target instance mapping. If\nprovided, it will be used to invoke instance methods during automatic function calling."}
    [:map-of (gcp.global/instance-schema java.lang.reflect.Method) :any]]
   [:functions
    {:optional true,
     :getter-doc
       "The java.lang.reflect.Method instance. If provided, it will to be parsed into a list of\nFunctionDeclaration instances, and be assigned to the functionDeclarations field.",
     :setter-doc
       "Setter for functions.\n\n<p>functions: The java.lang.reflect.Method instance. If provided, it will to be parsed into a\nlist of FunctionDeclaration instances, and be assigned to the functionDeclarations field."}
    [:sequential {:min 1, :gen/max 2}
     (gcp.global/instance-schema java.lang.reflect.Method)]]
   [:googleMaps
    {:optional true,
     :getter-doc
       "Optional. Tool that allows grounding the model's response with geospatial context related to\nthe user's query.",
     :setter-doc
       "Setter for googleMaps.\n\n<p>googleMaps: Optional. Tool that allows grounding the model's response with geospatial\ncontext related to the user's query."}
    :gcp.genai.types/GoogleMaps]
   [:googleSearch
    {:optional true,
     :getter-doc
       "Optional. GoogleSearch tool type. Tool to support Google Search in Model. Powered by Google.",
     :setter-doc
       "Setter for googleSearch.\n\n<p>googleSearch: Optional. GoogleSearch tool type. Tool to support Google Search in Model.\nPowered by Google."}
    :gcp.genai.types/GoogleSearch]
   [:googleSearchRetrieval
    {:optional true,
     :getter-doc
       "Optional. Specialized retrieval tool that is powered by Google Search.",
     :setter-doc
       "Setter for googleSearchRetrieval.\n\n<p>googleSearchRetrieval: Optional. Specialized retrieval tool that is powered by Google\nSearch."}
    :gcp.genai.types/GoogleSearchRetrieval]
   [:mcpServers
    {:optional true,
     :getter-doc
       "Optional. MCP Servers to connect to. This field is not supported in Gemini platform.",
     :setter-doc
       "Setter for mcpServers.\n\n<p>mcpServers: Optional. MCP Servers to connect to. This field is not supported in Gemini\nplatform."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/McpServer]]
   [:parallelAiSearch
    {:optional true,
     :getter-doc
       "Optional. If specified, Vertex AI will use Parallel.ai to search for information to answer user\nqueries. The search results will be grounded on Parallel.ai and presented to the model for\nresponse generation. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for parallelAiSearch.\n\n<p>parallelAiSearch: Optional. If specified, Vertex AI will use Parallel.ai to search for\ninformation to answer user queries. The search results will be grounded on Parallel.ai and\npresented to the model for response generation. This field is not supported in Gemini API."}
    :gcp.genai.types/ToolParallelAiSearch]
   [:retrieval
    {:optional true,
     :getter-doc
       "Optional. Retrieval tool type. System will always execute the provided retrieval tool(s) to get\nexternal knowledge to answer the prompt. Retrieval results are presented to the model for\ngeneration. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for retrieval.\n\n<p>retrieval: Optional. Retrieval tool type. System will always execute the provided\nretrieval tool(s) to get external knowledge to answer the prompt. Retrieval results are\npresented to the model for generation. This field is not supported in Gemini API."}
    :gcp.genai.types/Retrieval]
   [:urlContext
    {:optional true,
     :getter-doc "Optional. Tool to support URL context retrieval.",
     :setter-doc
       "Setter for urlContext.\n\n<p>urlContext: Optional. Tool to support URL context retrieval."}
    :gcp.genai.types/UrlContext]])

(global/include-registry! "gcp.genai.types.Tool" {:gcp.genai.types/Tool schema})