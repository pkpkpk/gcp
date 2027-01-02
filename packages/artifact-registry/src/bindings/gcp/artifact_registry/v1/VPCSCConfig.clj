;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.VPCSCConfig
  {:doc
     "The Artifact Registry VPC SC config that apply to a Project.\n\nProtobuf type `google.devtools.artifactregistry.v1.VPCSCConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.VPCSCConfig"
   :gcp.dev/certification
     {:base-seed 1798842798159
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842798159 :standard 1798842798160 :stress 1798842798161}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:18.164251361Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 VPCSCConfig
            VPCSCConfig$Builder VPCSCConfig$VPCSCPolicy]))

(declare from-edn to-edn VPCSCPolicy-from-edn VPCSCPolicy-to-edn)

(def VPCSCPolicy-schema
  [:enum
   {:closed true,
    :doc
      "VPCSCPolicy is the VPC SC policy for project and location.\n\nProtobuf enum `google.devtools.artifactregistry.v1.VPCSCConfig.VPCSCPolicy`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/VPCSCConfig.VPCSCPolicy}
   "VPCSC_POLICY_UNSPECIFIED" "DENY" "ALLOW"])

(defn ^VPCSCConfig from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/VPCSCConfig arg :from-edn)
  (let [builder (VPCSCConfig/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :vpcscPolicy))
      (.setVpcscPolicy builder
                       (VPCSCConfig$VPCSCPolicy/valueOf (get arg
                                                             :vpcscPolicy))))
    (.build builder)))

(defn to-edn
  [^VPCSCConfig arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.getVpcscPolicy arg) (assoc :vpcscPolicy
                                        (.name (.getVpcscPolicy arg))))]
      (global/strict! :gcp.artifact-registry.v1/VPCSCConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The Artifact Registry VPC SC config that apply to a Project.\n\nProtobuf type `google.devtools.artifactregistry.v1.VPCSCConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/VPCSCConfig}
   [:name
    {:optional true,
     :doc
       "The name of the project's VPC SC Config.\n\nAlways of the form:\nprojects/{projectID}/locations/{location}/vpcscConfig\n\nIn update request: never set\nIn response: always set\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:vpcscPolicy
    {:optional true,
     :doc
       "The project per location VPC SC policy that defines the VPC SC behavior for\nthe Remote Repository (Allow/Deny).\n\n`.google.devtools.artifactregistry.v1.VPCSCConfig.VPCSCPolicy vpcsc_policy = 2;`"}
    [:enum {:closed true} "VPCSC_POLICY_UNSPECIFIED" "DENY" "ALLOW"]]])

(global/include-registry! "gcp.artifact-registry.v1.VPCSCConfig"
                          {:gcp.artifact-registry.v1/VPCSCConfig schema,
                           :gcp.artifact-registry.v1/VPCSCConfig.VPCSCPolicy
                             VPCSCPolicy-schema})