;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.ServiceAccount
  {:doc
     "A service account, with its specified scopes, authorized for this instance."
   :file-git-sha "0600075d0455ca648c8647988bc4703f8161e3d6"
   :fqcn "com.google.cloud.storage.ServiceAccount"
   :gcp.dev/certification
     {:base-seed 1798842897054
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :passed-stages
        {:smoke 1798842897054 :standard 1798842897055 :stress 1798842897056}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:57.057755437Z"}
   :gcp/see ["https://cloud.google.com/storage/docs/authentication"]}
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
      "A service account, with its specified scopes, authorized for this instance.",
    :gcp/category :static-factory,
    :gcp/key :gcp.storage/ServiceAccount,
    :gcp/see ["https://cloud.google.com/storage/docs/authentication"]}
   [:string {:min 1, :gen/max 1}]
   [:map {:closed true} [:email [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.storage.ServiceAccount"
                          {:gcp.storage/ServiceAccount schema})