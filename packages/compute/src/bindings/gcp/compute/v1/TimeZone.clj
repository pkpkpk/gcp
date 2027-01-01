;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.TimeZone
  {:doc
     "<pre>\nRepresents a time zone from the\n[IANA Time Zone Database](https://www.iana.org/time-zones).\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.TimeZone}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.TimeZone"
   :gcp.dev/certification
     {:base-seed 1798810100006
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810100006 :standard 1798810100007 :stress 1798810100008}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:20.008752698Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 TimeZone TimeZone$Builder]))

(declare from-edn to-edn)

(defn ^TimeZone from-edn
  [arg]
  (global/strict! :gcp.compute.v1/TimeZone arg :from-edn)
  (let [builder (TimeZone/newBuilder)]
    (when (some? (get arg :id)) (.setId builder (get arg :id)))
    (when (some? (get arg :version)) (.setVersion builder (get arg :version)))
    (.build builder)))

(defn to-edn
  [^TimeZone arg]
  (when arg
    (let [res (cond-> {}
                (.hasId arg) (assoc :id (.getId arg))
                (.hasVersion arg) (assoc :version (.getVersion arg)))]
      (global/strict! :gcp.compute.v1/TimeZone res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents a time zone from the\n[IANA Time Zone Database](https://www.iana.org/time-zones).\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.TimeZone}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/TimeZone}
   [:id
    {:optional true,
     :getter-doc
       "<pre>\nIANA Time Zone Database time zone. For example \"America/New_York\".\n</pre>\n\n<code>optional string id = 3355;</code>\n\n@return The id.",
     :setter-doc
       "<pre>\nIANA Time Zone Database time zone. For example \"America/New_York\".\n</pre>\n\n<code>optional string id = 3355;</code>\n\n@param value The id to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:version
    {:optional true,
     :getter-doc
       "<pre>\nOptional. IANA Time Zone Database version number. For example \"2019a\".\n</pre>\n\n<code>optional string version = 351608024;</code>\n\n@return The version.",
     :setter-doc
       "<pre>\nOptional. IANA Time Zone Database version number. For example \"2019a\".\n</pre>\n\n<code>optional string version = 351608024;</code>\n\n@param value The version to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.TimeZone"
                          {:gcp.compute.v1/TimeZone schema})