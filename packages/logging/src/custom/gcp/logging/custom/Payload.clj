(ns gcp.logging.custom.Payload
  {:fqcn "com.google.cloud.logging.Payload"}
  (:require [gcp.global :as g]
            [gcp.foreign.com.google.protobuf :as p])
  (:import (com.google.cloud.logging Payload Payload$JsonPayload Payload$ProtoPayload Payload$StringPayload)))

(def schema
  [:or
   {:gcp/key :gcp.logging/Payload}
   (g/instance-schema com.google.cloud.logging.Payload)
   [:map {:closed true}
    [:type [:= "STRING"]]
    [:data :string]]
   [:map {:closed true}
    [:type [:= "JSON"]]
    [:data :gcp.foreign.com.google.protobuf/Struct]]
   [:map {:closed true}
    [:type [:= "PROTO"]]
    [:data any?]]])

(defn ^Payload from-edn
  [arg]
  (g/strict! schema arg)
  (if (instance? Payload arg)
    arg
    (let [{:keys [type data]} arg]
      (case type
        "STRING" (Payload$StringPayload/of data)
        "JSON" (Payload$JsonPayload/of (p/Struct-from-edn data))
        (Payload$ProtoPayload/of data)))))

(defn to-edn [^Payload arg]
  (let [T (.name (.getType arg))]
    (case T
      "STRING" {:type "STRING"
                :data (.getData arg)}
      "JSON" {:type "JSON"
              :data (p/Struct-to-edn (.getData arg))}
      "PROTO" {:type "PROTO"
               :data (.getData arg)})))

(g/include-registry! "gcp.logging.Payload" {:gcp.logging/Payload schema})
