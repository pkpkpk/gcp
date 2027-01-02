;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GoogleTypeDate
  {:doc
     "Represents a whole or partial calendar date, such as a birthday. The time of day and time zone\nare either specified elsewhere or are insignificant. The date is relative to the Gregorian\nCalendar. This can represent one of the following: * A full date, with non-zero year, month, and\nday values. * A month and day, with a zero year (for example, an anniversary). * A year on its\nown, with a zero month and a zero day. * A year and month, with a zero day (for example, a credit\ncard expiration date). Related types: * google.type.TimeOfDay * google.type.DateTime *\ngoogle.protobuf.Timestamp. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GoogleTypeDate"
   :gcp.dev/certification
     {:base-seed 1798842850810
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842850810 :standard 1798842850811 :stress 1798842850812}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:10.815325255Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.day arg))
                  (assoc :day (when (.isPresent (.day arg)) (.get (.day arg))))
                (.isPresent (.month arg)) (assoc :month
                                            (when (.isPresent (.month arg))
                                              (.get (.month arg))))
                (.isPresent (.year arg)) (assoc :year
                                           (when (.isPresent (.year arg))
                                             (.get (.year arg)))))]
      (global/strict! :gcp.genai.types/GoogleTypeDate res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents a whole or partial calendar date, such as a birthday. The time of day and time zone\nare either specified elsewhere or are insignificant. The date is relative to the Gregorian\nCalendar. This can represent one of the following: * A full date, with non-zero year, month, and\nday values. * A month and day, with a zero year (for example, an anniversary). * A year on its\nown, with a zero month and a zero day. * A year and month, with a zero day (for example, a credit\ncard expiration date). Related types: * google.type.TimeOfDay * google.type.DateTime *\ngoogle.protobuf.Timestamp. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GoogleTypeDate}
   [:day
    {:optional true,
     :doc
       "Setter for day.\n\nday: Day of a month. Must be from 1 to 31 and valid for the year and month, or 0 to\nspecify a year by itself or a year and month where the day isn't significant."}
    :i32]
   [:month
    {:optional true,
     :doc
       "Setter for month.\n\nmonth: Month of a year. Must be from 1 to 12, or 0 to specify a year without a month and\nday."}
    :i32]
   [:year
    {:optional true,
     :doc
       "Setter for year.\n\nyear: Year of the date. Must be from 1 to 9999, or 0 to specify a date without a year."}
    :i32]])

(global/include-registry! "gcp.genai.types.GoogleTypeDate"
                          {:gcp.genai.types/GoogleTypeDate schema})