;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.SecretVersionName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.cloud.secretmanager.v1.SecretVersionName"
   :gcp.dev/certification
     {:base-seed 1798637267149
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637267149 :standard 1798637267150 :stress 1798637267151}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:47.156270988Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 SecretVersionName
            SecretVersionName$Builder
            SecretVersionName$ProjectLocationSecretSecretVersionBuilder]))

(declare from-edn to-edn)

(defn ^SecretVersionName from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/SecretVersionName arg :from-edn)
  (let [builder (SecretVersionName/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :secret)) (.setSecret builder (get arg :secret)))
    (when (some? (get arg :secretVersion))
      (.setSecretVersion builder (get arg :secretVersion)))
    (.build builder)))

(defn to-edn
  [^SecretVersionName arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg),
                       :secret (.getSecret arg),
                       :secretVersion (.getSecretVersion arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg)))
                (some->> (.getLocation arg)
                         (not= ""))
                  (assoc :location (.getLocation arg)))]
      (global/strict! :gcp.secretmanager.v1/SecretVersionName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.secretmanager.v1/SecretVersionName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:location {:optional true, :read-only? true} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:secret {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:secretVersion {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.SecretVersionName"
                          {:gcp.secretmanager.v1/SecretVersionName schema})