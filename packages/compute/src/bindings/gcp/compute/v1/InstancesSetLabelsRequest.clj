;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesSetLabelsRequest
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesSetLabelsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesSetLabelsRequest"
   :gcp.dev/certification
     {:base-seed 1798810099977
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810099977 :standard 1798810099978 :stress 1798810099979}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:19.982575948Z"}}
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
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesSetLabelsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesSetLabelsRequest}
   [:labelFingerprint
    {:optional true,
     :getter-doc
       "<pre>\nFingerprint of the previous set of labels for this resource,\nused to prevent conflicts. Provide the latest fingerprint value when making\na request to add or change labels.\n</pre>\n\n<code>optional string label_fingerprint = 178124825;</code>\n\n@return The labelFingerprint.",
     :setter-doc
       "<pre>\nFingerprint of the previous set of labels for this resource,\nused to prevent conflicts. Provide the latest fingerprint value when making\na request to add or change labels.\n</pre>\n\n<code>optional string label_fingerprint = 178124825;</code>\n\n@param value The labelFingerprint to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:labels
    {:optional true,
     :getter-doc "<code>map&lt;string, string&gt; labels = 500195327;</code>",
     :setter-doc "<code>map&lt;string, string&gt; labels = 500195327;</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.compute.v1.InstancesSetLabelsRequest"
                          {:gcp.compute.v1/InstancesSetLabelsRequest schema})