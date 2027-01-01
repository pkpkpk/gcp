;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.logging.Operation
  {:doc
     "Additional information about a potentially long-running operation with which a log entry is\nassociated.\n\n@see <a href=\n    \"https://cloud.google.com/logging/docs/api/ref_v2beta1/rest/v2beta1/LogEntry#LogEntryOperation\">\n    Log Entry Operation</a>"
   :file-git-sha "8f205cb4a2676357c1941b554cc8bfd19e316b11"
   :fqcn "com.google.cloud.logging.Operation"
   :gcp.dev/certification
     {:base-seed 1798636930608
      :manifest "1197a708-75f2-5541-8ac3-4fcaae3ae67f"
      :passed-stages
        {:smoke 1798636930608 :standard 1798636930609 :stress 1798636930610}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:22:10.618649607Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.logging Operation Operation$Builder]))

(declare from-edn to-edn)

(defn ^Operation from-edn
  [arg]
  (global/strict! :gcp.logging/Operation arg :from-edn)
  (let [builder (Operation/newBuilder (get arg :id) (get arg :producer))]
    (when (some? (get arg :first)) (.setFirst builder (get arg :first)))
    (when (some? (get arg :last)) (.setLast builder (get arg :last)))
    (.build builder)))

(defn to-edn
  [^Operation arg]
  (when arg
    (let [res (cond-> {:id (.getId arg), :producer (.getProducer arg)}
                (.first arg) (assoc :first (.first arg))
                (.last arg) (assoc :last (.last arg)))]
      (global/strict! :gcp.logging/Operation res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Additional information about a potentially long-running operation with which a log entry is\nassociated.\n\n@see <a href=\n    \"https://cloud.google.com/logging/docs/api/ref_v2beta1/rest/v2beta1/LogEntry#LogEntryOperation\">\n    Log Entry Operation</a>",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.logging/Operation}
   [:first
    {:optional true,
     :getter-doc
       "Returns {@code true} if the corresponding entry is the first log entry in the operation, {@code\nfalse} otherwise.",
     :setter-doc
       "Sets whether the corresponding entry is the first log entry in the operation. If not set,\n{@code false} is used."}
    :boolean]
   [:id
    {:getter-doc
       "Returns the operation identifier. Log entries with the same identifier are assumed to be part\nof the same operation. The combination of this value and {@link #getProducer()} must be\nglobally unique."}
    [:string {:min 1, :gen/max 1}]]
   [:last
    {:optional true,
     :getter-doc
       "Returns {@code true} if the corresponding entry is the last log entry in the operation, {@code\nfalse} otherwise.",
     :setter-doc
       "Sets whether the corresponding entry is the last log entry in the operation. If not set,\n{@code false} is used."}
    :boolean]
   [:producer
    {:getter-doc
       "Returns an arbitrary producer identifier. The combination of this value and {@link #getId()}\nmust be globally unique. Examples: {@code MyDivision.MyBigCompany.com}, {@code\ngithub.com/MyProject/MyApplication}."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.logging.Operation"
                          {:gcp.logging/Operation schema})