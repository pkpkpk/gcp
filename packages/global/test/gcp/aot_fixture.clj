(ns gcp.aot-fixture
  "Synthetic consumer namespace exercising every public macro in gcp.global and gcp.dwim
   for AOT compilation regression testing."
  (:require
    [gcp.dwim :as dwim]
    [gcp.global :as g]))

(def scalar-instance-schema
  (g/instance-schema java.time.Duration))

(def inner-class-instance-schema
  (g/instance-schema java.util.Map$Entry))

(def array-instance-schema
  (g/instance-schema java.lang.String/1))

(def props-array-instance-schema
  (g/instance-schema {:doc "array of strings"} java.lang.String/1))

(g/include-registry!
  "gcp.aot-fixture"
  {:gcp.aot-fixture/SymOp
   [:map {:closed true}
    [:name :string]]
   :gcp.aot-fixture/InlineOp
   [:map {:closed true}
    [:value :int]]})

(defn strict-check-two-arity [v]
  {:post [(g/strict! :string %)]}
  v)

(defn strict-check-three-arity [v]
  {:post [(g/strict! :string % :to-edn)]}
  (g/strict! :string v :from-edn)
  v)

(def SymOp-arities
  {1 [:catn [:name :string]]})

(dwim/defdwim ->SymOp
  {:facade      gcp.aot-fixture/sym-op
   :cmd         :gcp.aot-fixture/SymOp
   :arities     SymOp-arities
   :normalize   (fn [m] m)
   :group       :fixture
   :semantics   #{:read-only}
   :returns     :string
   :java/method "symOp"
   :aliases     nil})

(dwim/defdwim ->InlineOp
  {:facade  gcp.aot-fixture/inline-op
   :cmd     :gcp.aot-fixture/InlineOp
   :arities {1 [:catn [:value :int]]}})
