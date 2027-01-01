;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CreateAuthTokenConfig
  {:doc "Optional parameters."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CreateAuthTokenConfig"
   :gcp.dev/certification
     {:base-seed 1798637246660
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637246660 :standard 1798637246661 :stress 1798637246662}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:27.037868783Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get instance? int let seq some?
                   when])
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.genai.types.LiveConnectConstraints :as LiveConnectConstraints]
            [gcp.global :as global])
  (:import [com.google.genai.types CreateAuthTokenConfig
            CreateAuthTokenConfig$Builder]))

(declare from-edn to-edn)

(defn ^CreateAuthTokenConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/CreateAuthTokenConfig arg :from-edn)
  (let [builder (CreateAuthTokenConfig/builder)]
    (when (some? (get arg :expireTime))
      (.expireTime builder
                   (if (instance? java.time.Instant (get arg :expireTime))
                     (get arg :expireTime)
                     (.toInstant (get arg :expireTime)))))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :liveConnectConstraints))
      (.liveConnectConstraints builder
                               (LiveConnectConstraints/from-edn
                                 (get arg :liveConnectConstraints))))
    (when (seq (get arg :lockAdditionalFields))
      (.lockAdditionalFields builder (seq (get arg :lockAdditionalFields))))
    (when (some? (get arg :newSessionExpireTime))
      (.newSessionExpireTime builder
                             (if (instance? java.time.Instant
                                            (get arg :newSessionExpireTime))
                               (get arg :newSessionExpireTime)
                               (.toInstant (get arg :newSessionExpireTime)))))
    (when (some? (get arg :uses)) (.uses builder (int (get arg :uses))))
    (.build builder)))

(defn to-edn
  [^CreateAuthTokenConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.expireTime arg)) (assoc :expireTime
                                                 (when (.isPresent (.expireTime
                                                                     arg))
                                                   (.get (.expireTime arg))))
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg)))))
                (.isPresent (.liveConnectConstraints arg))
                  (assoc :liveConnectConstraints
                    (when (.isPresent (.liveConnectConstraints arg))
                      (LiveConnectConstraints/to-edn
                        (.get (.liveConnectConstraints arg)))))
                (.isPresent (.lockAdditionalFields arg))
                  (assoc :lockAdditionalFields
                    (when (.isPresent (.lockAdditionalFields arg))
                      (seq (.get (.lockAdditionalFields arg)))))
                (.isPresent (.newSessionExpireTime arg))
                  (assoc :newSessionExpireTime
                    (when (.isPresent (.newSessionExpireTime arg))
                      (.get (.newSessionExpireTime arg))))
                (.isPresent (.uses arg)) (assoc :uses
                                           (when (.isPresent (.uses arg))
                                             (.get (.uses arg)))))]
      (global/strict! :gcp.genai.types/CreateAuthTokenConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Optional parameters.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CreateAuthTokenConfig}
   [:expireTime
    {:optional true,
     :getter-doc
       "An optional time after which, when using the resulting token, messages in Live API sessions\nwill be rejected. (Gemini may preemptively close the session after this time.)\n\n<p>If not set then this defaults to 30 minutes in the future. If set, this value must be less\nthan 20 hours in the future.",
     :setter-doc
       "Setter for expireTime.\n\n<p>expireTime: An optional time after which, when using the resulting token, messages in Live\nAPI sessions will be rejected. (Gemini may preemptively close the session after this time.)\n\n<p>If not set then this defaults to 30 minutes in the future. If set, this value must be less\nthan 20 hours in the future."}
    :inst]
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:liveConnectConstraints
    {:optional true,
     :getter-doc
       "Configuration specific to Live API connections created using this token.",
     :setter-doc
       "Setter for liveConnectConstraints.\n\n<p>liveConnectConstraints: Configuration specific to Live API connections created using this\ntoken."}
    :gcp.genai.types/LiveConnectConstraints]
   [:lockAdditionalFields
    {:optional true,
     :getter-doc
       "Additional fields to lock in the effective LiveConnectParameters.",
     :setter-doc
       "Setter for lockAdditionalFields.\n\n<p>lockAdditionalFields: Additional fields to lock in the effective LiveConnectParameters."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:newSessionExpireTime
    {:optional true,
     :getter-doc
       "The time after which new Live API sessions using the token resulting from this request will be\nrejected.\n\n<p>If not set this defaults to 60 seconds in the future. If set, this value must be less than\n20 hours in the future.",
     :setter-doc
       "Setter for newSessionExpireTime.\n\n<p>newSessionExpireTime: The time after which new Live API sessions using the token resulting\nfrom this request will be rejected.\n\n<p>If not set this defaults to 60 seconds in the future. If set, this value must be less than\n20 hours in the future."}
    :inst]
   [:uses
    {:optional true,
     :getter-doc
       "The number of times the token can be used. If this value is zero then no limit is applied.\nDefault is 1. Resuming a Live API session does not count as a use.",
     :setter-doc
       "Setter for uses.\n\n<p>uses: The number of times the token can be used. If this value is zero then no limit is\napplied. Default is 1. Resuming a Live API session does not count as a use."}
    :i32]])

(global/include-registry! "gcp.genai.types.CreateAuthTokenConfig"
                          {:gcp.genai.types/CreateAuthTokenConfig schema})