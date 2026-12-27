;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ListDocumentsConfig
  {:doc "Config for optional parameters."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ListDocumentsConfig"
   :gcp.dev/certification
     {:base-seed 1798406314627
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406314627 :standard 1798406314628 :stress 1798406314629}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:18:36.962907192Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types ListDocumentsConfig
            ListDocumentsConfig$Builder]))

(declare from-edn to-edn)

(defn ^ListDocumentsConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/ListDocumentsConfig arg :from-edn)
  (let [builder (ListDocumentsConfig/builder)]
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :pageSize))
      (.pageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.pageToken builder (get arg :pageToken)))
    (.build builder)))

(defn to-edn
  [^ListDocumentsConfig arg]
  {:post [(global/strict! :gcp.genai.types/ListDocumentsConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg)))))
      (.isPresent (.pageSize arg)) (assoc :pageSize
                                     (when (.isPresent (.pageSize arg))
                                       (.get (.pageSize arg))))
      (.isPresent (.pageToken arg)) (assoc :pageToken
                                      (when (.isPresent (.pageToken arg))
                                        (.get (.pageToken arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Config for optional parameters.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ListDocumentsConfig}
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:pageSize
    {:optional true,
     :getter-doc "",
     :setter-doc "Setter for pageSize.\n\n<p>pageSize:"} :i32]
   [:pageToken
    {:optional true,
     :getter-doc "",
     :setter-doc "Setter for pageToken.\n\n<p>pageToken:"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.ListDocumentsConfig"
                          {:gcp.genai.types/ListDocumentsConfig schema})