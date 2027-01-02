;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Citation
  {:doc
     "A citation for a piece of generatedcontent. This data type is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.Citation"
   :gcp.dev/certification
     {:base-seed 1798842850860
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842850860 :standard 1798842850861 :stress 1798842850862}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:10.868388252Z"}}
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
     :doc
       "Setter for endIndex.\n\nendIndex: Output only. The end index of the citation in the content."}
    :i32]
   [:license
    {:optional true,
     :doc
       "Setter for license.\n\nlicense: Output only. The license of the source of the citation."}
    [:string {:min 1, :gen/max 1}]]
   [:publicationDate
    {:optional true,
     :doc
       "Setter for publicationDate.\n\npublicationDate: Output only. The publication date of the source of the citation."}
    :gcp.genai.types/GoogleTypeDate]
   [:startIndex
    {:optional true,
     :doc
       "Setter for startIndex.\n\nstartIndex: Output only. The start index of the citation in the content."}
    :i32]
   [:title
    {:optional true,
     :doc
       "Setter for title.\n\ntitle: Output only. The title of the source of the citation."}
    [:string {:min 1, :gen/max 1}]]
   [:uri
    {:optional true,
     :doc
       "Setter for uri.\n\nuri: Output only. The URI of the source of the citation."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.Citation"
                          {:gcp.genai.types/Citation schema})