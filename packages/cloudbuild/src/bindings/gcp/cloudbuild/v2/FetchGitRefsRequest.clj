;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.FetchGitRefsRequest
  {:doc
     "Request for fetching git refs\n\nProtobuf type `google.devtools.cloudbuild.v2.FetchGitRefsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.FetchGitRefsRequest"
   :gcp.dev/certification
     {:base-seed 1798854186905
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854186905 :standard 1798854186906 :stress 1798854186907}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:06.910452963Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 FetchGitRefsRequest
            FetchGitRefsRequest$Builder FetchGitRefsRequest$RefType]))

(declare from-edn to-edn RefType-from-edn RefType-to-edn)

(def RefType-schema
  [:enum
   {:closed true,
    :doc
      "Type of refs\n\nProtobuf enum `google.devtools.cloudbuild.v2.FetchGitRefsRequest.RefType`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v2/FetchGitRefsRequest.RefType}
   "REF_TYPE_UNSPECIFIED" "TAG" "BRANCH"])

(defn ^FetchGitRefsRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/FetchGitRefsRequest arg :from-edn)
  (let [builder (FetchGitRefsRequest/newBuilder)]
    (when (some? (get arg :refType))
      (.setRefType builder
                   (FetchGitRefsRequest$RefType/valueOf (get arg :refType))))
    (when (some? (get arg :repository))
      (.setRepository builder (get arg :repository)))
    (.build builder)))

(defn to-edn
  [^FetchGitRefsRequest arg]
  (when arg
    (let [res (cond-> {:repository (.getRepository arg)}
                (.getRefType arg) (assoc :refType (.name (.getRefType arg))))]
      (global/strict! :gcp.cloudbuild.v2/FetchGitRefsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for fetching git refs\n\nProtobuf type `google.devtools.cloudbuild.v2.FetchGitRefsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/FetchGitRefsRequest}
   [:refType
    {:optional true,
     :doc
       "Type of refs to fetch\n\n`.google.devtools.cloudbuild.v2.FetchGitRefsRequest.RefType ref_type = 2;`"}
    [:enum {:closed true} "REF_TYPE_UNSPECIFIED" "TAG" "BRANCH"]]
   [:repository
    {:doc
       "Required. The resource name of the repository in the format\n`projects/*/locations/*/connections/*/repositories/*`.\n\n`string repository = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.FetchGitRefsRequest"
                          {:gcp.cloudbuild.v2/FetchGitRefsRequest schema,
                           :gcp.cloudbuild.v2/FetchGitRefsRequest.RefType
                             RefType-schema})