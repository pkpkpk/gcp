;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.C2paResult
  {:doc "C2PA Content Credentials verification result for a media part."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.C2paResult"
   :gcp.dev/certification
     {:base-seed 1798888671744
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888671744 :standard 1798888671745 :stress 1798888671746}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:51.752261973Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.agentplatform.types.C2paResultManifest :as C2paResultManifest]
            [gcp.agentplatform.types.C2paResultOutcome :as C2paResultOutcome]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types C2paResult
            C2paResult$Builder]))

(declare from-edn to-edn)

(defn ^C2paResult from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/C2paResult arg :from-edn)
  (let [builder (C2paResult/builder)]
    (when (some? (get arg :manifest))
      (.manifest builder (C2paResultManifest/from-edn (get arg :manifest))))
    (when (some? (get arg :outcome))
      (.outcome builder (C2paResultOutcome/from-edn (get arg :outcome))))
    (.build builder)))

(defn to-edn
  [^C2paResult arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.manifest arg))
                  (assoc :manifest
                    (when (.isPresent (.manifest arg))
                      (C2paResultManifest/to-edn (.get (.manifest arg)))))
                (.isPresent (.outcome arg)) (assoc :outcome
                                              (when (.isPresent (.outcome arg))
                                                (C2paResultOutcome/to-edn
                                                  (.get (.outcome arg))))))]
      (global/strict! :gcp.agentplatform.types/C2paResult res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "C2PA Content Credentials verification result for a media part.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/C2paResult}
   [:manifest
    {:optional true,
     :doc
       "Setter for manifest.\n\nmanifest: Output only. Verified C2PA manifest details, populated when outcome is\nVALID_MANIFEST."}
    :gcp.agentplatform.types/C2paResultManifest]
   [:outcome
    {:optional true,
     :doc
       "Setter for outcome.\n\noutcome: Output only. Verification outcome for C2PA Content Credentials."}
    :gcp.agentplatform.types/C2paResultOutcome]])

(global/include-registry! "gcp.agentplatform.types.C2paResult"
                          {:gcp.agentplatform.types/C2paResult schema})