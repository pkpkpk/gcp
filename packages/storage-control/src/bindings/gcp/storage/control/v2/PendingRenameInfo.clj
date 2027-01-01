;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.PendingRenameInfo
  {:doc
     "<pre>\nContains information about a pending rename operation.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.PendingRenameInfo}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.PendingRenameInfo"
   :gcp.dev/certification
     {:base-seed 1798637269873
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637269873 :standard 1798637269874 :stress 1798637269875}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:49.875826839Z"}}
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
      "<pre>\nContains information about a pending rename operation.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.PendingRenameInfo}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/PendingRenameInfo}
   [:operation
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The name of the rename operation.\n</pre>\n\n<code>string operation = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The operation."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.PendingRenameInfo"
                          {:gcp.storage.control.v2/PendingRenameInfo schema})