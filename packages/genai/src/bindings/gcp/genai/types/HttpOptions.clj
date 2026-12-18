;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HttpOptions
  {:doc "HTTP options to be used in each of the requests."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.HttpOptions"
   :gcp.dev/certification
     {:base-seed 1797598481728
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598481728 :standard 1797598481729 :stress 1797598481730}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:42.619088315Z"}}
  (:require [gcp.genai.types.HttpRetryOptions :as HttpRetryOptions]
            [gcp.genai.types.ResourceScope :as ResourceScope]
            [gcp.global :as global])
  (:import [com.google.genai.types HttpOptions HttpOptions$Builder]))

(declare from-edn to-edn)

(defn ^HttpOptions from-edn
  [arg]
  (global/strict! :gcp.genai.types/HttpOptions arg :from-edn)
  (let [builder (HttpOptions/builder)]
    (when (some? (get arg :apiVersion))
      (.apiVersion builder (get arg :apiVersion)))
    (when (some? (get arg :baseUrl)) (.baseUrl builder (get arg :baseUrl)))
    (when (some? (get arg :baseUrlResourceScope))
      (.baseUrlResourceScope builder
                             (ResourceScope/from-edn
                               (get arg :baseUrlResourceScope))))
    (when (seq (get arg :extraBody))
      (.extraBody
        builder
        (into {} (map (fn [[k v]] [(name k) v])) (get arg :extraBody))))
    (when (seq (get arg :headers))
      (.headers builder
                (into {} (map (fn [[k v]] [(name k) v])) (get arg :headers))))
    (when (some? (get arg :retryOptions))
      (.retryOptions builder
                     (HttpRetryOptions/from-edn (get arg :retryOptions))))
    (when (some? (get arg :timeout))
      (.timeout builder (int (get arg :timeout))))
    (.build builder)))

(defn to-edn
  [^HttpOptions arg]
  {:post [(global/strict! :gcp.genai.types/HttpOptions % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.apiVersion arg)) (assoc :apiVersion
                                       (when (.isPresent (.apiVersion arg))
                                         (.get (.apiVersion arg))))
      (.isPresent (.baseUrl arg)) (assoc :baseUrl
                                    (when (.isPresent (.baseUrl arg))
                                      (.get (.baseUrl arg))))
      (.isPresent (.baseUrlResourceScope arg))
        (assoc :baseUrlResourceScope
          (when (.isPresent (.baseUrlResourceScope arg))
            (ResourceScope/to-edn (.get (.baseUrlResourceScope arg)))))
      (.isPresent (.extraBody arg)) (assoc :extraBody
                                      (when (.isPresent (.extraBody arg))
                                        (into {}
                                              (map (fn [[k v]] [(keyword k) v]))
                                              (.get (.extraBody arg)))))
      (.isPresent (.headers arg))
        (assoc :headers
          (when (.isPresent (.headers arg))
            (into {} (map (fn [[k v]] [(keyword k) v])) (.get (.headers arg)))))
      (.isPresent (.retryOptions arg)) (assoc :retryOptions
                                         (when (.isPresent (.retryOptions arg))
                                           (HttpRetryOptions/to-edn
                                             (.get (.retryOptions arg)))))
      (.isPresent (.timeout arg)) (assoc :timeout
                                    (when (.isPresent (.timeout arg))
                                      (.get (.timeout arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "HTTP options to be used in each of the requests.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/HttpOptions}
   [:apiVersion
    {:optional true,
     :getter-doc "Specifies the version of the API to use.",
     :setter-doc
       "Setter for apiVersion.\n\n<p>apiVersion: Specifies the version of the API to use."}
    [:string {:min 1, :gen/max 1}]]
   [:baseUrl
    {:optional true,
     :getter-doc "The base URL for the AI platform service endpoint.",
     :setter-doc
       "Setter for baseUrl.\n\n<p>baseUrl: The base URL for the AI platform service endpoint."}
    [:string {:min 1, :gen/max 1}]]
   [:baseUrlResourceScope
    {:optional true,
     :getter-doc
       "The resource scope used to constructing the resource name when base_url is set",
     :setter-doc
       "Setter for baseUrlResourceScope.\n\n<p>baseUrlResourceScope: The resource scope used to constructing the resource name when\nbase_url is set"}
    :gcp.genai.types/ResourceScope]
   [:extraBody
    {:optional true,
     :getter-doc
       "Extra parameters to add to the request body. The structure must match the backend API's request\nstructure. - Gemini platform backend API docs:\nhttps://cloud.google.com/vertex-ai/docs/reference/rest - GeminiAPI backend API docs:\nhttps://aistudio.google.com/api-reference",
     :setter-doc
       "Setter for extraBody.\n\n<p>extraBody: Extra parameters to add to the request body. The structure must match the\nbackend API's request structure. - Gemini platform backend API docs:\nhttps://cloud.google.com/vertex-ai/docs/reference/rest - GeminiAPI backend API docs:\nhttps://aistudio.google.com/api-reference"}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]
   [:headers
    {:optional true,
     :getter-doc "Additional HTTP headers to be sent with the request.",
     :setter-doc
       "Setter for headers.\n\n<p>headers: Additional HTTP headers to be sent with the request."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:retryOptions
    {:optional true,
     :getter-doc "HTTP retry options for the request.",
     :setter-doc
       "Setter for retryOptions.\n\n<p>retryOptions: HTTP retry options for the request."}
    :gcp.genai.types/HttpRetryOptions]
   [:timeout
    {:optional true,
     :getter-doc "Timeout for the request in milliseconds.",
     :setter-doc
       "Setter for timeout.\n\n<p>timeout: Timeout for the request in milliseconds."}
    :i32]])

(global/include-registry! "gcp.genai.types.HttpOptions"
                          {:gcp.genai.types/HttpOptions schema})