;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DeleteFileSearchStoreConfig
  {:doc "Optional parameters for deleting a FileSearchStore."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.DeleteFileSearchStoreConfig"
   :gcp.dev/certification
     {:base-seed 1798637246022
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637246022 :standard 1798637246023 :stress 1798637246024}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:26.032158803Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.force arg)) (assoc :force
                                            (when (.isPresent (.force arg))
                                              (.get (.force arg))))
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg))))))]
      (global/strict! :gcp.genai.types/DeleteFileSearchStoreConfig res :to-edn)
      res)))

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