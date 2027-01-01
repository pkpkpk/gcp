;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesSetNameRequest
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesSetNameRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesSetNameRequest"
   :gcp.dev/certification
     {:base-seed 1798810105503
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810105503 :standard 1798810105504 :stress 1798810105505}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:25.508420239Z"}}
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
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesSetNameRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesSetNameRequest}
   [:currentName
    {:optional true,
     :getter-doc
       "<pre>\nThe current name of this resource, used to prevent conflicts. Provide the\nlatest name when making a request to change name.\n</pre>\n\n<code>optional string current_name = 394983825;</code>\n\n@return The currentName.",
     :setter-doc
       "<pre>\nThe current name of this resource, used to prevent conflicts. Provide the\nlatest name when making a request to change name.\n</pre>\n\n<code>optional string current_name = 394983825;</code>\n\n@param value The currentName to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe name to be applied to the instance. Needs to be RFC 1035 compliant.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe name to be applied to the instance. Needs to be RFC 1035 compliant.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.InstancesSetNameRequest"
                          {:gcp.compute.v1/InstancesSetNameRequest schema})