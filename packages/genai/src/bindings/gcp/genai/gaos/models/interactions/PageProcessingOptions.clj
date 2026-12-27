;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.PageProcessingOptions
  {:doc
     "PageProcessingOptions\n\n<p>Processing options for paginated documents, such as PDFs, Office\ndocuments, and presentations."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.PageProcessingOptions"
   :gcp.dev/certification
     {:base-seed 1798406202400
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406202400 :standard 1798406202401 :stress 1798406202402}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:16:45.067283617Z"}}
  (:require
    [gcp.genai.gaos.models.interactions.PageProcessingOptionsContentLayer :as
     PageProcessingOptionsContentLayer]
    [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions PageProcessingOptions
            PageProcessingOptions$Builder]))

(declare from-edn to-edn)

(defn ^PageProcessingOptions from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/PageProcessingOptions
                  arg
                  :from-edn)
  (let [builder (PageProcessingOptions/builder)]
    (when (seq (get arg :contentLayers))
      (.contentLayers builder
                      (mapv PageProcessingOptionsContentLayer/from-edn
                        (get arg :contentLayers))))
    (when (some? (get arg :endPage))
      (.endPage builder (int (get arg :endPage))))
    (when (some? (get arg :startPage))
      (.startPage builder (int (get arg :startPage))))
    (.build builder)))

(defn to-edn
  [^PageProcessingOptions arg]
  {:post [(global/strict!
            :gcp.genai.gaos.models.interactions/PageProcessingOptions
            %
            :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.contentLayers arg))
        (assoc :contentLayers
          (when (.isPresent (.contentLayers arg))
            (mapv PageProcessingOptionsContentLayer/to-edn
              (.get (.contentLayers arg)))))
      (.isPresent (.endPage arg)) (assoc :endPage
                                    (when (.isPresent (.endPage arg))
                                      (.get (.endPage arg))))
      (.isPresent (.startPage arg)) (assoc :startPage
                                      (when (.isPresent (.startPage arg))
                                        (.get (.startPage arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "PageProcessingOptions\n\n<p>Processing options for paginated documents, such as PDFs, Office\ndocuments, and presentations.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/PageProcessingOptions}
   [:contentLayers
    {:optional true,
     :getter-doc
       "Optional. Content layers to extract from a paginated document.",
     :setter-doc
       "Optional. Content layers to extract from a paginated document."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.gaos.models.interactions/PageProcessingOptionsContentLayer]]
   [:endPage
    {:optional true,
     :getter-doc
       "Optional. 1-indexed end page, inclusive. Must be &gt;= `start_page` if\n`start_page` is set.",
     :setter-doc
       "Optional. 1-indexed end page, inclusive. Must be &gt;= `start_page` if\n`start_page` is set."}
    :i32]
   [:startPage
    {:optional true,
     :getter-doc "Optional. 1-indexed start page, inclusive.",
     :setter-doc "Optional. 1-indexed start page, inclusive."} :i32]])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.PageProcessingOptions"
  {:gcp.genai.gaos.models.interactions/PageProcessingOptions schema})