;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Screenshot
  {:doc
     "An instance's screenshot.\n\nProtobuf type `google.cloud.compute.v1.Screenshot`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Screenshot"
   :gcp.dev/certification
     {:base-seed 1798842826074
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842826074 :standard 1798842826075 :stress 1798842826076}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:46.078634093Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Screenshot Screenshot$Builder]))

(declare from-edn to-edn)

(defn ^Screenshot from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Screenshot arg :from-edn)
  (let [builder (Screenshot/newBuilder)]
    (when (some? (get arg :contents))
      (.setContents builder (get arg :contents)))
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (.build builder)))

(defn to-edn
  [^Screenshot arg]
  (when arg
    (let [res (cond-> {}
                (.hasContents arg) (assoc :contents (.getContents arg))
                (.hasKind arg) (assoc :kind (.getKind arg)))]
      (global/strict! :gcp.compute.v1/Screenshot res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "An instance's screenshot.\n\nProtobuf type `google.cloud.compute.v1.Screenshot`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Screenshot}
   [:contents
    {:optional true,
     :doc
       "[Output Only] The Base64-encoded screenshot data.\n\n`optional string contents = 506419994;`"}
    [:string {:gen/max 1}]]
   [:kind
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Type of the resource. Always compute#screenshot\nfor the screenshots.\n\n`optional string kind = 3292052;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.Screenshot"
                          {:gcp.compute.v1/Screenshot schema})