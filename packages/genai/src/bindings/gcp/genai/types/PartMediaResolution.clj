;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.PartMediaResolution
  {:doc "Media resolution for the input media."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.PartMediaResolution"
   :gcp.dev/certification
     {:base-seed 1798842839368
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842839368 :standard 1798842839369 :stress 1798842839370}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:59.373678452Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.genai.types.PartMediaResolutionLevel :as
             PartMediaResolutionLevel]
            [gcp.global :as global])
  (:import [com.google.genai.types PartMediaResolution
            PartMediaResolution$Builder]))

(declare from-edn to-edn)

(defn ^PartMediaResolution from-edn
  [arg]
  (global/strict! :gcp.genai.types/PartMediaResolution arg :from-edn)
  (let [builder (PartMediaResolution/builder)]
    (when (some? (get arg :level))
      (.level builder (PartMediaResolutionLevel/from-edn (get arg :level))))
    (when (some? (get arg :numTokens))
      (.numTokens builder (int (get arg :numTokens))))
    (.build builder)))

(defn to-edn
  [^PartMediaResolution arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.level arg)) (assoc :level
                                            (when (.isPresent (.level arg))
                                              (PartMediaResolutionLevel/to-edn
                                                (.get (.level arg)))))
                (.isPresent (.numTokens arg)) (assoc :numTokens
                                                (when (.isPresent (.numTokens
                                                                    arg))
                                                  (.get (.numTokens arg)))))]
      (global/strict! :gcp.genai.types/PartMediaResolution res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Media resolution for the input media.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/PartMediaResolution}
   [:level
    {:optional true,
     :doc
       "Setter for level.\n\nlevel: The tokenization quality used for given media."}
    :gcp.genai.types/PartMediaResolutionLevel]
   [:numTokens
    {:optional true,
     :doc
       "Setter for numTokens.\n\nnumTokens: Specifies the required sequence length for media tokenization."}
    :i32]])

(global/include-registry! "gcp.genai.types.PartMediaResolution"
                          {:gcp.genai.types/PartMediaResolution schema})