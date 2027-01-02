;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetXpnHostProjectRequest
  {:doc
     "A request message for Projects.GetXpnHost. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetXpnHostProjectRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GetXpnHostProjectRequest"
   :gcp.dev/certification
     {:base-seed 1798842832789
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842832789 :standard 1798842832790 :stress 1798842832791}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:52.791695265Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GetXpnHostProjectRequest
            GetXpnHostProjectRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetXpnHostProjectRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GetXpnHostProjectRequest arg :from-edn)
  (let [builder (GetXpnHostProjectRequest/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^GetXpnHostProjectRequest arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg)})]
      (global/strict! :gcp.compute.v1/GetXpnHostProjectRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for Projects.GetXpnHost. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetXpnHostProjectRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetXpnHostProjectRequest}
   [:project
    {:doc
       "Project ID for this request.\n\n`string project = 227560217 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.GetXpnHostProjectRequest"
                          {:gcp.compute.v1/GetXpnHostProjectRequest schema})