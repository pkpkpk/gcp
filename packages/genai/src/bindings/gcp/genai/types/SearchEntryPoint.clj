;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SearchEntryPoint
  {:doc
     "An entry point for displaying Google Search results. A `SearchEntryPoint` is populated when the\ngrounding source for a model's response is Google Search. It provides information that you can\nuse to display the search results in your application."
   :file-git-sha "cffb8e2fbe4e20be85bf0e65f049a60293133c25"
   :fqcn "com.google.genai.types.SearchEntryPoint"
   :gcp.dev/certification
     {:base-seed 1798637228569
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637228569 :standard 1798637228570 :stress 1798637228571}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:08.585677686Z"}}
  (:refer-clojure :only
                  [assoc byte-array cond-> declare defn get let seq some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types SearchEntryPoint SearchEntryPoint$Builder]))

(declare from-edn to-edn)

(defn ^SearchEntryPoint from-edn
  [arg]
  (global/strict! :gcp.genai.types/SearchEntryPoint arg :from-edn)
  (let [builder (SearchEntryPoint/builder)]
    (when (some? (get arg :renderedContent))
      (.renderedContent builder (get arg :renderedContent)))
    (when (some? (get arg :sdkBlob))
      (.sdkBlob builder (byte-array (get arg :sdkBlob))))
    (.build builder)))

(defn to-edn
  [^SearchEntryPoint arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.renderedContent arg))
                  (assoc :renderedContent
                    (when (.isPresent (.renderedContent arg))
                      (.get (.renderedContent arg))))
                (.isPresent (.sdkBlob arg)) (assoc :sdkBlob
                                              (when (.isPresent (.sdkBlob arg))
                                                (seq (.get (.sdkBlob arg))))))]
      (global/strict! :gcp.genai.types/SearchEntryPoint res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "An entry point for displaying Google Search results. A `SearchEntryPoint` is populated when the\ngrounding source for a model's response is Google Search. It provides information that you can\nuse to display the search results in your application.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SearchEntryPoint}
   [:renderedContent
    {:optional true,
     :getter-doc
       "Optional. An HTML snippet that can be embedded in a web page or an application's webview. This\nsnippet displays a search result, including the title, URL, and a brief description of the\nsearch result.",
     :setter-doc
       "Setter for renderedContent.\n\n<p>renderedContent: Optional. An HTML snippet that can be embedded in a web page or an\napplication's webview. This snippet displays a search result, including the title, URL, and a\nbrief description of the search result."}
    [:string {:min 1, :gen/max 1}]]
   [:sdkBlob
    {:optional true,
     :getter-doc
       "Optional. A base64-encoded JSON object that contains a list of search queries and their\ncorresponding search URLs. This information can be used to build a custom search UI.",
     :setter-doc
       "Setter for sdkBlob.\n\n<p>sdkBlob: Optional. A base64-encoded JSON object that contains a list of search queries and\ntheir corresponding search URLs. This information can be used to build a custom search UI."}
    [:sequential {:min 1, :gen/max 2} :byte]]])

(global/include-registry! "gcp.genai.types.SearchEntryPoint"
                          {:gcp.genai.types/SearchEntryPoint schema})