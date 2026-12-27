;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.PartMediaResolution
  {:doc "Media resolution for the input media."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.PartMediaResolution"
   :gcp.dev/certification
     {:base-seed 1798405414080
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405414080 :standard 1798405414081 :stress 1798405414082}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:03:36.248828567Z"}}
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
  {:post [(global/strict! :gcp.genai.types/PartMediaResolution % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.level arg)) (assoc :level
                                  (when (.isPresent (.level arg))
                                    (PartMediaResolutionLevel/to-edn
                                      (.get (.level arg)))))
      (.isPresent (.numTokens arg)) (assoc :numTokens
                                      (when (.isPresent (.numTokens arg))
                                        (.get (.numTokens arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Media resolution for the input media.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/PartMediaResolution}
   [:level
    {:optional true,
     :getter-doc "The tokenization quality used for given media.",
     :setter-doc
       "Setter for level.\n\n<p>level: The tokenization quality used for given media."}
    :gcp.genai.types/PartMediaResolutionLevel]
   [:numTokens
    {:optional true,
     :getter-doc
       "Specifies the required sequence length for media tokenization.",
     :setter-doc
       "Setter for numTokens.\n\n<p>numTokens: Specifies the required sequence length for media tokenization."}
    :i32]])

(global/include-registry! "gcp.genai.types.PartMediaResolution"
                          {:gcp.genai.types/PartMediaResolution schema})