;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ListTuningJobsConfig
  {:doc "Configuration for the list tuning jobs method."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ListTuningJobsConfig"
   :gcp.dev/certification
     {:base-seed 1797600152170
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600152170 :standard 1797600152171 :stress 1797600152172}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:22:33.127022725Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types ListTuningJobsConfig
            ListTuningJobsConfig$Builder]))

(declare from-edn to-edn)

(defn ^ListTuningJobsConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/ListTuningJobsConfig arg :from-edn)
  (let [builder (ListTuningJobsConfig/builder)]
    (when (some? (get arg :filter)) (.filter builder (get arg :filter)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :pageSize))
      (.pageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.pageToken builder (get arg :pageToken)))
    (.build builder)))

(defn to-edn
  [^ListTuningJobsConfig arg]
  {:post [(global/strict! :gcp.genai.types/ListTuningJobsConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.filter arg))
        (assoc :filter (when (.isPresent (.filter arg)) (.get (.filter arg))))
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
    :doc "Configuration for the list tuning jobs method.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ListTuningJobsConfig}
   [:filter
    {:optional true,
     :getter-doc "",
     :setter-doc "Setter for filter.\n\n<p>filter:"}
    [:string {:min 1, :gen/max 1}]]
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

(global/include-registry! "gcp.genai.types.ListTuningJobsConfig"
                          {:gcp.genai.types/ListTuningJobsConfig schema})