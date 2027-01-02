;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HttpOptions
  {:doc "HTTP options to be used in each of the requests."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.HttpOptions"
   :gcp.dev/certification
     {:base-seed 1798842836744
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842836744 :standard 1798842836745 :stress 1798842836746}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:56.762826015Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let seq simple-keyword?
                   some? when])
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
      (.extraBody builder (global/stringify-keys (get arg :extraBody))))
    (when (seq (get arg :headers))
      (.headers builder (global/stringify-keys (get arg :headers))))
    (when (some? (get arg :retryOptions))
      (.retryOptions builder
                     (HttpRetryOptions/from-edn (get arg :retryOptions))))
    (when (some? (get arg :timeout))
      (.timeout builder (int (get arg :timeout))))
    (.build builder)))

(defn to-edn
  [^HttpOptions arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.apiVersion arg)) (assoc :apiVersion
                                                 (when (.isPresent (.apiVersion
                                                                     arg))
                                                   (.get (.apiVersion arg))))
                (.isPresent (.baseUrl arg)) (assoc :baseUrl
                                              (when (.isPresent (.baseUrl arg))
                                                (.get (.baseUrl arg))))
                (.isPresent (.baseUrlResourceScope arg))
                  (assoc :baseUrlResourceScope
                    (when (.isPresent (.baseUrlResourceScope arg))
                      (ResourceScope/to-edn (.get (.baseUrlResourceScope
                                                    arg)))))
                (.isPresent (.extraBody arg))
                  (assoc :extraBody
                    (when (.isPresent (.extraBody arg))
                      (global/keywordize-keys (.get (.extraBody arg)))))
                (.isPresent (.headers arg)) (assoc :headers
                                              (when (.isPresent (.headers arg))
                                                (global/keywordize-keys
                                                  (.get (.headers arg)))))
                (.isPresent (.retryOptions arg))
                  (assoc :retryOptions
                    (when (.isPresent (.retryOptions arg))
                      (HttpRetryOptions/to-edn (.get (.retryOptions arg)))))
                (.isPresent (.timeout arg)) (assoc :timeout
                                              (when (.isPresent (.timeout arg))
                                                (.get (.timeout arg)))))]
      (global/strict! :gcp.genai.types/HttpOptions res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "HTTP options to be used in each of the requests.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/HttpOptions}
   [:apiVersion
    {:optional true,
     :doc
       "Setter for apiVersion.\n\napiVersion: Specifies the version of the API to use."}
    [:string {:min 1, :gen/max 1}]]
   [:baseUrl
    {:optional true,
     :doc
       "Setter for baseUrl.\n\nbaseUrl: The base URL for the AI platform service endpoint."}
    [:string {:min 1, :gen/max 1}]]
   [:baseUrlResourceScope
    {:optional true,
     :doc
       "Setter for baseUrlResourceScope.\n\nbaseUrlResourceScope: The resource scope used to constructing the resource name when\nbase_url is set"}
    :gcp.genai.types/ResourceScope]
   [:extraBody
    {:optional true,
     :doc
       "Setter for extraBody.\n\nextraBody: Extra parameters to add to the request body. The structure must match the\nbackend API's request structure. - Gemini platform backend API docs:\nhttps://cloud.google.com/vertex-ai/docs/reference/rest - GeminiAPI backend API docs:\nhttps://aistudio.google.com/api-reference"}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]
   [:headers
    {:optional true,
     :doc
       "Setter for headers.\n\nheaders: Additional HTTP headers to be sent with the request."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:retryOptions
    {:optional true,
     :doc
       "Setter for retryOptions.\n\nretryOptions: HTTP retry options for the request."}
    :gcp.genai.types/HttpRetryOptions]
   [:timeout
    {:optional true,
     :doc
       "Setter for timeout.\n\ntimeout: Timeout for the request in milliseconds."}
    :i32]])

(global/include-registry! "gcp.genai.types.HttpOptions"
                          {:gcp.genai.types/HttpOptions schema})