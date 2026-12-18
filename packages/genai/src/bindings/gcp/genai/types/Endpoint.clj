;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Endpoint
  {:doc "An endpoint where you deploy models."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.Endpoint"
   :gcp.dev/certification
     {:base-seed 1797600176932
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600176932 :standard 1797600176933 :stress 1797600176934}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:22:57.853617271Z"}}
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
  {:post [(global/strict! :gcp.genai.types/Endpoint % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.deployedModelId arg)) (assoc :deployedModelId
                                            (when (.isPresent (.deployedModelId
                                                                arg))
                                              (.get (.deployedModelId arg))))
      (.isPresent (.name arg))
        (assoc :name (when (.isPresent (.name arg)) (.get (.name arg)))))))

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