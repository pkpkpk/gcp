;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.FetchReadTokenRequest
  {:doc
     "Message for fetching SCM read token.\n\nProtobuf type `google.devtools.cloudbuild.v2.FetchReadTokenRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.FetchReadTokenRequest"
   :gcp.dev/certification
     {:base-seed 1798854192743
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854192743 :standard 1798854192744 :stress 1798854192745}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:12.748886159Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 FetchReadTokenRequest
            FetchReadTokenRequest$Builder]))

(declare from-edn to-edn)

(defn ^FetchReadTokenRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/FetchReadTokenRequest arg :from-edn)
  (let [builder (FetchReadTokenRequest/newBuilder)]
    (when (some? (get arg :repository))
      (.setRepository builder (get arg :repository)))
    (.build builder)))

(defn to-edn
  [^FetchReadTokenRequest arg]
  (when arg
    (let [res (cond-> {:repository (.getRepository arg)})]
      (global/strict! :gcp.cloudbuild.v2/FetchReadTokenRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Message for fetching SCM read token.\n\nProtobuf type `google.devtools.cloudbuild.v2.FetchReadTokenRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/FetchReadTokenRequest}
   [:repository
    {:doc
       "Required. The resource name of the repository in the format\n`projects/*/locations/*/connections/*/repositories/*`.\n\n`string repository = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.FetchReadTokenRequest"
                          {:gcp.cloudbuild.v2/FetchReadTokenRequest schema})