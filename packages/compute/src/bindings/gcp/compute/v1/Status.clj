;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Status
  {:doc
     "<pre>\nThe `Status` type defines a logical error model that is suitable for\ndifferent programming environments, including REST APIs and RPC APIs. It is\nused by [gRPC](https://github.com/grpc). Each `Status` message contains\nthree pieces of data: error code, error message, and error details.\n\nYou can find out more about this error model and how to work with it in the\n[API Design Guide](https://cloud.google.com/apis/design/errors).\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Status}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Status"
   :gcp.dev/certification
     {:base-seed 1798810097790
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810097790 :standard 1798810097791 :stress 1798810097792}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:17.805202535Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Status Status$Builder]
           [com.google.protobuf Any]))

(declare from-edn to-edn)

(defn ^Status from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Status arg :from-edn)
  (let [builder (Status/newBuilder)]
    (when (some? (get arg :code)) (.setCode builder (int (get arg :code))))
    (when (seq (get arg :details))
      (.addAllDetails builder (mapv protobuf/Any-from-edn (get arg :details))))
    (when (some? (get arg :message)) (.setMessage builder (get arg :message)))
    (.build builder)))

(defn to-edn
  [^Status arg]
  (when arg
    (let [res (cond-> {}
                (.hasCode arg) (assoc :code (.getCode arg))
                (seq (.getDetailsList arg)) (assoc :details
                                              (mapv protobuf/Any-to-edn
                                                (.getDetailsList arg)))
                (.hasMessage arg) (assoc :message (.getMessage arg)))]
      (global/strict! :gcp.compute.v1/Status res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe `Status` type defines a logical error model that is suitable for\ndifferent programming environments, including REST APIs and RPC APIs. It is\nused by [gRPC](https://github.com/grpc). Each `Status` message contains\nthree pieces of data: error code, error message, and error details.\n\nYou can find out more about this error model and how to work with it in the\n[API Design Guide](https://cloud.google.com/apis/design/errors).\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Status}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Status}
   [:code
    {:optional true,
     :getter-doc
       "<pre>\nThe status code, which should be an enum value of google.rpc.Code.\n</pre>\n\n<code>optional int32 code = 3059181;</code>\n\n@return The code.",
     :setter-doc
       "<pre>\nThe status code, which should be an enum value of google.rpc.Code.\n</pre>\n\n<code>optional int32 code = 3059181;</code>\n\n@param value The code to set.\n@return This builder for chaining."}
    :i32]
   [:details
    {:optional true,
     :getter-doc
       "<pre>\nA list of messages that carry the error details.  There is a common set of\nmessage types for APIs to use.\n</pre>\n\n<code>repeated .google.protobuf.Any details = 483979842;</code>",
     :setter-doc
       "<pre>\nA list of messages that carry the error details.  There is a common set of\nmessage types for APIs to use.\n</pre>\n\n<code>repeated .google.protobuf.Any details = 483979842;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.foreign.com.google.protobuf/Any]]
   [:message
    {:optional true,
     :getter-doc
       "<pre>\nA developer-facing error message, which should be in English. Any\nuser-facing error message should be localized and sent in the\ngoogle.rpc.Status.details field, or localized by the client.\n</pre>\n\n<code>optional string message = 418054151;</code>\n\n@return The message.",
     :setter-doc
       "<pre>\nA developer-facing error message, which should be in English. Any\nuser-facing error message should be localized and sent in the\ngoogle.rpc.Status.details field, or localized by the client.\n</pre>\n\n<code>optional string message = 418054151;</code>\n\n@param value The message to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.Status"
                          {:gcp.compute.v1/Status schema})