;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.StreamableHttpTransport
  {:doc
     "A transport that can stream HTTP requests and responses. This data type is not supported in\nGemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.StreamableHttpTransport"
   :gcp.dev/certification
     {:base-seed 1798842842409
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842842409 :standard 1798842842410 :stress 1798842842411}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:02.439962942Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types StreamableHttpTransport
            StreamableHttpTransport$Builder]))

(declare from-edn to-edn)

(defn ^StreamableHttpTransport from-edn
  [arg]
  (global/strict! :gcp.genai.types/StreamableHttpTransport arg :from-edn)
  (let [builder (StreamableHttpTransport/builder)]
    (when (seq (get arg :headers))
      (.headers builder (global/stringify-keys (get arg :headers))))
    (when (some? (get arg :sseReadTimeout))
      (.sseReadTimeout builder (get arg :sseReadTimeout)))
    (when (some? (get arg :terminateOnClose))
      (.terminateOnClose builder (get arg :terminateOnClose)))
    (when (some? (get arg :timeout)) (.timeout builder (get arg :timeout)))
    (when (some? (get arg :url)) (.url builder (get arg :url)))
    (.build builder)))

(defn to-edn
  [^StreamableHttpTransport arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.headers arg)) (assoc :headers
                                              (when (.isPresent (.headers arg))
                                                (global/keywordize-keys
                                                  (.get (.headers arg)))))
                (.isPresent (.sseReadTimeout arg))
                  (assoc :sseReadTimeout
                    (when (.isPresent (.sseReadTimeout arg))
                      (.get (.sseReadTimeout arg))))
                (.isPresent (.terminateOnClose arg))
                  (assoc :terminateOnClose
                    (when (.isPresent (.terminateOnClose arg))
                      (.get (.terminateOnClose arg))))
                (.isPresent (.timeout arg)) (assoc :timeout
                                              (when (.isPresent (.timeout arg))
                                                (.get (.timeout arg))))
                (.isPresent (.url arg)) (assoc :url
                                          (when (.isPresent (.url arg))
                                            (.get (.url arg)))))]
      (global/strict! :gcp.genai.types/StreamableHttpTransport res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A transport that can stream HTTP requests and responses. This data type is not supported in\nGemini platform.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/StreamableHttpTransport}
   [:headers
    {:optional true,
     :doc
       "Setter for headers.\n\nheaders: Optional: Fields for authentication headers, timeouts, etc., if needed."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:sseReadTimeout
    {:optional true,
     :doc
       "Setter for sseReadTimeout.\n\nsseReadTimeout: Timeout for SSE read operations."}
    :Duration]
   [:terminateOnClose
    {:optional true,
     :doc
       "Setter for terminateOnClose.\n\nterminateOnClose: Whether to close the client session when the transport closes."}
    :boolean]
   [:timeout
    {:optional true,
     :doc
       "Setter for timeout.\n\ntimeout: HTTP timeout for regular operations."}
    :Duration]
   [:url
    {:optional true,
     :doc
       "Setter for url.\n\nurl: The full URL for the MCPServer endpoint. Example: \"https://api.example.com/mcp\"."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.StreamableHttpTransport"
                          {:gcp.genai.types/StreamableHttpTransport schema})