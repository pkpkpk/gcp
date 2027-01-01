;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.RangeSpec
  {:doc
     "Defines a range with a begin offset and optional maximum length.\n\n@since 2.51.0 This new api is in preview and is subject to breaking changes."
   :file-git-sha "4c0c5cae89d470b6f1304b1b386867d51f5a3ca1"
   :fqcn "com.google.cloud.storage.RangeSpec"
   :gcp.dev/certification
     {:base-seed 1798637120545
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :passed-stages
        {:smoke 1798637120545 :standard 1798637120546 :stress 1798637120547}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:25:20.550969837Z"}}
  (:refer-clojure :only
                  [and assoc cond cond-> contains? declare defn empty? ex-info
                   get int? let long map? nil? or when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.storage RangeSpec RangeSpec$RangeSpecWithMaxLength
            RangeSpec$RangeSpecWithoutLimit]))

(declare from-edn
         to-edn
         RangeSpecWithoutLimit-from-edn
         RangeSpecWithoutLimit-to-edn
         RangeSpecWithMaxLength-from-edn
         RangeSpecWithMaxLength-to-edn)

(defn ^RangeSpec$RangeSpecWithoutLimit RangeSpecWithoutLimit-from-edn
  [arg]
  (throw
    (Exception.
      "Class com.google.cloud.storage.RangeSpec.RangeSpecWithoutLimit is read-only")))

(defn RangeSpecWithoutLimit-to-edn
  [^RangeSpec$RangeSpecWithoutLimit arg]
  (when arg
    (cond-> {}
      (.begin arg) (assoc :begin (.begin arg))
      (.isPresent (.maxLength arg)) (assoc :maxLength
                                      (when (.isPresent (.maxLength arg))
                                        (.getAsLong (.maxLength arg)))))))

(def RangeSpecWithoutLimit-schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :nested/read-only,
    :gcp/key :gcp.storage/RangeSpec.RangeSpecWithoutLimit}
   [:begin {:read-only? true, :optional true} :i64]
   [:maxLength {:read-only? true, :optional true} :i64]])

(defn ^RangeSpec$RangeSpecWithMaxLength RangeSpecWithMaxLength-from-edn
  [arg]
  (throw
    (Exception.
      "Class com.google.cloud.storage.RangeSpec.RangeSpecWithMaxLength is read-only")))

(defn RangeSpecWithMaxLength-to-edn
  [^RangeSpec$RangeSpecWithMaxLength arg]
  (when arg
    (cond-> {}
      (.begin arg) (assoc :begin (.begin arg))
      (.isPresent (.maxLength arg)) (assoc :maxLength
                                      (when (.isPresent (.maxLength arg))
                                        (.getAsLong (.maxLength arg)))))))

(def RangeSpecWithMaxLength-schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :nested/read-only,
    :gcp/key :gcp.storage/RangeSpec.RangeSpecWithMaxLength}
   [:begin {:read-only? true, :optional true} :i64]
   [:maxLength {:read-only? true, :optional true} :i64]])

(defn ^RangeSpec from-edn
  [arg]
  (global/strict! :gcp.storage/RangeSpec arg :from-edn)
  (cond (and (get arg :begin) (get arg :maxLength))
          (RangeSpec/of (long (get arg :begin)) (long (get arg :maxLength)))
        (int? arg) (RangeSpec/beginAt (long arg))
        (and (map? arg) (contains? arg :begin) (int? (get arg :begin)))
          (RangeSpec/beginAt (long (get arg :begin)))
        (or (nil? arg) (and (map? arg) (empty? arg))) (RangeSpec/all)
        true (ex-info "failed to match edn for static-factory cond body"
                      {:arg arg, :key :gcp.storage/RangeSpec})))

(defn to-edn
  [^RangeSpec arg]
  (when arg
    (let [res (cond (and (.begin arg) (.isPresent (.maxLength arg)))
                      {:begin (.begin arg),
                       :maxLength (when (.isPresent (.maxLength arg))
                                    (.getAsLong (.maxLength arg)))}
                    (.begin arg) {:begin (.begin arg)}
                    true {}
                    :else (throw
                            (clojure.core/ex-info
                              "failed to match edn for static-factory cond body"
                              {:key :gcp.storage/RangeSpec, :arg arg})))]
      (global/strict! :gcp.storage/RangeSpec res :to-edn)
      res)))

(def schema
  [:or
   {:closed true,
    :doc
      "Defines a range with a begin offset and optional maximum length.\n\n@since 2.51.0 This new api is in preview and is subject to breaking changes.",
    :gcp/category :static-factory,
    :gcp/key :gcp.storage/RangeSpec}
   [:maybe
    [:map
     {:closed true,
      :doc
        "A RangeSpec that represents to read from {@code 0} to {@code EOF}\n\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}]]
   [:int {:min 0}]
   [:map
    {:closed true,
     :doc
       "Create a new RangeSpec with the provided {@code begin}.\n\n@param begin The beginning of the range, must be >= 0\n@throws IllegalArgumentException if begin is &lt; 0\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}
    [:begin
     {:doc
        "The beginning of the range.\n\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}
     [:int {:min 0}]]]
   [:map
    {:closed true,
     :doc
       "Create a new RangeSpec with the provided {@code begin} and {@code maxLength}.\n\n@param begin The beginning of the range, must be >= 0\n@param maxLength The max length of the range, must be >= 0. 0 means no limit.\n@throws IllegalArgumentException if begin is &lt; 0, or if maxLength is &lt; 0\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}
    [:begin
     {:doc
        "The beginning of the range.\n\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}
     [:int {:min 0}]]
    [:maxLength
     {:doc
        "The max length of the range if defined.\n\n@see RangeSpecWithMaxLength\n@since 2.51.0 This new api is in preview and is subject to breaking changes."}
     [:int {:min 0}]]]])

(global/include-registry!
  "gcp.storage.RangeSpec"
  {:gcp.storage/RangeSpec schema,
   :gcp.storage/RangeSpec.RangeSpecWithMaxLength RangeSpecWithMaxLength-schema,
   :gcp.storage/RangeSpec.RangeSpecWithoutLimit RangeSpecWithoutLimit-schema})