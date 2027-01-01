;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.SubmitBuildResponse
  {:doc
     "<pre>\nResponse message for submitting a Build.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SubmitBuildResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.SubmitBuildResponse"
   :gcp.dev/certification
     {:base-seed 1798637217353
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637217353 :standard 1798637217354 :stress 1798637217355}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:57.372799886Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.longrunning :as longrunning]
            [gcp.global :as global])
  (:import [com.google.cloud.run.v2 SubmitBuildResponse
            SubmitBuildResponse$Builder]
           [com.google.longrunning Operation]))

(declare from-edn to-edn)

(defn ^SubmitBuildResponse from-edn
  [arg]
  (global/strict! :gcp.run.v2/SubmitBuildResponse arg :from-edn)
  (let [builder (SubmitBuildResponse/newBuilder)]
    (when (some? (get arg :baseImageUri))
      (.setBaseImageUri builder (get arg :baseImageUri)))
    (when (some? (get arg :baseImageWarning))
      (.setBaseImageWarning builder (get arg :baseImageWarning)))
    (when (some? (get arg :buildOperation))
      (.setBuildOperation builder
                          (longrunning/Operation-from-edn
                            (get arg :buildOperation))))
    (.build builder)))

(defn to-edn
  [^SubmitBuildResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getBaseImageUri arg)
                         (not= ""))
                  (assoc :baseImageUri (.getBaseImageUri arg))
                (some->> (.getBaseImageWarning arg)
                         (not= ""))
                  (assoc :baseImageWarning (.getBaseImageWarning arg))
                (.hasBuildOperation arg) (assoc :buildOperation
                                           (longrunning/Operation-to-edn
                                             (.getBuildOperation arg))))]
      (global/strict! :gcp.run.v2/SubmitBuildResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for submitting a Build.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SubmitBuildResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/SubmitBuildResponse}
   [:baseImageUri
    {:optional true,
     :getter-doc
       "<pre>\nURI of the base builder image in Artifact Registry being used in the build.\nUsed to opt into automatic base image updates.\n</pre>\n\n<code>string base_image_uri = 2;</code>\n\n@return The baseImageUri.",
     :setter-doc
       "<pre>\nURI of the base builder image in Artifact Registry being used in the build.\nUsed to opt into automatic base image updates.\n</pre>\n\n<code>string base_image_uri = 2;</code>\n\n@param value The baseImageUri to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:baseImageWarning
    {:optional true,
     :getter-doc
       "<pre>\nWarning message for the base image.\n</pre>\n\n<code>string base_image_warning = 3;</code>\n\n@return The baseImageWarning.",
     :setter-doc
       "<pre>\nWarning message for the base image.\n</pre>\n\n<code>string base_image_warning = 3;</code>\n\n@param value The baseImageWarning to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:buildOperation
    {:optional true,
     :getter-doc
       "<pre>\nCloud Build operation to be polled via CloudBuild API.\n</pre>\n\n<code>.google.longrunning.Operation build_operation = 1;</code>\n\n@return The buildOperation.",
     :setter-doc
       "<pre>\nCloud Build operation to be polled via CloudBuild API.\n</pre>\n\n<code>.google.longrunning.Operation build_operation = 1;</code>"}
    :gcp.foreign.com.google.longrunning/Operation]])

(global/include-registry! "gcp.run.v2.SubmitBuildResponse"
                          {:gcp.run.v2/SubmitBuildResponse schema})