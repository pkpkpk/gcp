;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.JavaScriptUDF
  {:doc
     "User-defined JavaScript function that can transform or filter a Pub/Sub\nmessage.\n\nProtobuf type `google.pubsub.v1.JavaScriptUDF`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.JavaScriptUDF"
   :gcp.dev/certification
     {:base-seed 1798842877582
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842877582 :standard 1798842877583 :stress 1798842877584}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:37.585523013Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:code (.getCode arg),
                       :functionName (.getFunctionName arg)})]
      (global/strict! :gcp.pubsub.v1/JavaScriptUDF res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "User-defined JavaScript function that can transform or filter a Pub/Sub\nmessage.\n\nProtobuf type `google.pubsub.v1.JavaScriptUDF`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/JavaScriptUDF}
   [:code
    {:doc
       "Required. JavaScript code that contains a function `function_name` with the\nbelow signature:\n\n```\n/**\n* Transforms a Pub/Sub message.\n\n* &#64;return {(Object<string, (string | Object<string, string>)>|null)} - To\n* filter a message, return `null`. To transform a message return a map\n* with the following keys:\n*   - (required) 'data' : {string}\n*   - (optional) 'attributes' : {Object<string, string>}\n* Returning empty `attributes` will remove all attributes from the\n* message.\n*\n* &#64;param  {(Object<string, (string | Object<string, string>)>} Pub/Sub\n* message. Keys:\n*   - (required) 'data' : {string}\n*   - (required) 'attributes' : {Object<string, string>}\n*\n* &#64;param  {Object<string, any>} metadata - Pub/Sub message metadata.\n* Keys:\n*   - (optional) 'message_id'  : {string}\n*   - (optional) 'publish_time': {string} YYYY-MM-DDTHH:MM:SSZ format\n*   - (optional) 'ordering_key': {string}\n*/\n\nfunction <function_name>(message, metadata) {\n}\n```\n\n`string code = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:functionName
    {:doc
       "Required. Name of the JavasScript function that should applied to Pub/Sub\nmessages.\n\n`string function_name = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.JavaScriptUDF"
                          {:gcp.pubsub.v1/JavaScriptUDF schema})