;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImportFileResponse
  {:doc
     "Response for ImportFile to import a File API file with a file search store."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ImportFileResponse"
   :gcp.dev/certification
     {:base-seed 1797600226668
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600226668 :standard 1797600226669 :stress 1797600226670}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:23:47.652649701Z"}}
  (:require [gcp.genai.types.HttpResponse :as HttpResponse]
            [gcp.global :as global])
  (:import [com.google.genai.types ImportFileResponse
            ImportFileResponse$Builder]))

(declare from-edn to-edn)

(defn ^ImportFileResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/ImportFileResponse arg :from-edn)
  (let [builder (ImportFileResponse/builder)]
    (when (some? (get arg :documentName))
      (.documentName builder (get arg :documentName)))
    (when (some? (get arg :parent)) (.parent builder (get arg :parent)))
    (when (some? (get arg :sdkHttpResponse))
      (.sdkHttpResponse builder
                        (HttpResponse/from-edn (get arg :sdkHttpResponse))))
    (.build builder)))

(defn to-edn
  [^ImportFileResponse arg]
  {:post [(global/strict! :gcp.genai.types/ImportFileResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.documentName arg)) (assoc :documentName
                                         (when (.isPresent (.documentName arg))
                                           (.get (.documentName arg))))
      (.isPresent (.parent arg))
        (assoc :parent (when (.isPresent (.parent arg)) (.get (.parent arg))))
      (.isPresent (.sdkHttpResponse arg))
        (assoc :sdkHttpResponse
          (when (.isPresent (.sdkHttpResponse arg))
            (HttpResponse/to-edn (.get (.sdkHttpResponse arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Response for ImportFile to import a File API file with a file search store.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ImportFileResponse}
   [:documentName
    {:optional true,
     :getter-doc "The identifier for the Document imported.",
     :setter-doc
       "Setter for documentName.\n\n<p>documentName: The identifier for the Document imported."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:optional true,
     :getter-doc "The name of the FileSearchStore containing Documents.",
     :setter-doc
       "Setter for parent.\n\n<p>parent: The name of the FileSearchStore containing Documents."}
    [:string {:min 1, :gen/max 1}]]
   [:sdkHttpResponse
    {:optional true,
     :getter-doc "Used to retain the full HTTP response.",
     :setter-doc
       "Setter for sdkHttpResponse.\n\n<p>sdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]])

(global/include-registry! "gcp.genai.types.ImportFileResponse"
                          {:gcp.genai.types/ImportFileResponse schema})