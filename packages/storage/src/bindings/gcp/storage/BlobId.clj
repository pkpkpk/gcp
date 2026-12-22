;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.BlobId
  {:doc
     "Google Storage Object identifier. A {@code BlobId} object includes the name of the containing\nbucket, the blob's name and possibly the blob's generation. If {@link #getGeneration()} is {@code\nnull} the identifier refers to the latest blob's generation."
   :file-git-sha "12cc1b0390726cf6b29c4caa4af6d6c133e0901e"
   :fqcn "com.google.cloud.storage.BlobId"
   :gcp.dev/certification
     {:base-seed 1797944718105
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :passed-stages
        {:smoke 1797944718105 :standard 1797944718106 :stress 1797944718107}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-22T13:05:20.696958874Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.storage BlobId]))

(declare from-edn to-edn)

(defn ^BlobId from-edn
  [arg]
  (global/strict! :gcp.storage/BlobId arg :from-edn)
  (cond
    (string? arg) (BlobId/fromGsUtilUri arg)
    (and (map? arg) (contains? arg :gsUtilUri) (string? (get arg :gsUtilUri)))
      (BlobId/fromGsUtilUri (get arg :gsUtilUri))
    (and (get arg :bucket) (get arg :name) (get arg :generation))
      (BlobId/of (get arg :bucket) (get arg :name) (long (get arg :generation)))
    (and (get arg :bucket) (get arg :name)) (BlobId/of (get arg :bucket)
                                                       (get arg :name))
    true (ex-info "failed to match edn for static-factory cond body"
                  {:arg arg, :key :gcp.storage/BlobId})))

(defn to-edn
  [^BlobId arg]
  {:post [(global/strict! :gcp.storage/BlobId % :to-edn)]}
  (when arg
    (cond (and (.getBucket arg) (.getName arg) (.getGeneration arg))
            {:bucket (.getBucket arg),
             :name (.getName arg),
             :generation (.getGeneration arg)}
          (and (.getBucket arg) (.getName arg)) {:bucket (.getBucket arg),
                                                 :name (.getName arg)}
          :else (throw (clojure.core/ex-info
                         "failed to match edn for static-factory cond body"
                         {:key :gcp.storage/BlobId, :arg arg})))))

(def schema
  [:or
   {:closed true,
    :doc
      "Google Storage Object identifier. A {@code BlobId} object includes the name of the containing\nbucket, the blob's name and possibly the blob's generation. If {@link #getGeneration()} is {@code\nnull} the identifier refers to the latest blob's generation.",
    :gcp/category :static-factory,
    :gcp/key :gcp.storage/BlobId} [:re #"^gs://(.+)/(.+)(?:#(\\d+))?$"]
   [:map
    {:closed true,
     :doc
       "Creates a {@code BlobId} object.\n\n@param gsUtilUri the Storage url to create the blob from"}
    [:gsUtilUri [:re #"^gs://(.+)/(.+)(?:#(\\d+))?$"]]]
   [:map
    {:closed true,
     :doc
       "Creates a blob identifier. Generation is set to {@code null}.\n\n@param bucket the name of the bucket that contains the blob\n@param name the name of the blob"}
    [:bucket {:doc "Returns the name of the bucket containing the blob."}
     [:string {:min 1, :gen/max 1}]]
    [:name {:doc "Returns the name of the blob."}
     [:string {:min 1, :gen/max 1}]]]
   [:map
    {:closed true,
     :doc
       "Creates a {@code BlobId} object.\n\n@param bucket name of the containing bucket\n@param name blob's name\n@param generation blob's data generation, used for versioning. If {@code null} the identifier\n    refers to the latest blob's generation"}
    [:bucket {:doc "Returns the name of the bucket containing the blob."}
     [:string {:min 1, :gen/max 1}]]
    [:name {:doc "Returns the name of the blob."}
     [:string {:min 1, :gen/max 1}]]
    [:generation {:doc "Returns blob's data generation. Used for versioning."}
     :i64]]])

(global/include-registry! "gcp.storage.BlobId" {:gcp.storage/BlobId schema})