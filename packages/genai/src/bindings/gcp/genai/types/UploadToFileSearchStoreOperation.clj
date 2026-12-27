;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UploadToFileSearchStoreOperation
  {:doc "Long-running operation for uploading a file to a FileSearchStore."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.UploadToFileSearchStoreOperation"
   :gcp.dev/certification
     {:base-seed 1798406578758
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406578758 :standard 1798406578759 :stress 1798406578760}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:23:01.086853871Z"}}
  (:require [gcp.genai.types.UploadToFileSearchStoreResponse :as
             UploadToFileSearchStoreResponse]
            [gcp.global :as global])
  (:import [com.google.genai.types UploadToFileSearchStoreOperation
            UploadToFileSearchStoreOperation$Builder]))

(declare from-edn to-edn)

(defn ^UploadToFileSearchStoreOperation from-edn
  [arg]
  (global/strict! :gcp.genai.types/UploadToFileSearchStoreOperation
                  arg
                  :from-edn)
  (let [builder (UploadToFileSearchStoreOperation/builder)]
    (when (some? (get arg :done)) (.done builder (get arg :done)))
    (when (seq (get arg :error))
      (.error builder
              (into {} (map (fn [[k v]] [(name k) v])) (get arg :error))))
    (when (seq (get arg :metadata))
      (.metadata builder
                 (into {} (map (fn [[k v]] [(name k) v])) (get arg :metadata))))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :response))
      (.response builder
                 (UploadToFileSearchStoreResponse/from-edn (get arg
                                                                :response))))
    (.build builder)))

(defn to-edn
  [^UploadToFileSearchStoreOperation arg]
  {:post [(global/strict! :gcp.genai.types/UploadToFileSearchStoreOperation
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.response arg)) (assoc :response
                                     (when (.isPresent (.response arg))
                                       (UploadToFileSearchStoreResponse/to-edn
                                         (.get (.response arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Long-running operation for uploading a file to a FileSearchStore.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/UploadToFileSearchStoreOperation}
   [:response
    {:optional true,
     :getter-doc
       "The result of the UploadToFileSearchStore operation, available when the operation is done.",
     :setter-doc
       "Setter for response.\n\n<p>response: The result of the UploadToFileSearchStore operation, available when the\noperation is done."}
    :gcp.genai.types/UploadToFileSearchStoreResponse]])

(global/include-registry! "gcp.genai.types.UploadToFileSearchStoreOperation"
                          {:gcp.genai.types/UploadToFileSearchStoreOperation
                             schema})