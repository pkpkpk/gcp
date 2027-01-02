;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UpdateModelConfig
  {:doc "Configuration for updating a tuned model."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.UpdateModelConfig"
   :gcp.dev/certification
     {:base-seed 1798842865163
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842865163 :standard 1798842865164 :stress 1798842865165}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:25.177261087Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types UpdateModelConfig
            UpdateModelConfig$Builder]))

(declare from-edn to-edn)

(defn ^UpdateModelConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/UpdateModelConfig arg :from-edn)
  (let [builder (UpdateModelConfig/builder)]
    (when (some? (get arg :defaultCheckpointId))
      (.defaultCheckpointId builder (get arg :defaultCheckpointId)))
    (when (some? (get arg :description))
      (.description builder (get arg :description)))
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^UpdateModelConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.defaultCheckpointId arg))
                  (assoc :defaultCheckpointId
                    (when (.isPresent (.defaultCheckpointId arg))
                      (.get (.defaultCheckpointId arg))))
                (.isPresent (.description arg)) (assoc :description
                                                  (when (.isPresent
                                                          (.description arg))
                                                    (.get (.description arg))))
                (.isPresent (.displayName arg)) (assoc :displayName
                                                  (when (.isPresent
                                                          (.displayName arg))
                                                    (.get (.displayName arg))))
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg))))))]
      (global/strict! :gcp.genai.types/UpdateModelConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for updating a tuned model.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/UpdateModelConfig}
   [:defaultCheckpointId
    {:optional true,
     :doc "Setter for defaultCheckpointId.\n\ndefaultCheckpointId:"}
    [:string {:min 1, :gen/max 1}]]
   [:description
    {:optional true, :doc "Setter for description.\n\ndescription:"}
    [:string {:min 1, :gen/max 1}]]
   [:displayName
    {:optional true, :doc "Setter for displayName.\n\ndisplayName:"}
    [:string {:min 1, :gen/max 1}]]
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.UpdateModelConfig"
                          {:gcp.genai.types/UpdateModelConfig schema})