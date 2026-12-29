(ns gcp.iam-credentials.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.iam-credentials.IamCredentialsSettings :as IamCredentialsSettings]
   [gcp.iam-credentials.v1.GenerateAccessTokenRequest :as GenerateAccessTokenRequest]
   [gcp.iam-credentials.v1.GenerateAccessTokenResponse :as GenerateAccessTokenResponse]
   [gcp.iam-credentials.v1.GenerateIdTokenRequest :as GenerateIdTokenRequest]
   [gcp.iam-credentials.v1.GenerateIdTokenResponse :as GenerateIdTokenResponse]
   [gcp.iam-credentials.v1.SignBlobRequest :as SignBlobRequest]
   [gcp.iam-credentials.v1.SignBlobResponse :as SignBlobResponse]
   [gcp.iam-credentials.v1.SignJwtRequest :as SignJwtRequest]
   [gcp.iam-credentials.v1.SignJwtResponse :as SignJwtResponse])
  (:import
   (com.google.cloud.iam.credentials.v1 IamCredentialsClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a IamCredentialsClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? IamCredentialsClient arg)
         arg
         (or (get @*clients arg)
             (let [c (IamCredentialsClient/create (IamCredentialsSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.iam-credentials.core/client
   [:or
    {:gcp/key       :gcp.iam-credentials.core/client
     :doc           "A IamCredentialsClient instance, IamCredentialsSettings map/instance, or nil for the default client."
     :error/message "a IamCredentialsClient, IamCredentialsSettings, or nil for default"}
    (g/instance-schema com.google.cloud.iam.credentials.v1.IamCredentialsClient)
    :gcp.iam-credentials/IamCredentialsSettings]

   :gcp.iam-credentials.core/GenerateAccessToken
   [:map {:closed true :doc "cmd definition for IamCredentialsClient.generateAccessToken"}
    [:op {:optional true} [:= :gcp.iam-credentials.core/GenerateAccessToken]]
    [:client {:optional true} [:ref :gcp.iam-credentials.core/client]]
    [:request :gcp.iam-credentials.v1/GenerateAccessTokenRequest]]

   :gcp.iam-credentials.core/GenerateIdToken
   [:map {:closed true :doc "cmd definition for IamCredentialsClient.generateIdToken"}
    [:op {:optional true} [:= :gcp.iam-credentials.core/GenerateIdToken]]
    [:client {:optional true} [:ref :gcp.iam-credentials.core/client]]
    [:request :gcp.iam-credentials.v1/GenerateIdTokenRequest]]

   :gcp.iam-credentials.core/SignBlob
   [:map {:closed true :doc "cmd definition for IamCredentialsClient.signBlob"}
    [:op {:optional true} [:= :gcp.iam-credentials.core/SignBlob]]
    [:client {:optional true} [:ref :gcp.iam-credentials.core/client]]
    [:request :gcp.iam-credentials.v1/SignBlobRequest]]

   :gcp.iam-credentials.core/SignJwt
   [:map {:closed true :doc "cmd definition for IamCredentialsClient.signJwt"}
    [:op {:optional true} [:= :gcp.iam-credentials.core/SignJwt]]
    [:client {:optional true} [:ref :gcp.iam-credentials.core/client]]
    [:request :gcp.iam-credentials.v1/SignJwtRequest]]})

(g/include-registry! "gcp.iam-credentials.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! GenerateAccessToken

(def ^:private GenerateAccessToken-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-credentials.core/GenerateAccessToken]]]
      [:request [:catn [:request :gcp.iam-credentials.v1/GenerateAccessTokenRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-credentials.core/client] [:request :gcp.iam-credentials.v1/GenerateAccessTokenRequest]]]
      [:name-scope [:catn [:name :string] [:scope [:sequential :string]]]]]
   3 [:altn
      [:client-name-scope [:catn [:client :gcp.iam-credentials.core/client] [:name :string] [:scope [:sequential :string]]]]]})

