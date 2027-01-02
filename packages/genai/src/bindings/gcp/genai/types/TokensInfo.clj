;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TokensInfo
  {:doc
     "Tokens info with a list of tokens and the corresponding list of token ids."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.TokensInfo"
   :gcp.dev/certification
     {:base-seed 1798842868340
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842868340 :standard 1798842868341 :stress 1798842868342}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:28.362221715Z"}}
  (:refer-clojure :only
                  [assoc byte-array cond-> declare defn get let mapv seq some?
                   when])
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
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.role arg))
                (assoc :role (when (.isPresent (.role arg)) (.get (.role arg))))
              (.isPresent (.tokenIds arg)) (assoc :tokenIds
                                             (when (.isPresent (.tokenIds arg))
                                               (seq (.get (.tokenIds arg)))))
              (.isPresent (.tokens arg)) (assoc :tokens
                                           (when (.isPresent (.tokens arg))
                                             (mapv seq (.get (.tokens arg))))))]
      (global/strict! :gcp.genai.types/TokensInfo res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Tokens info with a list of tokens and the corresponding list of token ids.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/TokensInfo}
   [:role
    {:optional true,
     :doc
       "Setter for role.\n\nrole: Optional fields for the role from the corresponding Content."}
    [:string {:min 1, :gen/max 1}]]
   [:tokenIds
    {:optional true,
     :doc
       "Setter for tokenIds.\n\ntokenIds: A list of token ids from the input."}
    [:sequential {:min 1, :gen/max 2} :i64]]
   [:tokens
    {:optional true,
     :doc "Setter for tokens.\n\ntokens: A list of tokens from the input."}
    [:sequential {:min 1, :gen/max 2}
     [:sequential {:min 1, :gen/max 2} :byte]]]])

(global/include-registry! "gcp.genai.types.TokensInfo"
                          {:gcp.genai.types/TokensInfo schema})