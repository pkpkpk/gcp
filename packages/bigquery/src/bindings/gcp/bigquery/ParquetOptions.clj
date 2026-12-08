;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.ParquetOptions
  {:doc nil
   :file-git-sha "e62879504b96a68b77f3dbb0796001fe2a89d122"
   :fqcn "com.google.cloud.bigquery.ParquetOptions"
   :gcp.dev/certification
     {:base-seed 1796744953232
      :manifest "27bdcb22-0283-5b0c-8fb3-ca87c9caf408"
      :passed-stages
        {:smoke 1796744953232 :standard 1796744953233 :stress 1796744953234}
      :protocol-hash
        "5186199d8f30ae372fbee3872a8b87e4cea4e0bffe05c322afd7ce8927164b9d"
      :timestamp "2026-12-08T15:49:14.788664515Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery ParquetOptions ParquetOptions$Builder]))

(declare from-edn to-edn)

(defn ^ParquetOptions from-edn
  [arg]
  (global/strict! :gcp.bigquery/ParquetOptions arg :from-edn)
  (let [builder (ParquetOptions/newBuilder)]
    (when (some? (get arg :enableListInference))
      (.setEnableListInference builder (get arg :enableListInference)))
    (when (some? (get arg :enumAsString))
      (.setEnumAsString builder (get arg :enumAsString)))
    (when (some? (get arg :mapTargetType))
      (.setMapTargetType builder (get arg :mapTargetType)))
    (.build builder)))

(defn to-edn
  [^ParquetOptions arg]
  {:post [(global/strict! :gcp.bigquery/ParquetOptions % :to-edn)]}
  (when arg
    (cond-> {:type "PARQUET"}
      (.getEnableListInference arg) (assoc :enableListInference
                                      (.getEnableListInference arg))
      (.getEnumAsString arg) (assoc :enumAsString (.getEnumAsString arg))
      (some->> (.getMapTargetType arg)
               (not= ""))
        (assoc :mapTargetType (.getMapTargetType arg)))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :variant-accessor,
    :gcp/key :gcp.bigquery/ParquetOptions} [:type [:= "PARQUET"]]
   [:enableListInference {:optional true} :boolean]
   [:enumAsString {:optional true} :boolean]
   [:mapTargetType
    {:optional true,
     :getter-doc "Returns how the Parquet map is represented.",
     :setter-doc
       "[Optional] Indicates how to represent a Parquet map if present.\n\n@see <a\n    href=\"https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/tables#maptargettype\">\n    MapTargetType</a>"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.bigquery.ParquetOptions"
                          {:gcp.bigquery/ParquetOptions schema})