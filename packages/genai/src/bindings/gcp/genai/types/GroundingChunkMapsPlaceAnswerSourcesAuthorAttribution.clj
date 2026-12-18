;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution
  {:doc "Author attribution for a photo or review."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn
     "com.google.genai.types.GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution"
   :gcp.dev/certification
     {:base-seed 1797599913195
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599913195 :standard 1797599913196 :stress 1797599913197}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:18:34.138337752Z"}}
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
  {:post
     [(global/strict!
        :gcp.genai.types/GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution
        %
        :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.displayName arg)) (assoc :displayName
                                        (when (.isPresent (.displayName arg))
                                          (.get (.displayName arg))))
      (.isPresent (.photoUri arg)) (assoc :photoUri
                                     (when (.isPresent (.photoUri arg))
                                       (.get (.photoUri arg))))
      (.isPresent (.uri arg))
        (assoc :uri (when (.isPresent (.uri arg)) (.get (.uri arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Author attribution for a photo or review.",
    :gcp/category :accessor-with-builder,
    :gcp/key
      :gcp.genai.types/GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution}
   [:displayName
    {:optional true,
     :getter-doc "Name of the author of the Photo or Review.",
     :setter-doc
       "Setter for displayName.\n\n<p>displayName: Name of the author of the Photo or Review."}
    [:string {:min 1, :gen/max 1}]]
   [:photoUri
    {:optional true,
     :getter-doc "Profile photo URI of the author of the Photo or Review.",
     :setter-doc
       "Setter for photoUri.\n\n<p>photoUri: Profile photo URI of the author of the Photo or Review."}
    [:string {:min 1, :gen/max 1}]]
   [:uri
    {:optional true,
     :getter-doc "URI of the author of the Photo or Review.",
     :setter-doc
       "Setter for uri.\n\n<p>uri: URI of the author of the Photo or Review."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.genai.types.GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution"
  {:gcp.genai.types/GroundingChunkMapsPlaceAnswerSourcesAuthorAttribution
     schema})