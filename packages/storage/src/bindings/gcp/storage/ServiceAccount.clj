;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.ServiceAccount
  {:doc
     "A service account, with its specified scopes, authorized for this instance.\n\n@see <a href=\"https://cloud.google.com/storage/docs/authentication\">Authenticating from Google\n    Cloud Storage</a>"
   :file-git-sha "0600075d0455ca648c8647988bc4703f8161e3d6"
   :fqcn "com.google.cloud.storage.ServiceAccount"
   :gcp.dev/certification
     {:base-seed 1796918235357
      :manifest "327e08ee-f348-581a-a49a-afb43d061c07"
      :passed-stages
        {:smoke 1796918235357 :standard 1796918235358 :stress 1796918235359}
      :protocol-hash
        "c203bb5ad506eb800543d93449aefbce48ad92d722593b8c473bc25d97842772"
      :timestamp "2026-12-10T15:57:16.174590139Z"}}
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