;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.GetDefaultServiceAccountRequest
  {:doc
     "Returns the default service account that will be used for `Builds`.\n\nProtobuf type `google.devtools.cloudbuild.v1.GetDefaultServiceAccountRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.GetDefaultServiceAccountRequest"
   :gcp.dev/certification
     {:base-seed 1798854186793
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854186793 :standard 1798854186794 :stress 1798854186795}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:06.796486632Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 GetDefaultServiceAccountRequest
            GetDefaultServiceAccountRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetDefaultServiceAccountRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/GetDefaultServiceAccountRequest
                  arg
                  :from-edn)
  (let [builder (GetDefaultServiceAccountRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetDefaultServiceAccountRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.cloudbuild.v1/GetDefaultServiceAccountRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Returns the default service account that will be used for `Builds`.\n\nProtobuf type `google.devtools.cloudbuild.v1.GetDefaultServiceAccountRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/GetDefaultServiceAccountRequest}
   [:name
    {:doc
       "Required. The name of the `DefaultServiceAccount` to retrieve.\nFormat:\n`projects/{project}/locations/{location}/defaultServiceAccount`\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.GetDefaultServiceAccountRequest"
                          {:gcp.cloudbuild.v1/GetDefaultServiceAccountRequest
                             schema})