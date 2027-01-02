;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.Metadata
  {:doc "Metadata for a chunk."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.Metadata"
   :gcp.dev/certification
     {:base-seed 1798888671662
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888671662 :standard 1798888671663 :stress 1798888671664}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:51.684905648Z"}}
  (:refer-clojure :only
                  [assoc byte-array cond-> declare defn fn get into let map seq
                   simple-keyword? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types Metadata Metadata$Builder]))

(declare from-edn to-edn)

(defn ^Metadata from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/Metadata arg :from-edn)
  (let [builder (Metadata/builder)]
    (when (seq (get arg :attributes))
      (.attributes builder
                   (into {}
                         (map (fn [[k v]] [(clojure.core/name k)
                                           (byte-array v)]))
                         (get arg :attributes))))
    (.build builder)))

(defn to-edn
  [^Metadata arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.attributes arg))
                  (assoc :attributes
                    (when (.isPresent (.attributes arg))
                      (into {}
                            (map (fn [[k v]] [(clojure.core/keyword k)
                                              (clojure.core/vec v)]))
                            (.get (.attributes arg))))))]
      (global/strict! :gcp.agentplatform.types/Metadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Metadata for a chunk.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/Metadata}
   [:attributes
    {:optional true,
     :doc
       "Setter for attributes.\n\nattributes: Optional. Attributes attached to the data. The keys have semantic conventions\nand the consumers of the attributes should know how to deserialize the value bytes based on\nthe keys."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:sequential {:min 1, :gen/max 2} :byte]]]])

(global/include-registry! "gcp.agentplatform.types.Metadata"
                          {:gcp.agentplatform.types/Metadata schema})