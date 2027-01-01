;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UploadToFileSearchStoreOperation
  {:doc "Long-running operation for uploading a file to a FileSearchStore."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.UploadToFileSearchStoreOperation"
   :gcp.dev/certification
     {:base-seed 1798637246227
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637246227 :standard 1798637246228 :stress 1798637246229}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:26.234860554Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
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
      (.error builder (global/stringify-keys (get arg :error))))
    (when (seq (get arg :metadata))
      (.metadata builder (global/stringify-keys (get arg :metadata))))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :response))
      (.response builder
                 (UploadToFileSearchStoreResponse/from-edn (get arg
                                                                :response))))
    (.build builder)))

(defn to-edn
  [^UploadToFileSearchStoreOperation arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.response arg))
                  (assoc :response
                    (when (.isPresent (.response arg))
                      (UploadToFileSearchStoreResponse/to-edn (.get (.response
                                                                      arg))))))]
      (global/strict! :gcp.genai.types/UploadToFileSearchStoreOperation
                      res
                      :to-edn)
      res)))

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