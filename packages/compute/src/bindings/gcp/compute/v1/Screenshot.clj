;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Screenshot
  {:doc
     "<pre>\nAn instance's screenshot.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Screenshot}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Screenshot"
   :gcp.dev/certification
     {:base-seed 1798810099687
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810099687 :standard 1798810099688 :stress 1798810099689}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:19.690993625Z"}}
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
      "<pre>\nAn instance's screenshot.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Screenshot}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Screenshot}
   [:contents
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The Base64-encoded screenshot data.\n</pre>\n\n<code>optional string contents = 506419994;</code>\n\n@return The contents.",
     :setter-doc
       "<pre>\n[Output Only] The Base64-encoded screenshot data.\n</pre>\n\n<code>optional string contents = 506419994;</code>\n\n@param value The contents to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:kind
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Type of the resource. Always compute#screenshot\nfor the screenshots.\n</pre>\n\n<code>optional string kind = 3292052;</code>\n\n@return The kind."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.Screenshot"
                          {:gcp.compute.v1/Screenshot schema})