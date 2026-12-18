;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SearchEntryPoint
  {:doc
     "An entry point for displaying Google Search results. A `SearchEntryPoint` is populated when the\ngrounding source for a model's response is Google Search. It provides information that you can\nuse to display the search results in your application."
   :file-git-sha "cffb8e2fbe4e20be85bf0e65f049a60293133c25"
   :fqcn "com.google.genai.types.SearchEntryPoint"
   :gcp.dev/certification
     {:base-seed 1797534487178
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534487178 :standard 1797534487179 :stress 1797534487180}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:08:08.142600990Z"}}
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
  {:post [(global/strict! :gcp.genai.types/SearchEntryPoint % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.renderedContent arg)) (assoc :renderedContent
                                            (when (.isPresent (.renderedContent
                                                                arg))
                                              (.get (.renderedContent arg))))
      (.isPresent (.sdkBlob arg)) (assoc :sdkBlob
                                    (when (.isPresent (.sdkBlob arg))
                                      (seq (.get (.sdkBlob arg))))))))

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