(ns gcp.dev.packages.genai
  "Package definition for gcp.genai."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]))

(def pkg-key :genai)

(def package
  {:name                    'gcp.genai
   :lib                     'com.github.pkpkpk/gcp.genai
   :description             "edn bindings for the google-genai sdk"
   :package-root            (io/file layout/packages-root "genai")
   :state-root              (io/file layout/state-root "genai")
   :type                    :static
   :discovery-url           "https://generativelanguage.googleapis.com/$discovery/rest?version=v1beta"
   :googleapis/mvn-org      "com.google.genai"
   :googleapis/mvn-artifact "google-genai"
   :googleapis/git-repo     "java-genai"
   :api-roots               ["com.google.genai.Client"]
   :include                 ["/src/main/java/com/google/genai"]
   :package-prefixes        #{"com.google.genai"}})

(reg/register! :genai package)
