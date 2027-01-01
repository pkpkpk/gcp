;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.QueryOverride
  {:doc
     "<pre>\nQueryOverride.\n\nQuery message defines query override for HTTP targets.\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.QueryOverride}"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.QueryOverride"
   :gcp.dev/certification
     {:base-seed 1798637272658
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637272658 :standard 1798637272659 :stress 1798637272660}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:52.660563862Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 QueryOverride QueryOverride$Builder]))

(declare from-edn to-edn)

(defn ^QueryOverride from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/QueryOverride arg :from-edn)
  (let [builder (QueryOverride/newBuilder)]
    (when (some? (get arg :queryParams))
      (.setQueryParams builder (get arg :queryParams)))
    (.build builder)))

(defn to-edn
  [^QueryOverride arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getQueryParams arg)
                         (not= ""))
                  (assoc :queryParams (.getQueryParams arg)))]
      (global/strict! :gcp.tasks.v2/QueryOverride res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nQueryOverride.\n\nQuery message defines query override for HTTP targets.\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.QueryOverride}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/QueryOverride}
   [:queryParams
    {:optional true,
     :getter-doc
       "<pre>\nThe query parameters (e.g., qparam1=123&amp;qparam2=456). Default is an empty\nstring.\n</pre>\n\n<code>string query_params = 1;</code>\n\n@return The queryParams.",
     :setter-doc
       "<pre>\nThe query parameters (e.g., qparam1=123&amp;qparam2=456). Default is an empty\nstring.\n</pre>\n\n<code>string query_params = 1;</code>\n\n@param value The queryParams to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.QueryOverride"
                          {:gcp.tasks.v2/QueryOverride schema})