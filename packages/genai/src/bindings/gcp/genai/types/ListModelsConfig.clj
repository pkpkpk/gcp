;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ListModelsConfig
  {:file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.ListModelsConfig"
   :gcp.dev/certification
     {:base-seed 1798842868924
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842868924 :standard 1798842868925 :stress 1798842868926}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:28.938339761Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types ListModelsConfig ListModelsConfig$Builder]))

(declare from-edn to-edn)

(defn ^ListModelsConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/ListModelsConfig arg :from-edn)
  (let [builder (ListModelsConfig/builder)]
    (when (some? (get arg :filter)) (.filter builder (get arg :filter)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :pageSize))
      (.pageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.pageToken builder (get arg :pageToken)))
    (when (some? (get arg :queryBase))
      (.queryBase builder (get arg :queryBase)))
    (.build builder)))

(defn to-edn
  [^ListModelsConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.filter arg)) (assoc :filter
                                             (when (.isPresent (.filter arg))
                                               (.get (.filter arg))))
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg)))))
                (.isPresent (.pageSize arg))
                  (assoc :pageSize
                    (when (.isPresent (.pageSize arg)) (.get (.pageSize arg))))
                (.isPresent (.pageToken arg)) (assoc :pageToken
                                                (when (.isPresent (.pageToken
                                                                    arg))
                                                  (.get (.pageToken arg))))
                (.isPresent (.queryBase arg)) (assoc :queryBase
                                                (when (.isPresent (.queryBase
                                                                    arg))
                                                  (.get (.queryBase arg)))))]
      (global/strict! :gcp.genai.types/ListModelsConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ListModelsConfig}
   [:filter {:optional true, :doc "Setter for filter.\n\nfilter:"}
    [:string {:min 1, :gen/max 1}]]
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:pageSize {:optional true, :doc "Setter for pageSize.\n\npageSize:"} :i32]
   [:pageToken {:optional true, :doc "Setter for pageToken.\n\npageToken:"}
    [:string {:min 1, :gen/max 1}]]
   [:queryBase
    {:optional true,
     :doc
       "Setter for queryBase.\n\nqueryBase: Set true to list base models, false to list tuned models."}
    :boolean]])

(global/include-registry! "gcp.genai.types.ListModelsConfig"
                          {:gcp.genai.types/ListModelsConfig schema})