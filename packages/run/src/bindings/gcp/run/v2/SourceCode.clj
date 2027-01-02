;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.SourceCode
  {:doc
     "Source type for the container.\n\nProtobuf type `google.cloud.run.v2.SourceCode`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.SourceCode"
   :gcp.dev/certification
     {:base-seed 1798842881292
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842881292 :standard 1798842881293 :stress 1798842881294}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:41.317145919Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let long
                   mapv seq some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 SourceCode SourceCode$Builder
            SourceCode$CloudStorageSource SourceCode$CloudStorageSource$Builder
            SourceCode$InlinedSource SourceCode$InlinedSource$Builder
            SourceCode$SourceFile SourceCode$SourceFile$Builder
            SourceCode$SourceTypeCase]))

(declare from-edn
         to-edn
         CloudStorageSource-from-edn
         CloudStorageSource-to-edn
         SourceFile-from-edn
         SourceFile-to-edn
         InlinedSource-from-edn
         InlinedSource-to-edn
         SourceTypeCase-from-edn
         SourceTypeCase-to-edn)

(defn ^SourceCode$CloudStorageSource CloudStorageSource-from-edn
  [arg]
  (let [builder (SourceCode$CloudStorageSource/newBuilder)]
    (when (some? (get arg :bucket)) (.setBucket builder (get arg :bucket)))
    (when (some? (get arg :generation))
      (.setGeneration builder (long (get arg :generation))))
    (when (some? (get arg :object)) (.setObject builder (get arg :object)))
    (.build builder)))

(defn CloudStorageSource-to-edn
  [^SourceCode$CloudStorageSource arg]
  (when arg
    (cond-> {:bucket (.getBucket arg), :object (.getObject arg)}
      (.getGeneration arg) (assoc :generation (.getGeneration arg)))))

