(ns gcp.storage.multipartupload.model.ObjectLockMode
  {:fqcn "com.google.cloud.storage.multipartupload.model.ObjectLockMode"}
  (:require [gcp.global :as g])
  (:import (com.google.cloud.storage.multipartupload.model ObjectLockMode)))

(def schema
  [:or
   {:gcp/category :enum
    :gcp/key      :gcp.storage.multipartupload.model/ObjectLockMode}
   (g/instance-schema com.google.cloud.storage.multipartupload.model.ObjectLockMode)
   [:enum "GOVERNANCE" "COMPLIANCE" :GOVERNANCE :COMPLIANCE]])

(defn ^ObjectLockMode from-edn [arg]
  (if (instance? ObjectLockMode arg)
    arg
    (ObjectLockMode/valueOf (name arg))))

(defn to-edn [^ObjectLockMode arg]
  (when arg (.name arg)))

(g/include-registry! "gcp.storage.multipartupload.model.ObjectLockMode"
  {:gcp.storage.multipartupload.model/ObjectLockMode schema})
