;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.FileCitation
  {:doc "FileCitation\n\n<p>A file citation annotation."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.FileCitation"
   :gcp.dev/certification
     {:base-seed 1797598446414
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598446414 :standard 1797598446415 :stress 1797598446416}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:07.359259276Z"}}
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
      (.customMetadata
        builder
        (into {} (map (fn [[k v]] [(name k) v])) (get arg :customMetadata))))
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
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/FileCitation
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.customMetadata arg))
        (assoc :customMetadata
          (when (.isPresent (.customMetadata arg))
            (into {}
                  (map (fn [[k v]] [(keyword k) v]))
                  (.get (.customMetadata arg)))))
      (.isPresent (.documentUri arg)) (assoc :documentUri
                                        (when (.isPresent (.documentUri arg))
                                          (.get (.documentUri arg))))
      (.isPresent (.endIndex arg)) (assoc :endIndex
                                     (when (.isPresent (.endIndex arg))
                                       (.get (.endIndex arg))))
      (.isPresent (.fileName arg)) (assoc :fileName
                                     (when (.isPresent (.fileName arg))
                                       (.get (.fileName arg))))
      (.isPresent (.mediaId arg)) (assoc :mediaId
                                    (when (.isPresent (.mediaId arg))
                                      (.get (.mediaId arg))))
      (.isPresent (.pageNumber arg)) (assoc :pageNumber
                                       (when (.isPresent (.pageNumber arg))
                                         (.get (.pageNumber arg))))
      (.isPresent (.source arg))
        (assoc :source (when (.isPresent (.source arg)) (.get (.source arg))))
      (.isPresent (.startIndex arg)) (assoc :startIndex
                                       (when (.isPresent (.startIndex arg))
                                         (.get (.startIndex arg))))
      (some->> (.type arg)
               (not= ""))
        (assoc :type (.type arg)))))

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