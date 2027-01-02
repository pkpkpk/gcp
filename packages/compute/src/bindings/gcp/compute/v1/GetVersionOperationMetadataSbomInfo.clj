;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetVersionOperationMetadataSbomInfo
  {:doc
     "Protobuf type `google.cloud.compute.v1.GetVersionOperationMetadataSbomInfo`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GetVersionOperationMetadataSbomInfo"
   :gcp.dev/certification
     {:base-seed 1798842828103
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842828103 :standard 1798842828104 :stress 1798842828105}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:48.113213393Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GetVersionOperationMetadataSbomInfo
            GetVersionOperationMetadataSbomInfo$Builder]))

(declare from-edn to-edn)

(defn ^GetVersionOperationMetadataSbomInfo from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GetVersionOperationMetadataSbomInfo
                  arg
                  :from-edn)
  (let [builder (GetVersionOperationMetadataSbomInfo/newBuilder)]
    (when (seq (get arg :currentComponentVersions))
      (.putAllCurrentComponentVersions builder
                                       (global/stringify-keys
                                         (get arg :currentComponentVersions))))
    (when (seq (get arg :targetComponentVersions))
      (.putAllTargetComponentVersions builder
                                      (global/stringify-keys
                                        (get arg :targetComponentVersions))))
    (.build builder)))

(defn to-edn
  [^GetVersionOperationMetadataSbomInfo arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getCurrentComponentVersionsMap arg))
                  (assoc :currentComponentVersions
                    (global/keywordize-keys (.getCurrentComponentVersionsMap
                                              arg)))
                (seq (.getTargetComponentVersionsMap arg))
                  (assoc :targetComponentVersions
                    (global/keywordize-keys (.getTargetComponentVersionsMap
                                              arg))))]
      (global/strict! :gcp.compute.v1/GetVersionOperationMetadataSbomInfo
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type `google.cloud.compute.v1.GetVersionOperationMetadataSbomInfo`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetVersionOperationMetadataSbomInfo}
   [:currentComponentVersions
    {:optional true,
     :doc
       "A mapping of components to their currently-applied versions or other\nappropriate identifiers.\n\n`map<string, string> current_component_versions = 273325091;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:targetComponentVersions
    {:optional true,
     :doc
       "A mapping of components to their target versions or other appropriate\nidentifiers.\n\n`map<string, string> target_component_versions = 345997579;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.compute.v1.GetVersionOperationMetadataSbomInfo"
                          {:gcp.compute.v1/GetVersionOperationMetadataSbomInfo
                             schema})