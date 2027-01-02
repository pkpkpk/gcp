;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.DeleteConnectionRequest
  {:doc
     "Message for deleting a Connection.\n\nProtobuf type `google.devtools.cloudbuild.v2.DeleteConnectionRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.DeleteConnectionRequest"
   :gcp.dev/certification
     {:base-seed 1798854192568
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854192568 :standard 1798854192569 :stress 1798854192570}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:12.575935230Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 DeleteConnectionRequest
            DeleteConnectionRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteConnectionRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/DeleteConnectionRequest arg :from-edn)
  (let [builder (DeleteConnectionRequest/newBuilder)]
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^DeleteConnectionRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.cloudbuild.v2/DeleteConnectionRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Message for deleting a Connection.\n\nProtobuf type `google.devtools.cloudbuild.v2.DeleteConnectionRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/DeleteConnectionRequest}
   [:etag
    {:optional true,
     :doc
       "The current etag of the connection.\nIf an etag is provided and does not match the current etag of the\nconnection, deletion will be blocked and an ABORTED error will be returned.\n\n`string etag = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:doc
       "Required. The name of the Connection to delete.\nFormat: `projects/*/locations/*/connections/*`.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :doc
       "If set, validate the request, but do not actually post it.\n\n`bool validate_only = 3;`"}
    :boolean]])

(global/include-registry! "gcp.cloudbuild.v2.DeleteConnectionRequest"
                          {:gcp.cloudbuild.v2/DeleteConnectionRequest schema})