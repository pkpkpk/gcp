(ns gcp.dev.toolchain.fuzz.generators
  (:require
   [clojure.test.check.generators :as gen]
   gcp.gen
   [gcp.global :as g]
   [malli.core :as m]
   [malli.registry :as mr])
  (:import
   (java.io FileNotFoundException)
   (java.time Duration Instant LocalDate LocalDateTime LocalTime OffsetDateTime ZoneOffset)
   (java.time.temporal ChronoUnit)
   (org.threeten.extra PeriodDuration)))

(defn optional-gen
  "Wraps a test.check generator to emit ::absent half the time for optional map keys."
  [generator]
  (when-not (gen/generator? generator)
    (throw (ex-info "Expected a test.check generator for optional-gen" {:generator generator})))
  (gen/one-of [(gen/return ::absent) generator]))

(defn add-optional
  "Associates k -> v into m unless v is ::absent."
  [m k v]
  (if (= ::absent v)
    m
    (assoc m k v)))

(defn with-gen [schema gen]
  (cond
    (vector? schema)
    (let [[type props & rest] schema]
      (if (map? props)
        (into [type (assoc props :gen/gen gen)] rest)
        (into [type {:gen/gen gen} props] rest)))

    (or (keyword? schema) (symbol? schema))
    [schema {:gen/gen gen}]

    (m/schema? schema)
    (with-gen (m/form schema) gen)

    :else
    (throw (ex-info "Unsupported schema type for with-gen" {:schema schema}))))

(defonce *custom-generators (atom {}))

(defn register-generator!
  "Registers a zero-arg generator factory fn for schema-key to be applied in test-registry."
  [schema-key gen-fn]
  (swap! *custom-generators assoc schema-key gen-fn))

(defn register-generators!
  "Registers a map of {schema-key gen-fn} into the fuzz generator registry."
  [m]
  (swap! *custom-generators merge m))

(defn ensure-package-generators!
  "Loads gcp.dev.<pkg>.generators if present on the classpath so package-specific
   custom generators are registered prior to fuzz certification."
  [pkg-key]
  (when pkg-key
    (let [ns-sym (symbol (str "gcp.dev." (name pkg-key) ".generators"))]
      (try
        (require ns-sym)
        true
        (catch FileNotFoundException _
          false)))))

(defn test-registry
  ([] (test-registry {}))
  ([registry]
   (let [global-registry (mr/schemas g/*registry*)
         base-reg (mr/registry
                    (merge global-registry
                           {:Time           (with-gen (g/instance-schema java.time.LocalTime)
                                                      (gen/return (.truncatedTo (LocalTime/now) ChronoUnit/MICROS)))
                            :Timestamp      (with-gen (g/get-schema :Timestamp)
                                                      (gen/return (.truncatedTo (Instant/now) ChronoUnit/MICROS)))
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
                                                      (gen/return (byte 64)))}))
         custom-entries (binding [g/*registry* base-reg]
                          (into {}
                                (keep (fn [[sk gen-fn]]
                                        (when-let [schema (get global-registry sk)]
                                          [sk (with-gen schema (gen-fn))])))
                                @*custom-generators))]
     (mr/registry
       (merge (mr/schemas base-reg)
              custom-entries
              registry)))))
