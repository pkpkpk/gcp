;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.logging.SourceLocation
  {:doc
     "Additional information about the source code location that produced the log entry."
   :file-git-sha "5b3f3a813d3f20bf6cc0ba922a11a1a151d08270"
   :fqcn "com.google.cloud.logging.SourceLocation"
   :gcp.dev/certification
     {:base-seed 1797183031786
      :manifest "3e352ed5-b3b9-5482-9bad-029de901ecdd"
      :passed-stages
        {:smoke 1797183031786 :standard 1797183031787 :stress 1797183031788}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T17:30:32.555566142Z"}}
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
  {:post [(global/strict! :gcp.logging/SourceLocation % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getFile arg)
               (not= ""))
        (assoc :file (.getFile arg))
      (some->> (.getFunction arg)
               (not= ""))
        (assoc :function (.getFunction arg))
      (.getLine arg) (assoc :line (.getLine arg)))))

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