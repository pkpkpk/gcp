;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FileStatus
  {:doc "Status of a File that uses a common error model."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.FileStatus"
   :gcp.dev/certification
     {:base-seed 1798637229372
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637229372 :standard 1798637229373 :stress 1798637229374}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:09.386411799Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv seq
                   simple-keyword? some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types FileStatus FileStatus$Builder]))

(declare from-edn to-edn)

(defn ^FileStatus from-edn
  [arg]
  (global/strict! :gcp.genai.types/FileStatus arg :from-edn)
  (let [builder (FileStatus/builder)]
    (when (some? (get arg :code)) (.code builder (int (get arg :code))))
    (when (seq (get arg :details))
      (.details builder (mapv global/stringify-keys (get arg :details))))
    (when (some? (get arg :message)) (.message builder (get arg :message)))
    (.build builder)))

(defn to-edn
  [^FileStatus arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.code arg)) (assoc :code
                                           (when (.isPresent (.code arg))
                                             (.get (.code arg))))
                (.isPresent (.details arg)) (assoc :details
                                              (when (.isPresent (.details arg))
                                                (mapv global/keywordize-keys
                                                  (.get (.details arg)))))
                (.isPresent (.message arg)) (assoc :message
                                              (when (.isPresent (.message arg))
                                                (.get (.message arg)))))]
      (global/strict! :gcp.genai.types/FileStatus res :to-edn)
      res)))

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