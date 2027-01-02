;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DateTime
  {:doc
     "Represents civil time (or occasionally physical time).\n\nThis type can represent a civil time in one of a few possible ways:\n\n* When utc_offset is set and time_zone is unset: a civil time on a calendar\nday with a particular offset from UTC.\n* When time_zone is set and utc_offset is unset: a civil time on a calendar\nday in a particular time zone.\n* When neither time_zone nor utc_offset is set: a civil time on a calendar\nday in local time.\n\nThe date is relative to the Proleptic Gregorian Calendar.\n\nIf year, month, or day are 0, the DateTime is considered not to have a\nspecific year, month, or day respectively.\n\nThis type may also be used to represent a physical time if all the date and\ntime fields are set and either case of the `time_offset` oneof is set.\nConsider using `Timestamp` message for physical time instead. If your use\ncase also would like to store the user's timezone, that can be done in\nanother field.\n\nThis type is more flexible than some applications may want. Make sure to\ndocument and validate your application's limitations.\n\nProtobuf type `google.cloud.compute.v1.DateTime`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DateTime"
   :gcp.dev/certification
     {:base-seed 1798842828422
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842828422 :standard 1798842828423 :stress 1798842828424}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:48.428133012Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.compute.v1.TimeZone :as TimeZone]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 DateTime DateTime$Builder]))

(declare from-edn to-edn)

(defn ^DateTime from-edn
  [arg]
  (global/strict! :gcp.compute.v1/DateTime arg :from-edn)
  (let [builder (DateTime/newBuilder)]
    (when (some? (get arg :day)) (.setDay builder (int (get arg :day))))
    (when (some? (get arg :hours)) (.setHours builder (int (get arg :hours))))
    (when (some? (get arg :minutes))
      (.setMinutes builder (int (get arg :minutes))))
    (when (some? (get arg :month)) (.setMonth builder (int (get arg :month))))
    (when (some? (get arg :nanos)) (.setNanos builder (int (get arg :nanos))))
    (when (some? (get arg :seconds))
      (.setSeconds builder (int (get arg :seconds))))
    (when (some? (get arg :timeZone))
      (.setTimeZone builder (TimeZone/from-edn (get arg :timeZone))))
    (when (some? (get arg :utcOffset))
      (.setUtcOffset builder (get arg :utcOffset)))
    (when (some? (get arg :year)) (.setYear builder (int (get arg :year))))
    (.build builder)))

(defn to-edn
  [^DateTime arg]
  (when arg
    (let [res (cond-> {}
                (.hasDay arg) (assoc :day (.getDay arg))
                (.hasHours arg) (assoc :hours (.getHours arg))
                (.hasMinutes arg) (assoc :minutes (.getMinutes arg))
                (.hasMonth arg) (assoc :month (.getMonth arg))
                (.hasNanos arg) (assoc :nanos (.getNanos arg))
                (.hasSeconds arg) (assoc :seconds (.getSeconds arg))
                (.hasTimeZone arg) (assoc :timeZone
                                     (TimeZone/to-edn (.getTimeZone arg)))
                (.hasUtcOffset arg) (assoc :utcOffset (.getUtcOffset arg))
                (.hasYear arg) (assoc :year (.getYear arg)))]
      (global/strict! :gcp.compute.v1/DateTime res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents civil time (or occasionally physical time).\n\nThis type can represent a civil time in one of a few possible ways:\n\n* When utc_offset is set and time_zone is unset: a civil time on a calendar\nday with a particular offset from UTC.\n* When time_zone is set and utc_offset is unset: a civil time on a calendar\nday in a particular time zone.\n* When neither time_zone nor utc_offset is set: a civil time on a calendar\nday in local time.\n\nThe date is relative to the Proleptic Gregorian Calendar.\n\nIf year, month, or day are 0, the DateTime is considered not to have a\nspecific year, month, or day respectively.\n\nThis type may also be used to represent a physical time if all the date and\ntime fields are set and either case of the `time_offset` oneof is set.\nConsider using `Timestamp` message for physical time instead. If your use\ncase also would like to store the user's timezone, that can be done in\nanother field.\n\nThis type is more flexible than some applications may want. Make sure to\ndocument and validate your application's limitations.\n\nProtobuf type `google.cloud.compute.v1.DateTime`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DateTime}
   [:day
    {:optional true,
     :doc
       "Optional. Day of month. Must be from 1 to 31 and valid for the year and\nmonth, or 0 if specifying a datetime without a day.\n\n`optional int32 day = 99228;`"}
    :i32]
   [:hours
    {:optional true,
     :doc
       "Optional. Hours of day in 24 hour format. Should be from 0 to 23, defaults\nto 0 (midnight). An API may choose to allow the value \"24:00:00\" for\nscenarios like business closing time.\n\n`optional int32 hours = 99469071;`"}
    :i32]
   [:minutes
    {:optional true,
     :doc
       "Optional. Minutes of hour of day. Must be from 0 to 59, defaults to 0.\n\n`optional int32 minutes = 528030943;`"}
    :i32]
   [:month
    {:optional true,
     :doc
       "Optional. Month of year. Must be from 1 to 12, or 0 if specifying a\ndatetime without a month.\n\n`optional int32 month = 104080000;`"}
    :i32]
   [:nanos
    {:optional true,
     :doc
       "Optional. Fractions of seconds in nanoseconds. Must be from 0 to\n999,999,999, defaults to 0.\n\n`optional int32 nanos = 104586303;`"}
    :i32]
   [:seconds
    {:optional true,
     :doc
       "Optional. Seconds of minutes of the time. Must normally be from 0 to 59,\ndefaults to 0. An API may allow the value 60 if it allows leap-seconds.\n\n`optional int32 seconds = 359484031;`"}
    :i32]
   [:timeZone
    {:optional true,
     :doc
       "Time zone.\n\n`optional .google.cloud.compute.v1.TimeZone time_zone = 36848094;`"}
    :gcp.compute.v1/TimeZone]
   [:utcOffset
    {:optional true,
     :doc
       "UTC offset. Must be whole seconds, between -18 hours and +18 hours.\nFor example, a UTC offset of -4:00 would be represented as\n{ seconds: -14400 }.\n\n`optional string utc_offset = 89045902;`"}
    [:string {:gen/max 1}]]
   [:year
    {:optional true,
     :doc
       "Optional. Year of date. Must be from 1 to 9999, or 0 if specifying a\ndatetime without a year.\n\n`optional int32 year = 3704893;`"}
    :i32]])

(global/include-registry! "gcp.compute.v1.DateTime"
                          {:gcp.compute.v1/DateTime schema})