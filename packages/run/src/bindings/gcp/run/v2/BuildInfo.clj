;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.BuildInfo
  {:doc
     "<pre>\nBuild information of the image.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.BuildInfo}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.BuildInfo"
   :gcp.dev/certification
     {:base-seed 1798637206386
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637206386 :standard 1798637206387 :stress 1798637206388}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:46.389426677Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 BuildInfo BuildInfo$Builder]))

(declare from-edn to-edn)

(defn ^BuildInfo from-edn
  [arg]
  (global/strict! :gcp.run.v2/BuildInfo arg :from-edn)
  (let [builder (BuildInfo/newBuilder)]
    (when (some? (get arg :functionTarget))
      (.setFunctionTarget builder (get arg :functionTarget)))
    (when (some? (get arg :sourceLocation))
      (.setSourceLocation builder (get arg :sourceLocation)))
    (.build builder)))

(defn to-edn
  [^BuildInfo arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getFunctionTarget arg)
                         (not= ""))
                  (assoc :functionTarget (.getFunctionTarget arg))
                (some->> (.getSourceLocation arg)
                         (not= ""))
                  (assoc :sourceLocation (.getSourceLocation arg)))]
      (global/strict! :gcp.run.v2/BuildInfo res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nBuild information of the image.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.BuildInfo}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/BuildInfo}
   [:functionTarget
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Entry point of the function when the image is a Cloud Run\nfunction.\n</pre>\n\n<code>string function_target = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The functionTarget."}
    [:string {:min 1, :gen/max 1}]]
   [:sourceLocation
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Source code location of the image.\n</pre>\n\n<code>string source_location = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The sourceLocation."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.BuildInfo" {:gcp.run.v2/BuildInfo schema})