;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.TextContent
  {:doc "TextContent\n\n<p>A text content block."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.TextContent"
   :gcp.dev/certification
     {:base-seed 1797598501731
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598501731 :standard 1797598501732 :stress 1797598501733}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:02.603044614Z"}}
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