;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.JavaScriptUDF
  {:doc
     "<pre>\nUser-defined JavaScript function that can transform or filter a Pub/Sub\nmessage.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.JavaScriptUDF}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.JavaScriptUDF"
   :gcp.dev/certification
     {:base-seed 1797003918123
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003918123 :standard 1797003918124 :stress 1797003918125}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:45:19.125769171Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 JavaScriptUDF JavaScriptUDF$Builder]))

(declare from-edn to-edn)

(defn ^JavaScriptUDF from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/JavaScriptUDF arg :from-edn)
  (let [builder (JavaScriptUDF/newBuilder)]
    (when (some? (get arg :code)) (.setCode builder (get arg :code)))
    (when (some? (get arg :functionName))
      (.setFunctionName builder (get arg :functionName)))
    (.build builder)))

(defn to-edn
  [^JavaScriptUDF arg]
  {:post [(global/strict! :gcp.pubsub.v1/JavaScriptUDF % :to-edn)]}
  (when arg
    (cond-> {:code (.getCode arg), :functionName (.getFunctionName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nUser-defined JavaScript function that can transform or filter a Pub/Sub\nmessage.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.JavaScriptUDF}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/JavaScriptUDF}
   [:code
    {:getter-doc
       "<pre>\nRequired. JavaScript code that contains a function `function_name` with the\nbelow signature:\n\n```\n/&#42;*\n* Transforms a Pub/Sub message.\n\n* &#64;return {(Object&lt;string, (string | Object&lt;string, string&gt;)&gt;|null)} - To\n* filter a message, return `null`. To transform a message return a map\n* with the following keys:\n*   - (required) 'data' : {string}\n*   - (optional) 'attributes' : {Object&lt;string, string&gt;}\n* Returning empty `attributes` will remove all attributes from the\n* message.\n*\n* &#64;param  {(Object&lt;string, (string | Object&lt;string, string&gt;)&gt;} Pub/Sub\n* message. Keys:\n*   - (required) 'data' : {string}\n*   - (required) 'attributes' : {Object&lt;string, string&gt;}\n*\n* &#64;param  {Object&lt;string, any&gt;} metadata - Pub/Sub message metadata.\n* Keys:\n*   - (optional) 'message_id'  : {string}\n*   - (optional) 'publish_time': {string} YYYY-MM-DDTHH:MM:SSZ format\n*   - (optional) 'ordering_key': {string}\n*&#47;\n\nfunction &lt;function_name&gt;(message, metadata) {\n}\n```\n</pre>\n\n<code>string code = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The code.",
     :setter-doc
       "<pre>\nRequired. JavaScript code that contains a function `function_name` with the\nbelow signature:\n\n```\n/&#42;*\n* Transforms a Pub/Sub message.\n\n* &#64;return {(Object&lt;string, (string | Object&lt;string, string&gt;)&gt;|null)} - To\n* filter a message, return `null`. To transform a message return a map\n* with the following keys:\n*   - (required) 'data' : {string}\n*   - (optional) 'attributes' : {Object&lt;string, string&gt;}\n* Returning empty `attributes` will remove all attributes from the\n* message.\n*\n* &#64;param  {(Object&lt;string, (string | Object&lt;string, string&gt;)&gt;} Pub/Sub\n* message. Keys:\n*   - (required) 'data' : {string}\n*   - (required) 'attributes' : {Object&lt;string, string&gt;}\n*\n* &#64;param  {Object&lt;string, any&gt;} metadata - Pub/Sub message metadata.\n* Keys:\n*   - (optional) 'message_id'  : {string}\n*   - (optional) 'publish_time': {string} YYYY-MM-DDTHH:MM:SSZ format\n*   - (optional) 'ordering_key': {string}\n*&#47;\n\nfunction &lt;function_name&gt;(message, metadata) {\n}\n```\n</pre>\n\n<code>string code = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The code to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:functionName
    {:getter-doc
       "<pre>\nRequired. Name of the JavasScript function that should applied to Pub/Sub\nmessages.\n</pre>\n\n<code>string function_name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The functionName.",
     :setter-doc
       "<pre>\nRequired. Name of the JavasScript function that should applied to Pub/Sub\nmessages.\n</pre>\n\n<code>string function_name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The functionName to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.JavaScriptUDF"
                          {:gcp.pubsub.v1/JavaScriptUDF schema})