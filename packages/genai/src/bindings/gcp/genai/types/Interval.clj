;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Interval
  {:doc
     "Represents a time interval, encoded as a Timestamp start (inclusive) and a Timestamp end\n(exclusive). The start must be less than or equal to the end. When the start equals the end, the\ninterval is empty (matches no time). When both start and end are unspecified, the interval\nmatches any time."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.Interval"
   :gcp.dev/certification
     {:base-seed 1797599757648
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599757648 :standard 1797599757649 :stress 1797599757650}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:15:58.557939349Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Interval Interval$Builder]))

(declare from-edn to-edn)

(defn ^Interval from-edn
  [arg]
  (global/strict! :gcp.genai.types/Interval arg :from-edn)
  (let [builder (Interval/builder)]
    (when (some? (get arg :endTime))
      (.endTime builder
                (if (instance? java.time.Instant (get arg :endTime))
                  (get arg :endTime)
                  (.toInstant (get arg :endTime)))))
    (when (some? (get arg :startTime))
      (.startTime builder
                  (if (instance? java.time.Instant (get arg :startTime))
                    (get arg :startTime)
                    (.toInstant (get arg :startTime)))))
    (.build builder)))

(defn to-edn
  [^Interval arg]
  {:post [(global/strict! :gcp.genai.types/Interval % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.endTime arg)) (assoc :endTime
                                    (when (.isPresent (.endTime arg))
                                      (.get (.endTime arg))))
      (.isPresent (.startTime arg)) (assoc :startTime
                                      (when (.isPresent (.startTime arg))
                                        (.get (.startTime arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents a time interval, encoded as a Timestamp start (inclusive) and a Timestamp end\n(exclusive). The start must be less than or equal to the end. When the start equals the end, the\ninterval is empty (matches no time). When both start and end are unspecified, the interval\nmatches any time.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Interval}
   [:endTime
    {:optional true,
     :getter-doc
       "Optional. Exclusive end of the interval. If specified, a Timestamp matching this interval will\nhave to be before the end.",
     :setter-doc
       "Setter for endTime.\n\n<p>endTime: Optional. Exclusive end of the interval. If specified, a Timestamp matching this\ninterval will have to be before the end."}
    :inst]
   [:startTime
    {:optional true,
     :getter-doc
       "Optional. Inclusive start of the interval. If specified, a Timestamp matching this interval\nwill have to be the same or after the start.",
     :setter-doc
       "Setter for startTime.\n\n<p>startTime: Optional. Inclusive start of the interval. If specified, a Timestamp matching\nthis interval will have to be the same or after the start."}
    :inst]])

(global/include-registry! "gcp.genai.types.Interval"
                          {:gcp.genai.types/Interval schema})