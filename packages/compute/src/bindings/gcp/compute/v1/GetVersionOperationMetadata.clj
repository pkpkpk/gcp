;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetVersionOperationMetadata
  {:doc "Protobuf type `google.cloud.compute.v1.GetVersionOperationMetadata`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GetVersionOperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798842828142
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842828142 :standard 1798842828143 :stress 1798842828144}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:48.149026193Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.GetVersionOperationMetadataSbomInfo :as
             GetVersionOperationMetadataSbomInfo]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GetVersionOperationMetadata
            GetVersionOperationMetadata$Builder]))

(declare from-edn to-edn)

(defn ^GetVersionOperationMetadata from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GetVersionOperationMetadata arg :from-edn)
  (let [builder (GetVersionOperationMetadata/newBuilder)]
    (when (some? (get arg :inlineSbomInfo))
      (.setInlineSbomInfo builder
                          (GetVersionOperationMetadataSbomInfo/from-edn
                            (get arg :inlineSbomInfo))))
    (.build builder)))

(defn to-edn
  [^GetVersionOperationMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.hasInlineSbomInfo arg)
                  (assoc :inlineSbomInfo
                    (GetVersionOperationMetadataSbomInfo/to-edn
                      (.getInlineSbomInfo arg))))]
      (global/strict! :gcp.compute.v1/GetVersionOperationMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.GetVersionOperationMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetVersionOperationMetadata}
   [:inlineSbomInfo
    {:optional true,
     :doc
       "`optional .google.cloud.compute.v1.GetVersionOperationMetadataSbomInfo inline_sbom_info = 7079706;`"}
    :gcp.compute.v1/GetVersionOperationMetadataSbomInfo]])

(global/include-registry! "gcp.compute.v1.GetVersionOperationMetadata"
                          {:gcp.compute.v1/GetVersionOperationMetadata schema})