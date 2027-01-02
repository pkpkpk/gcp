;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.MachineTypesScopedList
  {:doc "Protobuf type `google.cloud.compute.v1.MachineTypesScopedList`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.MachineTypesScopedList"
   :gcp.dev/certification
     {:base-seed 1798842829198
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842829198 :standard 1798842829199 :stress 1798842829200}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:49.216122714Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.compute.v1.MachineType :as MachineType]
            [gcp.compute.v1.Warning :as Warning]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 MachineTypesScopedList
            MachineTypesScopedList$Builder]))

(declare from-edn to-edn)

(defn ^MachineTypesScopedList from-edn
  [arg]
  (global/strict! :gcp.compute.v1/MachineTypesScopedList arg :from-edn)
  (let [builder (MachineTypesScopedList/newBuilder)]
    (when (seq (get arg :machineTypes))
      (.addAllMachineTypes builder
                           (mapv MachineType/from-edn (get arg :machineTypes))))
    (when (some? (get arg :warning))
      (.setWarning builder (Warning/from-edn (get arg :warning))))
    (.build builder)))

(defn to-edn
  [^MachineTypesScopedList arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getMachineTypesList arg))
                  (assoc :machineTypes
                    (mapv MachineType/to-edn (.getMachineTypesList arg)))
                (.hasWarning arg) (assoc :warning
                                    (Warning/to-edn (.getWarning arg))))]
      (global/strict! :gcp.compute.v1/MachineTypesScopedList res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.MachineTypesScopedList`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/MachineTypesScopedList}
   [:machineTypes
    {:optional true,
     :doc
       "[Output Only] A list of machine types contained in this scope.\n\n`repeated .google.cloud.compute.v1.MachineType machine_types = 79720065;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/MachineType]]
   [:warning
    {:optional true,
     :doc
       "[Output Only] An informational warning that appears when the machine types\nlist is empty.\n\n`optional .google.cloud.compute.v1.Warning warning = 50704284;`"}
    :gcp.compute.v1/Warning]])

(global/include-registry! "gcp.compute.v1.MachineTypesScopedList"
                          {:gcp.compute.v1/MachineTypesScopedList schema})