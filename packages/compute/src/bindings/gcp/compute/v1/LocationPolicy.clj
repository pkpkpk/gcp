;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.LocationPolicy
  {:doc
     "Configuration for location policy among multiple possible locations\n(e.g. preferences for zone selection among zones in a single region).\n\nProtobuf type `google.cloud.compute.v1.LocationPolicy`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.LocationPolicy"
   :gcp.dev/certification
     {:base-seed 1798842830978
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842830978 :standard 1798842830979 :stress 1798842830980}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:50.990907530Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv seq simple-keyword?
                   some? when])
  (:require [gcp.compute.v1.LocationPolicyLocation :as LocationPolicyLocation]
            [gcp.compute.v1.LocationPolicyZoneConfiguration :as
             LocationPolicyZoneConfiguration]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 LocationPolicy LocationPolicy$Builder
            LocationPolicy$TargetShape]))

(declare from-edn to-edn TargetShape-from-edn TargetShape-to-edn)

(def TargetShape-schema
  [:enum
   {:closed true,
    :doc
      "Strategy for distributing VMs across zones in a region.\n\nProtobuf enum `google.cloud.compute.v1.LocationPolicy.TargetShape`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/LocationPolicy.TargetShape}
   "UNDEFINED_TARGET_SHAPE" "ANY" "ANY_SINGLE_ZONE" "BALANCED"])

(defn ^LocationPolicy from-edn
  [arg]
  (global/strict! :gcp.compute.v1/LocationPolicy arg :from-edn)
  (let [builder (LocationPolicy/newBuilder)]
    (when (seq (get arg :locations))
      (.putAllLocations builder
                        (global/stringify-keys
                          (get arg :locations)
                          LocationPolicyLocation/from-edn)))
    (when (some? (get arg :targetShape))
      (.setTargetShape builder (get arg :targetShape)))
    (when (seq (get arg :zones))
      (.addAllZones builder
                    (mapv LocationPolicyZoneConfiguration/from-edn
                      (get arg :zones))))
    (.build builder)))

(defn to-edn
  [^LocationPolicy arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getLocationsMap arg)) (assoc :locations
                                               (global/keywordize-keys
                                                 (.getLocationsMap arg)
                                                 LocationPolicyLocation/to-edn))
                (.hasTargetShape arg) (assoc :targetShape (.getTargetShape arg))
                (seq (.getZonesList arg))
                  (assoc :zones
                    (mapv LocationPolicyZoneConfiguration/to-edn
                      (.getZonesList arg))))]
      (global/strict! :gcp.compute.v1/LocationPolicy res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration for location policy among multiple possible locations\n(e.g. preferences for zone selection among zones in a single region).\n\nProtobuf type `google.cloud.compute.v1.LocationPolicy`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/LocationPolicy}
   [:locations
    {:optional true,
     :doc
       "Location configurations mapped by location name.\nCurrently only zone names are supported and must be represented as valid\ninternal URLs, such as zones/us-central1-a.\nThe bulkInsert operation doesn't create instances in an AI zone, even if\nan AI zone is available in the specified region. For example, if you set a\nDENY preference for us-central1-a, Compute Engine will consider\nus-central1-b and us-central1-c for instance creation, but not\nus-central1-ai1a. Also, you can't use the locations[] configuration to\nallow instance creation in an AI zone. To include an AI zone in bulkInsert\noperations, use the locationPolicy.zones[] field.\n\n`map<string, .google.cloud.compute.v1.LocationPolicyLocation> locations = 413423454;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.compute.v1/LocationPolicyLocation]]
   [:targetShape
    {:optional true,
     :doc
       "Strategy for distributing VMs across zones in a region.\nCheck the TargetShape enum for the list of possible values.\n\n`optional string target_shape = 338621299;`"}
    [:string {:gen/max 1}]]
   [:zones
    {:optional true,
     :doc
       "The bulkInsert operation applies any preferences set in the locations\nfield to the specific zones listed in the zones field if the same zones\nare specified in both fields.\n\n`repeated .google.cloud.compute.v1.LocationPolicyZoneConfiguration zones = 116085319;`"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.compute.v1/LocationPolicyZoneConfiguration]]])

(global/include-registry! "gcp.compute.v1.LocationPolicy"
                          {:gcp.compute.v1/LocationPolicy schema,
                           :gcp.compute.v1/LocationPolicy.TargetShape
                             TargetShape-schema})