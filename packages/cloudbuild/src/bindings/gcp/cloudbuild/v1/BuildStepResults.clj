;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BuildStepResults
  {:doc
     "Results for a build step.\n\nProtobuf type `google.devtools.cloudbuild.v1.BuildStepResults`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.BuildStepResults"
   :gcp.dev/certification
     {:base-seed 1798854184587
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854184587 :standard 1798854184588 :stress 1798854184589}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:04.593280239Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 BuildStepResults
            BuildStepResults$Builder]))

(declare from-edn to-edn)

(defn ^BuildStepResults from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/BuildStepResults arg :from-edn)
  (let [builder (BuildStepResults/newBuilder)]
    (when (seq (get arg :results))
      (.putAllResults builder (global/stringify-keys (get arg :results))))
    (.build builder)))

(defn to-edn
  [^BuildStepResults arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getResultsMap arg)) (assoc :results
                                             (global/keywordize-keys
                                               (.getResultsMap arg))))]
      (global/strict! :gcp.cloudbuild.v1/BuildStepResults res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Results for a build step.\n\nProtobuf type `google.devtools.cloudbuild.v1.BuildStepResults`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/BuildStepResults}
   [:results
    {:optional true,
     :doc "Results for a build step.\n\n`map<string, string> results = 1;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.cloudbuild.v1.BuildStepResults"
                          {:gcp.cloudbuild.v1/BuildStepResults schema})