;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DeleteFileResponse
  {:doc "Response for the delete file method."
   :file-git-sha "9bd8ae3fdb974845710493a1f38d5eeef4f993c5"
   :fqcn "com.google.genai.types.DeleteFileResponse"
   :gcp.dev/certification
     {:base-seed 1798637241083
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637241083 :standard 1798637241084 :stress 1798637241085}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:21.089288403Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.id arg))
                  (assoc :id (when (.isPresent (.id arg)) (.get (.id arg))))
                (.isPresent (.sdkHttpResponse arg))
                  (assoc :sdkHttpResponse
                    (when (.isPresent (.sdkHttpResponse arg))
                      (HttpResponse/to-edn (.get (.sdkHttpResponse arg)))))
                (.isPresent (.type arg)) (assoc :type
                                           (when (.isPresent (.type arg))
                                             (.get (.type arg)))))]
      (global/strict! :gcp.genai.types/DeleteFileResponse res :to-edn)
      res)))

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