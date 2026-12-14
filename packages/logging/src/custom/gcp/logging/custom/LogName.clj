(ns gcp.logging.custom.LogName
  {:fqcn "com.google.logging.v2.LogName"}
  (:require [gcp.global :as g])
  (:import (com.google.logging.v2 LogName)))

(def schema
  [:or
   {:gcp/key :gcp.logging.v2/LogName}
   (g/instance-schema com.google.logging.v2.LogName)
   :non-empty-string
   [:map {:closed true}
    [:project :non-empty-string]
    [:log :non-empty-string]]
   [:map {:closed true}
    [:organization :non-empty-string]
    [:log :non-empty-string]]
   [:map {:closed true}
    [:folder :non-empty-string]
    [:log :non-empty-string]]
   [:map {:closed true}
    [:billingAccount :non-empty-string]
    [:log :non-empty-string]]])

(defn ^LogName from-edn
  [arg]
  (g/strict! schema arg)
  (cond
    (instance? LogName arg) arg
    (string? arg) (LogName/parse arg)
    (:project arg) (LogName/ofProjectLogName (:project arg) (:log arg))
    (:organization arg) (LogName/ofOrganizationLogName (:organization arg) (:log arg))
    (:folder arg) (LogName/ofFolderLogName (:folder arg) (:log arg))
    (:billingAccount arg) (LogName/ofBillingAccountLogName (:billingAccount arg) (:log arg))))

(defn to-edn [^LogName arg]
  (when arg
    (cond-> {:log (.getLog arg)}
      (.getProject arg) (assoc :project (.getProject arg))
      (.getOrganization arg) (assoc :organization (.getOrganization arg))
      (.getFolder arg) (assoc :folder (.getFolder arg))
      (.getBillingAccount arg) (assoc :billingAccount (.getBillingAccount arg)))))

(g/include-registry! "gcp.logging.v2.LogName" {:gcp.logging.v2/LogName schema})
