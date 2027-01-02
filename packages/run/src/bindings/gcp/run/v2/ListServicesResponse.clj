;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ListServicesResponse
  {:doc
     "Response message containing a list of Services.\n\nProtobuf type `google.cloud.run.v2.ListServicesResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ListServicesResponse"
   :gcp.dev/certification
     {:base-seed 1798842890955
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842890955 :standard 1798842890956 :stress 1798842890957}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:51.225324491Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.run.v2.Service :as Service])
  (:import [com.google.cloud.run.v2 ListServicesResponse
            ListServicesResponse$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^ListServicesResponse from-edn
  [arg]
  (global/strict! :gcp.run.v2/ListServicesResponse arg :from-edn)
  (let [builder (ListServicesResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :services))
      (.addAllServices builder (mapv Service/from-edn (get arg :services))))
    (when (seq (get arg :unreachable))
      (.addAllUnreachable builder (seq (get arg :unreachable))))
    (.build builder)))

(defn to-edn
  [^ListServicesResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getServicesList arg))
                  (assoc :services (mapv Service/to-edn (.getServicesList arg)))
                (seq (.getUnreachableList arg))
                  (assoc :unreachable
                    (protobuf/ProtocolStringList-to-edn (.getUnreachableList
                                                          arg))))]
      (global/strict! :gcp.run.v2/ListServicesResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response message containing a list of Services.\n\nProtobuf type `google.cloud.run.v2.ListServicesResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ListServicesResponse}
   [:nextPageToken
    {:optional true,
     :doc
       "A token indicating there are more items than page_size. Use it in the next\nListServices request to continue.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:services
    {:optional true,
     :doc
       "The resulting list of Services.\n\n`repeated .google.cloud.run.v2.Service services = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Service]]
   [:unreachable
    {:optional true,
     :read-only true,
     :doc
       "Output only. For global requests, returns the list of regions that could\nnot be reached within the deadline.\n\n`repeated string unreachable = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.run.v2.ListServicesResponse"
                          {:gcp.run.v2/ListServicesResponse schema})