;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveSendClientContentParameters
  {:doc "Parameters for sending client content to the live API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.LiveSendClientContentParameters"
   :gcp.dev/certification
     {:base-seed 1798637243391
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637243391 :standard 1798637243392 :stress 1798637243393}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:23.561536821Z"}}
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
     :getter-doc
       "If true, indicates that the server content generation should start with the currently\naccumulated prompt. Otherwise, the server will await additional messages before starting\ngeneration.",
     :setter-doc
       "Setter for turnComplete.\n\n<p>turnComplete: If true, indicates that the server content generation should start with the\ncurrently accumulated prompt. Otherwise, the server will await additional messages before\nstarting generation."}
    :boolean]
   [:turns
    {:optional true,
     :getter-doc "Client content to send to the session.",
     :setter-doc
       "Setter for turns.\n\n<p>turns: Client content to send to the session."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Content]]])

(global/include-registry! "gcp.genai.types.LiveSendClientContentParameters"
                          {:gcp.genai.types/LiveSendClientContentParameters
                             schema})