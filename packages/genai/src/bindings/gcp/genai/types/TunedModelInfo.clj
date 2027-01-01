;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TunedModelInfo
  {:doc "A tuned machine learning model."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.TunedModelInfo"
   :gcp.dev/certification
     {:base-seed 1798637241656
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637241656 :standard 1798637241657 :stress 1798637241658}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:21.661472820Z"}}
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
     :getter-doc "ID of the base model that you want to tune.",
     :setter-doc
       "Setter for baseModel.\n\n<p>baseModel: ID of the base model that you want to tune."}
    [:string {:min 1, :gen/max 1}]]
   [:createTime
    {:optional true,
     :getter-doc "Date and time when the base model was created.",
     :setter-doc
       "Setter for createTime.\n\n<p>createTime: Date and time when the base model was created."}
    :inst]
   [:updateTime
    {:optional true,
     :getter-doc "Date and time when the base model was last updated.",
     :setter-doc
       "Setter for updateTime.\n\n<p>updateTime: Date and time when the base model was last updated."}
    :inst]])

(global/include-registry! "gcp.genai.types.TunedModelInfo"
                          {:gcp.genai.types/TunedModelInfo schema})