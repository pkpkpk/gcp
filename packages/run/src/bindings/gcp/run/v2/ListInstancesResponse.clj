;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ListInstancesResponse
  {:doc
     "<pre>\nResponse message containing a list of Instances.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ListInstancesResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ListInstancesResponse"
   :gcp.dev/certification
     {:base-seed 1798637213468
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637213468 :standard 1798637213469 :stress 1798637213470}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:53.697933687Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.run.v2.Instance :as Instance])
  (:import [com.google.cloud.run.v2 ListInstancesResponse
            ListInstancesResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListInstancesResponse from-edn
  [arg]
  (global/strict! :gcp.run.v2/ListInstancesResponse arg :from-edn)
  (let [builder (ListInstancesResponse/newBuilder)]
    (when (seq (get arg :instances))
      (.addAllInstances builder (mapv Instance/from-edn (get arg :instances))))
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (.build builder)))

(defn to-edn
  [^ListInstancesResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getInstancesList arg)) (assoc :instances
                                                (mapv Instance/to-edn
                                                  (.getInstancesList arg)))
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg)))]
      (global/strict! :gcp.run.v2/ListInstancesResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message containing a list of Instances.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ListInstancesResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ListInstancesResponse}
   [:instances
    {:optional true,
     :getter-doc
       "<pre>\nThe resulting list of Instances.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Instance instances = 1;</code>",
     :setter-doc
       "<pre>\nThe resulting list of Instances.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Instance instances = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Instance]]
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nA token indicating there are more items than page_size. Use it in the next\nListInstances request to continue.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nA token indicating there are more items than page_size. Use it in the next\nListInstances request to continue.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.ListInstancesResponse"
                          {:gcp.run.v2/ListInstancesResponse schema})