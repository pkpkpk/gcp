;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.UpdateConnectionRequest
  {:doc
     "Message for updating a Connection.\n\nProtobuf type `google.devtools.cloudbuild.v2.UpdateConnectionRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.UpdateConnectionRequest"
   :gcp.dev/certification
     {:base-seed 1798854183516
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854183516 :standard 1798854183517 :stress 1798854183518}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:03.570910955Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.cloudbuild.v2.Connection :as Connection]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 UpdateConnectionRequest
            UpdateConnectionRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateConnectionRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/UpdateConnectionRequest arg :from-edn)
  (let [builder (UpdateConnectionRequest/newBuilder)]
    (when (some? (get arg :allowMissing))
      (.setAllowMissing builder (get arg :allowMissing)))
    (when (some? (get arg :connection))
      (.setConnection builder (Connection/from-edn (get arg :connection))))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateConnectionRequest arg]
  (when arg
    (let [res (cond-> {:connection (Connection/to-edn (.getConnection arg))}
                (.getAllowMissing arg) (assoc :allowMissing
                                         (.getAllowMissing arg))
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg))))]
      (global/strict! :gcp.cloudbuild.v2/UpdateConnectionRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Message for updating a Connection.\n\nProtobuf type `google.devtools.cloudbuild.v2.UpdateConnectionRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/UpdateConnectionRequest}
   [:allowMissing
    {:optional true,
     :doc
       "If set to true, and the connection is not found a new connection\nwill be created. In this situation `update_mask` is ignored.\nThe creation will succeed only if the input connection has all the\nnecessary information (e.g a github_config with both  user_oauth_token and\ninstallation_id properties).\n\n`bool allow_missing = 3;`"}
    :boolean]
   [:connection
    {:doc
       "Required. The Connection to update.\n\n`.google.devtools.cloudbuild.v2.Connection connection = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v2/Connection]
   [:etag
    {:optional true,
     :doc
       "The current etag of the connection.\nIf an etag is provided and does not match the current etag of the\nconnection, update will be blocked and an ABORTED error will be returned.\n\n`string etag = 4;`"}
    [:string {:min 1, :gen/max 1}]]
   [:updateMask
    {:optional true,
     :doc
       "The list of fields to be updated.\n\n`.google.protobuf.FieldMask update_mask = 2;`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.cloudbuild.v2.UpdateConnectionRequest"
                          {:gcp.cloudbuild.v2/UpdateConnectionRequest schema})