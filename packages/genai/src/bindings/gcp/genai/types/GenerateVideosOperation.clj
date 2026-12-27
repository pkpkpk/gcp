;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerateVideosOperation
  {:doc "A video generation operation."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GenerateVideosOperation"
   :gcp.dev/certification
     {:base-seed 1798406165241
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406165241 :standard 1798406165242 :stress 1798406165243}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:16:07.588566409Z"}}
  (:require [gcp.genai.types.GenerateVideosResponse :as GenerateVideosResponse]
            [gcp.global :as global])
  (:import [com.google.genai.types GenerateVideosOperation
            GenerateVideosOperation$Builder]))

(declare from-edn to-edn)

(defn ^GenerateVideosOperation from-edn
  [arg]
  (global/strict! :gcp.genai.types/GenerateVideosOperation arg :from-edn)
  (let [builder (GenerateVideosOperation/builder)]
    (when (some? (get arg :done)) (.done builder (get arg :done)))
    (when (seq (get arg :error))
      (.error builder
              (into {} (map (fn [[k v]] [(name k) v])) (get arg :error))))
    (when (seq (get arg :metadata))
      (.metadata builder
                 (into {} (map (fn [[k v]] [(name k) v])) (get arg :metadata))))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :response))
      (.response builder (GenerateVideosResponse/from-edn (get arg :response))))
    (.build builder)))

(defn to-edn
  [^GenerateVideosOperation arg]
  {:post [(global/strict! :gcp.genai.types/GenerateVideosOperation % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.response arg)) (assoc :response
                                     (when (.isPresent (.response arg))
                                       (GenerateVideosResponse/to-edn
                                         (.get (.response arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "A video generation operation.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerateVideosOperation}
   [:response
    {:optional true,
     :getter-doc "The generated videos.",
     :setter-doc "Setter for response.\n\n<p>response: The generated videos."}
    :gcp.genai.types/GenerateVideosResponse]])

(global/include-registry! "gcp.genai.types.GenerateVideosOperation"
                          {:gcp.genai.types/GenerateVideosOperation schema})