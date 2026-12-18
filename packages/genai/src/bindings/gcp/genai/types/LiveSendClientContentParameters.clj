;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveSendClientContentParameters
  {:doc "Parameters for sending client content to the live API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.LiveSendClientContentParameters"
   :gcp.dev/certification
     {:base-seed 1797600238477
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600238477 :standard 1797600238478 :stress 1797600238479}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:24:00.032995816Z"}}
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
  {:post [(global/strict! :gcp.genai.types/LiveSendClientContentParameters
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.turnComplete arg)) (assoc :turnComplete
                                         (when (.isPresent (.turnComplete arg))
                                           (.get (.turnComplete arg))))
      (.isPresent (.turns arg)) (assoc :turns
                                  (when (.isPresent (.turns arg))
                                    (mapv Content/to-edn
                                      (.get (.turns arg))))))))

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