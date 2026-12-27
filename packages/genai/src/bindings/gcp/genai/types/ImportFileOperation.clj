;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImportFileOperation
  {:doc "Long-running operation for importing a file to a FileSearchStore."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ImportFileOperation"
   :gcp.dev/certification
     {:base-seed 1798406628112
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406628112 :standard 1798406628113 :stress 1798406628114}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:23:50.890301908Z"}}
  (:require [gcp.genai.types.ImportFileResponse :as ImportFileResponse]
            [gcp.global :as global])
  (:import [com.google.genai.types ImportFileOperation
            ImportFileOperation$Builder]))

(declare from-edn to-edn)

(defn ^ImportFileOperation from-edn
  [arg]
  (global/strict! :gcp.genai.types/ImportFileOperation arg :from-edn)
  (let [builder (ImportFileOperation/builder)]
    (when (some? (get arg :done)) (.done builder (get arg :done)))
    (when (seq (get arg :error))
      (.error builder
              (into {} (map (fn [[k v]] [(name k) v])) (get arg :error))))
    (when (seq (get arg :metadata))
      (.metadata builder
                 (into {} (map (fn [[k v]] [(name k) v])) (get arg :metadata))))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :response))
      (.response builder (ImportFileResponse/from-edn (get arg :response))))
    (.build builder)))

(defn to-edn
  [^ImportFileOperation arg]
  {:post [(global/strict! :gcp.genai.types/ImportFileOperation % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.response arg)) (assoc :response
                                     (when (.isPresent (.response arg))
                                       (ImportFileResponse/to-edn
                                         (.get (.response arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Long-running operation for importing a file to a FileSearchStore.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ImportFileOperation}
   [:response
    {:optional true,
     :getter-doc
       "The result of the ImportFile operation, available when the operation is done.",
     :setter-doc
       "Setter for response.\n\n<p>response: The result of the ImportFile operation, available when the operation is done."}
    :gcp.genai.types/ImportFileResponse]])

(global/include-registry! "gcp.genai.types.ImportFileOperation"
                          {:gcp.genai.types/ImportFileOperation schema})