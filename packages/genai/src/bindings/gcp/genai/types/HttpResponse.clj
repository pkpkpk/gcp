;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HttpResponse
  {:doc "A wrapper class for the http response."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.HttpResponse"
   :gcp.dev/certification
     {:base-seed 1798405219827
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405219827 :standard 1798405219828 :stress 1798405219829}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:00:22.412255603Z"}}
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