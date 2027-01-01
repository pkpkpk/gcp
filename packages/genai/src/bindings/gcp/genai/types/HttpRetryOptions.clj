;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HttpRetryOptions
  {:doc "HTTP retry options to be used in each of the requests."
   :file-git-sha "127b85ceb5cf9dcd5038fa44f43a756a3f90d22d"
   :fqcn "com.google.genai.types.HttpRetryOptions"
   :gcp.dev/certification
     {:base-seed 1798637219245
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637219245 :standard 1798637219246 :stress 1798637219247}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:59.251114544Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn double get int let seq some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types HttpRetryOptions HttpRetryOptions$Builder]))

(declare from-edn to-edn)

(defn ^HttpRetryOptions from-edn
  [arg]
  (global/strict! :gcp.genai.types/HttpRetryOptions arg :from-edn)
  (let [builder (HttpRetryOptions/builder)]
    (when (some? (get arg :attempts))
      (.attempts builder (int (get arg :attempts))))
    (when (some? (get arg :expBase))
      (.expBase builder (double (get arg :expBase))))
    (when (seq (get arg :httpStatusCodes))
      (.httpStatusCodes builder (seq (get arg :httpStatusCodes))))
    (when (some? (get arg :initialDelay))
      (.initialDelay builder (double (get arg :initialDelay))))
    (when (some? (get arg :jitter))
      (.jitter builder (double (get arg :jitter))))
    (when (some? (get arg :maxDelay))
      (.maxDelay builder (double (get arg :maxDelay))))
    (.build builder)))

(defn to-edn
  [^HttpRetryOptions arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.attempts arg))
                  (assoc :attempts
                    (when (.isPresent (.attempts arg)) (.get (.attempts arg))))
                (.isPresent (.expBase arg)) (assoc :expBase
                                              (when (.isPresent (.expBase arg))
                                                (.get (.expBase arg))))
                (.isPresent (.httpStatusCodes arg))
                  (assoc :httpStatusCodes
                    (when (.isPresent (.httpStatusCodes arg))
                      (seq (.get (.httpStatusCodes arg)))))
                (.isPresent (.initialDelay arg))
                  (assoc :initialDelay
                    (when (.isPresent (.initialDelay arg))
                      (.get (.initialDelay arg))))
                (.isPresent (.jitter arg)) (assoc :jitter
                                             (when (.isPresent (.jitter arg))
                                               (.get (.jitter arg))))
                (.isPresent (.maxDelay arg)) (assoc :maxDelay
                                               (when (.isPresent (.maxDelay
                                                                   arg))
                                                 (.get (.maxDelay arg)))))]
      (global/strict! :gcp.genai.types/HttpRetryOptions res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "HTTP retry options to be used in each of the requests.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/HttpRetryOptions}
   [:attempts
    {:optional true,
     :getter-doc
       "Maximum number of attempts, including the original request. If 0 or 1, it means no retries. If\nnot specified, default to 5.",
     :setter-doc
       "Setter for attempts.\n\n<p>attempts: Maximum number of attempts, including the original request. If 0 or 1, it means\nno retries. If not specified, default to 5."}
    :i32]
   [:expBase
    {:optional true,
     :getter-doc
       "Multiplier by which the delay increases after each attempt. If not specified, default to 2.0.",
     :setter-doc
       "Setter for expBase.\n\n<p>expBase: Multiplier by which the delay increases after each attempt. If not specified,\ndefault to 2.0."}
    :f64]
   [:httpStatusCodes
    {:optional true,
     :getter-doc
       "List of HTTP status codes that should trigger a retry. If not specified, the default retryable\ncodes are 408, 429, 500, 502, 503, 504, and 529.",
     :setter-doc
       "Setter for httpStatusCodes.\n\n<p>httpStatusCodes: List of HTTP status codes that should trigger a retry. If not specified,\nthe default retryable codes are 408, 429, 500, 502, 503, 504, and 529."}
    [:sequential {:min 1, :gen/max 2} :i32]]
   [:initialDelay
    {:optional true,
     :getter-doc
       "Initial delay before the first retry, in fractions of a second. If not specified, default to\n1.0 second.",
     :setter-doc
       "Setter for initialDelay.\n\n<p>initialDelay: Initial delay before the first retry, in fractions of a second. If not\nspecified, default to 1.0 second."}
    :f64]
   [:jitter
    {:optional true,
     :getter-doc
       "Randomness factor for the delay. If not specified, default to 1.0.",
     :setter-doc
       "Setter for jitter.\n\n<p>jitter: Randomness factor for the delay. If not specified, default to 1.0."}
    :f64]
   [:maxDelay
    {:optional true,
     :getter-doc
       "Maximum delay between retries, in fractions of a second. If not specified, default to 60.0\nseconds.",
     :setter-doc
       "Setter for maxDelay.\n\n<p>maxDelay: Maximum delay between retries, in fractions of a second. If not specified,\ndefault to 60.0 seconds."}
    :f64]])

(global/include-registry! "gcp.genai.types.HttpRetryOptions"
                          {:gcp.genai.types/HttpRetryOptions schema})