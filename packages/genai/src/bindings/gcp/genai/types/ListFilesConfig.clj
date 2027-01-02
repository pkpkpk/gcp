;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ListFilesConfig
  {:doc "Used to override the default configuration."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ListFilesConfig"
   :gcp.dev/certification
     {:base-seed 1798842858001
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842858001 :standard 1798842858002 :stress 1798842858003}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:18.013200531Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types ListFilesConfig ListFilesConfig$Builder]))

(declare from-edn to-edn)

(defn ^ListFilesConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/ListFilesConfig arg :from-edn)
  (let [builder (ListFilesConfig/builder)]
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :pageSize))
      (.pageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.pageToken builder (get arg :pageToken)))
    (.build builder)))

(defn to-edn
  [^ListFilesConfig arg]
  (when arg
    (let [res (cond-> {}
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
                                                  (.get (.pageToken arg)))))]
      (global/strict! :gcp.genai.types/ListFilesConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Used to override the default configuration.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ListFilesConfig}
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:pageSize {:optional true, :doc "Setter for pageSize.\n\npageSize:"} :i32]
   [:pageToken {:optional true, :doc "Setter for pageToken.\n\npageToken:"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.ListFilesConfig"
                          {:gcp.genai.types/ListFilesConfig schema})