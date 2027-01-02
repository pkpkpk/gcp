;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Data
  {:doc "Protobuf type `google.cloud.compute.v1.Data`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Data"
   :gcp.dev/certification
     {:base-seed 1798842823434
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842823434 :standard 1798842823435 :stress 1798842823436}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:43.437610354Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Data Data$Builder]))

(declare from-edn to-edn)

(defn ^Data from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Data arg :from-edn)
  (let [builder (Data/newBuilder)]
    (when (some? (get arg :key)) (.setKey builder (get arg :key)))
    (when (some? (get arg :value)) (.setValue builder (get arg :value)))
    (.build builder)))

(defn to-edn
  [^Data arg]
  (when arg
    (let [res (cond-> {}
                (.hasKey arg) (assoc :key (.getKey arg))
                (.hasValue arg) (assoc :value (.getValue arg)))]
      (global/strict! :gcp.compute.v1/Data res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.Data`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Data}
   [:key
    {:optional true,
     :doc
       "[Output Only] A key that provides more detail on the warning being\nreturned. For example, for warnings where there are no results in a list\nrequest for a particular zone, this key might be scope and\nthe key value might be the zone name. Other examples might be a key\nindicating a deprecated resource and a suggested replacement, or a\nwarning about invalid network settings (for example, if an instance\nattempts to perform IP forwarding but is not enabled for IP forwarding).\n\n`optional string key = 106079;`"}
    [:string {:gen/max 1}]]
   [:value
    {:optional true,
     :doc
       "[Output Only] A warning data value corresponding to the key.\n\n`optional string value = 111972721;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.Data" {:gcp.compute.v1/Data schema})