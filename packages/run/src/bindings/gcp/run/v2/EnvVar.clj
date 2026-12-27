;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.EnvVar
  {:doc
     "<pre>\nEnvVar represents an environment variable present in a Container.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.EnvVar}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.EnvVar"
   :gcp.dev/certification
     {:base-seed 1798408270879
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408270879 :standard 1798408270880 :stress 1798408270881}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:51:14.024674799Z"}}
  (:require [gcp.global :as global]
            [gcp.run.v2.EnvVarSource :as EnvVarSource])
  (:import [com.google.cloud.run.v2 EnvVar EnvVar$Builder EnvVar$ValuesCase]))

(declare from-edn to-edn ValuesCase-from-edn ValuesCase-to-edn)

(def ValuesCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/EnvVar.ValuesCase} "VALUE" "VALUE_SOURCE"
   "VALUES_NOT_SET"])

(defn ^EnvVar from-edn
  [arg]
  (global/strict! :gcp.run.v2/EnvVar arg :from-edn)
  (let [builder (EnvVar/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (cond (contains? arg :value) (.setValue builder (get arg :value))
          (contains? arg :valueSource)
            (.setValueSource builder
                             (EnvVarSource/from-edn (get arg :valueSource))))
    (.build builder)))

(defn to-edn
  [^EnvVar arg]
  {:post [(global/strict! :gcp.run.v2/EnvVar % :to-edn)]}
  (when arg
    (let [res (cond-> {:name (.getName arg)})
          res (case (.name (.getValuesCase arg))
                "VALUE" (assoc res :value (.getValue arg))
                "VALUE_SOURCE" (assoc res
                                 :valueSource (EnvVarSource/to-edn
                                                (.getValueSource arg)))
                res)]
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nEnvVar represents an environment variable present in a Container.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.EnvVar}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.run.v2/EnvVar}
   [:map {:closed true}
    [:name
     {:getter-doc
        "<pre>\nRequired. Name of the environment variable. Must not exceed 32768\ncharacters.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The name.",
      :setter-doc
        "<pre>\nRequired. Name of the environment variable. Must not exceed 32768\ncharacters.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:value
     {:optional true,
      :getter-doc
        "<pre>\nLiteral value of the environment variable.\nDefaults to \"\", and the maximum length is 32768 bytes.\nVariable references are not supported in Cloud Run.\n</pre>\n\n<code>string value = 2;</code>\n\n@return The value.",
      :setter-doc
        "<pre>\nLiteral value of the environment variable.\nDefaults to \"\", and the maximum length is 32768 bytes.\nVariable references are not supported in Cloud Run.\n</pre>\n\n<code>string value = 2;</code>\n\n@param value The value to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:valueSource
     {:optional true,
      :getter-doc
        "<pre>\nSource for the environment variable's value.\n</pre>\n\n<code>.google.cloud.run.v2.EnvVarSource value_source = 3;</code>\n\n@return The valueSource.",
      :setter-doc
        "<pre>\nSource for the environment variable's value.\n</pre>\n\n<code>.google.cloud.run.v2.EnvVarSource value_source = 3;</code>"}
     :gcp.run.v2/EnvVarSource]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:valueSource :value}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:valueSource :value})) 1)))]])

(global/include-registry! "gcp.run.v2.EnvVar"
                          {:gcp.run.v2/EnvVar schema,
                           :gcp.run.v2/EnvVar.ValuesCase ValuesCase-schema})