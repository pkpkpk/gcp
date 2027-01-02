;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.SubmitBuildResponse
  {:doc
     "Response message for submitting a Build.\n\nProtobuf type `google.cloud.run.v2.SubmitBuildResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.SubmitBuildResponse"
   :gcp.dev/certification
     {:base-seed 1798842892762
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842892762 :standard 1798842892763 :stress 1798842892764}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:52.783822729Z"}}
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
      "Response message for submitting a Build.\n\nProtobuf type `google.cloud.run.v2.SubmitBuildResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/SubmitBuildResponse}
   [:baseImageUri
    {:optional true,
     :doc
       "URI of the base builder image in Artifact Registry being used in the build.\nUsed to opt into automatic base image updates.\n\n`string base_image_uri = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:baseImageWarning
    {:optional true,
     :doc
       "Warning message for the base image.\n\n`string base_image_warning = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:buildOperation
    {:optional true,
     :doc
       "Cloud Build operation to be polled via CloudBuild API.\n\n`.google.longrunning.Operation build_operation = 1;`"}
    :gcp.foreign.com.google.longrunning/Operation]])

(global/include-registry! "gcp.run.v2.SubmitBuildResponse"
                          {:gcp.run.v2/SubmitBuildResponse schema})