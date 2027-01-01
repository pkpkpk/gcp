;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InitialStateConfig
  {:doc
     "<pre>\nInitial State for shielded instance,\nthese are public keys which are safe to store in public\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InitialStateConfig}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InitialStateConfig"
   :gcp.dev/certification
     {:base-seed 1798810096485
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810096485 :standard 1798810096486 :stress 1798810096487}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:16.493679317Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.compute.v1.FileContentBuffer :as FileContentBuffer]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InitialStateConfig
            InitialStateConfig$Builder]))

(declare from-edn to-edn)

(defn ^InitialStateConfig from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InitialStateConfig arg :from-edn)
  (let [builder (InitialStateConfig/newBuilder)]
    (when (seq (get arg :dbs))
      (.addAllDbs builder (mapv FileContentBuffer/from-edn (get arg :dbs))))
    (when (seq (get arg :dbxs))
      (.addAllDbxs builder (mapv FileContentBuffer/from-edn (get arg :dbxs))))
    (when (seq (get arg :keks))
      (.addAllKeks builder (mapv FileContentBuffer/from-edn (get arg :keks))))
    (when (some? (get arg :pk))
      (.setPk builder (FileContentBuffer/from-edn (get arg :pk))))
    (.build builder)))

(defn to-edn
  [^InitialStateConfig arg]
  (when arg
    (let [res
            (cond-> {}
              (seq (.getDbsList arg))
                (assoc :dbs (mapv FileContentBuffer/to-edn (.getDbsList arg)))
              (seq (.getDbxsList arg))
                (assoc :dbxs (mapv FileContentBuffer/to-edn (.getDbxsList arg)))
              (seq (.getKeksList arg))
                (assoc :keks (mapv FileContentBuffer/to-edn (.getKeksList arg)))
              (.hasPk arg) (assoc :pk (FileContentBuffer/to-edn (.getPk arg))))]
      (global/strict! :gcp.compute.v1/InitialStateConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nInitial State for shielded instance,\nthese are public keys which are safe to store in public\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InitialStateConfig}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InitialStateConfig}
   [:dbs
    {:optional true,
     :getter-doc
       "<pre>\nThe Key Database (db).\n</pre>\n\n<code>repeated .google.cloud.compute.v1.FileContentBuffer dbs = 99253;</code>",
     :setter-doc
       "<pre>\nThe Key Database (db).\n</pre>\n\n<code>repeated .google.cloud.compute.v1.FileContentBuffer dbs = 99253;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/FileContentBuffer]]
   [:dbxs
    {:optional true,
     :getter-doc
       "<pre>\nThe forbidden key database (dbx).\n</pre>\n\n<code>repeated .google.cloud.compute.v1.FileContentBuffer dbxs = 3077113;</code>",
     :setter-doc
       "<pre>\nThe forbidden key database (dbx).\n</pre>\n\n<code>repeated .google.cloud.compute.v1.FileContentBuffer dbxs = 3077113;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/FileContentBuffer]]
   [:keks
    {:optional true,
     :getter-doc
       "<pre>\nThe Key Exchange Key (KEK).\n</pre>\n\n<code>repeated .google.cloud.compute.v1.FileContentBuffer keks = 3288130;</code>",
     :setter-doc
       "<pre>\nThe Key Exchange Key (KEK).\n</pre>\n\n<code>repeated .google.cloud.compute.v1.FileContentBuffer keks = 3288130;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/FileContentBuffer]]
   [:pk
    {:optional true,
     :getter-doc
       "<pre>\nThe Platform Key (PK).\n</pre>\n\n<code>optional .google.cloud.compute.v1.FileContentBuffer pk = 3579;</code>\n\n@return The pk.",
     :setter-doc
       "<pre>\nThe Platform Key (PK).\n</pre>\n\n<code>optional .google.cloud.compute.v1.FileContentBuffer pk = 3579;</code>"}
    :gcp.compute.v1/FileContentBuffer]])

(global/include-registry! "gcp.compute.v1.InitialStateConfig"
                          {:gcp.compute.v1/InitialStateConfig schema})