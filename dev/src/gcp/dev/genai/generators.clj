(ns gcp.dev.genai.generators
  (:require
   [clojure.test.check.generators :as gen]
   [gcp.dev.toolchain.fuzz.generators :as fg]))

(fg/register-generator!
 :gcp.genai.types/Tool
 (fn []
   (gen/return {})))

(fg/register-generator!
 :gcp.genai.types/FinishReason
 (fn []
   (gen/return "STOP")))
