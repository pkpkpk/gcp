;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesScopedList
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesScopedList}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesScopedList"
   :gcp.dev/certification
     {:base-seed 1798810100771
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810100771 :standard 1798810100772 :stress 1798810100773}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:20.935235044Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.compute.v1.Instance :as Instance]
            [gcp.compute.v1.Warning :as Warning]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstancesScopedList
            InstancesScopedList$Builder]))

(declare from-edn to-edn)

(defn ^InstancesScopedList from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstancesScopedList arg :from-edn)
  (let [builder (InstancesScopedList/newBuilder)]
    (when (seq (get arg :instances))
      (.addAllInstances builder (mapv Instance/from-edn (get arg :instances))))
    (when (some? (get arg :warning))
      (.setWarning builder (Warning/from-edn (get arg :warning))))
    (.build builder)))

(defn to-edn
  [^InstancesScopedList arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getInstancesList arg)) (assoc :instances
                                                (mapv Instance/to-edn
                                                  (.getInstancesList arg)))
                (.hasWarning arg) (assoc :warning
                                    (Warning/to-edn (.getWarning arg))))]
      (global/strict! :gcp.compute.v1/InstancesScopedList res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesScopedList}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesScopedList}
   [:instances
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] A list of instances contained in this scope.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Instance instances = 29097598;</code>",
     :setter-doc
       "<pre>\n[Output Only] A list of instances contained in this scope.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Instance instances = 29097598;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Instance]]
   [:warning
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Informational warning which replaces the list of instances\nwhen the list is empty.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Warning warning = 50704284;</code>\n\n@return The warning.",
     :setter-doc
       "<pre>\n[Output Only] Informational warning which replaces the list of instances\nwhen the list is empty.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Warning warning = 50704284;</code>"}
    :gcp.compute.v1/Warning]])

(global/include-registry! "gcp.compute.v1.InstancesScopedList"
                          {:gcp.compute.v1/InstancesScopedList schema})