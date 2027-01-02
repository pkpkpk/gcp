;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveServerGoAway
  {:doc "Server will not be able to service client soon."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.LiveServerGoAway"
   :gcp.dev/certification
     {:base-seed 1798842865285
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842865285 :standard 1798842865286 :stress 1798842865287}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:25.299214168Z"}}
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
     :doc
       "Setter for timeLeft.\n\ntimeLeft: The remaining time before the connection will be terminated as ABORTED. The\nminimal time returned here is specified differently together with the rate limits for a given\nmodel."}
    :Duration]])

(global/include-registry! "gcp.genai.types.LiveServerGoAway"
                          {:gcp.genai.types/LiveServerGoAway schema})