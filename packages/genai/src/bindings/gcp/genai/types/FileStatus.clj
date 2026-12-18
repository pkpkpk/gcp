;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FileStatus
  {:doc "Status of a File that uses a common error model."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.FileStatus"
   :gcp.dev/certification
     {:base-seed 1797599964491
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599964491 :standard 1797599964492 :stress 1797599964493}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:19:25.433270053Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types FileStatus FileStatus$Builder]))

(declare from-edn to-edn)

(defn ^FileStatus from-edn
  [arg]
  (global/strict! :gcp.genai.types/FileStatus arg :from-edn)
  (let [builder (FileStatus/builder)]
    (when (some? (get arg :code)) (.code builder (int (get arg :code))))
    (when (seq (get arg :details))
      (.details builder
                (mapv (fn [m] (into {} (map (fn [[k v]] [(name k) v])) m))
                  (get arg :details))))
    (when (some? (get arg :message)) (.message builder (get arg :message)))
    (.build builder)))

(defn to-edn
  [^FileStatus arg]
  {:post [(global/strict! :gcp.genai.types/FileStatus % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.code arg))
        (assoc :code (when (.isPresent (.code arg)) (.get (.code arg))))
      (.isPresent (.details arg))
        (assoc :details
          (when (.isPresent (.details arg))
            (mapv (fn [m] (into {} (map (fn [[k v]] [(keyword k) v])) m))
              (.get (.details arg)))))
      (.isPresent (.message arg)) (assoc :message
                                    (when (.isPresent (.message arg))
                                      (.get (.message arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Status of a File that uses a common error model.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/FileStatus}
   [:code
    {:optional true,
     :getter-doc "The status code. 0 for OK, 1 for CANCELLED",
     :setter-doc
       "Setter for code.\n\n<p>code: The status code. 0 for OK, 1 for CANCELLED"}
    :i32]
   [:details
    {:optional true,
     :getter-doc
       "A list of messages that carry the error details. There is a common set of message types for\nAPIs to use.",
     :setter-doc
       "Setter for details.\n\n<p>details: A list of messages that carry the error details. There is a common set of message\ntypes for APIs to use."}
    [:sequential {:min 1, :gen/max 2}
     [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]]
   [:message
    {:optional true,
     :getter-doc
       "A list of messages that carry the error details. There is a common set of message types for\nAPIs to use.",
     :setter-doc
       "Setter for message.\n\n<p>message: A list of messages that carry the error details. There is a common set of message\ntypes for APIs to use."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.FileStatus"
                          {:gcp.genai.types/FileStatus schema})