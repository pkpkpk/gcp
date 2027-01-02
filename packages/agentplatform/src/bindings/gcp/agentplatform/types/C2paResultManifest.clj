;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.C2paResultManifest
  {:doc "Verified C2PA manifest metadata extracted from the media."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.C2paResultManifest"
   :gcp.dev/certification
     {:base-seed 1798888671566
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888671566 :standard 1798888671567 :stress 1798888671568}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:51.575297933Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn fn get instance? let mapv seq some?
                   when])
  (:require [gcp.agentplatform.types.C2paResultManifestAction :as
             C2paResultManifestAction]
            [gcp.agentplatform.types.C2paResultManifestCreationType :as
             C2paResultManifestCreationType]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types C2paResultManifest
            C2paResultManifest$Builder C2paResultManifestAction$Known
            C2paResultManifestCreationType$Known]))

(declare from-edn to-edn)

(defn ^C2paResultManifest from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/C2paResultManifest arg :from-edn)
  (let [builder (C2paResultManifest/builder)]
    (when (seq (get arg :actions))
      (.actions builder
                (mapv C2paResultManifestAction/from-edn (get arg :actions))))
    (when (seq (get arg :actionsFromKnown))
      (.actionsFromKnown builder
                         (mapv C2paResultManifestAction$Known/valueOf
                           (get arg :actionsFromKnown))))
    (when (seq (get arg :actionsFromString))
      (.actionsFromString builder (seq (get arg :actionsFromString))))
    (when (some? (get arg :claimGenerator))
      (.claimGenerator builder (get arg :claimGenerator)))
    (when (seq (get arg :creationTypes))
      (.creationTypes builder
                      (mapv C2paResultManifestCreationType/from-edn
                        (get arg :creationTypes))))
    (when (seq (get arg :creationTypesFromKnown))
      (.creationTypesFromKnown builder
                               (mapv
                                 C2paResultManifestCreationType$Known/valueOf
                                 (get arg :creationTypesFromKnown))))
    (when (seq (get arg :creationTypesFromString))
      (.creationTypesFromString builder
                                (seq (get arg :creationTypesFromString))))
    (when (some? (get arg :signTime))
      (.signTime builder
                 (if (instance? java.time.Instant (get arg :signTime))
                   (get arg :signTime)
                   (.toInstant (get arg :signTime)))))
    (when (some? (get arg :signerCommonName))
      (.signerCommonName builder (get arg :signerCommonName)))
    (when (some? (get arg :signerOrganization))
      (.signerOrganization builder (get arg :signerOrganization)))
    (.build builder)))

(defn to-edn
  [^C2paResultManifest arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.actions arg))
                  (assoc :actions
                    (when (.isPresent (.actions arg))
                      (mapv C2paResultManifestAction/to-edn
                        (.get (.actions arg)))))
                (.isPresent (.claimGenerator arg))
                  (assoc :claimGenerator
                    (when (.isPresent (.claimGenerator arg))
                      (.get (.claimGenerator arg))))
                (.isPresent (.creationTypes arg))
                  (assoc :creationTypes
                    (when (.isPresent (.creationTypes arg))
                      (mapv C2paResultManifestCreationType/to-edn
                        (.get (.creationTypes arg)))))
                (.isPresent (.signTime arg))
                  (assoc :signTime
                    (when (.isPresent (.signTime arg)) (.get (.signTime arg))))
                (.isPresent (.signerCommonName arg))
                  (assoc :signerCommonName
                    (when (.isPresent (.signerCommonName arg))
                      (.get (.signerCommonName arg))))
                (.isPresent (.signerOrganization arg))
                  (assoc :signerOrganization
                    (when (.isPresent (.signerOrganization arg))
                      (.get (.signerOrganization arg)))))]
      (global/strict! :gcp.agentplatform.types/C2paResultManifest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Verified C2PA manifest metadata extracted from the media.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/C2paResultManifest}
   [:actions
    {:optional true,
     :doc
       "Setter for actions.\n\nactions: Output only. Actions recorded in the C2PA manifest."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.agentplatform.types/C2paResultManifestAction]]
   [:claimGenerator
    {:optional true,
     :doc
       "Setter for claimGenerator.\n\nclaimGenerator: Output only. Claim generator software or hardware recorded in the C2PA\nmanifest."}
    [:string {:min 1, :gen/max 1}]]
   [:creationTypes
    {:optional true,
     :doc
       "Setter for creationTypes.\n\ncreationTypes: Output only. Creation types asserted in the C2PA manifest."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.agentplatform.types/C2paResultManifestCreationType]]
   [:signTime
    {:optional true,
     :doc
       "Setter for signTime.\n\nsignTime: Output only. Timestamp when the C2PA manifest was signed."}
    :inst]
   [:signerCommonName
    {:optional true,
     :doc
       "Setter for signerCommonName.\n\nsignerCommonName: Output only. Common name of the certificate that signed the C2PA\nmanifest."}
    [:string {:min 1, :gen/max 1}]]
   [:signerOrganization
    {:optional true,
     :doc
       "Setter for signerOrganization.\n\nsignerOrganization: Output only. Organization of the entity that signed the C2PA manifest."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.agentplatform.types.C2paResultManifest"
                          {:gcp.agentplatform.types/C2paResultManifest schema})