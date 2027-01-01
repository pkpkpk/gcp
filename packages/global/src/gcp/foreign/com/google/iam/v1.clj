(ns ^:no-doc gcp.foreign.com.google.iam.v1
  {:gcp.dev/certification
   {:GetIamPolicyRequest
      {:protocol-hash
         "1ec16a37154e80b37dbcfd68e59d7713ceface2ff37cdc88c258cded7134034c"
       :base-seed 1767557975209
       :timestamp "2026-01-04T20:19:35.212390090Z"
       :passed-stages
         {:smoke 1767557975209 :standard 1767557975210 :stress 1767557975211}
       :source-hash
         "5df0912764ea4d2ff97ac579081ba530ff9e60020105271d5d9201cc69e61424"}
    :Policy
      {:protocol-hash
         "1ec16a37154e80b37dbcfd68e59d7713ceface2ff37cdc88c258cded7134034c"
       :base-seed 1767557975213
       :timestamp "2026-01-04T20:19:35.267716845Z"
       :passed-stages
         {:smoke 1767557975213 :standard 1767557975214 :stress 1767557975215}
       :source-hash
         "5df0912764ea4d2ff97ac579081ba530ff9e60020105271d5d9201cc69e61424"}
    :SetIamPolicyRequest
      {:protocol-hash
         "1ec16a37154e80b37dbcfd68e59d7713ceface2ff37cdc88c258cded7134034c"
       :base-seed 1767557975268
       :timestamp "2026-01-04T20:19:35.319519737Z"
       :passed-stages
         {:smoke 1767557975268 :standard 1767557975269 :stress 1767557975270}
       :source-hash
         "5df0912764ea4d2ff97ac579081ba530ff9e60020105271d5d9201cc69e61424"}
    :TestIamPermissionsRequest
      {:protocol-hash
         "1ec16a37154e80b37dbcfd68e59d7713ceface2ff37cdc88c258cded7134034c"
       :base-seed 1767557975319
       :timestamp "2026-01-04T20:19:35.338732747Z"
       :passed-stages
         {:smoke 1767557975319 :standard 1767557975320 :stress 1767557975321}
       :source-hash
         "5df0912764ea4d2ff97ac579081ba530ff9e60020105271d5d9201cc69e61424"}
    :TestIamPermissionsResponse
      {:protocol-hash
         "1ec16a37154e80b37dbcfd68e59d7713ceface2ff37cdc88c258cded7134034c"
       :base-seed 1767557975338
       :timestamp "2026-01-04T20:19:35.358716654Z"
       :passed-stages
         {:smoke 1767557975338 :standard 1767557975339 :stress 1767557975340}
       :source-hash
         "5df0912764ea4d2ff97ac579081ba530ff9e60020105271d5d9201cc69e61424"}}}
  (:require [gcp.global :as global]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.foreign.com.google.type :as gtype])
  (:import (com.google.iam.v1 Binding Policy ResourcePolicyMember GetIamPolicyRequest SetIamPolicyRequest TestIamPermissionsRequest TestIamPermissionsResponse)))

;; Binding
(defn Binding-from-edn [arg]
  (if (instance? Binding arg)
    arg
    (let [builder (Binding/newBuilder)]
      (when-some [v (:role arg)] (.setRole builder v))
      (when (seq (:members arg)) (.addAllMembers builder (:members arg)))
      (when-some [v (:condition arg)] (.setCondition builder (gtype/Expr-from-edn v)))
      (.build builder))))

(defn Binding-to-edn [^Binding arg]
  (when arg
    (cond-> {:role (.getRole arg)
             :members (into [] (.getMembersList arg))}
      (.hasCondition arg) (assoc :condition (gtype/Expr-to-edn (.getCondition arg))))))

;; Policy
(defn Policy-from-edn [arg]
  (let [builder (Policy/newBuilder)]
    (when-some [v (:version arg)] (.setVersion builder v))
    (when-some [v (:etag arg)] (.setEtag builder (protobuf/ByteString-from-edn v)))
    (when (seq (:bindings arg)) (.addAllBindings builder (mapv Binding-from-edn (:bindings arg))))
    (.build builder)))

