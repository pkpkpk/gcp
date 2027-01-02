;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.FetchGitRefsResponse
  {:doc
     "Response for fetching git refs\n\nProtobuf type `google.devtools.cloudbuild.v2.FetchGitRefsResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.FetchGitRefsResponse"
   :gcp.dev/certification
     {:base-seed 1798854189287
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854189287 :standard 1798854189288 :stress 1798854189289}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:09.295843635Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 FetchGitRefsResponse
            FetchGitRefsResponse$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^FetchGitRefsResponse from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/FetchGitRefsResponse arg :from-edn)
  (let [builder (FetchGitRefsResponse/newBuilder)]
    (when (seq (get arg :refNames))
      (.addAllRefNames builder (seq (get arg :refNames))))
    (.build builder)))

(defn to-edn
  [^FetchGitRefsResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getRefNamesList arg))
                  (assoc :refNames
                    (protobuf/ProtocolStringList-to-edn (.getRefNamesList
                                                          arg))))]
      (global/strict! :gcp.cloudbuild.v2/FetchGitRefsResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response for fetching git refs\n\nProtobuf type `google.devtools.cloudbuild.v2.FetchGitRefsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/FetchGitRefsResponse}
   [:refNames
    {:optional true,
     :doc "Name of the refs fetched.\n\n`repeated string ref_names = 1;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.cloudbuild.v2.FetchGitRefsResponse"
                          {:gcp.cloudbuild.v2/FetchGitRefsResponse schema})