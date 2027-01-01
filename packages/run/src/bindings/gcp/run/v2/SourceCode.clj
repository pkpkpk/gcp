;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.SourceCode
  {:doc
     "<pre>\nSource type for the container.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SourceCode}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.SourceCode"
   :gcp.dev/certification
     {:base-seed 1798637206814
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637206814 :standard 1798637206815 :stress 1798637206816}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:46.839689929Z"}}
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
      "<pre>\nCloud Storage source.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SourceCode.CloudStorageSource}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.run.v2/SourceCode.CloudStorageSource}
   [:bucket
    {:getter-doc
       "<pre>\nRequired. The Cloud Storage bucket name.\n</pre>\n\n<code>string bucket = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The bucket.",
     :setter-doc
       "<pre>\nRequired. The Cloud Storage bucket name.\n</pre>\n\n<code>string bucket = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The bucket to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:generation
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The Cloud Storage object generation.\n</pre>\n\n<code>int64 generation = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The generation.",
     :setter-doc
       "<pre>\nOptional. The Cloud Storage object generation.\n</pre>\n\n<code>int64 generation = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The generation to set.\n@return This builder for chaining."}
    :i64]
   [:object
    {:getter-doc
       "<pre>\nRequired. The Cloud Storage object name.\n</pre>\n\n<code>string object = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The object.",
     :setter-doc
       "<pre>\nRequired. The Cloud Storage object name.\n</pre>\n\n<code>string object = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The object to set.\n@return This builder for chaining."}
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
      "<pre>\nSource file.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SourceCode.SourceFile}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.run.v2/SourceCode.SourceFile}
   [:content
    {:getter-doc
       "<pre>\nRequired. Input only. Represents the exact, literal, and complete source\ncode of the file. Placeholders like `...` or comments such as `# [rest of\ncode]` should NEVER be used as omission. Every character in this field\nwill be built into the final container. Any omission will result in a\nbroken application.\n</pre>\n\n<code>\nstring content = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.field_behavior) = INPUT_ONLY];\n</code>\n\n@return The content.",
     :setter-doc
       "<pre>\nRequired. Input only. Represents the exact, literal, and complete source\ncode of the file. Placeholders like `...` or comments such as `# [rest of\ncode]` should NEVER be used as omission. Every character in this field\nwill be built into the final container. Any omission will result in a\nbroken application.\n</pre>\n\n<code>\nstring content = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.field_behavior) = INPUT_ONLY];\n</code>\n\n@param value The content to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:filename
    {:getter-doc
       "<pre>\nRequired. Input only. The file name for the source code. e.g.,\n`\"index.js\"` or\n`\"node_modules/dependency.js\"`. The filename must be less than 255\ncharacters and cannot contain `..`, `./`, `//`, or end with a `/`.\nCloud Run will place the files in the container subdirectories, please\nuse relative path to access the file.\n</pre>\n\n<code>\nstring filename = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.field_behavior) = INPUT_ONLY];\n</code>\n\n@return The filename.",
     :setter-doc
       "<pre>\nRequired. Input only. The file name for the source code. e.g.,\n`\"index.js\"` or\n`\"node_modules/dependency.js\"`. The filename must be less than 255\ncharacters and cannot contain `..`, `./`, `//`, or end with a `/`.\nCloud Run will place the files in the container subdirectories, please\nuse relative path to access the file.\n</pre>\n\n<code>\nstring filename = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.field_behavior) = INPUT_ONLY];\n</code>\n\n@param value The filename to set.\n@return This builder for chaining."}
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
      "<pre>\nInlined source.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SourceCode.InlinedSource}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.run.v2/SourceCode.InlinedSource}
   [:sources
    {:getter-doc
       "<pre>\nRequired. Input only. The source code.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.SourceCode.SourceFile sources = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.field_behavior) = INPUT_ONLY];\n</code>",
     :setter-doc
       "<pre>\nRequired. Input only. The source code.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.SourceCode.SourceFile sources = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.field_behavior) = INPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     [:ref :gcp.run.v2/SourceCode.SourceFile]]]])

(def SourceTypeCase-schema
  [:enum
   {:closed true,
    :doc nil,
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
      "<pre>\nSource type for the container.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SourceCode}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.run.v2/SourceCode}
   [:map {:closed true}
    [:cloudStorageSource
     {:optional true,
      :getter-doc
        "<pre>\nThe source is a Cloud Storage bucket.\n</pre>\n\n<code>.google.cloud.run.v2.SourceCode.CloudStorageSource cloud_storage_source = 1;</code>\n\n@return The cloudStorageSource.",
      :setter-doc
        "<pre>\nThe source is a Cloud Storage bucket.\n</pre>\n\n<code>.google.cloud.run.v2.SourceCode.CloudStorageSource cloud_storage_source = 1;</code>"}
     [:ref :gcp.run.v2/SourceCode.CloudStorageSource]]
    [:inlinedSource
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Input only. Source code inlined in the request. Cloud Run will\nstore the inlined_source to Cloud Storage and replace the field with\ncloud_storage_source. This field is only supported in Cloud Run Service.\n</pre>\n\n<code>\n.google.cloud.run.v2.SourceCode.InlinedSource inlined_source = 2 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_behavior) = INPUT_ONLY];\n</code>\n\n@return The inlinedSource.",
      :setter-doc
        "<pre>\nOptional. Input only. Source code inlined in the request. Cloud Run will\nstore the inlined_source to Cloud Storage and replace the field with\ncloud_storage_source. This field is only supported in Cloud Run Service.\n</pre>\n\n<code>\n.google.cloud.run.v2.SourceCode.InlinedSource inlined_source = 2 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_behavior) = INPUT_ONLY];\n</code>"}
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