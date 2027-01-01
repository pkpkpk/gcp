;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetVersionOperationMetadata
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GetVersionOperationMetadata}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GetVersionOperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798810101657
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810101657 :standard 1798810101658 :stress 1798810101659}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:21.665259724Z"}}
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
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GetVersionOperationMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetVersionOperationMetadata}
   [:inlineSbomInfo
    {:optional true,
     :getter-doc
       "<code>\noptional .google.cloud.compute.v1.GetVersionOperationMetadataSbomInfo inline_sbom_info = 7079706;\n</code>\n\n@return The inlineSbomInfo.",
     :setter-doc
       "<code>\noptional .google.cloud.compute.v1.GetVersionOperationMetadataSbomInfo inline_sbom_info = 7079706;\n</code>"}
    :gcp.compute.v1/GetVersionOperationMetadataSbomInfo]])

(global/include-registry! "gcp.compute.v1.GetVersionOperationMetadata"
                          {:gcp.compute.v1/GetVersionOperationMetadata schema})