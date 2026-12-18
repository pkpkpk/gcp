;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DeleteFileSearchStoreConfig
  {:doc "Optional parameters for deleting a FileSearchStore."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.DeleteFileSearchStoreConfig"
   :gcp.dev/certification
     {:base-seed 1797600277293
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600277293 :standard 1797600277294 :stress 1797600277295}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:24:38.251731042Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types DeleteFileSearchStoreConfig
            DeleteFileSearchStoreConfig$Builder]))

(declare from-edn to-edn)

(defn ^DeleteFileSearchStoreConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/DeleteFileSearchStoreConfig arg :from-edn)
  (let [builder (DeleteFileSearchStoreConfig/builder)]
    (when (some? (get arg :force)) (.force builder (get arg :force)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^DeleteFileSearchStoreConfig arg]
  {:post
     [(global/strict! :gcp.genai.types/DeleteFileSearchStoreConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.force arg))
        (assoc :force (when (.isPresent (.force arg)) (.get (.force arg))))
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Optional parameters for deleting a FileSearchStore.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/DeleteFileSearchStoreConfig}
   [:force
    {:optional true,
     :getter-doc
       "If set to true, any Documents and objects related to this FileSearchStore will also be deleted.\nIf false (the default), a FAILED_PRECONDITION error will be returned if the FileSearchStore\ncontains any Documents.",
     :setter-doc
       "Setter for force.\n\n<p>force: If set to true, any Documents and objects related to this FileSearchStore will also\nbe deleted. If false (the default), a FAILED_PRECONDITION error will be returned if the\nFileSearchStore contains any Documents."}
    :boolean]
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.DeleteFileSearchStoreConfig"
                          {:gcp.genai.types/DeleteFileSearchStoreConfig schema})