;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution
  {:doc "Author attribution for a photo or review."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn
     "com.google.genai.types.GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution"
   :gcp.dev/certification
     {:base-seed 1798842847620
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842847620 :standard 1798842847621 :stress 1798842847622}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:07.625829647Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types
            GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution
            GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution$Builder]))

(declare from-edn to-edn)

(defn ^GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution from-edn
  [arg]
  (global/strict!
    :gcp.genai.types/GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution
    arg
    :from-edn)
  (let [builder (GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution/builder)]
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :photoUri)) (.photoUri builder (get arg :photoUri)))
    (when (some? (get arg :uri)) (.uri builder (get arg :uri)))
    (.build builder)))

(defn to-edn
  [^GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.displayName arg)) (assoc :displayName
                                                  (when (.isPresent
                                                          (.displayName arg))
                                                    (.get (.displayName arg))))
                (.isPresent (.photoUri arg))
                  (assoc :photoUri
                    (when (.isPresent (.photoUri arg)) (.get (.photoUri arg))))
                (.isPresent (.uri arg)) (assoc :uri
                                          (when (.isPresent (.uri arg))
                                            (.get (.uri arg)))))]
      (global/strict!
        :gcp.genai.types/GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Author attribution for a photo or review.",
    :gcp/category :accessor-with-builder,
    :gcp/key
      :gcp.genai.types/GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution}
   [:displayName
    {:optional true,
     :doc
       "Setter for displayName.\n\ndisplayName: Name of the author of the Photo or Review."}
    [:string {:min 1, :gen/max 1}]]
   [:photoUri
    {:optional true,
     :doc
       "Setter for photoUri.\n\nphotoUri: Profile photo URI of the author of the Photo or Review."}
    [:string {:min 1, :gen/max 1}]]
   [:uri
    {:optional true,
     :doc "Setter for uri.\n\nuri: URI of the author of the Photo or Review."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.genai.types.GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution"
  {:gcp.genai.types/GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution
     schema})