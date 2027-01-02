;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Reference
  {:doc
     "Represents a reference to a resource.\n\nProtobuf type `google.cloud.compute.v1.Reference`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Reference"
   :gcp.dev/certification
     {:base-seed 1798842833334
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842833334 :standard 1798842833335 :stress 1798842833336}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:53.339382027Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Reference Reference$Builder]))

(declare from-edn to-edn)

(defn ^Reference from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Reference arg :from-edn)
  (let [builder (Reference/newBuilder)]
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (when (some? (get arg :referenceType))
      (.setReferenceType builder (get arg :referenceType)))
    (when (some? (get arg :referrer))
      (.setReferrer builder (get arg :referrer)))
    (when (some? (get arg :target)) (.setTarget builder (get arg :target)))
    (.build builder)))

(defn to-edn
  [^Reference arg]
  (when arg
    (let [res (cond-> {}
                (.hasKind arg) (assoc :kind (.getKind arg))
                (.hasReferenceType arg) (assoc :referenceType
                                          (.getReferenceType arg))
                (.hasReferrer arg) (assoc :referrer (.getReferrer arg))
                (.hasTarget arg) (assoc :target (.getTarget arg)))]
      (global/strict! :gcp.compute.v1/Reference res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents a reference to a resource.\n\nProtobuf type `google.cloud.compute.v1.Reference`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Reference}
   [:kind
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Type of the resource. Always compute#reference\nfor references.\n\n`optional string kind = 3292052;`"}
    [:string {:gen/max 1}]]
   [:referenceType
    {:optional true,
     :doc
       "A description of the reference type with no implied semantics. Possible\nvalues include:\n\n1. MEMBER_OF\n\n`optional string reference_type = 247521198;`"}
    [:string {:gen/max 1}]]
   [:referrer
    {:optional true,
     :doc
       "URL of the resource which refers to the target.\n\n`optional string referrer = 351173663;`"}
    [:string {:gen/max 1}]]
   [:target
    {:optional true,
     :doc
       "URL of the resource to which this reference points.\n\n`optional string target = 192835985;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.Reference"
                          {:gcp.compute.v1/Reference schema})