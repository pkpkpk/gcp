;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UrlMetadata
  {:doc "The metadata for a single URL retrieval."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.UrlMetadata"
   :gcp.dev/certification
     {:base-seed 1797534493528
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534493528 :standard 1797534493529 :stress 1797534493530}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:08:14.425777146Z"}}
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
  {:post [(global/strict! :gcp.genai.types/UrlMetadata % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.retrievedUrl arg)) (assoc :retrievedUrl
                                         (when (.isPresent (.retrievedUrl arg))
                                           (.get (.retrievedUrl arg))))
      (.isPresent (.urlRetrievalStatus arg))
        (assoc :urlRetrievalStatus
          (when (.isPresent (.urlRetrievalStatus arg))
            (UrlRetrievalStatus/to-edn (.get (.urlRetrievalStatus arg))))))))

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