;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImportFileResponse
  {:doc
     "Response for ImportFile to import a File API file with a file search store."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ImportFileResponse"
   :gcp.dev/certification
     {:base-seed 1798637243076
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637243076 :standard 1798637243077 :stress 1798637243078}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:23.082869079Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.documentName arg))
                  (assoc :documentName
                    (when (.isPresent (.documentName arg))
                      (.get (.documentName arg))))
                (.isPresent (.parent arg)) (assoc :parent
                                             (when (.isPresent (.parent arg))
                                               (.get (.parent arg))))
                (.isPresent (.sdkHttpResponse arg))
                  (assoc :sdkHttpResponse
                    (when (.isPresent (.sdkHttpResponse arg))
                      (HttpResponse/to-edn (.get (.sdkHttpResponse arg))))))]
      (global/strict! :gcp.genai.types/ImportFileResponse res :to-edn)
      res)))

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