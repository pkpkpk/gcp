(ns gcp.genai.tokens.core
  "Core execution helpers for gcp.genai.tokens."
  (:require
   [gcp.genai.types.AuthToken :as AuthToken]
   [gcp.genai.types.CreateAuthTokenConfig :as CreateAuthTokenConfig])
  (:import
   [com.google.genai Client]))

(defn create
  [^Client cli config]
  (let [cfg (when config (CreateAuthTokenConfig/from-edn config))]
    (AuthToken/to-edn (.create (.authTokens cli) cfg))))