(def CloudStorageSource-schema
  [:map
   {:closed true,
    :doc
      "Cloud Storage source.\n\nProtobuf type `google.cloud.run.v2.SourceCode.CloudStorageSource`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.run.v2/SourceCode.CloudStorageSource}
   [:bucket
    {:doc
       "Required. The Cloud Storage bucket name.\n\n`string bucket = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:generation
    {:optional true,
     :doc
       "Optional. The Cloud Storage object generation.\n\n`int64 generation = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i64]
   [:object
    {:doc
       "Required. The Cloud Storage object name.\n\n`string object = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(defn ^SourceCode$SourceFile SourceFile-from-edn
  [arg]
  (let [builder (SourceCode$SourceFile/newBuilder)]
    (when (some? (get arg :content)) (.setContent builder (get arg :content)))
    (when (some? (get arg :filename))
      (.setFilename builder (get arg :filename)))
    (.build builder)))

(defn SourceFile-to-edn
  [^SourceCode$SourceFile arg]
  (when arg
    (cond-> {:content (.getContent arg), :filename (.getFilename arg)})))

(def SourceFile-schema
  [:map
   {:closed true,
    :doc
      "Source file.\n\nProtobuf type `google.cloud.run.v2.SourceCode.SourceFile`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.run.v2/SourceCode.SourceFile}
   [:content
    {:doc
       "Required. Input only. Represents the exact, literal, and complete source\ncode of the file. Placeholders like `...` or comments such as `# [rest of\ncode]` should NEVER be used as omission. Every character in this field\nwill be built into the final container. Any omission will result in a\nbroken application.\n\n`string content = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.field_behavior) = INPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:filename
    {:doc
       "Required. Input only. The file name for the source code. e.g.,\n`\"index.js\"` or\n`\"node_modules/dependency.js\"`. The filename must be less than 255\ncharacters and cannot contain `..`, `./`, `//`, or end with a `/`.\nCloud Run will place the files in the container subdirectories, please\nuse relative path to access the file.\n\n`string filename = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.field_behavior) = INPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]])

(defn ^SourceCode$InlinedSource InlinedSource-from-edn
  [arg]
  (let [builder (SourceCode$InlinedSource/newBuilder)]
    (when (seq (get arg :sources))
      (.addAllSources builder (mapv SourceFile-from-edn (get arg :sources))))
    (.build builder)))

(defn InlinedSource-to-edn
  [^SourceCode$InlinedSource arg]
  (when arg (cond-> {:sources (mapv SourceFile-to-edn (.getSourcesList arg))})))

(def InlinedSource-schema
  [:map
   {:closed true,
    :doc
      "Inlined source.\n\nProtobuf type `google.cloud.run.v2.SourceCode.InlinedSource`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.run.v2/SourceCode.InlinedSource}
   [:sources
    {:doc
       "Required. Input only. The source code.\n\n`repeated .google.cloud.run.v2.SourceCode.SourceFile sources = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.field_behavior) = INPUT_ONLY];`"}
    [:sequential {:min 1, :gen/max 2}
     [:ref :gcp.run.v2/SourceCode.SourceFile]]]])

(def SourceTypeCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/SourceCode.SourceTypeCase} "CLOUD_STORAGE_SOURCE"
   "INLINED_SOURCE" "SOURCETYPE_NOT_SET"])

(defn ^SourceCode from-edn
  [arg]
  (global/strict! :gcp.run.v2/SourceCode arg :from-edn)
  (let [builder (SourceCode/newBuilder)]
    (cond (contains? arg :cloudStorageSource)
            (.setCloudStorageSource builder
                                    (CloudStorageSource-from-edn
                                      (get arg :cloudStorageSource)))
          (contains? arg :inlinedSource) (.setInlinedSource
                                           builder
                                           (InlinedSource-from-edn
                                             (get arg :inlinedSource))))
    (.build builder)))

(defn to-edn
  [^SourceCode arg]
  (when arg
    (let [res (let [res (cond-> {})
                    res (case (.name (.getSourceTypeCase arg))
                          "CLOUD_STORAGE_SOURCE" (assoc res
                                                   :cloudStorageSource
                                                     (CloudStorageSource-to-edn
                                                       (.getCloudStorageSource
                                                         arg)))
                          "INLINED_SOURCE" (assoc res
                                             :inlinedSource
                                               (InlinedSource-to-edn
                                                 (.getInlinedSource arg)))
                          res)]
                res)]
      (global/strict! :gcp.run.v2/SourceCode res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "Source type for the container.\n\nProtobuf type `google.cloud.run.v2.SourceCode`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.run.v2/SourceCode}
   [:map {:closed true}
    [:cloudStorageSource
     {:optional true,
      :doc
        "The source is a Cloud Storage bucket.\n\n`.google.cloud.run.v2.SourceCode.CloudStorageSource cloud_storage_source = 1;`"}
     [:ref :gcp.run.v2/SourceCode.CloudStorageSource]]
    [:inlinedSource
     {:optional true,
      :doc
        "Optional. Input only. Source code inlined in the request. Cloud Run will\nstore the inlined_source to Cloud Storage and replace the field with\ncloud_storage_source. This field is only supported in Cloud Run Service.\n\n`.google.cloud.run.v2.SourceCode.InlinedSource inlined_source = 2 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_behavior) = INPUT_ONLY];`"}
     [:ref :gcp.run.v2/SourceCode.InlinedSource]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:inlinedSource :cloudStorageSource}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:inlinedSource :cloudStorageSource}))
                 1)))]])

(global/include-registry!
  "gcp.run.v2.SourceCode"
  {:gcp.run.v2/SourceCode schema,
   :gcp.run.v2/SourceCode.CloudStorageSource CloudStorageSource-schema,
   :gcp.run.v2/SourceCode.InlinedSource InlinedSource-schema,
   :gcp.run.v2/SourceCode.SourceFile SourceFile-schema,
   :gcp.run.v2/SourceCode.SourceTypeCase SourceTypeCase-schema})