;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.BinaryAuthorization
  {:doc
     "<pre>\nSettings for Binary Authorization feature.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.BinaryAuthorization}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.BinaryAuthorization"
   :gcp.dev/certification
     {:base-seed 1798637206173
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637206173 :standard 1798637206174 :stress 1798637206175}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:46.193123569Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 BinaryAuthorization
            BinaryAuthorization$BinauthzMethodCase
            BinaryAuthorization$Builder]))

(declare from-edn to-edn BinauthzMethodCase-from-edn BinauthzMethodCase-to-edn)

(def BinauthzMethodCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/BinaryAuthorization.BinauthzMethodCase} "USE_DEFAULT"
   "POLICY" "BINAUTHZMETHOD_NOT_SET"])

(defn ^BinaryAuthorization from-edn
  [arg]
  (global/strict! :gcp.run.v2/BinaryAuthorization arg :from-edn)
  (let [builder (BinaryAuthorization/newBuilder)]
    (when (some? (get arg :breakglassJustification))
      (.setBreakglassJustification builder (get arg :breakglassJustification)))
    (cond (contains? arg :policy) (.setPolicy builder (get arg :policy))
          (contains? arg :useDefault) (.setUseDefault builder
                                                      (get arg :useDefault)))
    (.build builder)))

(defn to-edn
  [^BinaryAuthorization arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (some->> (.getBreakglassJustification arg)
                                   (not= ""))
                            (assoc :breakglassJustification
                              (.getBreakglassJustification arg)))
                    res (case (.name (.getBinauthzMethodCase arg))
                          "POLICY" (assoc res :policy (.getPolicy arg))
                          "USE_DEFAULT" (assoc res
                                          :useDefault (.getUseDefault arg))
                          res)]
                res)]
      (global/strict! :gcp.run.v2/BinaryAuthorization res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nSettings for Binary Authorization feature.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.BinaryAuthorization}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.run.v2/BinaryAuthorization}
   [:map {:closed true}
    [:breakglassJustification
     {:optional true,
      :getter-doc
        "<pre>\nOptional. If present, indicates to use Breakglass using this justification.\nIf use_default is False, then it must be empty.\nFor more information on breakglass, see\nhttps://cloud.google.com/binary-authorization/docs/using-breakglass\n</pre>\n\n<code>string breakglass_justification = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The breakglassJustification.",
      :setter-doc
        "<pre>\nOptional. If present, indicates to use Breakglass using this justification.\nIf use_default is False, then it must be empty.\nFor more information on breakglass, see\nhttps://cloud.google.com/binary-authorization/docs/using-breakglass\n</pre>\n\n<code>string breakglass_justification = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The breakglassJustification to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:policy
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The path to a binary authorization policy.\nFormat: `projects/{project}/platforms/cloudRun/{policy-name}`\n</pre>\n\n<code>\nstring policy = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The policy.",
      :setter-doc
        "<pre>\nOptional. The path to a binary authorization policy.\nFormat: `projects/{project}/platforms/cloudRun/{policy-name}`\n</pre>\n\n<code>\nstring policy = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The policy to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:useDefault
     {:optional true,
      :getter-doc
        "<pre>\nOptional. If True, indicates to use the default project's binary\nauthorization policy. If False, binary authorization will be disabled.\n</pre>\n\n<code>bool use_default = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The useDefault.",
      :setter-doc
        "<pre>\nOptional. If True, indicates to use the default project's binary\nauthorization policy. If False, binary authorization will be disabled.\n</pre>\n\n<code>bool use_default = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The useDefault to set.\n@return This builder for chaining."}
     :boolean]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:policy :useDefault}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:policy :useDefault})) 1)))]])

(global/include-registry! "gcp.run.v2.BinaryAuthorization"
                          {:gcp.run.v2/BinaryAuthorization schema,
                           :gcp.run.v2/BinaryAuthorization.BinauthzMethodCase
                             BinauthzMethodCase-schema})