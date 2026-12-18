;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UploadToFileSearchStoreOperation
  {:doc "Long-running operation for uploading a file to a FileSearchStore."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.UploadToFileSearchStoreOperation"
   :gcp.dev/certification
     {:base-seed 1797600281213
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600281213 :standard 1797600281214 :stress 1797600281215}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:24:42.175773907Z"}}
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