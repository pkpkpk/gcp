;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.OperationsScopedList
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.OperationsScopedList}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.OperationsScopedList"
   :gcp.dev/certification
     {:base-seed 1798810107677
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810107677 :standard 1798810107678 :stress 1798810107679}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:27.721678859Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.compute.v1.Operation :as Operation]
            [gcp.compute.v1.Warning :as Warning]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 OperationsScopedList
            OperationsScopedList$Builder]))

(declare from-edn to-edn)

(defn ^OperationsScopedList from-edn
  [arg]
  (global/strict! :gcp.compute.v1/OperationsScopedList arg :from-edn)
  (let [builder (OperationsScopedList/newBuilder)]
    (when (seq (get arg :operations))
      (.addAllOperations builder
                         (mapv Operation/from-edn (get arg :operations))))
    (when (some? (get arg :warning))
      (.setWarning builder (Warning/from-edn (get arg :warning))))
    (.build builder)))

(defn to-edn
  [^OperationsScopedList arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getOperationsList arg)) (assoc :operations
                                                 (mapv Operation/to-edn
                                                   (.getOperationsList arg)))
                (.hasWarning arg) (assoc :warning
                                    (Warning/to-edn (.getWarning arg))))]
      (global/strict! :gcp.compute.v1/OperationsScopedList res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.OperationsScopedList}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/OperationsScopedList}
   [:operations
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] A list of operations contained in this scope.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Operation operations = 4184044;</code>",
     :setter-doc
       "<pre>\n[Output Only] A list of operations contained in this scope.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Operation operations = 4184044;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Operation]]
   [:warning
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Informational warning which replaces the list of operations\nwhen the list is empty.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Warning warning = 50704284;</code>\n\n@return The warning.",
     :setter-doc
       "<pre>\n[Output Only] Informational warning which replaces the list of operations\nwhen the list is empty.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Warning warning = 50704284;</code>"}
    :gcp.compute.v1/Warning]])

(global/include-registry! "gcp.compute.v1.OperationsScopedList"
                          {:gcp.compute.v1/OperationsScopedList schema})