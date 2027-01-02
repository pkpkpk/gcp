;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.DeleteRevisionRequest
  {:doc
     "Request message for deleting a retired Revision.\nRevision lifecycle is usually managed by making changes to the parent\nService. Only retired revisions can be deleted with this API.\n\nProtobuf type `google.cloud.run.v2.DeleteRevisionRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.DeleteRevisionRequest"
   :gcp.dev/certification
     {:base-seed 1798842888079
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842888079 :standard 1798842888080 :stress 1798842888081}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:48.083422610Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 DeleteRevisionRequest
            DeleteRevisionRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteRevisionRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/DeleteRevisionRequest arg :from-edn)
  (let [builder (DeleteRevisionRequest/newBuilder)]
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^DeleteRevisionRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.run.v2/DeleteRevisionRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for deleting a retired Revision.\nRevision lifecycle is usually managed by making changes to the parent\nService. Only retired revisions can be deleted with this API.\n\nProtobuf type `google.cloud.run.v2.DeleteRevisionRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/DeleteRevisionRequest}
   [:etag
    {:optional true,
     :doc
       "A system-generated fingerprint for this version of the\nresource. This may be used to detect modification conflict during updates.\n\n`string etag = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:doc
       "Required. The name of the Revision to delete.\nFormat:\nprojects/{project}/locations/{location}/services/{service}/revisions/{revision}\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :doc
       "Indicates that the request should be validated without actually\ndeleting any resources.\n\n`bool validate_only = 2;`"}
    :boolean]])

(global/include-registry! "gcp.run.v2.DeleteRevisionRequest"
                          {:gcp.run.v2/DeleteRevisionRequest schema})