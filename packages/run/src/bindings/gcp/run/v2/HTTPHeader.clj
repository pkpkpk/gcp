;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.HTTPHeader
  {:doc
     "HTTPHeader describes a custom header to be used in HTTP probes\n\nProtobuf type `google.cloud.run.v2.HTTPHeader`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.HTTPHeader"
   :gcp.dev/certification
     {:base-seed 1798842881018
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842881018 :standard 1798842881019 :stress 1798842881020}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:41.021808272Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 HTTPHeader HTTPHeader$Builder]))

(declare from-edn to-edn)

(defn ^HTTPHeader from-edn
  [arg]
  (global/strict! :gcp.run.v2/HTTPHeader arg :from-edn)
  (let [builder (HTTPHeader/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :value)) (.setValue builder (get arg :value)))
    (.build builder)))

(defn to-edn
  [^HTTPHeader arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getValue arg)
                         (not= ""))
                  (assoc :value (.getValue arg)))]
      (global/strict! :gcp.run.v2/HTTPHeader res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "HTTPHeader describes a custom header to be used in HTTP probes\n\nProtobuf type `google.cloud.run.v2.HTTPHeader`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/HTTPHeader}
   [:name
    {:doc
       "Required. The header field name\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:value
    {:optional true,
     :doc
       "Optional. The header field value\n\n`string value = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.HTTPHeader"
                          {:gcp.run.v2/HTTPHeader schema})