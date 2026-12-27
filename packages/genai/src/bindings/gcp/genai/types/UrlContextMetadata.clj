;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UrlContextMetadata
  {:doc
     "Metadata returned when the model uses the `url_context` tool to get information from a\nuser-provided URL."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.UrlContextMetadata"
   :gcp.dev/certification
     {:base-seed 1798405843251
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405843251 :standard 1798405843252 :stress 1798405843253}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:10:45.463257469Z"}}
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
  {:post [(global/strict! :gcp.genai.types/UrlContextMetadata % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.urlMetadata arg)) (assoc :urlMetadata
                                        (when (.isPresent (.urlMetadata arg))
                                          (mapv UrlMetadata/to-edn
                                            (.get (.urlMetadata arg))))))))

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