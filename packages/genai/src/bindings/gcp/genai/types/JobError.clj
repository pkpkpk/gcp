;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.JobError
  {:doc "Job error."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.JobError"
   :gcp.dev/certification
     {:base-seed 1798637230124
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637230124 :standard 1798637230125 :stress 1798637230126}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:10.128947402Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let seq some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.code arg)) (assoc :code
                                           (when (.isPresent (.code arg))
                                             (.get (.code arg))))
                (.isPresent (.details arg)) (assoc :details
                                              (when (.isPresent (.details arg))
                                                (seq (.get (.details arg)))))
                (.isPresent (.message arg)) (assoc :message
                                              (when (.isPresent (.message arg))
                                                (.get (.message arg)))))]
      (global/strict! :gcp.genai.types/JobError res :to-edn)
      res)))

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