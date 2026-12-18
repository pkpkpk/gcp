;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GoogleTypeDate
  {:doc
     "Represents a whole or partial calendar date, such as a birthday. The time of day and time zone\nare either specified elsewhere or are insignificant. The date is relative to the Gregorian\nCalendar. This can represent one of the following: * A full date, with non-zero year, month, and\nday values. * A month and day, with a zero year (for example, an anniversary). * A year on its\nown, with a zero month and a zero day. * A year and month, with a zero day (for example, a credit\ncard expiration date). Related types: * google.type.TimeOfDay * google.type.DateTime *\ngoogle.protobuf.Timestamp. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GoogleTypeDate"
   :gcp.dev/certification
     {:base-seed 1797599993502
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599993502 :standard 1797599993503 :stress 1797599993504}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:19:54.431198758Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types GoogleTypeDate GoogleTypeDate$Builder]))

(declare from-edn to-edn)

(defn ^GoogleTypeDate from-edn
  [arg]
  (global/strict! :gcp.genai.types/GoogleTypeDate arg :from-edn)
  (let [builder (GoogleTypeDate/builder)]
    (when (some? (get arg :day)) (.day builder (int (get arg :day))))
    (when (some? (get arg :month)) (.month builder (int (get arg :month))))
    (when (some? (get arg :year)) (.year builder (int (get arg :year))))
    (.build builder)))

(defn to-edn
  [^GoogleTypeDate arg]
  {:post [(global/strict! :gcp.genai.types/GoogleTypeDate % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.day arg))
        (assoc :day (when (.isPresent (.day arg)) (.get (.day arg))))
      (.isPresent (.month arg))
        (assoc :month (when (.isPresent (.month arg)) (.get (.month arg))))
      (.isPresent (.year arg))
        (assoc :year (when (.isPresent (.year arg)) (.get (.year arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents a whole or partial calendar date, such as a birthday. The time of day and time zone\nare either specified elsewhere or are insignificant. The date is relative to the Gregorian\nCalendar. This can represent one of the following: * A full date, with non-zero year, month, and\nday values. * A month and day, with a zero year (for example, an anniversary). * A year on its\nown, with a zero month and a zero day. * A year and month, with a zero day (for example, a credit\ncard expiration date). Related types: * google.type.TimeOfDay * google.type.DateTime *\ngoogle.protobuf.Timestamp. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GoogleTypeDate}
   [:day
    {:optional true,
     :getter-doc
       "Day of a month. Must be from 1 to 31 and valid for the year and month, or 0 to specify a year\nby itself or a year and month where the day isn't significant.",
     :setter-doc
       "Setter for day.\n\n<p>day: Day of a month. Must be from 1 to 31 and valid for the year and month, or 0 to\nspecify a year by itself or a year and month where the day isn't significant."}
    :i32]
   [:month
    {:optional true,
     :getter-doc
       "Month of a year. Must be from 1 to 12, or 0 to specify a year without a month and day.",
     :setter-doc
       "Setter for month.\n\n<p>month: Month of a year. Must be from 1 to 12, or 0 to specify a year without a month and\nday."}
    :i32]
   [:year
    {:optional true,
     :getter-doc
       "Year of the date. Must be from 1 to 9999, or 0 to specify a date without a year.",
     :setter-doc
       "Setter for year.\n\n<p>year: Year of the date. Must be from 1 to 9999, or 0 to specify a date without a year."}
    :i32]])

(global/include-registry! "gcp.genai.types.GoogleTypeDate"
                          {:gcp.genai.types/GoogleTypeDate schema})