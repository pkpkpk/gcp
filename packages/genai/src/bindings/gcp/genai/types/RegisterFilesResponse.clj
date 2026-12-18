;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RegisterFilesResponse
  {:doc "Response for the _register file method."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.RegisterFilesResponse"
   :gcp.dev/certification
     {:base-seed 1797534642255
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534642255 :standard 1797534642256 :stress 1797534642257}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:10:43.199280446Z"}}
  (:require [gcp.genai.types.File :as File]
            [gcp.genai.types.HttpResponse :as HttpResponse]
            [gcp.global :as global])
  (:import [com.google.genai.types RegisterFilesResponse
            RegisterFilesResponse$Builder]))

(declare from-edn to-edn)

(defn ^RegisterFilesResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/RegisterFilesResponse arg :from-edn)
  (let [builder (RegisterFilesResponse/builder)]
    (when (seq (get arg :files))
      (.files builder (mapv File/from-edn (get arg :files))))
    (when (some? (get arg :sdkHttpResponse))
      (.sdkHttpResponse builder
                        (HttpResponse/from-edn (get arg :sdkHttpResponse))))
    (.build builder)))

(defn to-edn
  [^RegisterFilesResponse arg]
  {:post [(global/strict! :gcp.genai.types/RegisterFilesResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.files arg)) (assoc :files
                                  (when (.isPresent (.files arg))
                                    (mapv File/to-edn (.get (.files arg)))))
      (.isPresent (.sdkHttpResponse arg))
        (assoc :sdkHttpResponse
          (when (.isPresent (.sdkHttpResponse arg))
            (HttpResponse/to-edn (.get (.sdkHttpResponse arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Response for the _register file method.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RegisterFilesResponse}
   [:files
    {:optional true,
     :getter-doc
       "The registered files to be used when calling GenerateContent.",
     :setter-doc
       "Setter for files.\n\n<p>files: The registered files to be used when calling GenerateContent."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/File]]
   [:sdkHttpResponse
    {:optional true,
     :getter-doc "Used to retain the full HTTP response.",
     :setter-doc
       "Setter for sdkHttpResponse.\n\n<p>sdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]])

(global/include-registry! "gcp.genai.types.RegisterFilesResponse"
                          {:gcp.genai.types/RegisterFilesResponse schema})