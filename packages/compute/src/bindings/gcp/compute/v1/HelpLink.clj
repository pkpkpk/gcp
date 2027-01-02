;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.HelpLink
  {:doc
     "Describes a URL link.\n\nProtobuf type `google.cloud.compute.v1.HelpLink`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.HelpLink"
   :gcp.dev/certification
     {:base-seed 1798842827739
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842827739 :standard 1798842827740 :stress 1798842827741}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:47.742636381Z"}}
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
      "Describes a URL link.\n\nProtobuf type `google.cloud.compute.v1.HelpLink`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/HelpLink}
   [:description
    {:optional true,
     :doc
       "Describes what the link offers.\n\n`optional string description = 422937596;`"}
    [:string {:gen/max 1}]]
   [:url
    {:optional true,
     :doc "The URL of the link.\n\n`optional string url = 116079;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.HelpLink"
                          {:gcp.compute.v1/HelpLink schema})