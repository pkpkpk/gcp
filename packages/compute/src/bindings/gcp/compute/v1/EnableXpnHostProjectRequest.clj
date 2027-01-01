;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.EnableXpnHostProjectRequest
  {:doc
     "<pre>\nA request message for Projects.EnableXpnHost. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.EnableXpnHostProjectRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.EnableXpnHostProjectRequest"
   :gcp.dev/certification
     {:base-seed 1798810107367
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810107367 :standard 1798810107368 :stress 1798810107369}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:27.370414782Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 EnableXpnHostProjectRequest
            EnableXpnHostProjectRequest$Builder]))

(declare from-edn to-edn)

(defn ^EnableXpnHostProjectRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/EnableXpnHostProjectRequest arg :from-edn)
  (let [builder (EnableXpnHostProjectRequest/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^EnableXpnHostProjectRequest arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg)}
                (.hasRequestId arg) (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.compute.v1/EnableXpnHostProjectRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA request message for Projects.EnableXpnHost. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.EnableXpnHostProjectRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/EnableXpnHostProjectRequest}
   [:project
    {:getter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>\nstring project = 227560217 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"project\"];\n</code>\n\n@return The project.",
     :setter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>\nstring project = 227560217 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"project\"];\n</code>\n\n@param value The project to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nAn optional request ID to identify requests. Specify a unique request ID so\nthat if you must retry your request, the server will know to ignore the\nrequest if it has already been completed.\n\nFor example, consider a situation where you make an initial request and\nthe request times out. If you make the request again with the same\nrequest ID, the server can check if original operation with the same\nrequest ID was received, and if so, will ignore the second request. This\nprevents clients from accidentally creating duplicate commitments.\n\nThe request ID must be\na valid UUID with the exception that zero UUID is not supported\n(00000000-0000-0000-0000-000000000000).\n</pre>\n\n<code>optional string request_id = 37109963;</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nAn optional request ID to identify requests. Specify a unique request ID so\nthat if you must retry your request, the server will know to ignore the\nrequest if it has already been completed.\n\nFor example, consider a situation where you make an initial request and\nthe request times out. If you make the request again with the same\nrequest ID, the server can check if original operation with the same\nrequest ID was received, and if so, will ignore the second request. This\nprevents clients from accidentally creating duplicate commitments.\n\nThe request ID must be\na valid UUID with the exception that zero UUID is not supported\n(00000000-0000-0000-0000-000000000000).\n</pre>\n\n<code>optional string request_id = 37109963;</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.EnableXpnHostProjectRequest"
                          {:gcp.compute.v1/EnableXpnHostProjectRequest schema})