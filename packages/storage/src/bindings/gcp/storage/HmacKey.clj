;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.HmacKey
  {:doc "HMAC key for a service account."
   :file-git-sha "12cc1b0390726cf6b29c4caa4af6d6c133e0901e"
   :fqcn "com.google.cloud.storage.HmacKey"
   :gcp.dev/certification
     {:base-seed 1798637120661
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :passed-stages
        {:smoke 1798637120661 :standard 1798637120662 :stress 1798637120663}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:25:20.679870092Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global]
            [gcp.storage.ServiceAccount :as ServiceAccount])
  (:import [com.google.cloud.storage HmacKey HmacKey$Builder
            HmacKey$HmacKeyMetadata HmacKey$HmacKeyMetadata$Builder
            HmacKey$HmacKeyState]))

(declare from-edn
         to-edn
         HmacKeyState-from-edn
         HmacKeyState-to-edn
         HmacKeyMetadata-from-edn
         HmacKeyMetadata-to-edn)

(def HmacKeyState-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.storage/HmacKey.HmacKeyState} "ACTIVE" "INACTIVE" "DELETED"])

(defn ^HmacKey$HmacKeyMetadata HmacKeyMetadata-from-edn
  [arg]
  (let [builder (HmacKey$HmacKeyMetadata/newBuilder
                  (ServiceAccount/from-edn (get arg :serviceAccount)))]
    (when (some? (get arg :accessId))
      (.setAccessId builder (get arg :accessId)))
    (when (some? (get arg :createTime))
      (.setCreateTimeOffsetDateTime builder (get arg :createTime)))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :id)) (.setId builder (get arg :id)))
    (when (some? (get arg :projectId))
      (.setProjectId builder (get arg :projectId)))
    (when (some? (get arg :state))
      (.setState builder (HmacKey$HmacKeyState/valueOf (get arg :state))))
    (when (some? (get arg :updateTime))
      (.setUpdateTimeOffsetDateTime builder (get arg :updateTime)))
    (.build builder)))

(defn HmacKeyMetadata-to-edn
  [^HmacKey$HmacKeyMetadata arg]
  (when arg
    (cond-> {:serviceAccount (ServiceAccount/to-edn (.getServiceAccount arg))}
      (some->> (.getAccessId arg)
               (not= ""))
        (assoc :accessId (.getAccessId arg))
      (.getCreateTimeOffsetDateTime arg) (assoc :createTime
                                           (.getCreateTimeOffsetDateTime arg))
      (some->> (.getEtag arg)
               (not= ""))
        (assoc :etag (.getEtag arg))
      (some->> (.getId arg)
               (not= ""))
        (assoc :id (.getId arg))
      (some->> (.getProjectId arg)
               (not= ""))
        (assoc :projectId (.getProjectId arg))
      (.getState arg) (assoc :state (.name (.getState arg)))
      (.getUpdateTimeOffsetDateTime arg)
        (assoc :updateTime (.getUpdateTimeOffsetDateTime arg)))))

(def HmacKeyMetadata-schema
  [:map
   {:closed true,
    :doc
      "The metadata for a service account HMAC key. This class holds all data associated with an HMAC\nkey other than the secret key.",
    :gcp/category :nested/accessor-with-builder,
    :gcp/key :gcp.storage/HmacKey.HmacKeyMetadata}
   [:accessId
    {:optional true,
     :getter-doc
       "Returns the access id for this HMAC key. This is the id needed to get or delete the key. *",
     :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:createTime
    {:optional true,
     :getter-doc "Returns the creation time of this HMAC key. *",
     :setter-doc nil} :OffsetDateTime]
   [:etag
    {:optional true,
     :getter-doc
       "Returns HTTP 1.1 Entity tag for this HMAC key.\n\n@see <a href=\"http://tools.ietf.org/html/rfc2616#section-3.11\">Entity Tags</a>",
     :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:id
    {:optional true,
     :getter-doc "Returns the resource name of this HMAC key. *",
     :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:projectId
    {:optional true,
     :getter-doc "Returns the project id associated with this HMAC key. *",
     :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:serviceAccount
    {:getter-doc "Returns the service account associated with this HMAC key. *"}
    :gcp.storage/ServiceAccount]
   [:state
    {:optional true,
     :getter-doc "Returns the current state of this HMAC key. *",
     :setter-doc nil} [:enum {:closed true} "ACTIVE" "INACTIVE" "DELETED"]]
   [:updateTime
    {:optional true,
     :getter-doc "Returns the last updated time of this HMAC key. *",
     :setter-doc nil} :OffsetDateTime]])

(defn ^HmacKey from-edn
  [arg]
  (global/strict! :gcp.storage/HmacKey arg :from-edn)
  (let [builder (HmacKey/newBuilder (get arg :secretKey))]
    (when (some? (get arg :metadata))
      (.setMetadata builder (HmacKeyMetadata-from-edn (get arg :metadata))))
    (.build builder)))

(defn to-edn
  [^HmacKey arg]
  (when arg
    (let [res (cond-> {:secretKey (.getSecretKey arg)}
                (.getMetadata arg) (assoc :metadata
                                     (HmacKeyMetadata-to-edn (.getMetadata
                                                               arg))))]
      (global/strict! :gcp.storage/HmacKey res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "HMAC key for a service account.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.storage/HmacKey}
   [:metadata
    {:optional true,
     :getter-doc "Returns the metadata associated with this HMAC key. *",
     :setter-doc nil} [:ref :gcp.storage/HmacKey.HmacKeyMetadata]]
   [:secretKey
    {:getter-doc "Returns the secret key associated with this HMAC key. *"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.storage.HmacKey"
  {:gcp.storage/HmacKey schema,
   :gcp.storage/HmacKey.HmacKeyMetadata HmacKeyMetadata-schema,
   :gcp.storage/HmacKey.HmacKeyState HmacKeyState-schema})