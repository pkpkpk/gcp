;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DisplayDevice
  {:doc
     "<pre>\nA set of Display Device options\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DisplayDevice}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DisplayDevice"
   :gcp.dev/certification
     {:base-seed 1798810100134
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810100134 :standard 1798810100135 :stress 1798810100136}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:20.137261194Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 DisplayDevice DisplayDevice$Builder]))

(declare from-edn to-edn)

(defn ^DisplayDevice from-edn
  [arg]
  (global/strict! :gcp.compute.v1/DisplayDevice arg :from-edn)
  (let [builder (DisplayDevice/newBuilder)]
    (when (some? (get arg :enableDisplay))
      (.setEnableDisplay builder (get arg :enableDisplay)))
    (.build builder)))

(defn to-edn
  [^DisplayDevice arg]
  (when arg
    (let [res (cond-> {}
                (.hasEnableDisplay arg) (assoc :enableDisplay
                                          (.getEnableDisplay arg)))]
      (global/strict! :gcp.compute.v1/DisplayDevice res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA set of Display Device options\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DisplayDevice}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DisplayDevice}
   [:enableDisplay
    {:optional true,
     :getter-doc
       "<pre>\nDefines whether the instance has Display enabled.\n</pre>\n\n<code>optional bool enable_display = 14266886;</code>\n\n@return The enableDisplay.",
     :setter-doc
       "<pre>\nDefines whether the instance has Display enabled.\n</pre>\n\n<code>optional bool enable_display = 14266886;</code>\n\n@param value The enableDisplay to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.compute.v1.DisplayDevice"
                          {:gcp.compute.v1/DisplayDevice schema})