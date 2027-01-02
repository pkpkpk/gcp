;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AutomaticFunctionCallingConfig
  {:doc "The configuration for automatic function calling."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.AutomaticFunctionCallingConfig"
   :gcp.dev/certification
     {:base-seed 1798842844642
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842844642 :standard 1798842844643 :stress 1798842844644}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:04.646019487Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types AutomaticFunctionCallingConfig
            AutomaticFunctionCallingConfig$Builder]))

(declare from-edn to-edn)

(defn ^AutomaticFunctionCallingConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/AutomaticFunctionCallingConfig arg :from-edn)
  (let [builder (AutomaticFunctionCallingConfig/builder)]
    (when (some? (get arg :disable)) (.disable builder (get arg :disable)))
    (when (some? (get arg :ignoreCallHistory))
      (.ignoreCallHistory builder (get arg :ignoreCallHistory)))
    (when (some? (get arg :maximumRemoteCalls))
      (.maximumRemoteCalls builder (int (get arg :maximumRemoteCalls))))
    (.build builder)))

(defn to-edn
  [^AutomaticFunctionCallingConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.disable arg)) (assoc :disable
                                              (when (.isPresent (.disable arg))
                                                (.get (.disable arg))))
                (.isPresent (.ignoreCallHistory arg))
                  (assoc :ignoreCallHistory
                    (when (.isPresent (.ignoreCallHistory arg))
                      (.get (.ignoreCallHistory arg))))
                (.isPresent (.maximumRemoteCalls arg))
                  (assoc :maximumRemoteCalls
                    (when (.isPresent (.maximumRemoteCalls arg))
                      (.get (.maximumRemoteCalls arg)))))]
      (global/strict! :gcp.genai.types/AutomaticFunctionCallingConfig
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "The configuration for automatic function calling.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/AutomaticFunctionCallingConfig}
   [:disable
    {:optional true,
     :doc
       "Setter for disable.\n\ndisable: Whether to disable automatic function calling. If not set or set to False, will\nenable automatic function calling. If set to True, will disable automatic function calling."}
    :boolean]
   [:ignoreCallHistory
    {:optional true,
     :doc
       "Setter for ignoreCallHistory.\n\nignoreCallHistory: If automatic function calling is enabled, whether to ignore call\nhistory to the response. If not set, SDK will set ignore_call_history to false, and will\nappend the call history to GenerateContentResponse.automatic_function_calling_history."}
    :boolean]
   [:maximumRemoteCalls
    {:optional true,
     :doc
       "Setter for maximumRemoteCalls.\n\nmaximumRemoteCalls: If automatic function calling is enabled, maximum number of remote\ncalls for automatic function calling. This number should be a positive integer. If not set,\nSDK will set maximum number of remote calls to 10."}
    :i32]])

(global/include-registry! "gcp.genai.types.AutomaticFunctionCallingConfig"
                          {:gcp.genai.types/AutomaticFunctionCallingConfig
                             schema})