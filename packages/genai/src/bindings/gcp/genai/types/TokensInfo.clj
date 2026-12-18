;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TokensInfo
  {:doc
     "Tokens info with a list of tokens and the corresponding list of token ids."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.TokensInfo"
   :gcp.dev/certification
     {:base-seed 1797534742143
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534742143 :standard 1797534742144 :stress 1797534742145}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:12:23.091798135Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types TokensInfo TokensInfo$Builder]))

(declare from-edn to-edn)

(defn ^TokensInfo from-edn
  [arg]
  (global/strict! :gcp.genai.types/TokensInfo arg :from-edn)
  (let [builder (TokensInfo/builder)]
    (when (some? (get arg :role)) (.role builder (get arg :role)))
    (when (seq (get arg :tokenIds))
      (.tokenIds builder (seq (get arg :tokenIds))))
    (when (seq (get arg :tokens))
      (.tokens builder (mapv byte-array (get arg :tokens))))
    (.build builder)))

(defn to-edn
  [^TokensInfo arg]
  {:post [(global/strict! :gcp.genai.types/TokensInfo % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.role arg))
        (assoc :role (when (.isPresent (.role arg)) (.get (.role arg))))
      (.isPresent (.tokenIds arg)) (assoc :tokenIds
                                     (when (.isPresent (.tokenIds arg))
                                       (seq (.get (.tokenIds arg)))))
      (.isPresent (.tokens arg)) (assoc :tokens
                                   (when (.isPresent (.tokens arg))
                                     (mapv seq (.get (.tokens arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Tokens info with a list of tokens and the corresponding list of token ids.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/TokensInfo}
   [:role
    {:optional true,
     :getter-doc "Optional fields for the role from the corresponding Content.",
     :setter-doc
       "Setter for role.\n\n<p>role: Optional fields for the role from the corresponding Content."}
    [:string {:min 1, :gen/max 1}]]
   [:tokenIds
    {:optional true,
     :getter-doc "A list of token ids from the input.",
     :setter-doc
       "Setter for tokenIds.\n\n<p>tokenIds: A list of token ids from the input."}
    [:sequential {:min 1, :gen/max 2} :i64]]
   [:tokens
    {:optional true,
     :getter-doc "A list of tokens from the input.",
     :setter-doc
       "Setter for tokens.\n\n<p>tokens: A list of tokens from the input."}
    [:sequential {:min 1, :gen/max 2}
     [:sequential {:min 1, :gen/max 2} :byte]]]])

(global/include-registry! "gcp.genai.types.TokensInfo"
                          {:gcp.genai.types/TokensInfo schema})