;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.DocumentName
  {:file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.developers.knowledge.v1.DocumentName"
   :gcp.dev/certification
     {:base-seed 1798842836144
      :manifest "048ee4b0-fd83-5119-bc12-9fa0ae8c6ef5"
      :passed-stages
        {:smoke 1798842836144 :standard 1798842836145 :stress 1798842836146}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:56.150856526Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.developers.knowledge.v1 DocumentName
            DocumentName$Builder]))

(declare from-edn to-edn)

(defn ^DocumentName from-edn
  [arg]
  (global/strict! :gcp.developer-knowledge.v1/DocumentName arg :from-edn)
  (let [builder (DocumentName/newBuilder)]
    (when (some? (get arg :document))
      (.setDocument builder (get arg :document)))
    (.build builder)))

(defn to-edn
  [^DocumentName arg]
  (when arg
    (let [res (cond-> {:document (.getDocument arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.developer-knowledge.v1/DocumentName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.developer-knowledge.v1/DocumentName}
   [:document [:string {:min 1, :gen/max 1}]]
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.developer-knowledge.v1.DocumentName"
                          {:gcp.developer-knowledge.v1/DocumentName schema})