;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GoogleMaps
  {:doc "Tool to retrieve knowledge from Google Maps."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.GoogleMaps"
   :gcp.dev/certification
     {:base-seed 1798637223323
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637223323 :standard 1798637223324 :stress 1798637223325}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:03.332083316Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.AuthConfig :as AuthConfig]
            [gcp.genai.types.GoogleMapsGroundingTypes :as
             GoogleMapsGroundingTypes]
            [gcp.global :as global])
  (:import [com.google.genai.types GoogleMaps GoogleMaps$Builder]))

(declare from-edn to-edn)

(defn ^GoogleMaps from-edn
  [arg]
  (global/strict! :gcp.genai.types/GoogleMaps arg :from-edn)
  (let [builder (GoogleMaps/builder)]
    (when (some? (get arg :authConfig))
      (.authConfig builder (AuthConfig/from-edn (get arg :authConfig))))
    (when (some? (get arg :enableWidget))
      (.enableWidget builder (get arg :enableWidget)))
    (when (some? (get arg :groundingTypes))
      (.groundingTypes builder
                       (GoogleMapsGroundingTypes/from-edn
                         (get arg :groundingTypes))))
    (.build builder)))

(defn to-edn
  [^GoogleMaps arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.authConfig arg))
                  (assoc :authConfig
                    (when (.isPresent (.authConfig arg))
                      (AuthConfig/to-edn (.get (.authConfig arg)))))
                (.isPresent (.enableWidget arg))
                  (assoc :enableWidget
                    (when (.isPresent (.enableWidget arg))
                      (.get (.enableWidget arg))))
                (.isPresent (.groundingTypes arg))
                  (assoc :groundingTypes
                    (when (.isPresent (.groundingTypes arg))
                      (GoogleMapsGroundingTypes/to-edn (.get (.groundingTypes
                                                               arg))))))]
      (global/strict! :gcp.genai.types/GoogleMaps res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Tool to retrieve knowledge from Google Maps.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GoogleMaps}
   [:authConfig
    {:optional true,
     :getter-doc
       "The authentication config to access the API. Only API key is supported. This field is not\nsupported in Gemini API.",
     :setter-doc
       "Setter for authConfig.\n\n<p>authConfig: The authentication config to access the API. Only API key is supported. This\nfield is not supported in Gemini API."}
    :gcp.genai.types/AuthConfig]
   [:enableWidget
    {:optional true,
     :getter-doc
       "Optional. Deprecated: The Google Maps contextual widget behavior in Grounding with Google Maps\nis being deprecated; this field is planned for removal and no longer has any effect once\nremoved. If true, include the widget context token in the response.",
     :setter-doc
       "Setter for enableWidget.\n\n<p>enableWidget: Optional. Deprecated: The Google Maps contextual widget behavior in\nGrounding with Google Maps is being deprecated; this field is planned for removal and no\nlonger has any effect once removed. If true, include the widget context token in the\nresponse."}
    :boolean]
   [:groundingTypes
    {:optional true,
     :getter-doc
       "Optional. Specifies the types of Google Maps grounding to enable. Defaults to `places` when\nunset, and to `places` and `routing` for Gemini 4 and later models. When set, only the listed\ntypes are enabled; for example, setting only `places` disables routing. This field is not\nsupported in Gemini API.",
     :setter-doc
       "Setter for groundingTypes.\n\n<p>groundingTypes: Optional. Specifies the types of Google Maps grounding to enable. Defaults\nto `places` when unset, and to `places` and `routing` for Gemini 4 and later models. When\nset, only the listed types are enabled; for example, setting only `places` disables routing.\nThis field is not supported in Gemini API."}
    :gcp.genai.types/GoogleMapsGroundingTypes]])

(global/include-registry! "gcp.genai.types.GoogleMaps"
                          {:gcp.genai.types/GoogleMaps schema})