(dwim/defdwim ->GenerateAccessToken
  {:facade      gcp.iam-credentials/generate-access-token
   :cmd         :gcp.iam-credentials.core/GenerateAccessToken
   :group       :tokens
   :semantics   #{:sync :blocking}
   :returns     {:schema :gcp.iam-credentials.v1/GenerateAccessTokenResponse}
   :java/method {:class "com.google.cloud.iam.credentials.v1.IamCredentialsClient" :method "generateAccessToken"}
   :arities     GenerateAccessToken-arities
   :normalize   (fn [{:keys [cmd client request name scope]}]
                  (or (some-> cmd (assoc :op :gcp.iam-credentials.core/GenerateAccessToken))
                      (cond-> {:op      :gcp.iam-credentials.core/GenerateAccessToken
                               :request (or request {:name name :scope scope})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.iam-credentials.core/GenerateAccessToken [{c :client :keys [request]}]
  (let [cli (client c)
        response (.generateAccessToken cli (GenerateAccessTokenRequest/from-edn request))]
    (GenerateAccessTokenResponse/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GenerateIdToken

(def ^:private GenerateIdToken-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-credentials.core/GenerateIdToken]]]
      [:request [:catn [:request :gcp.iam-credentials.v1/GenerateIdTokenRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-credentials.core/client] [:request :gcp.iam-credentials.v1/GenerateIdTokenRequest]]]
      [:name-audience [:catn [:name :string] [:audience :string]]]]
   3 [:altn
      [:client-name-audience [:catn [:client :gcp.iam-credentials.core/client] [:name :string] [:audience :string]]]]})

(dwim/defdwim ->GenerateIdToken
  {:facade      gcp.iam-credentials/generate-id-token
   :cmd         :gcp.iam-credentials.core/GenerateIdToken
   :group       :tokens
   :semantics   #{:sync :blocking}
   :returns     {:schema :gcp.iam-credentials.v1/GenerateIdTokenResponse}
   :java/method {:class "com.google.cloud.iam.credentials.v1.IamCredentialsClient" :method "generateIdToken"}
   :arities     GenerateIdToken-arities
   :normalize   (fn [{:keys [cmd client request name audience]}]
                  (or (some-> cmd (assoc :op :gcp.iam-credentials.core/GenerateIdToken))
                      (cond-> {:op      :gcp.iam-credentials.core/GenerateIdToken
                               :request (or request {:name name :audience audience})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.iam-credentials.core/GenerateIdToken [{c :client :keys [request]}]
  (let [cli (client c)
        response (.generateIdToken cli (GenerateIdTokenRequest/from-edn request))]
    (GenerateIdTokenResponse/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! SignBlob

(def ^:private SignBlob-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-credentials.core/SignBlob]]]
      [:request [:catn [:request :gcp.iam-credentials.v1/SignBlobRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-credentials.core/client] [:request :gcp.iam-credentials.v1/SignBlobRequest]]]
      [:name-payload [:catn [:name :string] [:payload :gcp.foreign.com.google.protobuf/ByteString]]]]
   3 [:altn
      [:client-name-payload [:catn [:client :gcp.iam-credentials.core/client] [:name :string] [:payload :gcp.foreign.com.google.protobuf/ByteString]]]]})

(dwim/defdwim ->SignBlob
  {:facade      gcp.iam-credentials/sign-blob
   :cmd         :gcp.iam-credentials.core/SignBlob
   :group       :signing
   :semantics   #{:sync :blocking}
   :returns     {:schema :gcp.iam-credentials.v1/SignBlobResponse}
   :java/method {:class "com.google.cloud.iam.credentials.v1.IamCredentialsClient" :method "signBlob"}
   :arities     SignBlob-arities
   :normalize   (fn [{:keys [cmd client request name payload]}]
                  (or (some-> cmd (assoc :op :gcp.iam-credentials.core/SignBlob))
                      (cond-> {:op      :gcp.iam-credentials.core/SignBlob
                               :request (or request {:name name :payload payload})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.iam-credentials.core/SignBlob [{c :client :keys [request]}]
  (let [cli (client c)
        response (.signBlob cli (SignBlobRequest/from-edn request))]
    (SignBlobResponse/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! SignJwt

(def ^:private SignJwt-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.iam-credentials.core/SignJwt]]]
      [:request [:catn [:request :gcp.iam-credentials.v1/SignJwtRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.iam-credentials.core/client] [:request :gcp.iam-credentials.v1/SignJwtRequest]]]
      [:name-payload [:catn [:name :string] [:payload :string]]]]
   3 [:altn
      [:client-name-payload [:catn [:client :gcp.iam-credentials.core/client] [:name :string] [:payload :string]]]]})

(dwim/defdwim ->SignJwt
  {:facade      gcp.iam-credentials/sign-jwt
   :cmd         :gcp.iam-credentials.core/SignJwt
   :group       :signing
   :semantics   #{:sync :blocking}
   :returns     {:schema :gcp.iam-credentials.v1/SignJwtResponse}
   :java/method {:class "com.google.cloud.iam.credentials.v1.IamCredentialsClient" :method "signJwt"}
   :arities     SignJwt-arities
   :normalize   (fn [{:keys [cmd client request name payload]}]
                  (or (some-> cmd (assoc :op :gcp.iam-credentials.core/SignJwt))
                      (cond-> {:op      :gcp.iam-credentials.core/SignJwt
                               :request (or request {:name name :payload payload})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.iam-credentials.core/SignJwt [{c :client :keys [request]}]
  (let [cli (client c)
        response (.signJwt cli (SignJwtRequest/from-edn request))]
    (SignJwtResponse/to-edn response)))
