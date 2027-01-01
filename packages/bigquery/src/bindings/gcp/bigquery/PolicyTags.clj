;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.PolicyTags
  {:doc nil
   :file-git-sha "e17ad6f3b917cc04d2433378494d5680121c4457"
   :fqcn "com.google.cloud.bigquery.PolicyTags"
   :gcp.dev/certification
     {:base-seed 1798637182221
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637182221 :standard 1798637182222 :stress 1798637182223}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:22.225601856Z"}}
  (:refer-clojure :only [cond-> declare defn get let seq when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery PolicyTags PolicyTags$Builder]))

(declare from-edn to-edn)

(defn ^PolicyTags from-edn
  [arg]
  (global/strict! :gcp.bigquery/PolicyTags arg :from-edn)
  (let [builder (PolicyTags/newBuilder)]
    (when (seq (get arg :names)) (.setNames builder (seq (get arg :names))))
    (.build builder)))

(defn to-edn
  [^PolicyTags arg]
  (when arg
    (let [res (cond-> {:names (seq (.getNames arg))})]
      (global/strict! :gcp.bigquery/PolicyTags res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/PolicyTags}
   [:names {:getter-doc nil, :setter-doc nil}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.bigquery.PolicyTags"
                          {:gcp.bigquery/PolicyTags schema})