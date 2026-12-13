;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.DocumentName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.developers.knowledge.v1.DocumentName"
   :gcp.dev/certification
     {:base-seed 1797169757809
      :manifest "3e3b1b62-a116-5a3d-a366-d47cf5a317c4"
      :passed-stages
        {:smoke 1797169757809 :standard 1797169757810 :stress 1797169757811}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T13:49:18.618605764Z"}}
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