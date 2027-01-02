;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesSetLabelsRequest
  {:doc "Protobuf type `google.cloud.compute.v1.InstancesSetLabelsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesSetLabelsRequest"
   :gcp.dev/certification
     {:base-seed 1798842826391
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842826391 :standard 1798842826392 :stress 1798842826393}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:46.397709317Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstancesSetLabelsRequest
            InstancesSetLabelsRequest$Builder]))

(declare from-edn to-edn)

(defn ^InstancesSetLabelsRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstancesSetLabelsRequest arg :from-edn)
  (let [builder (InstancesSetLabelsRequest/newBuilder)]
    (when (some? (get arg :labelFingerprint))
      (.setLabelFingerprint builder (get arg :labelFingerprint)))
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (.build builder)))

(defn to-edn
  [^InstancesSetLabelsRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasLabelFingerprint arg) (assoc :labelFingerprint
                                             (.getLabelFingerprint arg))
                (seq (.getLabelsMap arg))
                  (assoc :labels (global/keywordize-keys (.getLabelsMap arg))))]
      (global/strict! :gcp.compute.v1/InstancesSetLabelsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.InstancesSetLabelsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesSetLabelsRequest}
   [:labelFingerprint
    {:optional true,
     :doc
       "Fingerprint of the previous set of labels for this resource,\nused to prevent conflicts. Provide the latest fingerprint value when making\na request to add or change labels.\n\n`optional string label_fingerprint = 178124825;`"}
    [:string {:gen/max 1}]]
   [:labels {:optional true, :doc "`map<string, string> labels = 500195327;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.compute.v1.InstancesSetLabelsRequest"
                          {:gcp.compute.v1/InstancesSetLabelsRequest schema})