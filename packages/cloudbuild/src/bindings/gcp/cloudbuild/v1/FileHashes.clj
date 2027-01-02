;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.FileHashes
  {:doc
     "Container message for hashes of byte content of files, used in\nSourceProvenance messages to verify integrity of source input to the build.\n\nProtobuf type `google.devtools.cloudbuild.v1.FileHashes`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.FileHashes"
   :gcp.dev/certification
     {:base-seed 1798854184716
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854184716 :standard 1798854184717 :stress 1798854184718}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:04.735542344Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.cloudbuild.v1.Hash :as Hash]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 FileHashes FileHashes$Builder]))

(declare from-edn to-edn)

(defn ^FileHashes from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/FileHashes arg :from-edn)
  (let [builder (FileHashes/newBuilder)]
    (when (seq (get arg :fileHash))
      (.addAllFileHash builder (mapv Hash/from-edn (get arg :fileHash))))
    (.build builder)))

(defn to-edn
  [^FileHashes arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getFileHashList arg))
                  (assoc :fileHash (mapv Hash/to-edn (.getFileHashList arg))))]
      (global/strict! :gcp.cloudbuild.v1/FileHashes res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Container message for hashes of byte content of files, used in\nSourceProvenance messages to verify integrity of source input to the build.\n\nProtobuf type `google.devtools.cloudbuild.v1.FileHashes`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/FileHashes}
   [:fileHash
    {:optional true,
     :doc
       "Collection of file hashes.\n\n`repeated .google.devtools.cloudbuild.v1.Hash file_hash = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.cloudbuild.v1/Hash]]])

(global/include-registry! "gcp.cloudbuild.v1.FileHashes"
                          {:gcp.cloudbuild.v1/FileHashes schema})