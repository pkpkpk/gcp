;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.PartMediaResolution
  {:doc "Media resolution for the input media."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.PartMediaResolution"
   :gcp.dev/certification
     {:base-seed 1797534297513
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534297513 :standard 1797534297514 :stress 1797534297515}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:58.358309714Z"}}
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