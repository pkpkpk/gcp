;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveSendClientContentParameters
  {:doc "Parameters for sending client content to the live API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.LiveSendClientContentParameters"
   :gcp.dev/certification
     {:base-seed 1798842865746
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842865746 :standard 1798842865747 :stress 1798842865748}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:25.920185500Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.genai.types.Content :as Content]
            [gcp.global :as global])
  (:import [com.google.genai.types LiveSendClientContentParameters
            LiveSendClientContentParameters$Builder]))

(declare from-edn to-edn)

(defn ^LiveSendClientContentParameters from-edn
  [arg]
  (global/strict! :gcp.genai.types/LiveSendClientContentParameters
                  arg
                  :from-edn)
  (let [builder (LiveSendClientContentParameters/builder)]
    (when (some? (get arg :turnComplete))
      (.turnComplete builder (get arg :turnComplete)))
    (when (seq (get arg :turns))
      (.turns builder (mapv Content/from-edn (get arg :turns))))
    (.build builder)))

(defn to-edn
  [^LiveSendClientContentParameters arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.turnComplete arg))
                  (assoc :turnComplete
                    (when (.isPresent (.turnComplete arg))
                      (.get (.turnComplete arg))))
                (.isPresent (.turns arg)) (assoc :turns
                                            (when (.isPresent (.turns arg))
                                              (mapv Content/to-edn
                                                (.get (.turns arg))))))]
      (global/strict! :gcp.genai.types/LiveSendClientContentParameters
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Parameters for sending client content to the live API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LiveSendClientContentParameters}
   [:turnComplete
    {:optional true,
     :doc
       "Setter for turnComplete.\n\nturnComplete: If true, indicates that the server content generation should start with the\ncurrently accumulated prompt. Otherwise, the server will await additional messages before\nstarting generation."}
    :boolean]
   [:turns
    {:optional true,
     :doc "Setter for turns.\n\nturns: Client content to send to the session."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Content]]])

(global/include-registry! "gcp.genai.types.LiveSendClientContentParameters"
                          {:gcp.genai.types/LiveSendClientContentParameters
                             schema})