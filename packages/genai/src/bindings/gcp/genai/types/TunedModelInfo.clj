;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TunedModelInfo
  {:doc "A tuned machine learning model."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.TunedModelInfo"
   :gcp.dev/certification
     {:base-seed 1798406383634
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406383634 :standard 1798406383635 :stress 1798406383636}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:19:46.271894892Z"}}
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
  {:post [(global/strict! :gcp.genai.types/TunedModelInfo % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.baseModel arg)) (assoc :baseModel
                                      (when (.isPresent (.baseModel arg))
                                        (.get (.baseModel arg))))
      (.isPresent (.createTime arg)) (assoc :createTime
                                       (when (.isPresent (.createTime arg))
                                         (.get (.createTime arg))))
      (.isPresent (.updateTime arg)) (assoc :updateTime
                                       (when (.isPresent (.updateTime arg))
                                         (.get (.updateTime arg)))))))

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