;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DisksScopedList
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DisksScopedList}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DisksScopedList"
   :gcp.dev/certification
     {:base-seed 1798810106888
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810106888 :standard 1798810106889 :stress 1798810106890}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:26.934764054Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.compute.v1.Disk :as Disk]
            [gcp.compute.v1.Warning :as Warning]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 DisksScopedList
            DisksScopedList$Builder]))

(declare from-edn to-edn)

(defn ^DisksScopedList from-edn
  [arg]
  (global/strict! :gcp.compute.v1/DisksScopedList arg :from-edn)
  (let [builder (DisksScopedList/newBuilder)]
    (when (seq (get arg :disks))
      (.addAllDisks builder (mapv Disk/from-edn (get arg :disks))))
    (when (some? (get arg :warning))
      (.setWarning builder (Warning/from-edn (get arg :warning))))
    (.build builder)))

(defn to-edn
  [^DisksScopedList arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getDisksList arg))
                  (assoc :disks (mapv Disk/to-edn (.getDisksList arg)))
                (.hasWarning arg) (assoc :warning
                                    (Warning/to-edn (.getWarning arg))))]
      (global/strict! :gcp.compute.v1/DisksScopedList res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DisksScopedList}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DisksScopedList}
   [:disks
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] A list of disks contained in this scope.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Disk disks = 95594102;</code>",
     :setter-doc
       "<pre>\n[Output Only] A list of disks contained in this scope.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Disk disks = 95594102;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Disk]]
   [:warning
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Informational warning which replaces the list of disks when\nthe list is empty.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Warning warning = 50704284;</code>\n\n@return The warning.",
     :setter-doc
       "<pre>\n[Output Only] Informational warning which replaces the list of disks when\nthe list is empty.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Warning warning = 50704284;</code>"}
    :gcp.compute.v1/Warning]])

(global/include-registry! "gcp.compute.v1.DisksScopedList"
                          {:gcp.compute.v1/DisksScopedList schema})