;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.FileCitation
  {:doc "FileCitation\n\n<p>A file citation annotation."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.FileCitation"
   :gcp.dev/certification
     {:base-seed 1798637220435
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637220435 :standard 1798637220436 :stress 1798637220437}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.447986362Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions FileCitation
            FileCitation$Builder]))

(declare from-edn to-edn)

(defn ^FileCitation from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/FileCitation
                  arg
                  :from-edn)
  (let [builder (FileCitation/builder)]
    (when (seq (get arg :customMetadata))
      (.customMetadata builder
                       (global/stringify-keys (get arg :customMetadata))))
    (when (some? (get arg :documentUri))
      (.documentUri builder (get arg :documentUri)))
    (when (some? (get arg :endIndex))
      (.endIndex builder (int (get arg :endIndex))))
    (when (some? (get arg :fileName)) (.fileName builder (get arg :fileName)))
    (when (some? (get arg :mediaId)) (.mediaId builder (get arg :mediaId)))
    (when (some? (get arg :pageNumber))
      (.pageNumber builder (int (get arg :pageNumber))))
    (when (some? (get arg :source)) (.source builder (get arg :source)))
    (when (some? (get arg :startIndex))
      (.startIndex builder (int (get arg :startIndex))))
    (.build builder)))

(defn to-edn
  [^FileCitation arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.customMetadata arg))
                  (assoc :customMetadata
                    (when (.isPresent (.customMetadata arg))
                      (global/keywordize-keys (.get (.customMetadata arg)))))
                (.isPresent (.documentUri arg)) (assoc :documentUri
                                                  (when (.isPresent
                                                          (.documentUri arg))
                                                    (.get (.documentUri arg))))
                (.isPresent (.endIndex arg))
                  (assoc :endIndex
                    (when (.isPresent (.endIndex arg)) (.get (.endIndex arg))))
                (.isPresent (.fileName arg))
                  (assoc :fileName
                    (when (.isPresent (.fileName arg)) (.get (.fileName arg))))
                (.isPresent (.mediaId arg)) (assoc :mediaId
                                              (when (.isPresent (.mediaId arg))
                                                (.get (.mediaId arg))))
                (.isPresent (.pageNumber arg)) (assoc :pageNumber
                                                 (when (.isPresent (.pageNumber
                                                                     arg))
                                                   (.get (.pageNumber arg))))
                (.isPresent (.source arg)) (assoc :source
                                             (when (.isPresent (.source arg))
                                               (.get (.source arg))))
                (.isPresent (.startIndex arg)) (assoc :startIndex
                                                 (when (.isPresent (.startIndex
                                                                     arg))
                                                   (.get (.startIndex arg))))
                (some->> (.type arg)
                         (not= ""))
                  (assoc :type (.type arg)))]
      (global/strict! :gcp.genai.gaos.models.interactions/FileCitation
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "FileCitation\n\n<p>A file citation annotation.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/FileCitation}
   [:customMetadata
    {:optional true,
     :getter-doc "User provided metadata about the retrieved context.",
     :setter-doc "User provided metadata about the retrieved context."}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]
   [:documentUri
    {:optional true,
     :getter-doc "The URI of the file.",
     :setter-doc "The URI of the file."} [:string {:min 1, :gen/max 1}]]
   [:endIndex
    {:optional true,
     :getter-doc "End of the attributed segment, exclusive.",
     :setter-doc "End of the attributed segment, exclusive."} :i32]
   [:fileName
    {:optional true,
     :getter-doc "The name of the file.",
     :setter-doc "The name of the file."} [:string {:min 1, :gen/max 1}]]
   [:mediaId
    {:optional true,
     :getter-doc "Media ID in-case of image citations, if applicable.",
     :setter-doc "Media ID in-case of image citations, if applicable."}
    [:string {:min 1, :gen/max 1}]]
   [:pageNumber
    {:optional true,
     :getter-doc "Page number of the cited document, if applicable.",
     :setter-doc "Page number of the cited document, if applicable."} :i32]
   [:source
    {:optional true,
     :getter-doc "Source attributed for a portion of the text.",
     :setter-doc "Source attributed for a portion of the text."}
    [:string {:min 1, :gen/max 1}]]
   [:startIndex
    {:optional true,
     :getter-doc
       "Start of segment of the response that is attributed to this source.\n\n<p>Index indicates the start of the segment, measured in bytes.",
     :setter-doc
       "Start of segment of the response that is attributed to this source.\n\n<p>Index indicates the start of the segment, measured in bytes."}
    :i32] [:type {:read-only? true} [:= "file_citation"]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.FileCitation"
                          {:gcp.genai.gaos.models.interactions/FileCitation
                             schema})