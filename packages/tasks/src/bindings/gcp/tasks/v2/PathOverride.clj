;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.PathOverride
  {:doc
     "PathOverride.\n\nPath message defines path override for HTTP targets.\n\nProtobuf type `google.cloud.tasks.v2.PathOverride`"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.PathOverride"
   :gcp.dev/certification
     {:base-seed 1798842904130
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842904130 :standard 1798842904131 :stress 1798842904132}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:04.134022551Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 PathOverride PathOverride$Builder]))

(declare from-edn to-edn)

(defn ^PathOverride from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/PathOverride arg :from-edn)
  (let [builder (PathOverride/newBuilder)]
    (when (some? (get arg :path)) (.setPath builder (get arg :path)))
    (.build builder)))

(defn to-edn
  [^PathOverride arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getPath arg)
                         (not= ""))
                  (assoc :path (.getPath arg)))]
      (global/strict! :gcp.tasks.v2/PathOverride res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "PathOverride.\n\nPath message defines path override for HTTP targets.\n\nProtobuf type `google.cloud.tasks.v2.PathOverride`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/PathOverride}
   [:path
    {:optional true,
     :doc
       "The URI path (e.g., /users/1234). Default is an empty string.\n\n`string path = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.PathOverride"
                          {:gcp.tasks.v2/PathOverride schema})