(ns gcp.logging.custom.LogDestinationName
  {:fqcn "com.google.cloud.logging.LogDestinationName"}
  (:require [gcp.global :as g]
            [gcp.logging.custom.LogName :as LogName])
  (:import (com.google.cloud.logging LogDestinationName)))

(def schema
  [:or
   {:gcp/key :gcp.logging/LogDestinationName}
   (g/instance-schema com.google.cloud.logging.LogDestinationName)
   LogName/schema
   [:map {:closed true}
    [:id :string]
    [:type [:enum "BILLINGACCOUNT" "FOLDER" "ORGANIZATION" "PROJECT"]]]])

(defn ^LogDestinationName from-edn [arg]
  (g/strict! schema arg)
  (if (instance? LogDestinationName arg)
    arg
    (if (g/valid? LogName/schema arg)
      (LogDestinationName/fromLogName (LogName/from-edn arg))
      (let [{:keys [type id]} arg]
        (case type
          "BILLINGACCOUNT" (LogDestinationName/billingAccount id)
          "FOLDER" (LogDestinationName/folder id)
          "ORGANIZATION" (LogDestinationName/organization id)
          "PROJECT" (LogDestinationName/project id))))))

(defn to-edn [^LogDestinationName arg]
  {:type (.name (.getDestinationType arg))
   :id (.getDestinationId arg)})

(g/include-registry! "gcp.logging.LogDestinationName" {:gcp.logging/LogDestinationName schema})
