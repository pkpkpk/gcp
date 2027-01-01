;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.IntelligenceFindingRevision
  {:doc
     "<pre>\nAn `IntelligenceFindingRevision` represents a specific revision of an\n`IntelligenceFinding` resource.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.IntelligenceFindingRevision}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.IntelligenceFindingRevision"
   :gcp.dev/certification
     {:base-seed 1798637269779
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637269779 :standard 1798637269780 :stress 1798637269781}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:49.820593692Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.storage.control.v2.IntelligenceFinding :as
             IntelligenceFinding])
  (:import [com.google.protobuf Timestamp]
           [com.google.storage.control.v2 IntelligenceFindingRevision
            IntelligenceFindingRevision$Builder]))

(declare from-edn to-edn)

(defn ^IntelligenceFindingRevision from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/IntelligenceFindingRevision
                  arg
                  :from-edn)
  (let [builder (IntelligenceFindingRevision/newBuilder)]
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :snapshot))
      (.setSnapshot builder (IntelligenceFinding/from-edn (get arg :snapshot))))
    (.build builder)))

(defn to-edn
  [^IntelligenceFindingRevision arg]
  (when arg
    (let [res (cond-> {}
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.hasSnapshot arg) (assoc :snapshot
                                     (IntelligenceFinding/to-edn (.getSnapshot
                                                                   arg))))]
      (global/strict! :gcp.storage.control.v2/IntelligenceFindingRevision
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nAn `IntelligenceFindingRevision` represents a specific revision of an\n`IntelligenceFinding` resource.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.IntelligenceFindingRevision}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/IntelligenceFindingRevision}
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The timestamp when the revision was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:name
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The resource name of `IntelligenceFindingRevision`.\nFormat:\n`projects/{project}/locations/{location}/intelligenceFindings/{intelligence_finding}/revisions/{revision}`\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The name."}
    [:string {:min 1, :gen/max 1}]]
   [:snapshot
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The snapshot of the `IntelligenceFinding` at the time the\nrevision was created. This field contains the full finding details as they\nexisted for the revision.\n</pre>\n\n<code>\n.google.storage.control.v2.IntelligenceFinding snapshot = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The snapshot."}
    :gcp.storage.control.v2/IntelligenceFinding]])

(global/include-registry! "gcp.storage.control.v2.IntelligenceFindingRevision"
                          {:gcp.storage.control.v2/IntelligenceFindingRevision
                             schema})