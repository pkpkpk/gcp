;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.logging.SourceLocation
  {:doc
     "Additional information about the source code location that produced the log entry."
   :file-git-sha "5b3f3a813d3f20bf6cc0ba922a11a1a151d08270"
   :fqcn "com.google.cloud.logging.SourceLocation"
   :gcp.dev/certification
     {:base-seed 1798636930958
      :manifest "1197a708-75f2-5541-8ac3-4fcaae3ae67f"
      :passed-stages
        {:smoke 1798636930958 :standard 1798636930959 :stress 1798636930960}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:22:10.965269820Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.logging SourceLocation SourceLocation$Builder]))

(declare from-edn to-edn)

(defn ^SourceLocation from-edn
  [arg]
  (global/strict! :gcp.logging/SourceLocation arg :from-edn)
  (let [builder (SourceLocation/newBuilder)]
    (when (some? (get arg :file)) (.setFile builder (get arg :file)))
    (when (some? (get arg :function))
      (.setFunction builder (get arg :function)))
    (when (some? (get arg :line)) (.setLine builder (long (get arg :line))))
    (.build builder)))

(defn to-edn
  [^SourceLocation arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getFile arg)
                         (not= ""))
                  (assoc :file (.getFile arg))
                (some->> (.getFunction arg)
                         (not= ""))
                  (assoc :function (.getFunction arg))
                (.getLine arg) (assoc :line (.getLine arg)))]
      (global/strict! :gcp.logging/SourceLocation res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Additional information about the source code location that produced the log entry.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.logging/SourceLocation}
   [:file
    {:optional true,
     :getter-doc
       "Returns the source file name. Depending on the runtime environment, this might be a simple name\nor a fully-qualified name.",
     :setter-doc
       "Sets the source file name. Depending on the runtime environment, this might be a simple name\nor a fully-qualified name."}
    [:string {:min 1, :gen/max 1}]]
   [:function
    {:optional true,
     :getter-doc
       "Returns the human-readable name of the function or method being invoked, with optional context\nsuch as the class or package name. This information may be used in contexts such as the logs\nviewer, where a file and line number are less meaningful. The format can vary by language.",
     :setter-doc
       "Sets the human-readable name of the function or method being invoked, with optional context\nsuch as the class or package name. This information may be used in contexts such as the logs\nviewer, where a file and line number are less meaningful. The format can vary by language."}
    [:string {:min 1, :gen/max 1}]]
   [:line
    {:optional true,
     :getter-doc
       "Returns the line within the source file. 1-based; 0 indicates no line number available.",
     :setter-doc
       "Sets the line within the source file. 1-based; 0 indicates no line number available."}
    :i64]])

(global/include-registry! "gcp.logging.SourceLocation"
                          {:gcp.logging/SourceLocation schema})