(defn Policy-to-edn [^Policy arg]
  (cond-> {:version (.getVersion arg)
           :etag (protobuf/ByteString-to-edn (.getEtag arg))}
    (pos? (.getBindingsCount arg)) (assoc :bindings (mapv Binding-to-edn (.getBindingsList arg)))))

;; GetIamPolicyRequest
(defn GetIamPolicyRequest-from-edn [arg]
  (let [builder (GetIamPolicyRequest/newBuilder)]
    (when-some [v (:resource arg)] (.setResource builder v))
    (.build builder)))

(defn GetIamPolicyRequest-to-edn [^GetIamPolicyRequest arg]
  {:resource (.getResource arg)})

;; SetIamPolicyRequest
(defn SetIamPolicyRequest-from-edn [arg]
  (let [builder (SetIamPolicyRequest/newBuilder)]
    (when-some [v (:resource arg)] (.setResource builder v))
    (when-some [v (:policy arg)] (.setPolicy builder (Policy-from-edn v)))
    (.build builder)))

(defn SetIamPolicyRequest-to-edn [^SetIamPolicyRequest arg]
  {:resource (.getResource arg)
   :policy (Policy-to-edn (.getPolicy arg))})

;; TestIamPermissionsRequest
(defn TestIamPermissionsRequest-from-edn [arg]
  (let [builder (TestIamPermissionsRequest/newBuilder)]
    (when-some [v (:resource arg)] (.setResource builder v))
    (when-some [v (:permissions arg)] (.addAllPermissions builder v))
    (.build builder)))

(defn TestIamPermissionsRequest-to-edn [^TestIamPermissionsRequest arg]
  {:resource (.getResource arg)
   :permissions (into [] (.getPermissionsList arg))})

;; ResourcePolicyMember
(defn ResourcePolicyMember-from-edn [arg]
  (if (instance? ResourcePolicyMember arg)
    arg
    (let [builder (ResourcePolicyMember/newBuilder)]
      (when-some [v (:iamPolicyNamePrincipal arg)] (.setIamPolicyNamePrincipal builder v))
      (when-some [v (:iamPolicyUidPrincipal arg)] (.setIamPolicyUidPrincipal builder v))
      (.build builder))))

(defn ResourcePolicyMember-to-edn [^ResourcePolicyMember arg]
  (when arg
    (cond-> {}
      (not-empty (.getIamPolicyNamePrincipal arg)) (assoc :iamPolicyNamePrincipal (.getIamPolicyNamePrincipal arg))
      (not-empty (.getIamPolicyUidPrincipal arg)) (assoc :iamPolicyUidPrincipal (.getIamPolicyUidPrincipal arg)))))

;; TestIamPermissionsResponse
(defn TestIamPermissionsResponse-from-edn [arg]
  (let [builder (TestIamPermissionsResponse/newBuilder)]
    (when-some [v (:permissions arg)] (.addAllPermissions builder v))
    (.build builder)))

(defn TestIamPermissionsResponse-to-edn [^TestIamPermissionsResponse arg]
  {:permissions (into [] (.getPermissionsList arg))})

(global/include-registry!
 "gcp.foreign.com.google.iam.v1"
 {::Binding [:map
             [:role :string]
             [:members [:sequential :string]]
             [:condition {:optional true} :gcp.foreign.com.google.type/Expr]]
  ::Policy [:map
            [:version [:int {:min 0 :max 3}]]
            [:etag :gcp.foreign.com.google.protobuf/ByteString]
            [:bindings {:optional true} [:sequential ::Binding]]]
  ::GetIamPolicyRequest [:map
                         [:resource :string]]
  ::SetIamPolicyRequest [:map
                         [:resource :string]
                         [:policy ::Policy]]
  ::TestIamPermissionsRequest [:map
                               [:resource :string]
                               [:permissions [:sequential :string]]]
  ::ResourcePolicyMember [:map
                          [:iamPolicyNamePrincipal {:optional true} :string]
                          [:iamPolicyUidPrincipal {:optional true} :string]]
  ::TestIamPermissionsResponse [:map
                                [:permissions [:sequential :string]]]})
