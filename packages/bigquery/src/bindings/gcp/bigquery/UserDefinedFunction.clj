;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.UserDefinedFunction
  {:doc
     "Google BigQuery User Defined Function. BigQuery supports user-defined functions (UDFs) written in\nJavaScript. A UDF is similar to the \"Map\" function in a MapReduce: it takes a single row as input\nand produces zero or more rows as output. The output can potentially have a different schema than\nthe input.\n\n@see <a href=\"https://docs.cloud.google.com/bigquery/docs/user-defined-functions\">User-Defined\n    Functions </a>"
   :file-git-sha "a902eaf5d58fbeb11f473777c73b66106a87fd72"
   :fqcn "com.google.cloud.bigquery.UserDefinedFunction"
   :gcp.dev/certification
     {:base-seed 1798637183646
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637183646 :standard 1798637183647 :stress 1798637183648}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:23.649360473Z"}}
  (:refer-clojure :only [case declare defn get let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery UserDefinedFunction
            UserDefinedFunction$InlineFunction UserDefinedFunction$Type
            UserDefinedFunction$UriFunction]))

(declare from-edn
         to-edn
         Type-from-edn
         Type-to-edn
         InlineFunction-from-edn
         InlineFunction-to-edn
         UriFunction-from-edn
         UriFunction-to-edn)

(def Type-schema
  [:enum
   {:closed true,
    :doc
      "Type of user-defined function. User defined functions can be provided inline as code blobs\n({@link #INLINE}) or as a Google Cloud Storage URI ({@link #FROM_URI}).",
    :gcp/category :nested/enum,
    :gcp/key :gcp.bigquery/UserDefinedFunction.Type} "INLINE" "FROM_URI"])

(defn ^UserDefinedFunction$InlineFunction InlineFunction-from-edn
  [arg]
  (throw
    (Exception.
      "Class com.google.cloud.bigquery.UserDefinedFunction.InlineFunction is read-only")))

(defn InlineFunction-to-edn
  [^UserDefinedFunction$InlineFunction arg]
  (when arg {:type "INLINE"}))

(def InlineFunction-schema
  [:map
   {:closed true,
    :doc "A Google Cloud BigQuery user-defined function, as a code blob.",
    :gcp/category :nested/variant-read-only,
    :gcp/key :gcp.bigquery/UserDefinedFunction.InlineFunction}
   [:type [:= "INLINE"]]])

(defn ^UserDefinedFunction$UriFunction UriFunction-from-edn
  [arg]
  (throw
    (Exception.
      "Class com.google.cloud.bigquery.UserDefinedFunction.UriFunction is read-only")))

(defn UriFunction-to-edn
  [^UserDefinedFunction$UriFunction arg]
  (when arg {:type "FROM_URI"}))

(def UriFunction-schema
  [:map
   {:closed true,
    :doc
      "A Google Cloud BigQuery user-defined function, as an URI to Google Cloud Storage.",
    :gcp/category :nested/variant-read-only,
    :gcp/key :gcp.bigquery/UserDefinedFunction.UriFunction}
   [:type [:= "FROM_URI"]]])

(defn ^UserDefinedFunction from-edn
  [arg]
  (global/strict! :gcp.bigquery/UserDefinedFunction arg :from-edn)
  (case (get arg :type)
    "INLINE" (UserDefinedFunction/inline (get arg :content))
    "FROM_URI" (UserDefinedFunction/fromUri (get arg :content))))

(defn to-edn
  [^UserDefinedFunction arg]
  (when arg
    (let [res {:type (.name (.getType arg)), :content (.getContent arg)}]
      (global/strict! :gcp.bigquery/UserDefinedFunction res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Google BigQuery User Defined Function. BigQuery supports user-defined functions (UDFs) written in\nJavaScript. A UDF is similar to the \"Map\" function in a MapReduce: it takes a single row as input\nand produces zero or more rows as output. The output can potentially have a different schema than\nthe input.\n\n@see <a href=\"https://docs.cloud.google.com/bigquery/docs/user-defined-functions\">User-Defined\n    Functions </a>",
    :gcp/category :union-tagged,
    :gcp/key :gcp.bigquery/UserDefinedFunction}
   [:content
    {:doc
       "If {@link #getType()} is {@link UserDefinedFunction.Type#INLINE} this method returns a code\nblob. If {@link #getType()} is {@link UserDefinedFunction.Type#FROM_URI} the method returns a\nGoogle Cloud Storage URI (e.g. gs://bucket/path)."}
    [:string {:min 1, :gen/max 1}]]
   [:type {:doc "Returns the type of user defined function."}
    [:enum {:closed true} "INLINE" "FROM_URI"]]])

(global/include-registry!
  "gcp.bigquery.UserDefinedFunction"
  {:gcp.bigquery/UserDefinedFunction schema,
   :gcp.bigquery/UserDefinedFunction.InlineFunction InlineFunction-schema,
   :gcp.bigquery/UserDefinedFunction.Type Type-schema,
   :gcp.bigquery/UserDefinedFunction.UriFunction UriFunction-schema})