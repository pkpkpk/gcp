;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ImportYumArtifactsResponse
  {:doc
     "The response message from importing YUM artifacts.\n\nProtobuf type `google.devtools.artifactregistry.v1.ImportYumArtifactsResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ImportYumArtifactsResponse"
   :gcp.dev/certification
     {:base-seed 1798842799416
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842799416 :standard 1798842799417 :stress 1798842799418}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:19.452289114Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.artifact-registry.v1.ImportYumArtifactsErrorInfo :as
             ImportYumArtifactsErrorInfo]
            [gcp.artifact-registry.v1.YumArtifact :as YumArtifact]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ImportYumArtifactsResponse
            ImportYumArtifactsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ImportYumArtifactsResponse from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ImportYumArtifactsResponse
                  arg
                  :from-edn)
  (let [builder (ImportYumArtifactsResponse/newBuilder)]
    (when (seq (get arg :errors))
      (.addAllErrors builder
                     (mapv ImportYumArtifactsErrorInfo/from-edn
                       (get arg :errors))))
    (when (seq (get arg :yumArtifacts))
      (.addAllYumArtifacts builder
                           (mapv YumArtifact/from-edn (get arg :yumArtifacts))))
    (.build builder)))

(defn to-edn
  [^ImportYumArtifactsResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getErrorsList arg))
                  (assoc :errors
                    (mapv ImportYumArtifactsErrorInfo/to-edn
                      (.getErrorsList arg)))
                (seq (.getYumArtifactsList arg))
                  (assoc :yumArtifacts
                    (mapv YumArtifact/to-edn (.getYumArtifactsList arg))))]
      (global/strict! :gcp.artifact-registry.v1/ImportYumArtifactsResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The response message from importing YUM artifacts.\n\nProtobuf type `google.devtools.artifactregistry.v1.ImportYumArtifactsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ImportYumArtifactsResponse}
   [:errors
    {:optional true,
     :doc
       "Detailed error info for packages that were not imported.\n\n`repeated .google.devtools.artifactregistry.v1.ImportYumArtifactsErrorInfo errors = 2;`"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.artifact-registry.v1/ImportYumArtifactsErrorInfo]]
   [:yumArtifacts
    {:optional true,
     :doc
       "The yum artifacts imported.\n\n`repeated .google.devtools.artifactregistry.v1.YumArtifact yum_artifacts = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/YumArtifact]]])

(global/include-registry! "gcp.artifact-registry.v1.ImportYumArtifactsResponse"
                          {:gcp.artifact-registry.v1/ImportYumArtifactsResponse
                             schema})