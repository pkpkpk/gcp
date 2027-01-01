;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.ListBackupsResponse
  {:doc
     "<pre>\nResponse message for\n[SecretOperationsService.ListBackups][google.cloud.secretmanager.v1.SecretOperationsService.ListBackups].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.ListBackupsResponse}"
   :file-git-sha "57129235c894855b12d94a2ea15539e924ce7ad5"
   :fqcn "com.google.cloud.secretmanager.v1.ListBackupsResponse"
   :gcp.dev/certification
     {:base-seed 1798637267510
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637267510 :standard 1798637267511 :stress 1798637267512}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:47.533791107Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.secretmanager.v1.Backup :as Backup])
  (:import [com.google.cloud.secretmanager.v1 ListBackupsResponse
            ListBackupsResponse$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^ListBackupsResponse from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/ListBackupsResponse arg :from-edn)
  (let [builder (ListBackupsResponse/newBuilder)]
    (when (seq (get arg :backups))
      (.addAllBackups builder (mapv Backup/from-edn (get arg :backups))))
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :unreachable))
      (.addAllUnreachable builder (seq (get arg :unreachable))))
    (.build builder)))

(defn to-edn
  [^ListBackupsResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getBackupsList arg))
                  (assoc :backups (mapv Backup/to-edn (.getBackupsList arg)))
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getUnreachableList arg))
                  (assoc :unreachable
                    (protobuf/ProtocolStringList-to-edn (.getUnreachableList
                                                          arg))))]
      (global/strict! :gcp.secretmanager.v1/ListBackupsResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for\n[SecretOperationsService.ListBackups][google.cloud.secretmanager.v1.SecretOperationsService.ListBackups].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.ListBackupsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/ListBackupsResponse}
   [:backups
    {:optional true,
     :getter-doc
       "<pre>\nThe list of [Backups][google.cloud.secretmanager.v1.Backup] in the\nlocation.\n</pre>\n\n<code>repeated .google.cloud.secretmanager.v1.Backup backups = 1;</code>",
     :setter-doc
       "<pre>\nThe list of [Backups][google.cloud.secretmanager.v1.Backup] in the\nlocation.\n</pre>\n\n<code>repeated .google.cloud.secretmanager.v1.Backup backups = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.secretmanager.v1/Backup]]
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nA token identifying a page of results the server should return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nA token identifying a page of results the server should return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:unreachable
    {:optional true,
     :getter-doc
       "<pre>\nUnordered list. Resource names of the unreachable locations.\nFormat: `projects/{project}/locations/{location}`\n</pre>\n\n<code>repeated string unreachable = 3 [(.google.api.field_behavior) = UNORDERED_LIST];</code>\n\n@return A list containing the unreachable.",
     :setter-doc
       "<pre>\nUnordered list. Resource names of the unreachable locations.\nFormat: `projects/{project}/locations/{location}`\n</pre>\n\n<code>repeated string unreachable = 3 [(.google.api.field_behavior) = UNORDERED_LIST];</code>\n\n@param values The unreachable to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.secretmanager.v1.ListBackupsResponse"
                          {:gcp.secretmanager.v1/ListBackupsResponse schema})