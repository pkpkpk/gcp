;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Help
  {:doc
     "<pre>\nProvides links to documentation or for performing an out of band action.\n\nFor example, if a quota check failed with an error indicating the calling\nproject hasn't enabled the accessed service, this can contain a URL pointing\ndirectly to the right place in the developer console to flip the bit.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Help}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Help"
   :gcp.dev/certification
     {:base-seed 1798810101318
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810101318 :standard 1798810101319 :stress 1798810101320}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:21.321767945Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.compute.v1.HelpLink :as HelpLink]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Help Help$Builder]))

(declare from-edn to-edn)

(defn ^Help from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Help arg :from-edn)
  (let [builder (Help/newBuilder)]
    (when (seq (get arg :links))
      (.addAllLinks builder (mapv HelpLink/from-edn (get arg :links))))
    (.build builder)))

(defn to-edn
  [^Help arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getLinksList arg))
                  (assoc :links (mapv HelpLink/to-edn (.getLinksList arg))))]
      (global/strict! :gcp.compute.v1/Help res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nProvides links to documentation or for performing an out of band action.\n\nFor example, if a quota check failed with an error indicating the calling\nproject hasn't enabled the accessed service, this can contain a URL pointing\ndirectly to the right place in the developer console to flip the bit.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Help}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Help}
   [:links
    {:optional true,
     :getter-doc
       "<pre>\nURL(s) pointing to additional information on handling the current error.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.HelpLink links = 102977465;</code>",
     :setter-doc
       "<pre>\nURL(s) pointing to additional information on handling the current error.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.HelpLink links = 102977465;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/HelpLink]]])

(global/include-registry! "gcp.compute.v1.Help" {:gcp.compute.v1/Help schema})