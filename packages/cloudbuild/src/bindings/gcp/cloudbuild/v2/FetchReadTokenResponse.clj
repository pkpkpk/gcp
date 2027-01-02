;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.FetchReadTokenResponse
  {:doc
     "Message for responding to get read token.\n\nProtobuf type `google.devtools.cloudbuild.v2.FetchReadTokenResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.FetchReadTokenResponse"
   :gcp.dev/certification
     {:base-seed 1798854188963
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854188963 :standard 1798854188964 :stress 1798854188965}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:08.968674665Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 FetchReadTokenResponse
            FetchReadTokenResponse$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^FetchReadTokenResponse from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/FetchReadTokenResponse arg :from-edn)
  (let [builder (FetchReadTokenResponse/newBuilder)]
    (when (some? (get arg :expirationTime))
      (.setExpirationTime builder
                          (protobuf/Timestamp-from-edn (get arg
                                                            :expirationTime))))
    (when (some? (get arg :token)) (.setToken builder (get arg :token)))
    (.build builder)))

(defn to-edn
  [^FetchReadTokenResponse arg]
  (when arg
    (let [res (cond-> {}
                (.hasExpirationTime arg) (assoc :expirationTime
                                           (protobuf/Timestamp-to-edn
                                             (.getExpirationTime arg)))
                (some->> (.getToken arg)
                         (not= ""))
                  (assoc :token (.getToken arg)))]
      (global/strict! :gcp.cloudbuild.v2/FetchReadTokenResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Message for responding to get read token.\n\nProtobuf type `google.devtools.cloudbuild.v2.FetchReadTokenResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/FetchReadTokenResponse}
   [:expirationTime
    {:optional true,
     :doc
       "Expiration timestamp. Can be empty if unknown or non-expiring.\n\n`.google.protobuf.Timestamp expiration_time = 2;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:token {:optional true, :doc "The token content.\n\n`string token = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.FetchReadTokenResponse"
                          {:gcp.cloudbuild.v2/FetchReadTokenResponse schema})