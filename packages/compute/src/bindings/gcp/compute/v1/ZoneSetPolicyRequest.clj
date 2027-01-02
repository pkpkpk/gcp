;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ZoneSetPolicyRequest
  {:doc "Protobuf type `google.cloud.compute.v1.ZoneSetPolicyRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ZoneSetPolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798842828980
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842828980 :standard 1798842828981 :stress 1798842828982}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:48.999981293Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.compute.v1.Binding :as Binding]
            [gcp.compute.v1.Policy :as Policy]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ZoneSetPolicyRequest
            ZoneSetPolicyRequest$Builder]))

(declare from-edn to-edn)

(defn ^ZoneSetPolicyRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ZoneSetPolicyRequest arg :from-edn)
  (let [builder (ZoneSetPolicyRequest/newBuilder)]
    (when (seq (get arg :bindings))
      (.addAllBindings builder (mapv Binding/from-edn (get arg :bindings))))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :policy))
      (.setPolicy builder (Policy/from-edn (get arg :policy))))
    (.build builder)))

(defn to-edn
  [^ZoneSetPolicyRequest arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getBindingsList arg))
                  (assoc :bindings (mapv Binding/to-edn (.getBindingsList arg)))
                (.hasEtag arg) (assoc :etag (.getEtag arg))
                (.hasPolicy arg) (assoc :policy
                                   (Policy/to-edn (.getPolicy arg))))]
      (global/strict! :gcp.compute.v1/ZoneSetPolicyRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.ZoneSetPolicyRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ZoneSetPolicyRequest}
   [:bindings
    {:optional true,
     :doc
       "Flatten Policy to create a backwacd compatible wire-format.\nDeprecated. Use 'policy' to specify bindings.\n\n`repeated .google.cloud.compute.v1.Binding bindings = 403251854;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Binding]]
   [:etag
    {:optional true,
     :doc
       "Flatten Policy to create a backward compatible wire-format.\nDeprecated. Use 'policy' to specify the etag.\n\n`optional string etag = 3123477;`"}
    [:string {:gen/max 1}]]
   [:policy
    {:optional true,
     :doc
       "REQUIRED: The complete policy to be applied to the 'resource'. The size of\nthe policy is limited to a few 10s of KB. An empty policy is in general a\nvalid policy but certain services (like Projects) might reject them.\n\n`optional .google.cloud.compute.v1.Policy policy = 91071794;`"}
    :gcp.compute.v1/Policy]])

(global/include-registry! "gcp.compute.v1.ZoneSetPolicyRequest"
                          {:gcp.compute.v1/ZoneSetPolicyRequest schema})