;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.TextContent
  {:doc "TextContent\n\n<p>A text content block."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.TextContent"
   :gcp.dev/certification
     {:base-seed 1798637237236
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637237236 :standard 1798637237237 :stress 1798637237238}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:17.252808672Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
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
  (when arg
    (let [res (cond-> {:text (when (.isPresent (.text arg)) (.get (.text arg)))}
                (.isPresent (.annotations arg))
                  (assoc :annotations
                    (when (.isPresent (.annotations arg))
                      (mapv Annotation/to-edn (.get (.annotations arg)))))
                (some->> (.type arg)
                         (not= ""))
                  (assoc :type (.type arg)))]
      (global/strict! :gcp.genai.gaos.models.interactions/TextContent
                      res
                      :to-edn)
      res)))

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