;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetFromFamilyImageRequest
  {:doc
     "<pre>\nA request message for Images.GetFromFamily. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GetFromFamilyImageRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GetFromFamilyImageRequest"
   :gcp.dev/certification
     {:base-seed 1798810107509
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810107509 :standard 1798810107510 :stress 1798810107511}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:27.513747998Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GetFromFamilyImageRequest
            GetFromFamilyImageRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetFromFamilyImageRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GetFromFamilyImageRequest arg :from-edn)
  (let [builder (GetFromFamilyImageRequest/newBuilder)]
    (when (some? (get arg :family)) (.setFamily builder (get arg :family)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^GetFromFamilyImageRequest arg]
  (when arg
    (let [res (cond-> {:family (.getFamily arg), :project (.getProject arg)})]
      (global/strict! :gcp.compute.v1/GetFromFamilyImageRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA request message for Images.GetFromFamily. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GetFromFamilyImageRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetFromFamilyImageRequest}
   [:family
    {:getter-doc
       "<pre>\nName of the image family to search for.\n</pre>\n\n<code>string family = 328751972 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The family.",
     :setter-doc
       "<pre>\nName of the image family to search for.\n</pre>\n\n<code>string family = 328751972 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The family to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:project
    {:getter-doc
       "<pre>\nThe image project that the image belongs to. For example, to get a CentOS\nimage, specify centos-cloud as the image project.\n</pre>\n\n<code>string project = 227560217 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The project.",
     :setter-doc
       "<pre>\nThe image project that the image belongs to. For example, to get a CentOS\nimage, specify centos-cloud as the image project.\n</pre>\n\n<code>string project = 227560217 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The project to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.GetFromFamilyImageRequest"
                          {:gcp.compute.v1/GetFromFamilyImageRequest schema})