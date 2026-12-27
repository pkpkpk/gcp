;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.EncryptionConfiguration
  {:doc nil
   :file-git-sha "36af39e222ccf992d15ddbf82148b98e377b40f3"
   :fqcn "com.google.cloud.bigquery.EncryptionConfiguration"
   :gcp.dev/certification
     {:base-seed 1798404761182
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798404761182 :standard 1798404761183 :stress 1798404761184}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:52:42.528876548Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery EncryptionConfiguration
            EncryptionConfiguration$Builder]))

(declare from-edn to-edn)

(defn ^EncryptionConfiguration from-edn
  [arg]
  (global/strict! :gcp.bigquery/EncryptionConfiguration arg :from-edn)
  (let [builder (EncryptionConfiguration/newBuilder)]
    (when (some? (get arg :kmsKeyName))
      (.setKmsKeyName builder (get arg :kmsKeyName)))
    (.build builder)))

(defn to-edn
  [^EncryptionConfiguration arg]
  {:post [(global/strict! :gcp.bigquery/EncryptionConfiguration % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getKmsKeyName arg)
               (not= ""))
        (assoc :kmsKeyName (.getKmsKeyName arg)))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/EncryptionConfiguration}
   [:kmsKeyName {:optional true, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.bigquery.EncryptionConfiguration"
                          {:gcp.bigquery/EncryptionConfiguration schema})