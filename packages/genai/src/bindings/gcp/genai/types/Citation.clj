;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Citation
  {:doc
     "A citation for a piece of generatedcontent. This data type is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.Citation"
   :gcp.dev/certification
     {:base-seed 1798637230421
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637230421 :standard 1798637230422 :stress 1798637230423}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:10.427606480Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.genai.types.GoogleTypeDate :as GoogleTypeDate]
            [gcp.global :as global])
  (:import [com.google.genai.types Citation Citation$Builder]))

(declare from-edn to-edn)

(defn ^Citation from-edn
  [arg]
  (global/strict! :gcp.genai.types/Citation arg :from-edn)
  (let [builder (Citation/builder)]
    (when (some? (get arg :endIndex))
      (.endIndex builder (int (get arg :endIndex))))
    (when (some? (get arg :license)) (.license builder (get arg :license)))
    (when (some? (get arg :publicationDate))
      (.publicationDate builder
                        (GoogleTypeDate/from-edn (get arg :publicationDate))))
    (when (some? (get arg :startIndex))
      (.startIndex builder (int (get arg :startIndex))))
    (when (some? (get arg :title)) (.title builder (get arg :title)))
    (when (some? (get arg :uri)) (.uri builder (get arg :uri)))
    (.build builder)))

(defn to-edn
  [^Citation arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.endIndex arg))
                  (assoc :endIndex
                    (when (.isPresent (.endIndex arg)) (.get (.endIndex arg))))
                (.isPresent (.license arg)) (assoc :license
                                              (when (.isPresent (.license arg))
                                                (.get (.license arg))))
                (.isPresent (.publicationDate arg))
                  (assoc :publicationDate
                    (when (.isPresent (.publicationDate arg))
                      (GoogleTypeDate/to-edn (.get (.publicationDate arg)))))
                (.isPresent (.startIndex arg)) (assoc :startIndex
                                                 (when (.isPresent (.startIndex
                                                                     arg))
                                                   (.get (.startIndex arg))))
                (.isPresent (.title arg)) (assoc :title
                                            (when (.isPresent (.title arg))
                                              (.get (.title arg))))
                (.isPresent (.uri arg)) (assoc :uri
                                          (when (.isPresent (.uri arg))
                                            (.get (.uri arg)))))]
      (global/strict! :gcp.genai.types/Citation res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A citation for a piece of generatedcontent. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Citation}
   [:endIndex
    {:optional true,
     :getter-doc "Output only. The end index of the citation in the content.",
     :setter-doc
       "Setter for endIndex.\n\n<p>endIndex: Output only. The end index of the citation in the content."}
    :i32]
   [:license
    {:optional true,
     :getter-doc "Output only. The license of the source of the citation.",
     :setter-doc
       "Setter for license.\n\n<p>license: Output only. The license of the source of the citation."}
    [:string {:min 1, :gen/max 1}]]
   [:publicationDate
    {:optional true,
     :getter-doc
       "Output only. The publication date of the source of the citation.",
     :setter-doc
       "Setter for publicationDate.\n\n<p>publicationDate: Output only. The publication date of the source of the citation."}
    :gcp.genai.types/GoogleTypeDate]
   [:startIndex
    {:optional true,
     :getter-doc "Output only. The start index of the citation in the content.",
     :setter-doc
       "Setter for startIndex.\n\n<p>startIndex: Output only. The start index of the citation in the content."}
    :i32]
   [:title
    {:optional true,
     :getter-doc "Output only. The title of the source of the citation.",
     :setter-doc
       "Setter for title.\n\n<p>title: Output only. The title of the source of the citation."}
    [:string {:min 1, :gen/max 1}]]
   [:uri
    {:optional true,
     :getter-doc "Output only. The URI of the source of the citation.",
     :setter-doc
       "Setter for uri.\n\n<p>uri: Output only. The URI of the source of the citation."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.Citation"
                          {:gcp.genai.types/Citation schema})