;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.SendDiagnosticInterruptInstanceRequest
  {:doc
     "A request message for Instances.SendDiagnosticInterrupt. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.SendDiagnosticInterruptInstanceRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.SendDiagnosticInterruptInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798842835303
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842835303 :standard 1798842835304 :stress 1798842835305}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:55.307534901Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 SendDiagnosticInterruptInstanceRequest
            SendDiagnosticInterruptInstanceRequest$Builder]))

(declare from-edn to-edn)

(defn ^SendDiagnosticInterruptInstanceRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/SendDiagnosticInterruptInstanceRequest
                  arg
                  :from-edn)
  (let [builder (SendDiagnosticInterruptInstanceRequest/newBuilder)]
    (when (some? (get arg :instance))
      (.setInstance builder (get arg :instance)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^SendDiagnosticInterruptInstanceRequest arg]
  (when arg
    (let [res (cond-> {:instance (.getInstance arg),
                       :project (.getProject arg),
                       :zone (.getZone arg)})]
      (global/strict! :gcp.compute.v1/SendDiagnosticInterruptInstanceRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for Instances.SendDiagnosticInterrupt. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.SendDiagnosticInterruptInstanceRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/SendDiagnosticInterruptInstanceRequest}
   [:instance
    {:doc
       "Name of the instance scoping this request.\n\n`string instance = 18257045 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:project
    {:doc
       "Project ID for this request.\n\n`string project = 227560217 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:zone
    {:doc
       "The name of the zone for this request.\n\n`string zone = 3744684 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.SendDiagnosticInterruptInstanceRequest"
  {:gcp.compute.v1/SendDiagnosticInterruptInstanceRequest schema})