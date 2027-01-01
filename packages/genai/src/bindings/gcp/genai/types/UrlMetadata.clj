;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UrlMetadata
  {:doc "The metadata for a single URL retrieval."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.UrlMetadata"
   :gcp.dev/certification
     {:base-seed 1798637228819
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637228819 :standard 1798637228820 :stress 1798637228821}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:08.823932779Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.UrlRetrievalStatus :as UrlRetrievalStatus]
            [gcp.global :as global])
  (:import [com.google.genai.types UrlMetadata UrlMetadata$Builder]))

(declare from-edn to-edn)

(defn ^UrlMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.types/UrlMetadata arg :from-edn)
  (let [builder (UrlMetadata/builder)]
    (when (some? (get arg :retrievedUrl))
      (.retrievedUrl builder (get arg :retrievedUrl)))
    (when (some? (get arg :urlRetrievalStatus))
      (.urlRetrievalStatus builder
                           (UrlRetrievalStatus/from-edn
                             (get arg :urlRetrievalStatus))))
    (.build builder)))

(defn to-edn
  [^UrlMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.retrievedUrl arg))
                  (assoc :retrievedUrl
                    (when (.isPresent (.retrievedUrl arg))
                      (.get (.retrievedUrl arg))))
                (.isPresent (.urlRetrievalStatus arg))
                  (assoc :urlRetrievalStatus
                    (when (.isPresent (.urlRetrievalStatus arg))
                      (UrlRetrievalStatus/to-edn (.get (.urlRetrievalStatus
                                                         arg))))))]
      (global/strict! :gcp.genai.types/UrlMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "The metadata for a single URL retrieval.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/UrlMetadata}
   [:retrievedUrl
    {:optional true,
     :getter-doc "The URL retrieved by the tool.",
     :setter-doc
       "Setter for retrievedUrl.\n\n<p>retrievedUrl: The URL retrieved by the tool."}
    [:string {:min 1, :gen/max 1}]]
   [:urlRetrievalStatus
    {:optional true,
     :getter-doc "The status of the URL retrieval.",
     :setter-doc
       "Setter for urlRetrievalStatus.\n\n<p>urlRetrievalStatus: The status of the URL retrieval."}
    :gcp.genai.types/UrlRetrievalStatus]])

(global/include-registry! "gcp.genai.types.UrlMetadata"
                          {:gcp.genai.types/UrlMetadata schema})