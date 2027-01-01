;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UrlContextMetadata
  {:doc
     "Metadata returned when the model uses the `url_context` tool to get information from a\nuser-provided URL."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.UrlContextMetadata"
   :gcp.dev/certification
     {:base-seed 1798637228847
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637228847 :standard 1798637228848 :stress 1798637228849}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:08.853672500Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.genai.types.UrlMetadata :as UrlMetadata]
            [gcp.global :as global])
  (:import [com.google.genai.types UrlContextMetadata
            UrlContextMetadata$Builder]))

(declare from-edn to-edn)

(defn ^UrlContextMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.types/UrlContextMetadata arg :from-edn)
  (let [builder (UrlContextMetadata/builder)]
    (when (seq (get arg :urlMetadata))
      (.urlMetadata builder (mapv UrlMetadata/from-edn (get arg :urlMetadata))))
    (.build builder)))

(defn to-edn
  [^UrlContextMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.urlMetadata arg))
                  (assoc :urlMetadata
                    (when (.isPresent (.urlMetadata arg))
                      (mapv UrlMetadata/to-edn (.get (.urlMetadata arg))))))]
      (global/strict! :gcp.genai.types/UrlContextMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Metadata returned when the model uses the `url_context` tool to get information from a\nuser-provided URL.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/UrlContextMetadata}
   [:urlMetadata
    {:optional true,
     :getter-doc
       "Output only. A list of URL metadata, with one entry for each URL retrieved by the tool.",
     :setter-doc
       "Setter for urlMetadata.\n\n<p>urlMetadata: Output only. A list of URL metadata, with one entry for each URL retrieved by\nthe tool."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/UrlMetadata]]])

(global/include-registry! "gcp.genai.types.UrlContextMetadata"
                          {:gcp.genai.types/UrlContextMetadata schema})