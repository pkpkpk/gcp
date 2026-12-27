;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.TextContent
  {:doc "TextContent\n\n<p>A text content block."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.TextContent"
   :gcp.dev/certification
     {:base-seed 1798406089536
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406089536 :standard 1798406089537 :stress 1798406089538}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:14:51.915755858Z"}}
  (:require [gcp.genai.gaos.models.interactions.Annotation :as Annotation]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions TextContent
            TextContent$Builder]))

(declare from-edn to-edn)

(defn ^TextContent from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/TextContent arg :from-edn)
  (let [builder (TextContent/builder)]
    (when (seq (get arg :annotations))
      (.annotations builder (mapv Annotation/from-edn (get arg :annotations))))
    (when (some? (get arg :text)) (.text builder (get arg :text)))
    (.build builder)))

(defn to-edn
  [^TextContent arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/TextContent
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:text (when (.isPresent (.text arg)) (.get (.text arg)))}
      (.isPresent (.annotations arg)) (assoc :annotations
                                        (when (.isPresent (.annotations arg))
                                          (mapv Annotation/to-edn
                                            (.get (.annotations arg)))))
      (some->> (.type arg)
               (not= ""))
        (assoc :type (.type arg)))))

(def schema
  [:map
   {:closed true,
    :doc "TextContent\n\n<p>A text content block.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/TextContent}
   [:annotations
    {:optional true,
     :getter-doc "Citation information for model-generated content.",
     :setter-doc "Citation information for model-generated content."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.gaos.models.interactions/Annotation]]
   [:text
    {:getter-doc "Required. The text content.",
     :setter-doc "Required. The text content."} [:string {:min 1, :gen/max 1}]]
   [:type {:read-only? true} [:= "text"]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.TextContent"
                          {:gcp.genai.gaos.models.interactions/TextContent
                             schema})