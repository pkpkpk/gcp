;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.CryptoKeyName
  {:doc nil
   :file-git-sha "57129235c894855b12d94a2ea15539e924ce7ad5"
   :fqcn "com.google.cloud.secretmanager.v1.CryptoKeyName"
   :gcp.dev/certification
     {:base-seed 1798637266432
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637266432 :standard 1798637266433 :stress 1798637266434}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:46.438627005Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 CryptoKeyName
            CryptoKeyName$Builder]))

(declare from-edn to-edn)

(defn ^CryptoKeyName from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/CryptoKeyName arg :from-edn)
  (let [builder (CryptoKeyName/newBuilder)]
    (when (some? (get arg :cryptoKey))
      (.setCryptoKey builder (get arg :cryptoKey)))
    (when (some? (get arg :keyRing)) (.setKeyRing builder (get arg :keyRing)))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^CryptoKeyName arg]
  (when arg
    (let [res (cond-> {:cryptoKey (.getCryptoKey arg),
                       :keyRing (.getKeyRing arg),
                       :location (.getLocation arg),
                       :project (.getProject arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.secretmanager.v1/CryptoKeyName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.secretmanager.v1/CryptoKeyName}
   [:cryptoKey {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:keyRing {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.CryptoKeyName"
                          {:gcp.secretmanager.v1/CryptoKeyName schema})