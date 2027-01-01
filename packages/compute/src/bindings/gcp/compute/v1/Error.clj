;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Error
  {:doc
     "<pre>\nOutput only. Encountered errors.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Error}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Error"
   :gcp.dev/certification
     {:base-seed 1798810101511
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810101511 :standard 1798810101512 :stress 1798810101513}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:21.522399314Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.compute.v1.Errors :as Errors]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Error$Builder]))

(declare from-edn to-edn)

(defn ^com.google.cloud.compute.v1.Error from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Error arg :from-edn)
  (let [builder (com.google.cloud.compute.v1.Error/newBuilder)]
    (when (seq (get arg :errors))
      (.addAllErrors builder (mapv Errors/from-edn (get arg :errors))))
    (.build builder)))

(defn to-edn
  [^com.google.cloud.compute.v1.Error arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getErrorsList arg))
                  (assoc :errors (mapv Errors/to-edn (.getErrorsList arg))))]
      (global/strict! :gcp.compute.v1/Error res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nOutput only. Encountered errors.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Error}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Error}
   [:errors
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The array of errors encountered while processing this\noperation.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Errors errors = 315977579;</code>",
     :setter-doc
       "<pre>\n[Output Only] The array of errors encountered while processing this\noperation.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Errors errors = 315977579;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Errors]]])

(global/include-registry! "gcp.compute.v1.Error" {:gcp.compute.v1/Error schema})