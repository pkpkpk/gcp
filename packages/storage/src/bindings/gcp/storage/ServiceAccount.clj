;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.ServiceAccount
  {:doc
     "A service account, with its specified scopes, authorized for this instance.\n\n@see <a href=\"https://cloud.google.com/storage/docs/authentication\">Authenticating from Google\n    Cloud Storage</a>"
   :file-git-sha "0600075d0455ca648c8647988bc4703f8161e3d6"
   :fqcn "com.google.cloud.storage.ServiceAccount"
   :gcp.dev/certification
     {:base-seed 1798410538545
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :passed-stages
        {:smoke 1798410538545 :standard 1798410538546 :stress 1798410538547}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:29:01.637424563Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.storage ServiceAccount]))

(declare from-edn to-edn)

(defn ^ServiceAccount from-edn
  [arg]
  (global/strict! :gcp.storage/ServiceAccount arg :from-edn)
  (if (string? arg)
    (ServiceAccount/of arg)
    (ServiceAccount/of (get arg :email))))

(defn to-edn
  [^ServiceAccount arg]
  {:post [(global/strict! :gcp.storage/ServiceAccount % :to-edn)]}
  (when arg {:email (.getEmail arg)}))

(def schema
  [:or
   {:closed true,
    :doc
      "A service account, with its specified scopes, authorized for this instance.\n\n@see <a href=\"https://cloud.google.com/storage/docs/authentication\">Authenticating from Google\n    Cloud Storage</a>",
    :gcp/category :static-factory,
    :gcp/key :gcp.storage/ServiceAccount} [:string {:min 1, :gen/max 1}]
   [:map {:closed true} [:email [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.storage.ServiceAccount"
                          {:gcp.storage/ServiceAccount schema})