;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.DocumentName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.developers.knowledge.v1.DocumentName"
   :gcp.dev/certification
     {:base-seed 1798405067232
      :manifest "048ee4b0-fd83-5119-bc12-9fa0ae8c6ef5"
      :passed-stages
        {:smoke 1798405067232 :standard 1798405067233 :stress 1798405067234}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:57:49.991880501Z"}}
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
  {:post [(global/strict! :gcp.developer-knowledge.v1/DocumentName % :to-edn)]}
  (when arg
    (cond-> {:document (.getDocument arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.developer-knowledge.v1/DocumentName}
   [:document {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.developer-knowledge.v1.DocumentName"
                          {:gcp.developer-knowledge.v1/DocumentName schema})