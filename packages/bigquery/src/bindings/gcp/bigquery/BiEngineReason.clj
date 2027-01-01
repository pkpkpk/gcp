;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.BiEngineReason
  {:doc nil
   :file-git-sha "f4502aa716b19dd5836c19ac14e3167601e7f8a3"
   :fqcn "com.google.cloud.bigquery.BiEngineReason"
   :gcp.dev/certification
     {:base-seed 1798637191089
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637191089 :standard 1798637191090 :stress 1798637191091}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:31.094098392Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery BiEngineReason BiEngineReason$Builder]))

(declare from-edn to-edn)

(defn ^BiEngineReason from-edn
  [arg]
  (global/strict! :gcp.bigquery/BiEngineReason arg :from-edn)
  (let [builder (BiEngineReason/newBuilder)]
    (when (some? (get arg :code)) (.setCode builder (get arg :code)))
    (when (some? (get arg :message)) (.setMessage builder (get arg :message)))
    (.build builder)))

(defn to-edn
  [^BiEngineReason arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getCode arg)
                         (not= ""))
                  (assoc :code (.getCode arg))
                (some->> (.getMessage arg)
                         (not= ""))
                  (assoc :message (.getMessage arg)))]
      (global/strict! :gcp.bigquery/BiEngineReason res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/BiEngineReason}
   [:code
    {:optional true,
     :getter-doc
       "High-level BI Engine reason for partial or disabled acceleration.\n\n@return value or {@code null} for none",
     :setter-doc
       "High-level BI Engine reason for partial or disabled acceleration.\n\n@param code code or {@code null} for none"}
    [:string {:min 1, :gen/max 1}]]
   [:message
    {:optional true,
     :getter-doc
       "Free form human-readable reason for partial or disabled acceleration.\n\n@return value or {@code null} for none",
     :setter-doc
       "Free form human-readable reason for partial or disabled acceleration.\n\n@param message message or {@code null} for none"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.bigquery.BiEngineReason"
                          {:gcp.bigquery/BiEngineReason schema})