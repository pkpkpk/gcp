;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HttpResponse
  {:doc "A wrapper class for the http response."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.HttpResponse"
   :gcp.dev/certification
     {:base-seed 1798637219172
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637219172 :standard 1798637219173 :stress 1798637219174}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:59.179041774Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types HttpResponse HttpResponse$Builder]))

(declare from-edn to-edn)

(defn ^HttpResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/HttpResponse arg :from-edn)
  (let [builder (HttpResponse/builder)]
    (when (some? (get arg :body)) (.body builder (get arg :body)))
    (when (seq (get arg :headers))
      (.headers builder (global/stringify-keys (get arg :headers))))
    (.build builder)))

(defn to-edn
  [^HttpResponse arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.body arg)) (assoc :body
                                           (when (.isPresent (.body arg))
                                             (.get (.body arg))))
                (.isPresent (.headers arg)) (assoc :headers
                                              (when (.isPresent (.headers arg))
                                                (global/keywordize-keys
                                                  (.get (.headers arg))))))]
      (global/strict! :gcp.genai.types/HttpResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "A wrapper class for the http response.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/HttpResponse}
   [:body
    {:optional true,
     :getter-doc "The raw HTTP response body, in JSON format.",
     :setter-doc
       "Setter for body.\n\n<p>body: The raw HTTP response body, in JSON format."}
    [:string {:min 1, :gen/max 1}]]
   [:headers
    {:optional true,
     :getter-doc "Used to retain the processed HTTP headers in the response.",
     :setter-doc
       "Setter for headers.\n\n<p>headers: Used to retain the processed HTTP headers in the response."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.genai.types.HttpResponse"
                          {:gcp.genai.types/HttpResponse schema})