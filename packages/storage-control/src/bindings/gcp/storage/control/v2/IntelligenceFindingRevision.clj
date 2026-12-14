;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.IntelligenceFindingRevision
  {:doc
     "<pre>\nAn `IntelligenceFindingRevision` represents a specific revision of an\n`IntelligenceFinding` resource.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.IntelligenceFindingRevision}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.IntelligenceFindingRevision"
   :gcp.dev/certification
     {:base-seed 1797254208410
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797254208410 :standard 1797254208411 :stress 1797254208412}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-14T13:16:49.365161172Z"}}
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
  {:post [(global/strict! :gcp.storage.control.v2/IntelligenceFindingRevision
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.hasCreateTime arg) (assoc :createTime
                             (protobuf/Timestamp-to-edn (.getCreateTime arg)))
      (some->> (.getName arg)
               (not= ""))
        (assoc :name (.getName arg))
      (.hasSnapshot arg) (assoc :snapshot
                           (IntelligenceFinding/to-edn (.getSnapshot arg))))))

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