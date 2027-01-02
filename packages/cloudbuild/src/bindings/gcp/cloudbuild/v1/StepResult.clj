;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.StepResult
  {:doc
     "StepResult is the declaration of a result for a build step.\n\nProtobuf type `google.devtools.cloudbuild.v1.StepResult`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.StepResult"
   :gcp.dev/certification
     {:base-seed 1798854184218
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854184218 :standard 1798854184219 :stress 1798854184220}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:04.222742549Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 StepResult StepResult$Builder]))

(declare from-edn to-edn)

(defn ^StepResult from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/StepResult arg :from-edn)
  (let [builder (StepResult/newBuilder)]
    (when (some? (get arg :attestationContent))
      (.setAttestationContent builder (get arg :attestationContent)))
    (when (some? (get arg :attestationType))
      (.setAttestationType builder (get arg :attestationType)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^StepResult arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getAttestationContent arg)
                         (not= ""))
                  (assoc :attestationContent (.getAttestationContent arg))
                (some->> (.getAttestationType arg)
                         (not= ""))
                  (assoc :attestationType (.getAttestationType arg)))]
      (global/strict! :gcp.cloudbuild.v1/StepResult res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "StepResult is the declaration of a result for a build step.\n\nProtobuf type `google.devtools.cloudbuild.v1.StepResult`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/StepResult}
   [:attestationContent
    {:optional true,
     :doc
       "Optional. The content of the attestation to be generated.\n\n`string attestation_content = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:attestationType
    {:optional true,
     :doc
       "Optional. The type of attestation to be generated.\n\n`string attestation_type = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:doc
       "Required. The name of the result.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.StepResult"
                          {:gcp.cloudbuild.v1/StepResult schema})