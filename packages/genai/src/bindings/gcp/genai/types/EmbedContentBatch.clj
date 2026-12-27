;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EmbedContentBatch
  {:doc "Parameters for the embed_content method."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.EmbedContentBatch"
   :gcp.dev/certification
     {:base-seed 1798406063614
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406063614 :standard 1798406063615 :stress 1798406063616}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:14:26.417112988Z"}}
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