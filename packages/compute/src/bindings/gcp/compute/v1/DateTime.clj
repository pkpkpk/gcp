;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DateTime
  {:doc
     "<pre>\nRepresents civil time (or occasionally physical time).\n\nThis type can represent a civil time in one of a few possible ways:\n\n* When utc_offset is set and time_zone is unset: a civil time on a calendar\nday with a particular offset from UTC.\n* When time_zone is set and utc_offset is unset: a civil time on a calendar\nday in a particular time zone.\n* When neither time_zone nor utc_offset is set: a civil time on a calendar\nday in local time.\n\nThe date is relative to the Proleptic Gregorian Calendar.\n\nIf year, month, or day are 0, the DateTime is considered not to have a\nspecific year, month, or day respectively.\n\nThis type may also be used to represent a physical time if all the date and\ntime fields are set and either case of the `time_offset` oneof is set.\nConsider using `Timestamp` message for physical time instead. If your use\ncase also would like to store the user's timezone, that can be done in\nanother field.\n\nThis type is more flexible than some applications may want. Make sure to\ndocument and validate your application's limitations.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DateTime}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DateTime"
   :gcp.dev/certification
     {:base-seed 1798810101919
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810101919 :standard 1798810101920 :stress 1798810101921}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:21.926083290Z"}}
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
      "<pre>\nRepresents civil time (or occasionally physical time).\n\nThis type can represent a civil time in one of a few possible ways:\n\n* When utc_offset is set and time_zone is unset: a civil time on a calendar\nday with a particular offset from UTC.\n* When time_zone is set and utc_offset is unset: a civil time on a calendar\nday in a particular time zone.\n* When neither time_zone nor utc_offset is set: a civil time on a calendar\nday in local time.\n\nThe date is relative to the Proleptic Gregorian Calendar.\n\nIf year, month, or day are 0, the DateTime is considered not to have a\nspecific year, month, or day respectively.\n\nThis type may also be used to represent a physical time if all the date and\ntime fields are set and either case of the `time_offset` oneof is set.\nConsider using `Timestamp` message for physical time instead. If your use\ncase also would like to store the user's timezone, that can be done in\nanother field.\n\nThis type is more flexible than some applications may want. Make sure to\ndocument and validate your application's limitations.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DateTime}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DateTime}
   [:day
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Day of month. Must be from 1 to 31 and valid for the year and\nmonth, or 0 if specifying a datetime without a day.\n</pre>\n\n<code>optional int32 day = 99228;</code>\n\n@return The day.",
     :setter-doc
       "<pre>\nOptional. Day of month. Must be from 1 to 31 and valid for the year and\nmonth, or 0 if specifying a datetime without a day.\n</pre>\n\n<code>optional int32 day = 99228;</code>\n\n@param value The day to set.\n@return This builder for chaining."}
    :i32]
   [:hours
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Hours of day in 24 hour format. Should be from 0 to 23, defaults\nto 0 (midnight). An API may choose to allow the value \"24:00:00\" for\nscenarios like business closing time.\n</pre>\n\n<code>optional int32 hours = 99469071;</code>\n\n@return The hours.",
     :setter-doc
       "<pre>\nOptional. Hours of day in 24 hour format. Should be from 0 to 23, defaults\nto 0 (midnight). An API may choose to allow the value \"24:00:00\" for\nscenarios like business closing time.\n</pre>\n\n<code>optional int32 hours = 99469071;</code>\n\n@param value The hours to set.\n@return This builder for chaining."}
    :i32]
   [:minutes
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Minutes of hour of day. Must be from 0 to 59, defaults to 0.\n</pre>\n\n<code>optional int32 minutes = 528030943;</code>\n\n@return The minutes.",
     :setter-doc
       "<pre>\nOptional. Minutes of hour of day. Must be from 0 to 59, defaults to 0.\n</pre>\n\n<code>optional int32 minutes = 528030943;</code>\n\n@param value The minutes to set.\n@return This builder for chaining."}
    :i32]
   [:month
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Month of year. Must be from 1 to 12, or 0 if specifying a\ndatetime without a month.\n</pre>\n\n<code>optional int32 month = 104080000;</code>\n\n@return The month.",
     :setter-doc
       "<pre>\nOptional. Month of year. Must be from 1 to 12, or 0 if specifying a\ndatetime without a month.\n</pre>\n\n<code>optional int32 month = 104080000;</code>\n\n@param value The month to set.\n@return This builder for chaining."}
    :i32]
   [:nanos
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Fractions of seconds in nanoseconds. Must be from 0 to\n999,999,999, defaults to 0.\n</pre>\n\n<code>optional int32 nanos = 104586303;</code>\n\n@return The nanos.",
     :setter-doc
       "<pre>\nOptional. Fractions of seconds in nanoseconds. Must be from 0 to\n999,999,999, defaults to 0.\n</pre>\n\n<code>optional int32 nanos = 104586303;</code>\n\n@param value The nanos to set.\n@return This builder for chaining."}
    :i32]
   [:seconds
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Seconds of minutes of the time. Must normally be from 0 to 59,\ndefaults to 0. An API may allow the value 60 if it allows leap-seconds.\n</pre>\n\n<code>optional int32 seconds = 359484031;</code>\n\n@return The seconds.",
     :setter-doc
       "<pre>\nOptional. Seconds of minutes of the time. Must normally be from 0 to 59,\ndefaults to 0. An API may allow the value 60 if it allows leap-seconds.\n</pre>\n\n<code>optional int32 seconds = 359484031;</code>\n\n@param value The seconds to set.\n@return This builder for chaining."}
    :i32]
   [:timeZone
    {:optional true,
     :getter-doc
       "<pre>\nTime zone.\n</pre>\n\n<code>optional .google.cloud.compute.v1.TimeZone time_zone = 36848094;</code>\n\n@return The timeZone.",
     :setter-doc
       "<pre>\nTime zone.\n</pre>\n\n<code>optional .google.cloud.compute.v1.TimeZone time_zone = 36848094;</code>"}
    :gcp.compute.v1/TimeZone]
   [:utcOffset
    {:optional true,
     :getter-doc
       "<pre>\nUTC offset. Must be whole seconds, between -18 hours and +18 hours.\nFor example, a UTC offset of -4:00 would be represented as\n{ seconds: -14400 }.\n</pre>\n\n<code>optional string utc_offset = 89045902;</code>\n\n@return The utcOffset.",
     :setter-doc
       "<pre>\nUTC offset. Must be whole seconds, between -18 hours and +18 hours.\nFor example, a UTC offset of -4:00 would be represented as\n{ seconds: -14400 }.\n</pre>\n\n<code>optional string utc_offset = 89045902;</code>\n\n@param value The utcOffset to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:year
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Year of date. Must be from 1 to 9999, or 0 if specifying a\ndatetime without a year.\n</pre>\n\n<code>optional int32 year = 3704893;</code>\n\n@return The year.",
     :setter-doc
       "<pre>\nOptional. Year of date. Must be from 1 to 9999, or 0 if specifying a\ndatetime without a year.\n</pre>\n\n<code>optional int32 year = 3704893;</code>\n\n@param value The year to set.\n@return This builder for chaining."}
    :i32]])

(global/include-registry! "gcp.compute.v1.DateTime"
                          {:gcp.compute.v1/DateTime schema})