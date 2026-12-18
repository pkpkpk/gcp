;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerateVideosOperation
  {:doc "A video generation operation."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GenerateVideosOperation"
   :gcp.dev/certification
     {:base-seed 1797534607085
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534607085 :standard 1797534607086 :stress 1797534607087}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:10:08.089348426Z"}}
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