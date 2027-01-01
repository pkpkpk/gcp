;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Duration
  {:doc
     "<pre>\nA Duration represents a fixed-length span of time represented\nas a count of seconds and fractions of seconds at nanosecond\nresolution. It is independent of any calendar and concepts like \"day\"\nor \"month\". Range is approximately 10,000 years.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Duration}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Duration"
   :gcp.dev/certification
     {:base-seed 1798810097012
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810097012 :standard 1798810097013 :stress 1798810097014}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:17.015815173Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let long some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Duration Duration$Builder]))

(declare from-edn to-edn)

(defn ^Duration from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Duration arg :from-edn)
  (let [builder (Duration/newBuilder)]
    (when (some? (get arg :nanos)) (.setNanos builder (int (get arg :nanos))))
    (when (some? (get arg :seconds))
      (.setSeconds builder (long (get arg :seconds))))
    (.build builder)))

(defn to-edn
  [^Duration arg]
  (when arg
    (let [res (cond-> {}
                (.hasNanos arg) (assoc :nanos (.getNanos arg))
                (.hasSeconds arg) (assoc :seconds (.getSeconds arg)))]
      (global/strict! :gcp.compute.v1/Duration res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA Duration represents a fixed-length span of time represented\nas a count of seconds and fractions of seconds at nanosecond\nresolution. It is independent of any calendar and concepts like \"day\"\nor \"month\". Range is approximately 10,000 years.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Duration}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Duration}
   [:nanos
    {:optional true,
     :getter-doc
       "<pre>\nSpan of time that's a fraction of a second at nanosecond resolution.\nDurations less than one second are represented with a 0\n`seconds` field and a positive `nanos` field. Must be from 0\nto 999,999,999 inclusive.\n</pre>\n\n<code>optional int32 nanos = 104586303;</code>\n\n@return The nanos.",
     :setter-doc
       "<pre>\nSpan of time that's a fraction of a second at nanosecond resolution.\nDurations less than one second are represented with a 0\n`seconds` field and a positive `nanos` field. Must be from 0\nto 999,999,999 inclusive.\n</pre>\n\n<code>optional int32 nanos = 104586303;</code>\n\n@param value The nanos to set.\n@return This builder for chaining."}
    :i32]
   [:seconds
    {:optional true,
     :getter-doc
       "<pre>\nSpan of time at a resolution of a second. Must be from 0\nto 315,576,000,000 inclusive. Note: these bounds are computed from:\n60 sec/min * 60 min/hr * 24 hr/day * 365.25 days/year * 10000 years\n</pre>\n\n<code>optional int64 seconds = 359484031;</code>\n\n@return The seconds.",
     :setter-doc
       "<pre>\nSpan of time at a resolution of a second. Must be from 0\nto 315,576,000,000 inclusive. Note: these bounds are computed from:\n60 sec/min * 60 min/hr * 24 hr/day * 365.25 days/year * 10000 years\n</pre>\n\n<code>optional int64 seconds = 359484031;</code>\n\n@param value The seconds to set.\n@return This builder for chaining."}
    :i64]])

(global/include-registry! "gcp.compute.v1.Duration"
                          {:gcp.compute.v1/Duration schema})