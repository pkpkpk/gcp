(ns gcp.genai.operations.core
  "Core execution helpers for gcp.genai.operations."
  (:require
   [gcp.genai.types.GenerateVideosOperation :as GenerateVideosOperation]
   [gcp.genai.types.GetOperationConfig :as GetOperationConfig])
  (:import
   [com.google.genai Client]))

(defn get-operation
  [^Client cli ^com.google.genai.types.Operation op config]
  (let [cfg (when config (GetOperationConfig/from-edn config))]
    (.get (.operations cli) op cfg)))

(defn get-videos-operation
  [^Client cli op config]
  (let [o   (if (map? op) (GenerateVideosOperation/from-edn op) op)
        cfg (when config (GetOperationConfig/from-edn config))]
    (GenerateVideosOperation/to-edn
     (.getVideosOperation (.operations cli) ^com.google.genai.types.GenerateVideosOperation o cfg))))
