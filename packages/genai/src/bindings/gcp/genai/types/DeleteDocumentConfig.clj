;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DeleteDocumentConfig
  {:doc "Config for optional parameters."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.DeleteDocumentConfig"
   :gcp.dev/certification
     {:base-seed 1798406278318
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406278318 :standard 1798406278319 :stress 1798406278320}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:18:00.776312593Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types DeleteDocumentConfig
            DeleteDocumentConfig$Builder]))

(declare from-edn to-edn)

(defn ^DeleteDocumentConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/DeleteDocumentConfig arg :from-edn)
  (let [builder (DeleteDocumentConfig/builder)]
    (when (some? (get arg :force)) (.force builder (get arg :force)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^DeleteDocumentConfig arg]
  {:post [(global/strict! :gcp.genai.types/DeleteDocumentConfig % :to-edn)]}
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
    :doc "Config for optional parameters.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/DeleteDocumentConfig}
   [:force
    {:optional true,
     :getter-doc
       "If set to true, any `Chunk`s and objects related to this `Document` will also be deleted.",
     :setter-doc
       "Setter for force.\n\n<p>force: If set to true, any `Chunk`s and objects related to this `Document` will also be\ndeleted."}
    :boolean]
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.DeleteDocumentConfig"
                          {:gcp.genai.types/DeleteDocumentConfig schema})