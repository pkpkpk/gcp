;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.Secrets
  {:doc
     "Secrets and secret environment variables.\n\nProtobuf type `google.devtools.cloudbuild.v1.Secrets`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.Secrets"
   :gcp.dev/certification
     {:base-seed 1798854185473
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854185473 :standard 1798854185474 :stress 1798854185475}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:05.498139082Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.cloudbuild.v1.InlineSecret :as InlineSecret]
            [gcp.cloudbuild.v1.SecretManagerSecret :as SecretManagerSecret]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 Secrets Secrets$Builder]))

(declare from-edn to-edn)

(defn ^Secrets from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/Secrets arg :from-edn)
  (let [builder (Secrets/newBuilder)]
    (when (seq (get arg :inline))
      (.addAllInline builder (mapv InlineSecret/from-edn (get arg :inline))))
    (when (seq (get arg :secretManager))
      (.addAllSecretManager builder
                            (mapv SecretManagerSecret/from-edn
                              (get arg :secretManager))))
    (.build builder)))

(defn to-edn
  [^Secrets arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getInlineList arg)) (assoc :inline
                                             (mapv InlineSecret/to-edn
                                               (.getInlineList arg)))
                (seq (.getSecretManagerList arg))
                  (assoc :secretManager
                    (mapv SecretManagerSecret/to-edn
                      (.getSecretManagerList arg))))]
      (global/strict! :gcp.cloudbuild.v1/Secrets res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Secrets and secret environment variables.\n\nProtobuf type `google.devtools.cloudbuild.v1.Secrets`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/Secrets}
   [:inline
    {:optional true,
     :doc
       "Secrets encrypted with KMS key and the associated secret environment\nvariable.\n\n`repeated .google.devtools.cloudbuild.v1.InlineSecret inline = 2;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.cloudbuild.v1/InlineSecret]]
   [:secretManager
    {:optional true,
     :doc
       "Secrets in Secret Manager and associated secret environment variable.\n\n`repeated .google.devtools.cloudbuild.v1.SecretManagerSecret secret_manager = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.cloudbuild.v1/SecretManagerSecret]]])

(global/include-registry! "gcp.cloudbuild.v1.Secrets"
                          {:gcp.cloudbuild.v1/Secrets schema})