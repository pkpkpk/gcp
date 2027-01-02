;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesSetNameRequest
  {:doc "Protobuf type `google.cloud.compute.v1.InstancesSetNameRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesSetNameRequest"
   :gcp.dev/certification
     {:base-seed 1798842832475
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842832475 :standard 1798842832476 :stress 1798842832477}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:52.478563831Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstancesSetNameRequest
            InstancesSetNameRequest$Builder]))

(declare from-edn to-edn)

(defn ^InstancesSetNameRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstancesSetNameRequest arg :from-edn)
  (let [builder (InstancesSetNameRequest/newBuilder)]
    (when (some? (get arg :currentName))
      (.setCurrentName builder (get arg :currentName)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^InstancesSetNameRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasCurrentName arg) (assoc :currentName (.getCurrentName arg))
                (.hasName arg) (assoc :name (.getName arg)))]
      (global/strict! :gcp.compute.v1/InstancesSetNameRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.InstancesSetNameRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesSetNameRequest}
   [:currentName
    {:optional true,
     :doc
       "The current name of this resource, used to prevent conflicts. Provide the\nlatest name when making a request to change name.\n\n`optional string current_name = 394983825;`"}
    [:string {:gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "The name to be applied to the instance. Needs to be RFC 1035 compliant.\n\n`optional string name = 3373707;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.InstancesSetNameRequest"
                          {:gcp.compute.v1/InstancesSetNameRequest schema})