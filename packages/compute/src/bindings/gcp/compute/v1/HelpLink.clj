;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.HelpLink
  {:doc
     "<pre>\nDescribes a URL link.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.HelpLink}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.HelpLink"
   :gcp.dev/certification
     {:base-seed 1798810101288
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810101288 :standard 1798810101289 :stress 1798810101290}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:21.291560670Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 HelpLink HelpLink$Builder]))

(declare from-edn to-edn)

(defn ^HelpLink from-edn
  [arg]
  (global/strict! :gcp.compute.v1/HelpLink arg :from-edn)
  (let [builder (HelpLink/newBuilder)]
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :url)) (.setUrl builder (get arg :url)))
    (.build builder)))

(defn to-edn
  [^HelpLink arg]
  (when arg
    (let [res (cond-> {}
                (.hasDescription arg) (assoc :description (.getDescription arg))
                (.hasUrl arg) (assoc :url (.getUrl arg)))]
      (global/strict! :gcp.compute.v1/HelpLink res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDescribes a URL link.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.HelpLink}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/HelpLink}
   [:description
    {:optional true,
     :getter-doc
       "<pre>\nDescribes what the link offers.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@return The description.",
     :setter-doc
       "<pre>\nDescribes what the link offers.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:url
    {:optional true,
     :getter-doc
       "<pre>\nThe URL of the link.\n</pre>\n\n<code>optional string url = 116079;</code>\n\n@return The url.",
     :setter-doc
       "<pre>\nThe URL of the link.\n</pre>\n\n<code>optional string url = 116079;</code>\n\n@param value The url to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.HelpLink"
                          {:gcp.compute.v1/HelpLink schema})