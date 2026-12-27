;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.AmbientNetworking
  {:doc
     "<pre>\nConfiguration for Ambient Networking.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.AmbientNetworking}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.AmbientNetworking"
   :gcp.dev/certification
     {:base-seed 1798408254954
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408254954 :standard 1798408254955 :stress 1798408254956}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:50:57.824878793Z"}}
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
  {:post [(global/strict! :gcp.run.v2/AmbientNetworking % :to-edn)]}
  (when arg
    (cond-> {}
      (.getAmbientScope arg) (assoc :ambientScope
                               (.name (.getAmbientScope arg)))
      (.hasEnabled arg) (assoc :enabled (.getEnabled arg)))))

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