(ns gcp.dev.toolchain.fuzz.generators
  (:require
   [clojure.test.check.generators :as gen]
   gcp.gen
   [gcp.global :as g]
   [malli.core :as m]
   [malli.registry :as mr])
  (:import
   (java.time Duration LocalDate LocalDateTime LocalTime OffsetDateTime ZoneOffset)
   (java.time.temporal ChronoField ChronoUnit)
   (org.threeten.extra PeriodDuration)))

(defn with-gen [schema gen]
  (cond
    (vector? schema)
    (let [[type props & rest] schema]
      (if (map? props)
        (into [type (assoc props :gen/gen gen)] rest)
        (into [type {:gen/gen gen} props] rest)))

    (or (keyword? schema) (symbol? schema))
    [schema {:gen/gen gen}]

    :else
    (throw (ex-info "Unsupported schema type for with-gen" {:schema schema}))))

(defn test-registry
  ([] (test-registry {}))
  ([registry]
   (let [global-registry (mr/schemas g/*registry*)]
     (mr/registry
       (merge global-registry
              {:Time           (with-gen (g/instance-schema java.time.LocalTime)
                                         (gen/return (.truncatedTo (LocalTime/now) ChronoUnit/MICROS)))
               :Date           (with-gen (g/instance-schema java.time.LocalDate)
                                         (gen/return (LocalDate/now)))
               :DateTime       (with-gen (g/instance-schema java.time.LocalDateTime)
                                         (gen/return (.truncatedTo (LocalDateTime/now) ChronoUnit/MICROS)))
               :OffsetDateTime (with-gen (g/instance-schema java.time.OffsetDateTime)
                                         (gen/return (.truncatedTo (OffsetDateTime/now ZoneOffset/UTC) ChronoUnit/MICROS)))
               :Duration       (with-gen (g/instance-schema java.time.Duration)
                                         (gen/return (Duration/ofDays 1)))
               :PeriodDuration (with-gen (g/instance-schema org.threeten.extra.PeriodDuration)
                                         (gen/return (PeriodDuration/of (java.time.Period/ofDays 1))))
               :bigint         (with-gen (g/instance-schema java.math.BigInteger)
                                         (gen/return (java.math.BigInteger. "1")))
               :bigdec         (with-gen (g/instance-schema java.math.BigDecimal)
                                         (gen/return (bigdec 2.718)))
               :f32            (with-gen (g/get-schema :f32)
                                         (gen/return (float 2.718)))
               :f64            (with-gen (g/get-schema :f64)
                                         (gen/return (double 2.718)))
               :i32            (with-gen (g/get-schema :i32)
                                         (gen/return (int 123)))
               :pi32           (with-gen (g/get-schema :pi32)
                                         (gen/return (int 123)))
               :i64            (with-gen (g/get-schema :i64)
                                         (gen/return (long 124)))
               :pi64           (with-gen (g/get-schema :pi64)
                                         (gen/return (long 124)))
               :byte           (with-gen (g/get-schema :byte)
                                         (gen/return (byte 64)))}
              registry)))))
