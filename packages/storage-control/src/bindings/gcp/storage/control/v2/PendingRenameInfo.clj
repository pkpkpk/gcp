;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.PendingRenameInfo
  {:doc
     "Contains information about a pending rename operation.\n\nProtobuf type `google.storage.control.v2.PendingRenameInfo`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.PendingRenameInfo"
   :gcp.dev/certification
     {:base-seed 1798842900918
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842900918 :standard 1798842900919 :stress 1798842900920}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:00.920734884Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 PendingRenameInfo
            PendingRenameInfo$Builder]))

(declare from-edn to-edn)

(defn ^PendingRenameInfo from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/PendingRenameInfo arg :from-edn)
  (let [builder (PendingRenameInfo/newBuilder)]
    (when (some? (get arg :operation))
      (.setOperation builder (get arg :operation)))
    (.build builder)))

(defn to-edn
  [^PendingRenameInfo arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getOperation arg)
                         (not= ""))
                  (assoc :operation (.getOperation arg)))]
      (global/strict! :gcp.storage.control.v2/PendingRenameInfo res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Contains information about a pending rename operation.\n\nProtobuf type `google.storage.control.v2.PendingRenameInfo`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/PendingRenameInfo}
   [:operation
    {:optional true,
     :read-only true,
     :doc
       "Output only. The name of the rename operation.\n\n`string operation = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.PendingRenameInfo"
                          {:gcp.storage.control.v2/PendingRenameInfo schema})