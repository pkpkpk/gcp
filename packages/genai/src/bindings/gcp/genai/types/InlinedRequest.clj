;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.InlinedRequest
  {:doc "Config for inlined request."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.InlinedRequest"
   :gcp.dev/certification
     {:base-seed 1798637227121
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637227121 :standard 1798637227122 :stress 1798637227123}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:07.798732218Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv seq simple-keyword?
                   some? when])
  (:require [gcp.genai.types.Content :as Content]
            [gcp.genai.types.GenerateContentConfig :as GenerateContentConfig]
            [gcp.global :as global])
  (:import [com.google.genai.types InlinedRequest InlinedRequest$Builder]))

(declare from-edn to-edn)

(defn ^InlinedRequest from-edn
  [arg]
  (global/strict! :gcp.genai.types/InlinedRequest arg :from-edn)
  (let [builder (InlinedRequest/builder)]
    (when (some? (get arg :config))
      (.config builder (GenerateContentConfig/from-edn (get arg :config))))
    (when (seq (get arg :contents))
      (.contents builder (mapv Content/from-edn (get arg :contents))))
    (when (seq (get arg :metadata))
      (.metadata builder (global/stringify-keys (get arg :metadata))))
    (when (some? (get arg :model)) (.model builder (get arg :model)))
    (.build builder)))

(defn to-edn
  [^InlinedRequest arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.config arg)) (assoc :config
                                             (when (.isPresent (.config arg))
                                               (GenerateContentConfig/to-edn
                                                 (.get (.config arg)))))
                (.isPresent (.contents arg))
                  (assoc :contents
                    (when (.isPresent (.contents arg))
                      (mapv Content/to-edn (.get (.contents arg)))))
                (.isPresent (.metadata arg))
                  (assoc :metadata
                    (when (.isPresent (.metadata arg))
                      (global/keywordize-keys (.get (.metadata arg)))))
                (.isPresent (.model arg)) (assoc :model
                                            (when (.isPresent (.model arg))
                                              (.get (.model arg)))))]
      (global/strict! :gcp.genai.types/InlinedRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for inlined request.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/InlinedRequest}
   [:config
    {:optional true,
     :getter-doc "Configuration that contains optional model parameters.",
     :setter-doc
       "Setter for config.\n\n<p>config: Configuration that contains optional model parameters."}
    :gcp.genai.types/GenerateContentConfig]
   [:contents
    {:optional true,
     :getter-doc "Content of the request.",
     :setter-doc "Setter for contents.\n\n<p>contents: Content of the request."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Content]]
   [:metadata
    {:optional true,
     :getter-doc "The metadata to be associated with the request.",
     :setter-doc
       "Setter for metadata.\n\n<p>metadata: The metadata to be associated with the request."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:model
    {:optional true,
     :getter-doc
       "ID of the model to use. For a list of models, see `Google models\n&lt;https://cloud.google.com/vertex-ai/generative-ai/docs/learn/models&gt;`_.",
     :setter-doc
       "Setter for model.\n\n<p>model: ID of the model to use. For a list of models, see `Google models\n&lt;https://cloud.google.com/vertex-ai/generative-ai/docs/learn/models&gt;`_."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.InlinedRequest"
                          {:gcp.genai.types/InlinedRequest schema})