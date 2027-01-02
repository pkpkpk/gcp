;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.FetchReadWriteTokenResponse
  {:doc
     "Message for responding to get read/write token.\n\nProtobuf type `google.devtools.cloudbuild.v2.FetchReadWriteTokenResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.FetchReadWriteTokenResponse"
   :gcp.dev/certification
     {:base-seed 1798854188925
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854188925 :standard 1798854188926 :stress 1798854188927}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:08.929918613Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 FetchReadWriteTokenResponse
            FetchReadWriteTokenResponse$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^FetchReadWriteTokenResponse from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/FetchReadWriteTokenResponse arg :from-edn)
  (let [builder (FetchReadWriteTokenResponse/newBuilder)]
    (when (some? (get arg :expirationTime))
      (.setExpirationTime builder
                          (protobuf/Timestamp-from-edn (get arg
                                                            :expirationTime))))
    (when (some? (get arg :token)) (.setToken builder (get arg :token)))
    (.build builder)))

(defn to-edn
  [^FetchReadWriteTokenResponse arg]
  (when arg
    (let [res (cond-> {}
                (.hasExpirationTime arg) (assoc :expirationTime
                                           (protobuf/Timestamp-to-edn
                                             (.getExpirationTime arg)))
                (some->> (.getToken arg)
                         (not= ""))
                  (assoc :token (.getToken arg)))]
      (global/strict! :gcp.cloudbuild.v2/FetchReadWriteTokenResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Message for responding to get read/write token.\n\nProtobuf type `google.devtools.cloudbuild.v2.FetchReadWriteTokenResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/FetchReadWriteTokenResponse}
   [:expirationTime
    {:optional true,
     :doc
       "Expiration timestamp. Can be empty if unknown or non-expiring.\n\n`.google.protobuf.Timestamp expiration_time = 2;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:token {:optional true, :doc "The token content.\n\n`string token = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.FetchReadWriteTokenResponse"
                          {:gcp.cloudbuild.v2/FetchReadWriteTokenResponse
                             schema})