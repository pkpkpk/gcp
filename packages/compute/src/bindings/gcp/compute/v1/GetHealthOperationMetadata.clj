;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetHealthOperationMetadata
  {:doc
     "<pre>\nMetadata for GetHealth operations.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GetHealthOperationMetadata}"
   :file-git-sha "99530c7cbc0754ddced3354182492c6be6d49785"
   :fqcn "com.google.cloud.compute.v1.GetHealthOperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798810101586
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810101586 :standard 1798810101587 :stress 1798810101588}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:21.590341276Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.GetHealthOperationMetadataHealthInfo :as
             GetHealthOperationMetadataHealthInfo]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GetHealthOperationMetadata
            GetHealthOperationMetadata$Builder]))

(declare from-edn to-edn)

(defn ^GetHealthOperationMetadata from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GetHealthOperationMetadata arg :from-edn)
  (let [builder (GetHealthOperationMetadata/newBuilder)]
    (when (some? (get arg :healthInfo))
      (.setHealthInfo builder
                      (GetHealthOperationMetadataHealthInfo/from-edn
                        (get arg :healthInfo))))
    (.build builder)))

(defn to-edn
  [^GetHealthOperationMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.hasHealthInfo arg)
                  (assoc :healthInfo
                    (GetHealthOperationMetadataHealthInfo/to-edn (.getHealthInfo
                                                                   arg))))]
      (global/strict! :gcp.compute.v1/GetHealthOperationMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nMetadata for GetHealth operations.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GetHealthOperationMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetHealthOperationMetadata}
   [:healthInfo
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The health information.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.GetHealthOperationMetadataHealthInfo health_info = 235287729;\n</code>\n\n@return The healthInfo."}
    :gcp.compute.v1/GetHealthOperationMetadataHealthInfo]])

(global/include-registry! "gcp.compute.v1.GetHealthOperationMetadata"
                          {:gcp.compute.v1/GetHealthOperationMetadata schema})