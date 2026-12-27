;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.SandboxConfiguration
  {:doc
     "<pre>\nConfiguration for sandboxes.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SandboxConfiguration}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.SandboxConfiguration"
   :gcp.dev/certification
     {:base-seed 1798408314377
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408314377 :standard 1798408314378 :stress 1798408314379}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:51:57.018839693Z"}}
  (:require [gcp.global :as global]
            [gcp.run.v2.SandboxTemplate :as SandboxTemplate])
  (:import [com.google.cloud.run.v2 SandboxConfiguration
            SandboxConfiguration$Builder]))

(declare from-edn to-edn)

(defn ^SandboxConfiguration from-edn
  [arg]
  (global/strict! :gcp.run.v2/SandboxConfiguration arg :from-edn)
  (let [builder (SandboxConfiguration/newBuilder)]
    (when (seq (get arg :templates))
      (.addAllTemplates builder
                        (mapv SandboxTemplate/from-edn (get arg :templates))))
    (.build builder)))

(defn to-edn
  [^SandboxConfiguration arg]
  {:post [(global/strict! :gcp.run.v2/SandboxConfiguration % :to-edn)]}
  (when arg
    (cond-> {:templates (mapv SandboxTemplate/to-edn
                          (.getTemplatesList arg))})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nConfiguration for sandboxes.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SandboxConfiguration}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/SandboxConfiguration}
   [:templates
    {:getter-doc
       "<pre>\nRequired. Sandbox templates that can be launched through the `sandbox` CLI.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.SandboxTemplate templates = 4 [(.google.api.field_behavior) = REQUIRED];\n</code>",
     :setter-doc
       "<pre>\nRequired. Sandbox templates that can be launched through the `sandbox` CLI.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.SandboxTemplate templates = 4 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/SandboxTemplate]]])

(global/include-registry! "gcp.run.v2.SandboxConfiguration"
                          {:gcp.run.v2/SandboxConfiguration schema})