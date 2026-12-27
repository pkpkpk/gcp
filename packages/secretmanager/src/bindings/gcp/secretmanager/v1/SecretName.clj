;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.SecretName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.cloud.secretmanager.v1.SecretName"
   :gcp.dev/certification
     {:base-seed 1798408900257
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798408900257 :standard 1798408900258 :stress 1798408900259}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:01:43.479703225Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 SecretName SecretName$Builder
            SecretName$ProjectLocationSecretBuilder]))

(declare from-edn to-edn)

(defn ^SecretName from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/SecretName arg :from-edn)
  (let [builder (SecretName/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :secret)) (.setSecret builder (get arg :secret)))
    (.build builder)))

(defn to-edn
  [^SecretName arg]
  {:post [(global/strict! :gcp.secretmanager.v1/SecretName % :to-edn)]}
  (when arg
    (cond-> {:project (.getProject arg), :secret (.getSecret arg)}
      (seq (.getFieldValuesMap arg))
        (assoc :fieldValuesMap
          (into {} (map (fn [[k v]] [(keyword k) v])) (.getFieldValuesMap arg)))
      (some->> (.getLocation arg)
               (not= ""))
        (assoc :location (.getLocation arg)))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.secretmanager.v1/SecretName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:location {:optional true, :read-only? true} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:secret {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.SecretName"
                          {:gcp.secretmanager.v1/SecretName schema})