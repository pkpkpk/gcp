;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingChunkWeb
  {:doc
     "A `Web` chunk is a piece of evidence that comes from a web page. It contains the URI of the web\npage, the title of the page, and the domain of the page. This is used to provide the user with a\nlink to the source of the information."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.GroundingChunkWeb"
   :gcp.dev/certification
     {:base-seed 1797534477695
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534477695 :standard 1797534477696 :stress 1797534477697}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:58.637194917Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types GroundingChunkWeb
            GroundingChunkWeb$Builder]))

(declare from-edn to-edn)

(defn ^GroundingChunkWeb from-edn
  [arg]
  (global/strict! :gcp.genai.types/GroundingChunkWeb arg :from-edn)
  (let [builder (GroundingChunkWeb/builder)]
    (when (some? (get arg :domain)) (.domain builder (get arg :domain)))
    (when (some? (get arg :title)) (.title builder (get arg :title)))
    (when (some? (get arg :uri)) (.uri builder (get arg :uri)))
    (.build builder)))

(defn to-edn
  [^GroundingChunkWeb arg]
  {:post [(global/strict! :gcp.genai.types/GroundingChunkWeb % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.domain arg))
        (assoc :domain (when (.isPresent (.domain arg)) (.get (.domain arg))))
      (.isPresent (.title arg))
        (assoc :title (when (.isPresent (.title arg)) (.get (.title arg))))
      (.isPresent (.uri arg))
        (assoc :uri (when (.isPresent (.uri arg)) (.get (.uri arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "A `Web` chunk is a piece of evidence that comes from a web page. It contains the URI of the web\npage, the title of the page, and the domain of the page. This is used to provide the user with a\nlink to the source of the information.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GroundingChunkWeb}
   [:domain
    {:optional true,
     :getter-doc
       "The domain of the web page that contains the evidence. This can be used to filter out\nlow-quality sources. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for domain.\n\n<p>domain: The domain of the web page that contains the evidence. This can be used to filter\nout low-quality sources. This field is not supported in Gemini API."}
    [:string {:min 1, :gen/max 1}]]
   [:title
    {:optional true,
     :getter-doc "The title of the web page that contains the evidence.",
     :setter-doc
       "Setter for title.\n\n<p>title: The title of the web page that contains the evidence."}
    [:string {:min 1, :gen/max 1}]]
   [:uri
    {:optional true,
     :getter-doc "The URI of the web page that contains the evidence.",
     :setter-doc
       "Setter for uri.\n\n<p>uri: The URI of the web page that contains the evidence."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.GroundingChunkWeb"
                          {:gcp.genai.types/GroundingChunkWeb schema})