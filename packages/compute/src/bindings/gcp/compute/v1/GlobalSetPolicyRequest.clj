;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GlobalSetPolicyRequest
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GlobalSetPolicyRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GlobalSetPolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798810103542
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810103542 :standard 1798810103543 :stress 1798810103544}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:23.557656330Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.compute.v1.Binding :as Binding]
            [gcp.compute.v1.Policy :as Policy]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GlobalSetPolicyRequest
            GlobalSetPolicyRequest$Builder]))

(declare from-edn to-edn)

(defn ^GlobalSetPolicyRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GlobalSetPolicyRequest arg :from-edn)
  (let [builder (GlobalSetPolicyRequest/newBuilder)]
    (when (seq (get arg :bindings))
      (.addAllBindings builder (mapv Binding/from-edn (get arg :bindings))))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :policy))
      (.setPolicy builder (Policy/from-edn (get arg :policy))))
    (.build builder)))

(defn to-edn
  [^GlobalSetPolicyRequest arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getBindingsList arg))
                  (assoc :bindings (mapv Binding/to-edn (.getBindingsList arg)))
                (.hasEtag arg) (assoc :etag (.getEtag arg))
                (.hasPolicy arg) (assoc :policy
                                   (Policy/to-edn (.getPolicy arg))))]
      (global/strict! :gcp.compute.v1/GlobalSetPolicyRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GlobalSetPolicyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GlobalSetPolicyRequest}
   [:bindings
    {:optional true,
     :getter-doc
       "<pre>\nFlatten Policy to create a backward compatible wire-format.\nDeprecated. Use 'policy' to specify bindings.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Binding bindings = 403251854;</code>",
     :setter-doc
       "<pre>\nFlatten Policy to create a backward compatible wire-format.\nDeprecated. Use 'policy' to specify bindings.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Binding bindings = 403251854;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Binding]]
   [:etag
    {:optional true,
     :getter-doc
       "<pre>\nFlatten Policy to create a backward compatible wire-format.\nDeprecated. Use 'policy' to specify the etag.\n</pre>\n\n<code>optional string etag = 3123477;</code>\n\n@return The etag.",
     :setter-doc
       "<pre>\nFlatten Policy to create a backward compatible wire-format.\nDeprecated. Use 'policy' to specify the etag.\n</pre>\n\n<code>optional string etag = 3123477;</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:policy
    {:optional true,
     :getter-doc
       "<pre>\nREQUIRED: The complete policy to be applied to the 'resource'. The size of\nthe policy is limited to a few 10s of KB. An empty policy is in general a\nvalid policy but certain services (like Projects) might reject them.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Policy policy = 91071794;</code>\n\n@return The policy.",
     :setter-doc
       "<pre>\nREQUIRED: The complete policy to be applied to the 'resource'. The size of\nthe policy is limited to a few 10s of KB. An empty policy is in general a\nvalid policy but certain services (like Projects) might reject them.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Policy policy = 91071794;</code>"}
    :gcp.compute.v1/Policy]])

(global/include-registry! "gcp.compute.v1.GlobalSetPolicyRequest"
                          {:gcp.compute.v1/GlobalSetPolicyRequest schema})