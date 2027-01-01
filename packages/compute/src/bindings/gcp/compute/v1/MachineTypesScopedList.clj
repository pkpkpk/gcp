;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.MachineTypesScopedList
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.MachineTypesScopedList}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.MachineTypesScopedList"
   :gcp.dev/certification
     {:base-seed 1798810102642
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810102642 :standard 1798810102643 :stress 1798810102644}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:22.660092301Z"}}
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
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.MachineTypesScopedList}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/MachineTypesScopedList}
   [:machineTypes
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] A list of machine types contained in this scope.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.MachineType machine_types = 79720065;</code>",
     :setter-doc
       "<pre>\n[Output Only] A list of machine types contained in this scope.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.MachineType machine_types = 79720065;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/MachineType]]
   [:warning
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] An informational warning that appears when the machine types\nlist is empty.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Warning warning = 50704284;</code>\n\n@return The warning.",
     :setter-doc
       "<pre>\n[Output Only] An informational warning that appears when the machine types\nlist is empty.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Warning warning = 50704284;</code>"}
    :gcp.compute.v1/Warning]])

(global/include-registry! "gcp.compute.v1.MachineTypesScopedList"
                          {:gcp.compute.v1/MachineTypesScopedList schema})