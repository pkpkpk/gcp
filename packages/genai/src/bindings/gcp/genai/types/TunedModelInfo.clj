;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TunedModelInfo
  {:doc "A tuned machine learning model."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.TunedModelInfo"
   :gcp.dev/certification
     {:base-seed 1798842863586
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842863586 :standard 1798842863587 :stress 1798842863588}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:23.592215923Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get instance? let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types TunedModelInfo TunedModelInfo$Builder]))

(declare from-edn to-edn)

(defn ^TunedModelInfo from-edn
  [arg]
  (global/strict! :gcp.genai.types/TunedModelInfo arg :from-edn)
  (let [builder (TunedModelInfo/builder)]
    (when (some? (get arg :baseModel))
      (.baseModel builder (get arg :baseModel)))
    (when (some? (get arg :createTime))
      (.createTime builder
                   (if (instance? java.time.Instant (get arg :createTime))
                     (get arg :createTime)
                     (.toInstant (get arg :createTime)))))
    (when (some? (get arg :updateTime))
      (.updateTime builder
                   (if (instance? java.time.Instant (get arg :updateTime))
                     (get arg :updateTime)
                     (.toInstant (get arg :updateTime)))))
    (.build builder)))

(defn to-edn
  [^TunedModelInfo arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.baseModel arg)) (assoc :baseModel
                                                (when (.isPresent (.baseModel
                                                                    arg))
                                                  (.get (.baseModel arg))))
                (.isPresent (.createTime arg)) (assoc :createTime
                                                 (when (.isPresent (.createTime
                                                                     arg))
                                                   (.get (.createTime arg))))
                (.isPresent (.updateTime arg)) (assoc :updateTime
                                                 (when (.isPresent (.updateTime
                                                                     arg))
                                                   (.get (.updateTime arg)))))]
      (global/strict! :gcp.genai.types/TunedModelInfo res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "A tuned machine learning model.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/TunedModelInfo}
   [:baseModel
    {:optional true,
     :doc
       "Setter for baseModel.\n\nbaseModel: ID of the base model that you want to tune."}
    [:string {:min 1, :gen/max 1}]]
   [:createTime
    {:optional true,
     :doc
       "Setter for createTime.\n\ncreateTime: Date and time when the base model was created."}
    :inst]
   [:updateTime
    {:optional true,
     :doc
       "Setter for updateTime.\n\nupdateTime: Date and time when the base model was last updated."}
    :inst]])

(global/include-registry! "gcp.genai.types.TunedModelInfo"
                          {:gcp.genai.types/TunedModelInfo schema})