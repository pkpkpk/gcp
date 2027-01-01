;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.LocalizedMessage
  {:doc
     "<pre>\nProvides a localized error message that is safe to return to the user\nwhich can be attached to an RPC error.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.LocalizedMessage}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.LocalizedMessage"
   :gcp.dev/certification
     {:base-seed 1798810101346
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810101346 :standard 1798810101347 :stress 1798810101348}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:21.349207462Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 LocalizedMessage
            LocalizedMessage$Builder]))

(declare from-edn to-edn)

(defn ^LocalizedMessage from-edn
  [arg]
  (global/strict! :gcp.compute.v1/LocalizedMessage arg :from-edn)
  (let [builder (LocalizedMessage/newBuilder)]
    (when (some? (get arg :locale)) (.setLocale builder (get arg :locale)))
    (when (some? (get arg :message)) (.setMessage builder (get arg :message)))
    (.build builder)))

(defn to-edn
  [^LocalizedMessage arg]
  (when arg
    (let [res (cond-> {}
                (.hasLocale arg) (assoc :locale (.getLocale arg))
                (.hasMessage arg) (assoc :message (.getMessage arg)))]
      (global/strict! :gcp.compute.v1/LocalizedMessage res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nProvides a localized error message that is safe to return to the user\nwhich can be attached to an RPC error.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.LocalizedMessage}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/LocalizedMessage}
   [:locale
    {:optional true,
     :getter-doc
       "<pre>\nThe locale used following the specification defined at\nhttps://www.rfc-editor.org/rfc/bcp/bcp47.txt.\nExamples are: \"en-US\", \"fr-CH\", \"es-MX\"\n</pre>\n\n<code>optional string locale = 513150554;</code>\n\n@return The locale.",
     :setter-doc
       "<pre>\nThe locale used following the specification defined at\nhttps://www.rfc-editor.org/rfc/bcp/bcp47.txt.\nExamples are: \"en-US\", \"fr-CH\", \"es-MX\"\n</pre>\n\n<code>optional string locale = 513150554;</code>\n\n@param value The locale to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:message
    {:optional true,
     :getter-doc
       "<pre>\nThe localized error message in the above locale.\n</pre>\n\n<code>optional string message = 418054151;</code>\n\n@return The message.",
     :setter-doc
       "<pre>\nThe localized error message in the above locale.\n</pre>\n\n<code>optional string message = 418054151;</code>\n\n@param value The message to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.LocalizedMessage"
                          {:gcp.compute.v1/LocalizedMessage schema})