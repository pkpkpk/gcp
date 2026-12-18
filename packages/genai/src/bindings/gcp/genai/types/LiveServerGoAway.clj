;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveServerGoAway
  {:doc "Server will not be able to service client soon."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.LiveServerGoAway"
   :gcp.dev/certification
     {:base-seed 1797534707803
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534707803 :standard 1797534707804 :stress 1797534707805}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:11:48.781132389Z"}}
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
  {:post [(global/strict! :gcp.genai.types/LiveServerGoAway % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.timeLeft arg)) (assoc :timeLeft
                                     (when (.isPresent (.timeLeft arg))
                                       (.get (.timeLeft arg)))))))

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