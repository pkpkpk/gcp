;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.LocationPolicyLocation
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.LocationPolicyLocation}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.LocationPolicyLocation"
   :gcp.dev/certification
     {:base-seed 1798810096738
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810096738 :standard 1798810096739 :stress 1798810096740}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:16.742070034Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.LocationPolicyLocationConstraints :as
             LocationPolicyLocationConstraints]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 LocationPolicyLocation
            LocationPolicyLocation$Builder LocationPolicyLocation$Preference]))

(declare from-edn to-edn Preference-from-edn Preference-to-edn)

(def Preference-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nPreference for a given location. Set to either ALLOW orDENY.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.LocationPolicyLocation.Preference}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/LocationPolicyLocation.Preference}
   "UNDEFINED_PREFERENCE" "ALLOW" "DENY" "PREFERENCE_UNSPECIFIED"])

(defn ^LocationPolicyLocation from-edn
  [arg]
  (global/strict! :gcp.compute.v1/LocationPolicyLocation arg :from-edn)
  (let [builder (LocationPolicyLocation/newBuilder)]
    (when (some? (get arg :constraints))
      (.setConstraints builder
                       (LocationPolicyLocationConstraints/from-edn
                         (get arg :constraints))))
    (when (some? (get arg :preference))
      (.setPreference builder (get arg :preference)))
    (.build builder)))

(defn to-edn
  [^LocationPolicyLocation arg]
  (when arg
    (let [res (cond-> {}
                (.hasConstraints arg)
                  (assoc :constraints
                    (LocationPolicyLocationConstraints/to-edn (.getConstraints
                                                                arg)))
                (.hasPreference arg) (assoc :preference (.getPreference arg)))]
      (global/strict! :gcp.compute.v1/LocationPolicyLocation res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.LocationPolicyLocation}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/LocationPolicyLocation}
   [:constraints
    {:optional true,
     :getter-doc
       "<pre>\nConstraints that the caller requires on the result distribution\nin this zone.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.LocationPolicyLocationConstraints constraints = 3909174;\n</code>\n\n@return The constraints.",
     :setter-doc
       "<pre>\nConstraints that the caller requires on the result distribution\nin this zone.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.LocationPolicyLocationConstraints constraints = 3909174;\n</code>"}
    :gcp.compute.v1/LocationPolicyLocationConstraints]
   [:preference
    {:optional true,
     :getter-doc
       "<pre>\nPreference for a given location. Set to either ALLOW orDENY.\nCheck the Preference enum for the list of possible values.\n</pre>\n\n<code>optional string preference = 150781147;</code>\n\n@return The preference.",
     :setter-doc
       "<pre>\nPreference for a given location. Set to either ALLOW orDENY.\nCheck the Preference enum for the list of possible values.\n</pre>\n\n<code>optional string preference = 150781147;</code>\n\n@param value The preference to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.LocationPolicyLocation"
                          {:gcp.compute.v1/LocationPolicyLocation schema,
                           :gcp.compute.v1/LocationPolicyLocation.Preference
                             Preference-schema})