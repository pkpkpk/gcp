;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HttpResponse
  {:doc "A wrapper class for the http response."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.HttpResponse"
   :gcp.dev/certification
     {:base-seed 1797598471133
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598471133 :standard 1797598471134 :stress 1797598471135}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:31.984942626Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types HttpResponse HttpResponse$Builder]))

(declare from-edn to-edn)

(defn ^HttpResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/HttpResponse arg :from-edn)
  (let [builder (HttpResponse/builder)]
    (when (some? (get arg :body)) (.body builder (get arg :body)))
    (when (seq (get arg :headers))
      (.headers builder
                (into {} (map (fn [[k v]] [(name k) v])) (get arg :headers))))
    (.build builder)))

(defn to-edn
  [^HttpResponse arg]
  {:post [(global/strict! :gcp.genai.types/HttpResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.body arg))
        (assoc :body (when (.isPresent (.body arg)) (.get (.body arg))))
      (.isPresent (.headers arg)) (assoc :headers
                                    (when (.isPresent (.headers arg))
                                      (into {}
                                            (map (fn [[k v]] [(keyword k) v]))
                                            (.get (.headers arg))))))))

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