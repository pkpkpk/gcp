;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Endpoint
  {:doc "An endpoint where you deploy models."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.Endpoint"
   :gcp.dev/certification
     {:base-seed 1798842863547
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842863547 :standard 1798842863548 :stress 1798842863549}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:23.552032304Z"}}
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
     :doc
       "Setter for deployedModelId.\n\ndeployedModelId: ID of the model that's deployed to the endpoint."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc "Setter for name.\n\nname: Resource name of the endpoint."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.Endpoint"
                          {:gcp.genai.types/Endpoint schema})