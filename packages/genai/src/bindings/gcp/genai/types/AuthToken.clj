;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AuthToken
  {:doc "Config for auth_tokens.create parameters."
   :file-git-sha "5716305543f07985b191b54882156a8385f35ea0"
   :fqcn "com.google.genai.types.AuthToken"
   :gcp.dev/certification
     {:base-seed 1798637241304
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637241304 :standard 1798637241305 :stress 1798637241306}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:21.308635434Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types AuthToken AuthToken$Builder]))

(declare from-edn to-edn)

(defn ^AuthToken from-edn
  [arg]
  (global/strict! :gcp.genai.types/AuthToken arg :from-edn)
  (let [builder (AuthToken/builder)]
    (when (some? (get arg :expireTime))
      (.expireTime builder (get arg :expireTime)))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :newSessionExpireTime))
      (.newSessionExpireTime builder (get arg :newSessionExpireTime)))
    (when (some? (get arg :uses)) (.uses builder (int (get arg :uses))))
    (.build builder)))

(defn to-edn
  [^AuthToken arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.expireTime arg)) (assoc :expireTime
                                                 (when (.isPresent (.expireTime
                                                                     arg))
                                                   (.get (.expireTime arg))))
                (.isPresent (.name arg)) (assoc :name
                                           (when (.isPresent (.name arg))
                                             (.get (.name arg))))
                (.isPresent (.newSessionExpireTime arg))
                  (assoc :newSessionExpireTime
                    (when (.isPresent (.newSessionExpireTime arg))
                      (.get (.newSessionExpireTime arg))))
                (.isPresent (.uses arg)) (assoc :uses
                                           (when (.isPresent (.uses arg))
                                             (.get (.uses arg)))))]
      (global/strict! :gcp.genai.types/AuthToken res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for auth_tokens.create parameters.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/AuthToken}
   [:expireTime
    {:optional true,
     :getter-doc
       "Optional. Input only. Immutable. An optional time after which, when using the resulting token,\nmessages in BidiGenerateContent sessions will be rejected. (Gemini may preemptively close the\nsession after this time.) If not set then this defaults to 30 minutes in the future. If set,\nthis value must be less than 20 hours in the future.",
     :setter-doc
       "Setter for expireTime.\n\n<p>expireTime: Optional. Input only. Immutable. An optional time after which, when using the\nresulting token, messages in BidiGenerateContent sessions will be rejected. (Gemini may\npreemptively close the session after this time.) If not set then this defaults to 30 minutes\nin the future. If set, this value must be less than 20 hours in the future."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc "The name of the auth token.",
     :setter-doc "Setter for name.\n\n<p>name: The name of the auth token."}
    [:string {:min 1, :gen/max 1}]]
   [:newSessionExpireTime
    {:optional true,
     :getter-doc
       "Optional. Input only. Immutable. The time after which new Live API sessions using the token\nresulting from this request will be rejected. If not set this defaults to 60 seconds in the\nfuture. If set, this value must be less than 20 hours in the future.",
     :setter-doc
       "Setter for newSessionExpireTime.\n\n<p>newSessionExpireTime: Optional. Input only. Immutable. The time after which new Live API\nsessions using the token resulting from this request will be rejected. If not set this\ndefaults to 60 seconds in the future. If set, this value must be less than 20 hours in the\nfuture."}
    [:string {:min 1, :gen/max 1}]]
   [:uses
    {:optional true,
     :getter-doc
       "Optional. Input only. Immutable. The number of times the token can be used. If this value is\nzero then no limit is applied. Resuming a Live API session does not count as a use. If\nunspecified, the default is 1.",
     :setter-doc
       "Setter for uses.\n\n<p>uses: Optional. Input only. Immutable. The number of times the token can be used. If this\nvalue is zero then no limit is applied. Resuming a Live API session does not count as a use.\nIf unspecified, the default is 1."}
    :i32]])

(global/include-registry! "gcp.genai.types.AuthToken"
                          {:gcp.genai.types/AuthToken schema})