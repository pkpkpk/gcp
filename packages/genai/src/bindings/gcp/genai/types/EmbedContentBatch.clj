;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EmbedContentBatch
  {:doc "Parameters for the embed_content method."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.EmbedContentBatch"
   :gcp.dev/certification
     {:base-seed 1797534580597
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534580597 :standard 1797534580598 :stress 1797534580599}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:09:42.041832993Z"}}
  (:require [gcp.genai.types.Content :as Content]
            [gcp.genai.types.EmbedContentConfig :as EmbedContentConfig]
            [gcp.global :as global])
  (:import [com.google.genai.types EmbedContentBatch
            EmbedContentBatch$Builder]))

(declare from-edn to-edn)

(defn ^EmbedContentBatch from-edn
  [arg]
  (global/strict! :gcp.genai.types/EmbedContentBatch arg :from-edn)
  (let [builder (EmbedContentBatch/builder)]
    (when (some? (get arg :config))
      (.config builder (EmbedContentConfig/from-edn (get arg :config))))
    (when (seq (get arg :contents))
      (.contents builder (mapv Content/from-edn (get arg :contents))))
    (.build builder)))

(defn to-edn
  [^EmbedContentBatch arg]
  {:post [(global/strict! :gcp.genai.types/EmbedContentBatch % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.config arg)) (assoc :config
                                   (when (.isPresent (.config arg))
                                     (EmbedContentConfig/to-edn (.get (.config
                                                                        arg)))))
      (.isPresent (.contents arg)) (assoc :contents
                                     (when (.isPresent (.contents arg))
                                       (mapv Content/to-edn
                                         (.get (.contents arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Parameters for the embed_content method.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/EmbedContentBatch}
   [:config
    {:optional true,
     :getter-doc "Configuration that contains optional parameters.",
     :setter-doc
       "Setter for config.\n\n<p>config: Configuration that contains optional parameters."}
    :gcp.genai.types/EmbedContentConfig]
   [:contents
    {:optional true,
     :getter-doc
       "The content to embed. Only the `parts.text` fields will be counted.",
     :setter-doc
       "Setter for contents.\n\n<p>contents: The content to embed. Only the `parts.text` fields will be counted."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Content]]])

(global/include-registry! "gcp.genai.types.EmbedContentBatch"
                          {:gcp.genai.types/EmbedContentBatch schema})