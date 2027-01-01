;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Endpoint
  {:doc "An endpoint where you deploy models."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.Endpoint"
   :gcp.dev/certification
     {:base-seed 1798637241624
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637241624 :standard 1798637241625 :stress 1798637241626}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:21.628582631Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Endpoint Endpoint$Builder]))

(declare from-edn to-edn)

(defn ^Endpoint from-edn
  [arg]
  (global/strict! :gcp.genai.types/Endpoint arg :from-edn)
  (let [builder (Endpoint/builder)]
    (when (some? (get arg :deployedModelId))
      (.deployedModelId builder (get arg :deployedModelId)))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^Endpoint arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.deployedModelId arg))
                  (assoc :deployedModelId
                    (when (.isPresent (.deployedModelId arg))
                      (.get (.deployedModelId arg))))
                (.isPresent (.name arg)) (assoc :name
                                           (when (.isPresent (.name arg))
                                             (.get (.name arg)))))]
      (global/strict! :gcp.genai.types/Endpoint res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "An endpoint where you deploy models.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Endpoint}
   [:deployedModelId
    {:optional true,
     :getter-doc "ID of the model that's deployed to the endpoint.",
     :setter-doc
       "Setter for deployedModelId.\n\n<p>deployedModelId: ID of the model that's deployed to the endpoint."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc "Resource name of the endpoint.",
     :setter-doc "Setter for name.\n\n<p>name: Resource name of the endpoint."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.Endpoint"
                          {:gcp.genai.types/Endpoint schema})