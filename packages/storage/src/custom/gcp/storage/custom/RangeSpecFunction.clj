(ns gcp.storage.custom.RangeSpecFunction
  "Custom write-only binding for com.google.cloud.storage.RangeSpecFunction.

   Implemented as a custom binding because:
   1. RangeSpecFunction is an abstract class whose static factories (maxLength,
      linearExponential) return separate top-level peer subclasses rather than
      self or nested subclasses.
   2. RangeSpecFunction.andThen(RangeSpecFunction) composes recursively into an
      opaque AndThenRangeSpecFunction with no public getters (write-only)."
  (:require [gcp.global :as global])
  (:import [com.google.cloud.storage RangeSpecFunction]))

(defn ^RangeSpecFunction from-edn
  [arg]
  (global/strict! :gcp.storage/RangeSpecFunction arg :from-edn)
  (cond
    (contains? arg :maxLength)
    (RangeSpecFunction/maxLength (long (:maxLength arg)))

    (contains? arg :linearExponential)
    (let [cfg (:linearExponential arg)]
      (cond-> (RangeSpecFunction/linearExponential)
        (some? (:initialMaxLength cfg)) (.withInitialMaxLength (long (:initialMaxLength cfg)))
        (some? (:maxLengthScalar cfg)) (.withMaxLengthScalar (double (:maxLengthScalar cfg)))))

    (contains? arg :andThen)
    (let [fns (mapv from-edn (:andThen arg))]
      (reduce (fn [^RangeSpecFunction acc ^RangeSpecFunction f] (.andThen acc f)) fns))))

(def schema
  [:or
   {:closed true
    :gcp/category :custom
    :gcp/key :gcp.storage/RangeSpecFunction}
   [:map {:closed true}
    [:maxLength :int]]
   [:map {:closed true}
    [:linearExponential [:maybe [:map {:closed true}
                                 [:initialMaxLength {:optional true} :int]
                                 [:maxLengthScalar {:optional true} :double]]]]]
   [:map {:closed true}
    [:andThen [:vector {:min 1} [:ref :gcp.storage/RangeSpecFunction]]]]])

(global/include-registry! "gcp.storage.custom.RangeSpecFunction"
                          {:gcp.storage/RangeSpecFunction schema})
