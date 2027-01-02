;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RegisterFilesResponse
  {:doc "Response for the _register file method."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.RegisterFilesResponse"
   :gcp.dev/certification
     {:base-seed 1798842862273
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842862273 :standard 1798842862274 :stress 1798842862275}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:22.298529347Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.files arg)) (assoc :files
                                            (when (.isPresent (.files arg))
                                              (mapv File/to-edn
                                                (.get (.files arg)))))
                (.isPresent (.sdkHttpResponse arg))
                  (assoc :sdkHttpResponse
                    (when (.isPresent (.sdkHttpResponse arg))
                      (HttpResponse/to-edn (.get (.sdkHttpResponse arg))))))]
      (global/strict! :gcp.genai.types/RegisterFilesResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Response for the _register file method.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RegisterFilesResponse}
   [:files
    {:optional true,
     :doc
       "Setter for files.\n\nfiles: The registered files to be used when calling GenerateContent."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/File]]
   [:sdkHttpResponse
    {:optional true,
     :doc
       "Setter for sdkHttpResponse.\n\nsdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]])

(global/include-registry! "gcp.genai.types.RegisterFilesResponse"
                          {:gcp.genai.types/RegisterFilesResponse schema})