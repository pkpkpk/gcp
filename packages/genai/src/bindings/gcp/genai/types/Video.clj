;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Video
  {:doc "A generated video."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.Video"
   :gcp.dev/certification
     {:base-seed 1798406154457
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406154457 :standard 1798406154458 :stress 1798406154459}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:15:56.952127479Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Video Video$Builder]))

(declare from-edn to-edn)

(defn ^Video from-edn
  [arg]
  (global/strict! :gcp.genai.types/Video arg :from-edn)
  (let [builder (Video/builder)]
    (when (some? (get arg :mimeType)) (.mimeType builder (get arg :mimeType)))
    (when (some? (get arg :uri)) (.uri builder (get arg :uri)))
    (when (some? (get arg :videoBytes))
      (.videoBytes builder (byte-array (get arg :videoBytes))))
    (.build builder)))

(defn to-edn
  [^Video arg]
  {:post [(global/strict! :gcp.genai.types/Video % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.mimeType arg)) (assoc :mimeType
                                     (when (.isPresent (.mimeType arg))
                                       (.get (.mimeType arg))))
      (.isPresent (.uri arg))
        (assoc :uri (when (.isPresent (.uri arg)) (.get (.uri arg))))
      (.isPresent (.videoBytes arg)) (assoc :videoBytes
                                       (when (.isPresent (.videoBytes arg))
                                         (seq (.get (.videoBytes arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "A generated video.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Video}
   [:mimeType
    {:optional true,
     :getter-doc "Video encoding, for example ``video/mp4``.",
     :setter-doc
       "Setter for mimeType.\n\n<p>mimeType: Video encoding, for example ``video/mp4``."}
    [:string {:min 1, :gen/max 1}]]
   [:uri
    {:optional true,
     :getter-doc "Path to another storage.",
     :setter-doc "Setter for uri.\n\n<p>uri: Path to another storage."}
    [:string {:min 1, :gen/max 1}]]
   [:videoBytes
    {:optional true,
     :getter-doc "Video bytes.",
     :setter-doc "Setter for videoBytes.\n\n<p>videoBytes: Video bytes."}
    [:sequential {:min 1, :gen/max 2} :byte]]])

(global/include-registry! "gcp.genai.types.Video"
                          {:gcp.genai.types/Video schema})