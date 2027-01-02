;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetGuestAttributesInstanceRequest
  {:doc
     "A request message for Instances.GetGuestAttributes. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetGuestAttributesInstanceRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GetGuestAttributesInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798842831511
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842831511 :standard 1798842831512 :stress 1798842831513}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:51.517232232Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GetGuestAttributesInstanceRequest
            GetGuestAttributesInstanceRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetGuestAttributesInstanceRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GetGuestAttributesInstanceRequest
                  arg
                  :from-edn)
  (let [builder (GetGuestAttributesInstanceRequest/newBuilder)]
    (when (some? (get arg :instance))
      (.setInstance builder (get arg :instance)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :queryPath))
      (.setQueryPath builder (get arg :queryPath)))
    (when (some? (get arg :variableKey))
      (.setVariableKey builder (get arg :variableKey)))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^GetGuestAttributesInstanceRequest arg]
  (when arg
    (let [res (cond-> {:instance (.getInstance arg),
                       :project (.getProject arg),
                       :zone (.getZone arg)}
                (.hasQueryPath arg) (assoc :queryPath (.getQueryPath arg))
                (.hasVariableKey arg) (assoc :variableKey
                                        (.getVariableKey arg)))]
      (global/strict! :gcp.compute.v1/GetGuestAttributesInstanceRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for Instances.GetGuestAttributes. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetGuestAttributesInstanceRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetGuestAttributesInstanceRequest}
   [:instance
    {:doc
       "Name of the instance scoping this request.\n\n`string instance = 18257045 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:project
    {:doc
       "Project ID for this request.\n\n`string project = 227560217 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:queryPath
    {:optional true,
     :doc
       "Specifies the guest attributes path to be queried.\n\n`optional string query_path = 368591164;`"}
    [:string {:gen/max 1}]]
   [:variableKey
    {:optional true,
     :doc
       "Specifies the key for the guest attributes entry.\n\n`optional string variable_key = 164364828;`"}
    [:string {:gen/max 1}]]
   [:zone
    {:doc
       "The name of the zone for this request.\n\n`string zone = 3744684 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.GetGuestAttributesInstanceRequest"
                          {:gcp.compute.v1/GetGuestAttributesInstanceRequest
                             schema})