;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DeleteFileResponse
  {:doc "Response for the delete file method."
   :file-git-sha "9bd8ae3fdb974845710493a1f38d5eeef4f993c5"
   :fqcn "com.google.genai.types.DeleteFileResponse"
   :gcp.dev/certification
     {:base-seed 1797600159789
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600159789 :standard 1797600159790 :stress 1797600159791}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:22:40.707178297Z"}}
  (:require [gcp.genai.types.HttpResponse :as HttpResponse]
            [gcp.global :as global])
  (:import [com.google.genai.types DeleteFileResponse
            DeleteFileResponse$Builder]))

(declare from-edn to-edn)

(defn ^DeleteFileResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/DeleteFileResponse arg :from-edn)
  (let [builder (DeleteFileResponse/builder)]
    (when (some? (get arg :id)) (.id builder (get arg :id)))
    (when (some? (get arg :sdkHttpResponse))
      (.sdkHttpResponse builder
                        (HttpResponse/from-edn (get arg :sdkHttpResponse))))
    (when (some? (get arg :type)) (.type builder (get arg :type)))
    (.build builder)))

(defn to-edn
  [^DeleteFileResponse arg]
  {:post [(global/strict! :gcp.genai.types/DeleteFileResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.id arg)) (assoc :id
                               (when (.isPresent (.id arg)) (.get (.id arg))))
      (.isPresent (.sdkHttpResponse arg))
        (assoc :sdkHttpResponse
          (when (.isPresent (.sdkHttpResponse arg))
            (HttpResponse/to-edn (.get (.sdkHttpResponse arg)))))
      (.isPresent (.type arg))
        (assoc :type (when (.isPresent (.type arg)) (.get (.type arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Response for the delete file method.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/DeleteFileResponse}
   [:id
    {:optional true,
     :getter-doc "The ID of the deleted file.",
     :setter-doc "Setter for id.\n\n<p>id: The ID of the deleted file."}
    [:string {:min 1, :gen/max 1}]]
   [:sdkHttpResponse
    {:optional true,
     :getter-doc "Used to retain the full HTTP response.",
     :setter-doc
       "Setter for sdkHttpResponse.\n\n<p>sdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]
   [:type
    {:optional true,
     :getter-doc "The object type. Always `file_deleted`.",
     :setter-doc
       "Setter for type.\n\n<p>type: The object type. Always `file_deleted`."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.DeleteFileResponse"
                          {:gcp.genai.types/DeleteFileResponse schema})