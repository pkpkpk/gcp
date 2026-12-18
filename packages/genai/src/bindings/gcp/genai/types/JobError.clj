;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.JobError
  {:doc "Job error."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.JobError"
   :gcp.dev/certification
     {:base-seed 1797534516304
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534516304 :standard 1797534516305 :stress 1797534516306}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:08:37.212101421Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types JobError JobError$Builder]))

(declare from-edn to-edn)

(defn ^JobError from-edn
  [arg]
  (global/strict! :gcp.genai.types/JobError arg :from-edn)
  (let [builder (JobError/builder)]
    (when (some? (get arg :code)) (.code builder (int (get arg :code))))
    (when (seq (get arg :details)) (.details builder (seq (get arg :details))))
    (when (some? (get arg :message)) (.message builder (get arg :message)))
    (.build builder)))

(defn to-edn
  [^JobError arg]
  {:post [(global/strict! :gcp.genai.types/JobError % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.code arg))
        (assoc :code (when (.isPresent (.code arg)) (.get (.code arg))))
      (.isPresent (.details arg)) (assoc :details
                                    (when (.isPresent (.details arg))
                                      (seq (.get (.details arg)))))
      (.isPresent (.message arg)) (assoc :message
                                    (when (.isPresent (.message arg))
                                      (.get (.message arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Job error.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/JobError}
   [:code
    {:optional true,
     :getter-doc "The status code.",
     :setter-doc "Setter for code.\n\n<p>code: The status code."} :i32]
   [:details
    {:optional true,
     :getter-doc
       "A list of messages that carry the error details. There is a common set of message types for\nAPIs to use.",
     :setter-doc
       "Setter for details.\n\n<p>details: A list of messages that carry the error details. There is a common set of message\ntypes for APIs to use."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:message
    {:optional true,
     :getter-doc
       "A developer-facing error message, which should be in English. Any user-facing error message\nshould be localized and sent in the `details` field.",
     :setter-doc
       "Setter for message.\n\n<p>message: A developer-facing error message, which should be in English. Any user-facing\nerror message should be localized and sent in the `details` field."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.JobError"
                          {:gcp.genai.types/JobError schema})