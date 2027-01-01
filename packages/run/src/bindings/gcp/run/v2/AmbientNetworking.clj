;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.AmbientNetworking
  {:doc
     "<pre>\nConfiguration for Ambient Networking.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.AmbientNetworking}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.AmbientNetworking"
   :gcp.dev/certification
     {:base-seed 1798637206358
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637206358 :standard 1798637206359 :stress 1798637206360}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:46.361586110Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 AmbientNetworking AmbientNetworking$Builder
            AmbientScope]))

(declare from-edn to-edn)

(defn ^AmbientNetworking from-edn
  [arg]
  (global/strict! :gcp.run.v2/AmbientNetworking arg :from-edn)
  (let [builder (AmbientNetworking/newBuilder)]
    (when (some? (get arg :ambientScope))
      (.setAmbientScope builder (AmbientScope/valueOf (get arg :ambientScope))))
    (when (some? (get arg :enabled)) (.setEnabled builder (get arg :enabled)))
    (.build builder)))

(defn to-edn
  [^AmbientNetworking arg]
  (when arg
    (let [res (cond-> {}
                (.getAmbientScope arg) (assoc :ambientScope
                                         (.name (.getAmbientScope arg)))
                (.hasEnabled arg) (assoc :enabled (.getEnabled arg)))]
      (global/strict! :gcp.run.v2/AmbientNetworking res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nConfiguration for Ambient Networking.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.AmbientNetworking}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/AmbientNetworking}
   [:ambientScope
    {:optional true,
     :getter-doc
       "<pre>\nThe ambient networking scope of the instance.\n</pre>\n\n<code>.google.cloud.run.v2.AmbientScope ambient_scope = 2;</code>\n\n@return The ambientScope.",
     :setter-doc
       "<pre>\nThe ambient networking scope of the instance.\n</pre>\n\n<code>.google.cloud.run.v2.AmbientScope ambient_scope = 2;</code>\n\n@param value The ambientScope to set.\n@return This builder for chaining."}
    [:enum {:closed true} "AMBIENT_SCOPE_UNSPECIFIED" "AMBIENT_SCOPE_REGIONAL"
     "AMBIENT_SCOPE_GLOBAL"]]
   [:enabled
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Whether ambient networking is enabled.\n</pre>\n\n<code>optional bool enabled = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The enabled.",
     :setter-doc
       "<pre>\nOptional. Whether ambient networking is enabled.\n</pre>\n\n<code>optional bool enabled = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The enabled to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.run.v2.AmbientNetworking"
                          {:gcp.run.v2/AmbientNetworking schema})