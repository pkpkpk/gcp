;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.Protocol
  {:doc "Protocol for port. Defaults to TCP if not specified."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.Protocol"
   :gcp.dev/certification
     {:base-seed 1798888670411
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888670411 :standard 1798888670412 :stress 1798888670413}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:50.413900836Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types Protocol Protocol$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for Protocol.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.agentplatform.types/Protocol.Known} "PROTOCOL_UNSPECIFIED"
   "TCP" "UDP"])

(defn ^Protocol from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/Protocol arg :from-edn)
  (Protocol. arg))

(defn to-edn
  [^Protocol arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.agentplatform.types/Protocol res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "Protocol for port. Defaults to TCP if not specified.",
    :gcp/category :string-enum,
    :gcp/key :gcp.agentplatform.types/Protocol} "PROTOCOL_UNSPECIFIED" "TCP"
   "UDP"])

(global/include-registry! "gcp.agentplatform.types.Protocol"
                          {:gcp.agentplatform.types/Protocol schema,
                           :gcp.agentplatform.types/Protocol.Known
                             Known-schema})