;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ListExecutionsResponse
  {:doc
     "Response message containing a list of Executions.\n\nProtobuf type `google.cloud.run.v2.ListExecutionsResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ListExecutionsResponse"
   :gcp.dev/certification
     {:base-seed 1798842886204
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842886204 :standard 1798842886205 :stress 1798842886206}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:46.390197353Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.run.v2.Execution :as Execution])
  (:import [com.google.cloud.run.v2 ListExecutionsResponse
            ListExecutionsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListExecutionsResponse from-edn
  [arg]
  (global/strict! :gcp.run.v2/ListExecutionsResponse arg :from-edn)
  (let [builder (ListExecutionsResponse/newBuilder)]
    (when (seq (get arg :executions))
      (.addAllExecutions builder
                         (mapv Execution/from-edn (get arg :executions))))
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (.build builder)))

(defn to-edn
  [^ListExecutionsResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getExecutionsList arg)) (assoc :executions
                                                 (mapv Execution/to-edn
                                                   (.getExecutionsList arg)))
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg)))]
      (global/strict! :gcp.run.v2/ListExecutionsResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response message containing a list of Executions.\n\nProtobuf type `google.cloud.run.v2.ListExecutionsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ListExecutionsResponse}
   [:executions
    {:optional true,
     :doc
       "The resulting list of Executions.\n\n`repeated .google.cloud.run.v2.Execution executions = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Execution]]
   [:nextPageToken
    {:optional true,
     :doc
       "A token indicating there are more items than page_size. Use it in the next\nListExecutions request to continue.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.ListExecutionsResponse"
                          {:gcp.run.v2/ListExecutionsResponse schema})