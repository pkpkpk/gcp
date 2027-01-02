;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.TagName
  {:file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.devtools.artifactregistry.v1.TagName"
   :gcp.dev/certification
     {:base-seed 1798842799609
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842799609 :standard 1798842799610 :stress 1798842799611}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:19.619734635Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 TagName TagName$Builder]))

(declare from-edn to-edn)

(defn ^TagName from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/TagName arg :from-edn)
  (let [builder (TagName/newBuilder)]
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :package)) (.setPackage builder (get arg :package)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :repository))
      (.setRepository builder (get arg :repository)))
    (when (some? (get arg :tag)) (.setTag builder (get arg :tag)))
    (.build builder)))

(defn to-edn
  [^TagName arg]
  (when arg
    (let [res (cond-> {:location (.getLocation arg),
                       :package (.getPackage arg),
                       :project (.getProject arg),
                       :repository (.getRepository arg),
                       :tag (.getTag arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.artifact-registry.v1/TagName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.artifact-registry.v1/TagName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]] [:location [:string {:min 1, :gen/max 1}]]
   [:package [:string {:min 1, :gen/max 1}]]
   [:project [:string {:min 1, :gen/max 1}]]
   [:repository [:string {:min 1, :gen/max 1}]]
   [:tag [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.TagName"
                          {:gcp.artifact-registry.v1/TagName schema})