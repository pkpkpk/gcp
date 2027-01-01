;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveServerGoAway
  {:doc "Server will not be able to service client soon."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.LiveServerGoAway"
   :gcp.dev/certification
     {:base-seed 1798637243029
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637243029 :standard 1798637243030 :stress 1798637243031}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:23.043506505Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types LiveServerGoAway LiveServerGoAway$Builder]))

(declare from-edn to-edn)

(defn ^LiveServerGoAway from-edn
  [arg]
  (global/strict! :gcp.genai.types/LiveServerGoAway arg :from-edn)
  (let [builder (LiveServerGoAway/builder)]
    (when (some? (get arg :timeLeft)) (.timeLeft builder (get arg :timeLeft)))
    (.build builder)))

(defn to-edn
  [^LiveServerGoAway arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.timeLeft arg)) (assoc :timeLeft
                                               (when (.isPresent (.timeLeft
                                                                   arg))
                                                 (.get (.timeLeft arg)))))]
      (global/strict! :gcp.genai.types/LiveServerGoAway res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Server will not be able to service client soon.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LiveServerGoAway}
   [:timeLeft
    {:optional true,
     :getter-doc
       "The remaining time before the connection will be terminated as ABORTED. The minimal time\nreturned here is specified differently together with the rate limits for a given model.",
     :setter-doc
       "Setter for timeLeft.\n\n<p>timeLeft: The remaining time before the connection will be terminated as ABORTED. The\nminimal time returned here is specified differently together with the rate limits for a given\nmodel."}
    :Duration]])

(global/include-registry! "gcp.genai.types.LiveServerGoAway"
                          {:gcp.genai.types/LiveServerGoAway schema})