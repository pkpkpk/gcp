;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Citation
  {:doc
     "A citation for a piece of generatedcontent. This data type is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.Citation"
   :gcp.dev/certification
     {:base-seed 1797599995411
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599995411 :standard 1797599995412 :stress 1797599995413}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:19:56.363966851Z"}}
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
  {:post [(global/strict! :gcp.genai.types/Citation % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.endIndex arg)) (assoc :endIndex
                                     (when (.isPresent (.endIndex arg))
                                       (.get (.endIndex arg))))
      (.isPresent (.license arg)) (assoc :license
                                    (when (.isPresent (.license arg))
                                      (.get (.license arg))))
      (.isPresent (.publicationDate arg))
        (assoc :publicationDate
          (when (.isPresent (.publicationDate arg))
            (GoogleTypeDate/to-edn (.get (.publicationDate arg)))))
      (.isPresent (.startIndex arg)) (assoc :startIndex
                                       (when (.isPresent (.startIndex arg))
                                         (.get (.startIndex arg))))
      (.isPresent (.title arg))
        (assoc :title (when (.isPresent (.title arg)) (.get (.title arg))))
      (.isPresent (.uri arg))
        (assoc :uri (when (.isPresent (.uri arg)) (.get (.uri arg)))))))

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