;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.StreamableHttpTransport
  {:doc
     "A transport that can stream HTTP requests and responses. This data type is not supported in\nGemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.StreamableHttpTransport"
   :gcp.dev/certification
     {:base-seed 1797599772476
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599772476 :standard 1797599772477 :stress 1797599772478}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:16:13.404770600Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types StreamableHttpTransport
            StreamableHttpTransport$Builder]))

(declare from-edn to-edn)

(defn ^StreamableHttpTransport from-edn
  [arg]
  (global/strict! :gcp.genai.types/StreamableHttpTransport arg :from-edn)
  (let [builder (StreamableHttpTransport/builder)]
    (when (seq (get arg :headers))
      (.headers builder
                (into {} (map (fn [[k v]] [(name k) v])) (get arg :headers))))
    (when (some? (get arg :sseReadTimeout))
      (.sseReadTimeout builder (get arg :sseReadTimeout)))
    (when (some? (get arg :terminateOnClose))
      (.terminateOnClose builder (get arg :terminateOnClose)))
    (when (some? (get arg :timeout)) (.timeout builder (get arg :timeout)))
    (when (some? (get arg :url)) (.url builder (get arg :url)))
    (.build builder)))

(defn to-edn
  [^StreamableHttpTransport arg]
  {:post [(global/strict! :gcp.genai.types/StreamableHttpTransport % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.headers arg))
        (assoc :headers
          (when (.isPresent (.headers arg))
            (into {} (map (fn [[k v]] [(keyword k) v])) (.get (.headers arg)))))
      (.isPresent (.sseReadTimeout arg)) (assoc :sseReadTimeout
                                           (when (.isPresent (.sseReadTimeout
                                                               arg))
                                             (.get (.sseReadTimeout arg))))
      (.isPresent (.terminateOnClose arg)) (assoc :terminateOnClose
                                             (when (.isPresent
                                                     (.terminateOnClose arg))
                                               (.get (.terminateOnClose arg))))
      (.isPresent (.timeout arg)) (assoc :timeout
                                    (when (.isPresent (.timeout arg))
                                      (.get (.timeout arg))))
      (.isPresent (.url arg))
        (assoc :url (when (.isPresent (.url arg)) (.get (.url arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "A transport that can stream HTTP requests and responses. This data type is not supported in\nGemini platform.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/StreamableHttpTransport}
   [:headers
    {:optional true,
     :getter-doc
       "Optional: Fields for authentication headers, timeouts, etc., if needed.",
     :setter-doc
       "Setter for headers.\n\n<p>headers: Optional: Fields for authentication headers, timeouts, etc., if needed."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:sseReadTimeout
    {:optional true,
     :getter-doc "Timeout for SSE read operations.",
     :setter-doc
       "Setter for sseReadTimeout.\n\n<p>sseReadTimeout: Timeout for SSE read operations."}
    :Duration]
   [:terminateOnClose
    {:optional true,
     :getter-doc
       "Whether to close the client session when the transport closes.",
     :setter-doc
       "Setter for terminateOnClose.\n\n<p>terminateOnClose: Whether to close the client session when the transport closes."}
    :boolean]
   [:timeout
    {:optional true,
     :getter-doc "HTTP timeout for regular operations.",
     :setter-doc
       "Setter for timeout.\n\n<p>timeout: HTTP timeout for regular operations."}
    :Duration]
   [:url
    {:optional true,
     :getter-doc
       "The full URL for the MCPServer endpoint. Example: \"https://api.example.com/mcp\".",
     :setter-doc
       "Setter for url.\n\n<p>url: The full URL for the MCPServer endpoint. Example: \"https://api.example.com/mcp\"."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.StreamableHttpTransport"
                          {:gcp.genai.types/StreamableHttpTransport schema})