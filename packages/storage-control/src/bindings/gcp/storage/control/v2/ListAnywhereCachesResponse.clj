;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ListAnywhereCachesResponse
  {:doc
     "Response message for ListAnywhereCaches.\n\nProtobuf type `google.storage.control.v2.ListAnywhereCachesResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.ListAnywhereCachesResponse"
   :gcp.dev/certification
     {:base-seed 1798842899466
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842899466 :standard 1798842899467 :stress 1798842899468}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:59.476601429Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.storage.control.v2.AnywhereCache :as AnywhereCache])
  (:import [com.google.storage.control.v2 ListAnywhereCachesResponse
            ListAnywhereCachesResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListAnywhereCachesResponse from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/ListAnywhereCachesResponse
                  arg
                  :from-edn)
  (let [builder (ListAnywhereCachesResponse/newBuilder)]
    (when (seq (get arg :anywhereCaches))
      (.addAllAnywhereCaches builder
                             (mapv AnywhereCache/from-edn
                               (get arg :anywhereCaches))))
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (.build builder)))

(defn to-edn
  [^ListAnywhereCachesResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAnywhereCachesList arg))
                  (assoc :anywhereCaches
                    (mapv AnywhereCache/to-edn (.getAnywhereCachesList arg)))
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg)))]
      (global/strict! :gcp.storage.control.v2/ListAnywhereCachesResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response message for ListAnywhereCaches.\n\nProtobuf type `google.storage.control.v2.ListAnywhereCachesResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ListAnywhereCachesResponse}
   [:anywhereCaches
    {:optional true,
     :doc
       "The list of items.\n\n`repeated .google.storage.control.v2.AnywhereCache anywhere_caches = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.storage.control.v2/AnywhereCache]]
   [:nextPageToken
    {:optional true,
     :doc
       "A token, which can be sent as `page_token` to retrieve the next page.\nIf this field is omitted, there are no subsequent pages.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.ListAnywhereCachesResponse"
                          {:gcp.storage.control.v2/ListAnywhereCachesResponse
                             schema})