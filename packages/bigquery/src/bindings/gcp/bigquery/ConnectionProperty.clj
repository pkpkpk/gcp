;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.ConnectionProperty
  {:file-git-sha "5410f6bbd78031621045db8ac9f56dc8ab6bb837"
   :fqcn "com.google.cloud.bigquery.ConnectionProperty"
   :gcp.dev/certification
     {:base-seed 1798842803447
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798842803447 :standard 1798842803448 :stress 1798842803449}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:23.450730576Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery ConnectionProperty
            ConnectionProperty$Builder]))

(declare from-edn to-edn)

(defn ^ConnectionProperty from-edn
  [arg]
  (global/strict! :gcp.bigquery/ConnectionProperty arg :from-edn)
  (let [builder (ConnectionProperty/newBuilder)]
    (when (some? (get arg :key)) (.setKey builder (get arg :key)))
    (when (some? (get arg :value)) (.setValue builder (get arg :value)))
    (.build builder)))

(defn to-edn
  [^ConnectionProperty arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getKey arg)
                         (not= ""))
                  (assoc :key (.getKey arg))
                (some->> (.getValue arg)
                         (not= ""))
                  (assoc :value (.getValue arg)))]
      (global/strict! :gcp.bigquery/ConnectionProperty res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/ConnectionProperty}
   [:key
    {:optional true,
     :doc "Return the key of property.",
     :setter-doc "[Required] Name of the connection property to set."}
    [:string {:min 1, :gen/max 1}]]
   [:value
    {:optional true,
     :doc "Return the value of property.",
     :setter-doc "[Required] Value of the connection property."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.bigquery.ConnectionProperty"
                          {:gcp.bigquery/ConnectionProperty schema})