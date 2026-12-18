;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImportFileOperation
  {:doc "Long-running operation for importing a file to a FileSearchStore."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ImportFileOperation"
   :gcp.dev/certification
     {:base-seed 1797600305738
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600305738 :standard 1797600305739 :stress 1797600305740}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:25:06.701148897Z"}}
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