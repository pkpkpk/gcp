;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.ServiceAccount
  {:doc
     "A service account, with its specified scopes, authorized for this instance.\n\n@see <a href=\"https://cloud.google.com/storage/docs/authentication\">Authenticating from Google\n    Cloud Storage</a>"
   :file-git-sha "0600075d0455ca648c8647988bc4703f8161e3d6"
   :fqcn "com.google.cloud.storage.ServiceAccount"
   :gcp.dev/certification
     {:base-seed 1798637119255
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :passed-stages
        {:smoke 1798637119255 :standard 1798637119256 :stress 1798637119257}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:25:19.257836786Z"}}
  (:refer-clojure :only [declare defn get let string? when])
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
  (when arg
    (let [res {:email (.getEmail arg)}]
      (global/strict! :gcp.storage/ServiceAccount res :to-edn)
      res)))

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