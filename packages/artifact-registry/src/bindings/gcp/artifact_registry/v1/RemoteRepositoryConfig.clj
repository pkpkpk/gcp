;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.RemoteRepositoryConfig
  {:doc
     "<pre>\nRemote repository configuration.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.RemoteRepositoryConfig}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.RemoteRepositoryConfig"
   :gcp.dev/certification
     {:base-seed 1798637249402
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637249402 :standard 1798637249403 :stress 1798637249404}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:29.470627450Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   some->> some? when])
  (:require [gcp.global :as global])
  (:import
    [com.google.devtools.artifactregistry.v1 RemoteRepositoryConfig
     RemoteRepositoryConfig$AptRepository
     RemoteRepositoryConfig$AptRepository$Builder
     RemoteRepositoryConfig$AptRepository$CustomRepository
     RemoteRepositoryConfig$AptRepository$CustomRepository$Builder
     RemoteRepositoryConfig$AptRepository$PublicRepository
     RemoteRepositoryConfig$AptRepository$PublicRepository$Builder
     RemoteRepositoryConfig$AptRepository$PublicRepository$RepositoryBase
     RemoteRepositoryConfig$AptRepository$UpstreamCase
     RemoteRepositoryConfig$Builder
     RemoteRepositoryConfig$CommonRemoteRepository
     RemoteRepositoryConfig$CommonRemoteRepository$Builder
     RemoteRepositoryConfig$DockerRepository
     RemoteRepositoryConfig$DockerRepository$Builder
     RemoteRepositoryConfig$DockerRepository$CustomRepository
     RemoteRepositoryConfig$DockerRepository$CustomRepository$Builder
     RemoteRepositoryConfig$DockerRepository$PublicRepository
     RemoteRepositoryConfig$DockerRepository$UpstreamCase
     RemoteRepositoryConfig$MavenRepository
     RemoteRepositoryConfig$MavenRepository$Builder
     RemoteRepositoryConfig$MavenRepository$CustomRepository
     RemoteRepositoryConfig$MavenRepository$CustomRepository$Builder
     RemoteRepositoryConfig$MavenRepository$PublicRepository
     RemoteRepositoryConfig$MavenRepository$UpstreamCase
     RemoteRepositoryConfig$NpmRepository
     RemoteRepositoryConfig$NpmRepository$Builder
     RemoteRepositoryConfig$NpmRepository$CustomRepository
     RemoteRepositoryConfig$NpmRepository$CustomRepository$Builder
     RemoteRepositoryConfig$NpmRepository$PublicRepository
     RemoteRepositoryConfig$NpmRepository$UpstreamCase
     RemoteRepositoryConfig$PythonRepository
     RemoteRepositoryConfig$PythonRepository$Builder
     RemoteRepositoryConfig$PythonRepository$CustomRepository
     RemoteRepositoryConfig$PythonRepository$CustomRepository$Builder
     RemoteRepositoryConfig$PythonRepository$PublicRepository
     RemoteRepositoryConfig$PythonRepository$UpstreamCase
     RemoteRepositoryConfig$RemoteSourceCase
     RemoteRepositoryConfig$UpstreamCredentials
     RemoteRepositoryConfig$UpstreamCredentials$Builder
     RemoteRepositoryConfig$UpstreamCredentials$CredentialsCase
     RemoteRepositoryConfig$UpstreamCredentials$UsernamePasswordCredentials
     RemoteRepositoryConfig$UpstreamCredentials$UsernamePasswordCredentials$Builder
     RemoteRepositoryConfig$YumRepository
     RemoteRepositoryConfig$YumRepository$Builder
     RemoteRepositoryConfig$YumRepository$CustomRepository
     RemoteRepositoryConfig$YumRepository$CustomRepository$Builder
     RemoteRepositoryConfig$YumRepository$PublicRepository
     RemoteRepositoryConfig$YumRepository$PublicRepository$Builder
     RemoteRepositoryConfig$YumRepository$PublicRepository$RepositoryBase
     RemoteRepositoryConfig$YumRepository$UpstreamCase]))

(declare
  from-edn
  to-edn
  UpstreamCredentials$UsernamePasswordCredentials-from-edn
  UpstreamCredentials$UsernamePasswordCredentials-to-edn
  UpstreamCredentials$CredentialsCase-from-edn
  UpstreamCredentials$CredentialsCase-to-edn
  UpstreamCredentials-from-edn
  UpstreamCredentials-to-edn
  DockerRepository$PublicRepository-from-edn
  DockerRepository$PublicRepository-to-edn
  DockerRepository$CustomRepository-from-edn
  DockerRepository$CustomRepository-to-edn
  DockerRepository$UpstreamCase-from-edn
  DockerRepository$UpstreamCase-to-edn
  DockerRepository-from-edn
  DockerRepository-to-edn
  MavenRepository$PublicRepository-from-edn
  MavenRepository$PublicRepository-to-edn
  MavenRepository$CustomRepository-from-edn
  MavenRepository$CustomRepository-to-edn
  MavenRepository$UpstreamCase-from-edn
  MavenRepository$UpstreamCase-to-edn
  MavenRepository-from-edn
  MavenRepository-to-edn
  NpmRepository$PublicRepository-from-edn
  NpmRepository$PublicRepository-to-edn
  NpmRepository$CustomRepository-from-edn
  NpmRepository$CustomRepository-to-edn
  NpmRepository$UpstreamCase-from-edn
  NpmRepository$UpstreamCase-to-edn
  NpmRepository-from-edn
  NpmRepository-to-edn
  PythonRepository$PublicRepository-from-edn
  PythonRepository$PublicRepository-to-edn
  PythonRepository$CustomRepository-from-edn
  PythonRepository$CustomRepository-to-edn
  PythonRepository$UpstreamCase-from-edn
  PythonRepository$UpstreamCase-to-edn
  PythonRepository-from-edn
  PythonRepository-to-edn
  AptRepository$PublicRepository$RepositoryBase-from-edn
  AptRepository$PublicRepository$RepositoryBase-to-edn
  AptRepository$PublicRepository-from-edn
  AptRepository$PublicRepository-to-edn
  AptRepository$CustomRepository-from-edn
  AptRepository$CustomRepository-to-edn
  AptRepository$UpstreamCase-from-edn
  AptRepository$UpstreamCase-to-edn
  AptRepository-from-edn
  AptRepository-to-edn
  YumRepository$PublicRepository$RepositoryBase-from-edn
  YumRepository$PublicRepository$RepositoryBase-to-edn
  YumRepository$PublicRepository-from-edn
  YumRepository$PublicRepository-to-edn
  YumRepository$CustomRepository-from-edn
  YumRepository$CustomRepository-to-edn
  YumRepository$UpstreamCase-from-edn
  YumRepository$UpstreamCase-to-edn
  YumRepository-from-edn
  YumRepository-to-edn
  CommonRemoteRepository-from-edn
  CommonRemoteRepository-to-edn
  RemoteSourceCase-from-edn
  RemoteSourceCase-to-edn)

(defn
  ^RemoteRepositoryConfig$UpstreamCredentials$UsernamePasswordCredentials UpstreamCredentials$UsernamePasswordCredentials-from-edn
  [arg]
  (let
    [builder
       (RemoteRepositoryConfig$UpstreamCredentials$UsernamePasswordCredentials/newBuilder)]
    (when (some? (get arg :passwordSecretVersion))
      (.setPasswordSecretVersion builder (get arg :passwordSecretVersion)))
    (when (some? (get arg :username))
      (.setUsername builder (get arg :username)))
    (.build builder)))

(defn
  UpstreamCredentials$UsernamePasswordCredentials-to-edn
  [^RemoteRepositoryConfig$UpstreamCredentials$UsernamePasswordCredentials arg]
  (when arg
    (cond-> {}
      (some->> (.getPasswordSecretVersion arg)
               (not= ""))
        (assoc :passwordSecretVersion (.getPasswordSecretVersion arg))
      (some->> (.getUsername arg)
               (not= ""))
        (assoc :username (.getUsername arg)))))

(def UpstreamCredentials$UsernamePasswordCredentials-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nUsername and password credentials.\n</pre>\n\nProtobuf type {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.UpstreamCredentials.UsernamePasswordCredentials}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.UpstreamCredentials.UsernamePasswordCredentials}
   [:passwordSecretVersion
    {:optional true,
     :getter-doc
       "<pre>\nThe Secret Manager key version that holds the password to access the\nremote repository. Must be in the format of\n`projects/{project}/secrets/{secret}/versions/{version}`.\n</pre>\n\n<code>string password_secret_version = 2 [(.google.api.resource_reference) = { ... }</code>\n\n@return The passwordSecretVersion.",
     :setter-doc
       "<pre>\nThe Secret Manager key version that holds the password to access the\nremote repository. Must be in the format of\n`projects/{project}/secrets/{secret}/versions/{version}`.\n</pre>\n\n<code>string password_secret_version = 2 [(.google.api.resource_reference) = { ... }\n</code>\n\n@param value The passwordSecretVersion to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:username
    {:optional true,
     :getter-doc
       "<pre>\nThe username to access the remote repository.\n</pre>\n\n<code>string username = 1;</code>\n\n@return The username.",
     :setter-doc
       "<pre>\nThe username to access the remote repository.\n</pre>\n\n<code>string username = 1;</code>\n\n@param value The username to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(def UpstreamCredentials$CredentialsCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.UpstreamCredentials.CredentialsCase}
   "USERNAME_PASSWORD_CREDENTIALS" "CREDENTIALS_NOT_SET"])

(defn
  ^RemoteRepositoryConfig$UpstreamCredentials UpstreamCredentials-from-edn
  [arg]
  (let [builder (RemoteRepositoryConfig$UpstreamCredentials/newBuilder)]
    (cond (contains? arg :usernamePasswordCredentials)
            (.setUsernamePasswordCredentials
              builder
              (UpstreamCredentials$UsernamePasswordCredentials-from-edn
                (get arg :usernamePasswordCredentials))))
    (.build builder)))

(defn
  UpstreamCredentials-to-edn
  [^RemoteRepositoryConfig$UpstreamCredentials arg]
  (when arg
    (let [res (cond-> {})
          res (case (.name (.getCredentialsCase arg))
                "USERNAME_PASSWORD_CREDENTIALS"
                  (assoc res
                    :usernamePasswordCredentials
                      (UpstreamCredentials$UsernamePasswordCredentials-to-edn
                        (.getUsernamePasswordCredentials arg)))
                res)]
      res)))

(def UpstreamCredentials-schema
  [:and
   {:closed true,
    :doc
      "<pre>\nThe credentials to access the remote repository.\n</pre>\n\nProtobuf type {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.UpstreamCredentials}",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.UpstreamCredentials}
   [:map {:closed true}
    [:usernamePasswordCredentials
     {:optional true,
      :getter-doc
        "<pre>\nUse username and password to access the remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.UpstreamCredentials.UsernamePasswordCredentials username_password_credentials = 1;\n</code>\n\n@return The usernamePasswordCredentials.",
      :setter-doc
        "<pre>\nUse username and password to access the remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.UpstreamCredentials.UsernamePasswordCredentials username_password_credentials = 1;\n</code>"}
     [:ref
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.UpstreamCredentials.UsernamePasswordCredentials]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:usernamePasswordCredentials}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:usernamePasswordCredentials}))
                 1)))]])

(def DockerRepository$PublicRepository-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nPredefined list of publicly available Docker repositories like Docker\nHub.\n</pre>\n\nProtobuf enum {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.DockerRepository.PublicRepository}",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.DockerRepository.PublicRepository}
   "PUBLIC_REPOSITORY_UNSPECIFIED" "DOCKER_HUB"])

(defn
  ^RemoteRepositoryConfig$DockerRepository$CustomRepository DockerRepository$CustomRepository-from-edn
  [arg]
  (let [builder
          (RemoteRepositoryConfig$DockerRepository$CustomRepository/newBuilder)]
    (when (some? (get arg :uri)) (.setUri builder (get arg :uri)))
    (.build builder)))

(defn
  DockerRepository$CustomRepository-to-edn
  [^RemoteRepositoryConfig$DockerRepository$CustomRepository arg]
  (when arg
    (cond-> {}
      (some->> (.getUri arg)
               (not= ""))
        (assoc :uri (.getUri arg)))))

(def DockerRepository$CustomRepository-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nCustomer-specified publicly available remote repository.\n</pre>\n\nProtobuf type {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.DockerRepository.CustomRepository}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.DockerRepository.CustomRepository}
   [:uri
    {:optional true,
     :getter-doc
       "<pre>\nAn http/https uri reference to the custom remote repository, for ex:\n\"https://registry-1.docker.io\".\n</pre>\n\n<code>string uri = 1;</code>\n\n@return The uri.",
     :setter-doc
       "<pre>\nAn http/https uri reference to the custom remote repository, for ex:\n\"https://registry-1.docker.io\".\n</pre>\n\n<code>string uri = 1;</code>\n\n@param value The uri to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(def DockerRepository$UpstreamCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.DockerRepository.UpstreamCase}
   "PUBLIC_REPOSITORY" "CUSTOM_REPOSITORY" "UPSTREAM_NOT_SET"])

(defn ^RemoteRepositoryConfig$DockerRepository DockerRepository-from-edn
  [arg]
  (let [builder (RemoteRepositoryConfig$DockerRepository/newBuilder)]
    (cond (contains? arg :customRepository)
            (.setCustomRepository builder
                                  (DockerRepository$CustomRepository-from-edn
                                    (get arg :customRepository)))
          (contains? arg :publicRepository)
            (.setPublicRepository
              builder
              (RemoteRepositoryConfig$DockerRepository$PublicRepository/valueOf
                (get arg :publicRepository))))
    (.build builder)))

(defn DockerRepository-to-edn
  [^RemoteRepositoryConfig$DockerRepository arg]
  (when arg
    (let [res (cond-> {})
          res (case (.name (.getUpstreamCase arg))
                "CUSTOM_REPOSITORY"
                  (assoc res
                    :customRepository (DockerRepository$CustomRepository-to-edn
                                        (.getCustomRepository arg)))
                "PUBLIC_REPOSITORY" (assoc res
                                      :publicRepository
                                        (.name (.getPublicRepository arg)))
                res)]
      res)))

(def DockerRepository-schema
  [:and
   {:closed true,
    :doc
      "<pre>\nConfiguration for a Docker remote repository.\n</pre>\n\nProtobuf type {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.DockerRepository}",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key :gcp.artifact-registry.v1/RemoteRepositoryConfig.DockerRepository}
   [:map {:closed true}
    [:customRepository
     {:optional true,
      :getter-doc
        "<pre>\nCustomer-specified remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.DockerRepository.CustomRepository custom_repository = 3;\n</code>\n\n@return The customRepository.",
      :setter-doc
        "<pre>\nCustomer-specified remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.DockerRepository.CustomRepository custom_repository = 3;\n</code>"}
     [:ref
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.DockerRepository.CustomRepository]]
    [:publicRepository
     {:optional true,
      :getter-doc
        "<pre>\nOne of the publicly available Docker repositories supported by Artifact\nRegistry.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.DockerRepository.PublicRepository public_repository = 1;\n</code>\n\n@return The publicRepository.",
      :setter-doc
        "<pre>\nOne of the publicly available Docker repositories supported by Artifact\nRegistry.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.DockerRepository.PublicRepository public_repository = 1;\n</code>\n\n@param value The publicRepository to set.\n@return This builder for chaining."}
     [:enum {:closed true} "PUBLIC_REPOSITORY_UNSPECIFIED" "DOCKER_HUB"]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:publicRepository :customRepository}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:publicRepository :customRepository}))
                 1)))]])

(def MavenRepository$PublicRepository-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nPredefined list of publicly available Maven repositories like Maven\nCentral.\n</pre>\n\nProtobuf enum {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.MavenRepository.PublicRepository}",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.MavenRepository.PublicRepository}
   "PUBLIC_REPOSITORY_UNSPECIFIED" "MAVEN_CENTRAL"])

(defn
  ^RemoteRepositoryConfig$MavenRepository$CustomRepository MavenRepository$CustomRepository-from-edn
  [arg]
  (let [builder
          (RemoteRepositoryConfig$MavenRepository$CustomRepository/newBuilder)]
    (when (some? (get arg :uri)) (.setUri builder (get arg :uri)))
    (.build builder)))

(defn
  MavenRepository$CustomRepository-to-edn
  [^RemoteRepositoryConfig$MavenRepository$CustomRepository arg]
  (when arg
    (cond-> {}
      (some->> (.getUri arg)
               (not= ""))
        (assoc :uri (.getUri arg)))))

(def MavenRepository$CustomRepository-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nCustomer-specified publicly available remote repository.\n</pre>\n\nProtobuf type {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.MavenRepository.CustomRepository}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.MavenRepository.CustomRepository}
   [:uri
    {:optional true,
     :getter-doc
       "<pre>\nAn http/https uri reference to the upstream remote repository, for ex:\n\"https://my.maven.registry/\".\n</pre>\n\n<code>string uri = 1;</code>\n\n@return The uri.",
     :setter-doc
       "<pre>\nAn http/https uri reference to the upstream remote repository, for ex:\n\"https://my.maven.registry/\".\n</pre>\n\n<code>string uri = 1;</code>\n\n@param value The uri to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(def MavenRepository$UpstreamCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.MavenRepository.UpstreamCase}
   "PUBLIC_REPOSITORY" "CUSTOM_REPOSITORY" "UPSTREAM_NOT_SET"])

(defn ^RemoteRepositoryConfig$MavenRepository MavenRepository-from-edn
  [arg]
  (let [builder (RemoteRepositoryConfig$MavenRepository/newBuilder)]
    (cond (contains? arg :customRepository)
            (.setCustomRepository builder
                                  (MavenRepository$CustomRepository-from-edn
                                    (get arg :customRepository)))
          (contains? arg :publicRepository)
            (.setPublicRepository
              builder
              (RemoteRepositoryConfig$MavenRepository$PublicRepository/valueOf
                (get arg :publicRepository))))
    (.build builder)))

(defn MavenRepository-to-edn
  [^RemoteRepositoryConfig$MavenRepository arg]
  (when arg
    (let [res (cond-> {})
          res (case (.name (.getUpstreamCase arg))
                "CUSTOM_REPOSITORY" (assoc res
                                      :customRepository
                                        (MavenRepository$CustomRepository-to-edn
                                          (.getCustomRepository arg)))
                "PUBLIC_REPOSITORY" (assoc res
                                      :publicRepository
                                        (.name (.getPublicRepository arg)))
                res)]
      res)))

(def MavenRepository-schema
  [:and
   {:closed true,
    :doc
      "<pre>\nConfiguration for a Maven remote repository.\n</pre>\n\nProtobuf type {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.MavenRepository}",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key :gcp.artifact-registry.v1/RemoteRepositoryConfig.MavenRepository}
   [:map {:closed true}
    [:customRepository
     {:optional true,
      :getter-doc
        "<pre>\nCustomer-specified remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.MavenRepository.CustomRepository custom_repository = 3;\n</code>\n\n@return The customRepository.",
      :setter-doc
        "<pre>\nCustomer-specified remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.MavenRepository.CustomRepository custom_repository = 3;\n</code>"}
     [:ref
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.MavenRepository.CustomRepository]]
    [:publicRepository
     {:optional true,
      :getter-doc
        "<pre>\nOne of the publicly available Maven repositories supported by Artifact\nRegistry.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.MavenRepository.PublicRepository public_repository = 1;\n</code>\n\n@return The publicRepository.",
      :setter-doc
        "<pre>\nOne of the publicly available Maven repositories supported by Artifact\nRegistry.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.MavenRepository.PublicRepository public_repository = 1;\n</code>\n\n@param value The publicRepository to set.\n@return This builder for chaining."}
     [:enum {:closed true} "PUBLIC_REPOSITORY_UNSPECIFIED" "MAVEN_CENTRAL"]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:publicRepository :customRepository}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:publicRepository :customRepository}))
                 1)))]])

(def NpmRepository$PublicRepository-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nPredefined list of publicly available NPM repositories like npmjs.\n</pre>\n\nProtobuf enum {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.NpmRepository.PublicRepository}",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.NpmRepository.PublicRepository}
   "PUBLIC_REPOSITORY_UNSPECIFIED" "NPMJS"])

(defn
  ^RemoteRepositoryConfig$NpmRepository$CustomRepository NpmRepository$CustomRepository-from-edn
  [arg]
  (let [builder
          (RemoteRepositoryConfig$NpmRepository$CustomRepository/newBuilder)]
    (when (some? (get arg :uri)) (.setUri builder (get arg :uri)))
    (.build builder)))

(defn
  NpmRepository$CustomRepository-to-edn
  [^RemoteRepositoryConfig$NpmRepository$CustomRepository arg]
  (when arg
    (cond-> {}
      (some->> (.getUri arg)
               (not= ""))
        (assoc :uri (.getUri arg)))))

(def NpmRepository$CustomRepository-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nCustomer-specified publicly available remote repository.\n</pre>\n\nProtobuf type {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.NpmRepository.CustomRepository}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.NpmRepository.CustomRepository}
   [:uri
    {:optional true,
     :getter-doc
       "<pre>\nAn http/https uri reference to the upstream remote repository, for ex:\n\"https://my.npm.registry/\".\n</pre>\n\n<code>string uri = 1;</code>\n\n@return The uri.",
     :setter-doc
       "<pre>\nAn http/https uri reference to the upstream remote repository, for ex:\n\"https://my.npm.registry/\".\n</pre>\n\n<code>string uri = 1;</code>\n\n@param value The uri to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(def NpmRepository$UpstreamCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.NpmRepository.UpstreamCase}
   "PUBLIC_REPOSITORY" "CUSTOM_REPOSITORY" "UPSTREAM_NOT_SET"])

(defn ^RemoteRepositoryConfig$NpmRepository NpmRepository-from-edn
  [arg]
  (let [builder (RemoteRepositoryConfig$NpmRepository/newBuilder)]
    (cond (contains? arg :customRepository)
            (.setCustomRepository builder
                                  (NpmRepository$CustomRepository-from-edn
                                    (get arg :customRepository)))
          (contains? arg :publicRepository)
            (.setPublicRepository
              builder
              (RemoteRepositoryConfig$NpmRepository$PublicRepository/valueOf
                (get arg :publicRepository))))
    (.build builder)))

(defn NpmRepository-to-edn
  [^RemoteRepositoryConfig$NpmRepository arg]
  (when arg
    (let [res (cond-> {})
          res (case (.name (.getUpstreamCase arg))
                "CUSTOM_REPOSITORY" (assoc res
                                      :customRepository
                                        (NpmRepository$CustomRepository-to-edn
                                          (.getCustomRepository arg)))
                "PUBLIC_REPOSITORY" (assoc res
                                      :publicRepository
                                        (.name (.getPublicRepository arg)))
                res)]
      res)))

(def NpmRepository-schema
  [:and
   {:closed true,
    :doc
      "<pre>\nConfiguration for a Npm remote repository.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.RemoteRepositoryConfig.NpmRepository}",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key :gcp.artifact-registry.v1/RemoteRepositoryConfig.NpmRepository}
   [:map {:closed true}
    [:customRepository
     {:optional true,
      :getter-doc
        "<pre>\nCustomer-specified remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.NpmRepository.CustomRepository custom_repository = 3;\n</code>\n\n@return The customRepository.",
      :setter-doc
        "<pre>\nCustomer-specified remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.NpmRepository.CustomRepository custom_repository = 3;\n</code>"}
     [:ref
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.NpmRepository.CustomRepository]]
    [:publicRepository
     {:optional true,
      :getter-doc
        "<pre>\nOne of the publicly available Npm repositories supported by Artifact\nRegistry.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.NpmRepository.PublicRepository public_repository = 1;\n</code>\n\n@return The publicRepository.",
      :setter-doc
        "<pre>\nOne of the publicly available Npm repositories supported by Artifact\nRegistry.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.NpmRepository.PublicRepository public_repository = 1;\n</code>\n\n@param value The publicRepository to set.\n@return This builder for chaining."}
     [:enum {:closed true} "PUBLIC_REPOSITORY_UNSPECIFIED" "NPMJS"]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:publicRepository :customRepository}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:publicRepository :customRepository}))
                 1)))]])

(def PythonRepository$PublicRepository-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nPredefined list of publicly available Python repositories like PyPI.org.\n</pre>\n\nProtobuf enum {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.PythonRepository.PublicRepository}",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.PythonRepository.PublicRepository}
   "PUBLIC_REPOSITORY_UNSPECIFIED" "PYPI"])

(defn
  ^RemoteRepositoryConfig$PythonRepository$CustomRepository PythonRepository$CustomRepository-from-edn
  [arg]
  (let [builder
          (RemoteRepositoryConfig$PythonRepository$CustomRepository/newBuilder)]
    (when (some? (get arg :uri)) (.setUri builder (get arg :uri)))
    (.build builder)))

(defn
  PythonRepository$CustomRepository-to-edn
  [^RemoteRepositoryConfig$PythonRepository$CustomRepository arg]
  (when arg
    (cond-> {}
      (some->> (.getUri arg)
               (not= ""))
        (assoc :uri (.getUri arg)))))

(def PythonRepository$CustomRepository-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nCustomer-specified publicly available remote repository.\n</pre>\n\nProtobuf type {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.PythonRepository.CustomRepository}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.PythonRepository.CustomRepository}
   [:uri
    {:optional true,
     :getter-doc
       "<pre>\nAn http/https uri reference to the upstream remote repository, for ex:\n\"https://my.python.registry/\".\n</pre>\n\n<code>string uri = 1;</code>\n\n@return The uri.",
     :setter-doc
       "<pre>\nAn http/https uri reference to the upstream remote repository, for ex:\n\"https://my.python.registry/\".\n</pre>\n\n<code>string uri = 1;</code>\n\n@param value The uri to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(def PythonRepository$UpstreamCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.PythonRepository.UpstreamCase}
   "PUBLIC_REPOSITORY" "CUSTOM_REPOSITORY" "UPSTREAM_NOT_SET"])

(defn ^RemoteRepositoryConfig$PythonRepository PythonRepository-from-edn
  [arg]
  (let [builder (RemoteRepositoryConfig$PythonRepository/newBuilder)]
    (cond (contains? arg :customRepository)
            (.setCustomRepository builder
                                  (PythonRepository$CustomRepository-from-edn
                                    (get arg :customRepository)))
          (contains? arg :publicRepository)
            (.setPublicRepository
              builder
              (RemoteRepositoryConfig$PythonRepository$PublicRepository/valueOf
                (get arg :publicRepository))))
    (.build builder)))

(defn PythonRepository-to-edn
  [^RemoteRepositoryConfig$PythonRepository arg]
  (when arg
    (let [res (cond-> {})
          res (case (.name (.getUpstreamCase arg))
                "CUSTOM_REPOSITORY"
                  (assoc res
                    :customRepository (PythonRepository$CustomRepository-to-edn
                                        (.getCustomRepository arg)))
                "PUBLIC_REPOSITORY" (assoc res
                                      :publicRepository
                                        (.name (.getPublicRepository arg)))
                res)]
      res)))

(def PythonRepository-schema
  [:and
   {:closed true,
    :doc
      "<pre>\nConfiguration for a Python remote repository.\n</pre>\n\nProtobuf type {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.PythonRepository}",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key :gcp.artifact-registry.v1/RemoteRepositoryConfig.PythonRepository}
   [:map {:closed true}
    [:customRepository
     {:optional true,
      :getter-doc
        "<pre>\nCustomer-specified remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.PythonRepository.CustomRepository custom_repository = 3;\n</code>\n\n@return The customRepository.",
      :setter-doc
        "<pre>\nCustomer-specified remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.PythonRepository.CustomRepository custom_repository = 3;\n</code>"}
     [:ref
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.PythonRepository.CustomRepository]]
    [:publicRepository
     {:optional true,
      :getter-doc
        "<pre>\nOne of the publicly available Python repositories supported by Artifact\nRegistry.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.PythonRepository.PublicRepository public_repository = 1;\n</code>\n\n@return The publicRepository.",
      :setter-doc
        "<pre>\nOne of the publicly available Python repositories supported by Artifact\nRegistry.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.PythonRepository.PublicRepository public_repository = 1;\n</code>\n\n@param value The publicRepository to set.\n@return This builder for chaining."}
     [:enum {:closed true} "PUBLIC_REPOSITORY_UNSPECIFIED" "PYPI"]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:publicRepository :customRepository}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:publicRepository :customRepository}))
                 1)))]])

(def AptRepository$PublicRepository$RepositoryBase-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nPredefined list of publicly available repository bases for Apt.\n</pre>\n\nProtobuf enum {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.AptRepository.PublicRepository.RepositoryBase}",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.AptRepository.PublicRepository.RepositoryBase}
   "REPOSITORY_BASE_UNSPECIFIED" "DEBIAN" "UBUNTU" "DEBIAN_SNAPSHOT"])

(defn
  ^RemoteRepositoryConfig$AptRepository$PublicRepository AptRepository$PublicRepository-from-edn
  [arg]
  (let [builder
          (RemoteRepositoryConfig$AptRepository$PublicRepository/newBuilder)]
    (when (some? (get arg :repositoryBase))
      (.setRepositoryBase
        builder
        (RemoteRepositoryConfig$AptRepository$PublicRepository$RepositoryBase/valueOf
          (get arg :repositoryBase))))
    (when (some? (get arg :repositoryPath))
      (.setRepositoryPath builder (get arg :repositoryPath)))
    (.build builder)))

(defn
  AptRepository$PublicRepository-to-edn
  [^RemoteRepositoryConfig$AptRepository$PublicRepository arg]
  (when arg
    (cond-> {}
      (.getRepositoryBase arg) (assoc :repositoryBase
                                 (.name (.getRepositoryBase arg)))
      (some->> (.getRepositoryPath arg)
               (not= ""))
        (assoc :repositoryPath (.getRepositoryPath arg)))))

(def AptRepository$PublicRepository-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nPublicly available Apt repositories constructed from a common repository\nbase and a custom repository path.\n</pre>\n\nProtobuf type {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.AptRepository.PublicRepository}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.AptRepository.PublicRepository}
   [:repositoryBase
    {:optional true,
     :getter-doc
       "<pre>\nA common public repository base for Apt.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.AptRepository.PublicRepository.RepositoryBase repository_base = 1;\n</code>\n\n@return The repositoryBase.",
     :setter-doc
       "<pre>\nA common public repository base for Apt.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.AptRepository.PublicRepository.RepositoryBase repository_base = 1;\n</code>\n\n@param value The repositoryBase to set.\n@return This builder for chaining."}
    [:enum {:closed true} "REPOSITORY_BASE_UNSPECIFIED" "DEBIAN" "UBUNTU"
     "DEBIAN_SNAPSHOT"]]
   [:repositoryPath
    {:optional true,
     :getter-doc
       "<pre>\nA custom field to define a path to a specific repository from the base.\n</pre>\n\n<code>string repository_path = 2;</code>\n\n@return The repositoryPath.",
     :setter-doc
       "<pre>\nA custom field to define a path to a specific repository from the base.\n</pre>\n\n<code>string repository_path = 2;</code>\n\n@param value The repositoryPath to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(defn
  ^RemoteRepositoryConfig$AptRepository$CustomRepository AptRepository$CustomRepository-from-edn
  [arg]
  (let [builder
          (RemoteRepositoryConfig$AptRepository$CustomRepository/newBuilder)]
    (when (some? (get arg :uri)) (.setUri builder (get arg :uri)))
    (.build builder)))

(defn
  AptRepository$CustomRepository-to-edn
  [^RemoteRepositoryConfig$AptRepository$CustomRepository arg]
  (when arg
    (cond-> {}
      (some->> (.getUri arg)
               (not= ""))
        (assoc :uri (.getUri arg)))))

(def AptRepository$CustomRepository-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nCustomer-specified publicly available remote repository.\n</pre>\n\nProtobuf type {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.AptRepository.CustomRepository}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.AptRepository.CustomRepository}
   [:uri
    {:optional true,
     :getter-doc
       "<pre>\nAn http/https uri reference to the upstream remote repository, for ex:\n\"https://my.apt.registry/\".\n</pre>\n\n<code>string uri = 1;</code>\n\n@return The uri.",
     :setter-doc
       "<pre>\nAn http/https uri reference to the upstream remote repository, for ex:\n\"https://my.apt.registry/\".\n</pre>\n\n<code>string uri = 1;</code>\n\n@param value The uri to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(def AptRepository$UpstreamCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.AptRepository.UpstreamCase}
   "PUBLIC_REPOSITORY" "CUSTOM_REPOSITORY" "UPSTREAM_NOT_SET"])

(defn ^RemoteRepositoryConfig$AptRepository AptRepository-from-edn
  [arg]
  (let [builder (RemoteRepositoryConfig$AptRepository/newBuilder)]
    (cond (contains? arg :customRepository)
            (.setCustomRepository builder
                                  (AptRepository$CustomRepository-from-edn
                                    (get arg :customRepository)))
          (contains? arg :publicRepository)
            (.setPublicRepository builder
                                  (AptRepository$PublicRepository-from-edn
                                    (get arg :publicRepository))))
    (.build builder)))

(defn AptRepository-to-edn
  [^RemoteRepositoryConfig$AptRepository arg]
  (when arg
    (let [res (cond-> {})
          res (case (.name (.getUpstreamCase arg))
                "CUSTOM_REPOSITORY" (assoc res
                                      :customRepository
                                        (AptRepository$CustomRepository-to-edn
                                          (.getCustomRepository arg)))
                "PUBLIC_REPOSITORY" (assoc res
                                      :publicRepository
                                        (AptRepository$PublicRepository-to-edn
                                          (.getPublicRepository arg)))
                res)]
      res)))

(def AptRepository-schema
  [:and
   {:closed true,
    :doc
      "<pre>\nConfiguration for an Apt remote repository.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.RemoteRepositoryConfig.AptRepository}",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key :gcp.artifact-registry.v1/RemoteRepositoryConfig.AptRepository}
   [:map {:closed true}
    [:customRepository
     {:optional true,
      :getter-doc
        "<pre>\nCustomer-specified remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.AptRepository.CustomRepository custom_repository = 3;\n</code>\n\n@return The customRepository.",
      :setter-doc
        "<pre>\nCustomer-specified remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.AptRepository.CustomRepository custom_repository = 3;\n</code>"}
     [:ref
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.AptRepository.CustomRepository]]
    [:publicRepository
     {:optional true,
      :getter-doc
        "<pre>\nOne of the publicly available Apt repositories supported by Artifact\nRegistry.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.AptRepository.PublicRepository public_repository = 1;\n</code>\n\n@return The publicRepository.",
      :setter-doc
        "<pre>\nOne of the publicly available Apt repositories supported by Artifact\nRegistry.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.AptRepository.PublicRepository public_repository = 1;\n</code>"}
     [:ref
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.AptRepository.PublicRepository]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:publicRepository :customRepository}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:publicRepository :customRepository}))
                 1)))]])

(def YumRepository$PublicRepository$RepositoryBase-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nPredefined list of publicly available repository bases for Yum.\n</pre>\n\nProtobuf enum {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.YumRepository.PublicRepository.RepositoryBase}",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.YumRepository.PublicRepository.RepositoryBase}
   "REPOSITORY_BASE_UNSPECIFIED" "CENTOS" "CENTOS_DEBUG" "CENTOS_VAULT"
   "CENTOS_STREAM" "ROCKY" "EPEL"])

(defn
  ^RemoteRepositoryConfig$YumRepository$PublicRepository YumRepository$PublicRepository-from-edn
  [arg]
  (let [builder
          (RemoteRepositoryConfig$YumRepository$PublicRepository/newBuilder)]
    (when (some? (get arg :repositoryBase))
      (.setRepositoryBase
        builder
        (RemoteRepositoryConfig$YumRepository$PublicRepository$RepositoryBase/valueOf
          (get arg :repositoryBase))))
    (when (some? (get arg :repositoryPath))
      (.setRepositoryPath builder (get arg :repositoryPath)))
    (.build builder)))

(defn
  YumRepository$PublicRepository-to-edn
  [^RemoteRepositoryConfig$YumRepository$PublicRepository arg]
  (when arg
    (cond-> {}
      (.getRepositoryBase arg) (assoc :repositoryBase
                                 (.name (.getRepositoryBase arg)))
      (some->> (.getRepositoryPath arg)
               (not= ""))
        (assoc :repositoryPath (.getRepositoryPath arg)))))

(def YumRepository$PublicRepository-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nPublicly available Yum repositories constructed from a common repository\nbase and a custom repository path.\n</pre>\n\nProtobuf type {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.YumRepository.PublicRepository}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.YumRepository.PublicRepository}
   [:repositoryBase
    {:optional true,
     :getter-doc
       "<pre>\nA common public repository base for Yum.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.YumRepository.PublicRepository.RepositoryBase repository_base = 1;\n</code>\n\n@return The repositoryBase.",
     :setter-doc
       "<pre>\nA common public repository base for Yum.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.YumRepository.PublicRepository.RepositoryBase repository_base = 1;\n</code>\n\n@param value The repositoryBase to set.\n@return This builder for chaining."}
    [:enum {:closed true} "REPOSITORY_BASE_UNSPECIFIED" "CENTOS" "CENTOS_DEBUG"
     "CENTOS_VAULT" "CENTOS_STREAM" "ROCKY" "EPEL"]]
   [:repositoryPath
    {:optional true,
     :getter-doc
       "<pre>\nA custom field to define a path to a specific repository from the base.\n</pre>\n\n<code>string repository_path = 2;</code>\n\n@return The repositoryPath.",
     :setter-doc
       "<pre>\nA custom field to define a path to a specific repository from the base.\n</pre>\n\n<code>string repository_path = 2;</code>\n\n@param value The repositoryPath to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(defn
  ^RemoteRepositoryConfig$YumRepository$CustomRepository YumRepository$CustomRepository-from-edn
  [arg]
  (let [builder
          (RemoteRepositoryConfig$YumRepository$CustomRepository/newBuilder)]
    (when (some? (get arg :uri)) (.setUri builder (get arg :uri)))
    (.build builder)))

(defn
  YumRepository$CustomRepository-to-edn
  [^RemoteRepositoryConfig$YumRepository$CustomRepository arg]
  (when arg
    (cond-> {}
      (some->> (.getUri arg)
               (not= ""))
        (assoc :uri (.getUri arg)))))

(def YumRepository$CustomRepository-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nCustomer-specified publicly available remote repository.\n</pre>\n\nProtobuf type {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.YumRepository.CustomRepository}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.YumRepository.CustomRepository}
   [:uri
    {:optional true,
     :getter-doc
       "<pre>\nAn http/https uri reference to the upstream remote repository, for ex:\n\"https://my.yum.registry/\".\n</pre>\n\n<code>string uri = 1;</code>\n\n@return The uri.",
     :setter-doc
       "<pre>\nAn http/https uri reference to the upstream remote repository, for ex:\n\"https://my.yum.registry/\".\n</pre>\n\n<code>string uri = 1;</code>\n\n@param value The uri to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(def YumRepository$UpstreamCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.YumRepository.UpstreamCase}
   "PUBLIC_REPOSITORY" "CUSTOM_REPOSITORY" "UPSTREAM_NOT_SET"])

(defn ^RemoteRepositoryConfig$YumRepository YumRepository-from-edn
  [arg]
  (let [builder (RemoteRepositoryConfig$YumRepository/newBuilder)]
    (cond (contains? arg :customRepository)
            (.setCustomRepository builder
                                  (YumRepository$CustomRepository-from-edn
                                    (get arg :customRepository)))
          (contains? arg :publicRepository)
            (.setPublicRepository builder
                                  (YumRepository$PublicRepository-from-edn
                                    (get arg :publicRepository))))
    (.build builder)))

(defn YumRepository-to-edn
  [^RemoteRepositoryConfig$YumRepository arg]
  (when arg
    (let [res (cond-> {})
          res (case (.name (.getUpstreamCase arg))
                "CUSTOM_REPOSITORY" (assoc res
                                      :customRepository
                                        (YumRepository$CustomRepository-to-edn
                                          (.getCustomRepository arg)))
                "PUBLIC_REPOSITORY" (assoc res
                                      :publicRepository
                                        (YumRepository$PublicRepository-to-edn
                                          (.getPublicRepository arg)))
                res)]
      res)))

(def YumRepository-schema
  [:and
   {:closed true,
    :doc
      "<pre>\nConfiguration for a Yum remote repository.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.RemoteRepositoryConfig.YumRepository}",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key :gcp.artifact-registry.v1/RemoteRepositoryConfig.YumRepository}
   [:map {:closed true}
    [:customRepository
     {:optional true,
      :getter-doc
        "<pre>\nCustomer-specified remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.YumRepository.CustomRepository custom_repository = 3;\n</code>\n\n@return The customRepository.",
      :setter-doc
        "<pre>\nCustomer-specified remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.YumRepository.CustomRepository custom_repository = 3;\n</code>"}
     [:ref
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.YumRepository.CustomRepository]]
    [:publicRepository
     {:optional true,
      :getter-doc
        "<pre>\nOne of the publicly available Yum repositories supported by Artifact\nRegistry.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.YumRepository.PublicRepository public_repository = 1;\n</code>\n\n@return The publicRepository.",
      :setter-doc
        "<pre>\nOne of the publicly available Yum repositories supported by Artifact\nRegistry.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.YumRepository.PublicRepository public_repository = 1;\n</code>"}
     [:ref
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.YumRepository.PublicRepository]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:publicRepository :customRepository}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:publicRepository :customRepository}))
                 1)))]])

(defn
  ^RemoteRepositoryConfig$CommonRemoteRepository CommonRemoteRepository-from-edn
  [arg]
  (let [builder (RemoteRepositoryConfig$CommonRemoteRepository/newBuilder)]
    (when (some? (get arg :uri)) (.setUri builder (get arg :uri)))
    (.build builder)))

(defn
  CommonRemoteRepository-to-edn
  [^RemoteRepositoryConfig$CommonRemoteRepository arg]
  (when arg (cond-> {:uri (.getUri arg)})))

(def CommonRemoteRepository-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nCommon remote repository settings type.\n</pre>\n\nProtobuf type {@code\ngoogle.devtools.artifactregistry.v1.RemoteRepositoryConfig.CommonRemoteRepository}",
    :gcp/category :nested/protobuf-message,
    :gcp/key
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.CommonRemoteRepository}
   [:uri
    {:getter-doc
       "<pre>\nRequired. A common public repository base for remote repository.\n</pre>\n\n<code>string uri = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The uri.",
     :setter-doc
       "<pre>\nRequired. A common public repository base for remote repository.\n</pre>\n\n<code>string uri = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The uri to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(def RemoteSourceCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/RemoteRepositoryConfig.RemoteSourceCase}
   "DOCKER_REPOSITORY" "MAVEN_REPOSITORY" "NPM_REPOSITORY" "PYTHON_REPOSITORY"
   "APT_REPOSITORY" "YUM_REPOSITORY" "COMMON_REPOSITORY"
   "REMOTESOURCE_NOT_SET"])

(defn ^RemoteRepositoryConfig from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/RemoteRepositoryConfig
                  arg
                  :from-edn)
  (let [builder (RemoteRepositoryConfig/newBuilder)]
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :disableUpstreamValidation))
      (.setDisableUpstreamValidation builder
                                     (get arg :disableUpstreamValidation)))
    (when (some? (get arg :upstreamCredentials))
      (.setUpstreamCredentials builder
                               (UpstreamCredentials-from-edn
                                 (get arg :upstreamCredentials))))
    (cond
      (contains? arg :aptRepository)
        (.setAptRepository builder
                           (AptRepository-from-edn (get arg :aptRepository)))
      (contains? arg :commonRepository) (.setCommonRepository
                                          builder
                                          (CommonRemoteRepository-from-edn
                                            (get arg :commonRepository)))
      (contains? arg :dockerRepository) (.setDockerRepository
                                          builder
                                          (DockerRepository-from-edn
                                            (get arg :dockerRepository)))
      (contains? arg :mavenRepository) (.setMavenRepository
                                         builder
                                         (MavenRepository-from-edn
                                           (get arg :mavenRepository)))
      (contains? arg :npmRepository)
        (.setNpmRepository builder
                           (NpmRepository-from-edn (get arg :npmRepository)))
      (contains? arg :pythonRepository) (.setPythonRepository
                                          builder
                                          (PythonRepository-from-edn
                                            (get arg :pythonRepository)))
      (contains? arg :yumRepository)
        (.setYumRepository builder
                           (YumRepository-from-edn (get arg :yumRepository))))
    (.build builder)))

(defn to-edn
  [^RemoteRepositoryConfig arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (some->> (.getDescription arg)
                                   (not= ""))
                            (assoc :description (.getDescription arg))
                          (.getDisableUpstreamValidation arg)
                            (assoc :disableUpstreamValidation
                              (.getDisableUpstreamValidation arg))
                          (.hasUpstreamCredentials arg)
                            (assoc :upstreamCredentials
                              (UpstreamCredentials-to-edn
                                (.getUpstreamCredentials arg))))
                    res (case (.name (.getRemoteSourceCase arg))
                          "APT_REPOSITORY" (assoc res
                                             :aptRepository
                                               (AptRepository-to-edn
                                                 (.getAptRepository arg)))
                          "COMMON_REPOSITORY" (assoc res
                                                :commonRepository
                                                  (CommonRemoteRepository-to-edn
                                                    (.getCommonRepository arg)))
                          "DOCKER_REPOSITORY" (assoc res
                                                :dockerRepository
                                                  (DockerRepository-to-edn
                                                    (.getDockerRepository arg)))
                          "MAVEN_REPOSITORY" (assoc res
                                               :mavenRepository
                                                 (MavenRepository-to-edn
                                                   (.getMavenRepository arg)))
                          "NPM_REPOSITORY" (assoc res
                                             :npmRepository
                                               (NpmRepository-to-edn
                                                 (.getNpmRepository arg)))
                          "PYTHON_REPOSITORY" (assoc res
                                                :pythonRepository
                                                  (PythonRepository-to-edn
                                                    (.getPythonRepository arg)))
                          "YUM_REPOSITORY" (assoc res
                                             :yumRepository
                                               (YumRepository-to-edn
                                                 (.getYumRepository arg)))
                          res)]
                res)]
      (global/strict! :gcp.artifact-registry.v1/RemoteRepositoryConfig
                      res
                      :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nRemote repository configuration.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.RemoteRepositoryConfig}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.artifact-registry.v1/RemoteRepositoryConfig}
   [:map {:closed true}
    [:aptRepository
     {:optional true,
      :getter-doc
        "<pre>\nSpecific settings for an Apt remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.AptRepository apt_repository = 6;\n</code>\n\n@return The aptRepository.",
      :setter-doc
        "<pre>\nSpecific settings for an Apt remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.AptRepository apt_repository = 6;\n</code>"}
     [:ref :gcp.artifact-registry.v1/RemoteRepositoryConfig.AptRepository]]
    [:commonRepository
     {:optional true,
      :getter-doc
        "<pre>\nCommon remote repository settings.\nUsed as the remote repository upstream URL.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.CommonRemoteRepository common_repository = 14;\n</code>\n\n@return The commonRepository.",
      :setter-doc
        "<pre>\nCommon remote repository settings.\nUsed as the remote repository upstream URL.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.CommonRemoteRepository common_repository = 14;\n</code>"}
     [:ref
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.CommonRemoteRepository]]
    [:description
     {:optional true,
      :getter-doc
        "<pre>\nThe description of the remote source.\n</pre>\n\n<code>string description = 1;</code>\n\n@return The description.",
      :setter-doc
        "<pre>\nThe description of the remote source.\n</pre>\n\n<code>string description = 1;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:disableUpstreamValidation
     {:optional true,
      :getter-doc
        "<pre>\nInput only. A create/update remote repo option to avoid making a HEAD/GET\nrequest to validate a remote repo and any supplied upstream credentials.\n</pre>\n\n<code>bool disable_upstream_validation = 12 [(.google.api.field_behavior) = INPUT_ONLY];</code>\n\n@return The disableUpstreamValidation.",
      :setter-doc
        "<pre>\nInput only. A create/update remote repo option to avoid making a HEAD/GET\nrequest to validate a remote repo and any supplied upstream credentials.\n</pre>\n\n<code>bool disable_upstream_validation = 12 [(.google.api.field_behavior) = INPUT_ONLY];\n</code>\n\n@param value The disableUpstreamValidation to set.\n@return This builder for chaining."}
     :boolean]
    [:dockerRepository
     {:optional true,
      :getter-doc
        "<pre>\nSpecific settings for a Docker remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.DockerRepository docker_repository = 2;\n</code>\n\n@return The dockerRepository.",
      :setter-doc
        "<pre>\nSpecific settings for a Docker remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.DockerRepository docker_repository = 2;\n</code>"}
     [:ref :gcp.artifact-registry.v1/RemoteRepositoryConfig.DockerRepository]]
    [:mavenRepository
     {:optional true,
      :getter-doc
        "<pre>\nSpecific settings for a Maven remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.MavenRepository maven_repository = 3;\n</code>\n\n@return The mavenRepository.",
      :setter-doc
        "<pre>\nSpecific settings for a Maven remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.MavenRepository maven_repository = 3;\n</code>"}
     [:ref :gcp.artifact-registry.v1/RemoteRepositoryConfig.MavenRepository]]
    [:npmRepository
     {:optional true,
      :getter-doc
        "<pre>\nSpecific settings for an Npm remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.NpmRepository npm_repository = 4;\n</code>\n\n@return The npmRepository.",
      :setter-doc
        "<pre>\nSpecific settings for an Npm remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.NpmRepository npm_repository = 4;\n</code>"}
     [:ref :gcp.artifact-registry.v1/RemoteRepositoryConfig.NpmRepository]]
    [:pythonRepository
     {:optional true,
      :getter-doc
        "<pre>\nSpecific settings for a Python remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.PythonRepository python_repository = 5;\n</code>\n\n@return The pythonRepository.",
      :setter-doc
        "<pre>\nSpecific settings for a Python remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.PythonRepository python_repository = 5;\n</code>"}
     [:ref :gcp.artifact-registry.v1/RemoteRepositoryConfig.PythonRepository]]
    [:upstreamCredentials
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The credentials used to access the remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.UpstreamCredentials upstream_credentials = 9 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The upstreamCredentials.",
      :setter-doc
        "<pre>\nOptional. The credentials used to access the remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.UpstreamCredentials upstream_credentials = 9 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     [:ref
      :gcp.artifact-registry.v1/RemoteRepositoryConfig.UpstreamCredentials]]
    [:yumRepository
     {:optional true,
      :getter-doc
        "<pre>\nSpecific settings for a Yum remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.YumRepository yum_repository = 7;\n</code>\n\n@return The yumRepository.",
      :setter-doc
        "<pre>\nSpecific settings for a Yum remote repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig.YumRepository yum_repository = 7;\n</code>"}
     [:ref :gcp.artifact-registry.v1/RemoteRepositoryConfig.YumRepository]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:pythonRepository :npmRepository :aptRepository :mavenRepository :dockerRepository :commonRepository :yumRepository}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:pythonRepository :npmRepository :aptRepository
                            :mavenRepository :dockerRepository :commonRepository
                            :yumRepository}))
                 1)))]])

(global/include-registry!
  "gcp.artifact-registry.v1.RemoteRepositoryConfig"
  {:gcp.artifact-registry.v1/RemoteRepositoryConfig schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.AptRepository
     AptRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.AptRepository.CustomRepository
     AptRepository$CustomRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.AptRepository.PublicRepository
     AptRepository$PublicRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.AptRepository.PublicRepository.RepositoryBase
     AptRepository$PublicRepository$RepositoryBase-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.AptRepository.UpstreamCase
     AptRepository$UpstreamCase-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.CommonRemoteRepository
     CommonRemoteRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.DockerRepository
     DockerRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.DockerRepository.CustomRepository
     DockerRepository$CustomRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.DockerRepository.PublicRepository
     DockerRepository$PublicRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.DockerRepository.UpstreamCase
     DockerRepository$UpstreamCase-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.MavenRepository
     MavenRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.MavenRepository.CustomRepository
     MavenRepository$CustomRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.MavenRepository.PublicRepository
     MavenRepository$PublicRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.MavenRepository.UpstreamCase
     MavenRepository$UpstreamCase-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.NpmRepository
     NpmRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.NpmRepository.CustomRepository
     NpmRepository$CustomRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.NpmRepository.PublicRepository
     NpmRepository$PublicRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.NpmRepository.UpstreamCase
     NpmRepository$UpstreamCase-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.PythonRepository
     PythonRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.PythonRepository.CustomRepository
     PythonRepository$CustomRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.PythonRepository.PublicRepository
     PythonRepository$PublicRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.PythonRepository.UpstreamCase
     PythonRepository$UpstreamCase-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.RemoteSourceCase
     RemoteSourceCase-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.UpstreamCredentials
     UpstreamCredentials-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.UpstreamCredentials.CredentialsCase
     UpstreamCredentials$CredentialsCase-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.UpstreamCredentials.UsernamePasswordCredentials
     UpstreamCredentials$UsernamePasswordCredentials-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.YumRepository
     YumRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.YumRepository.CustomRepository
     YumRepository$CustomRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.YumRepository.PublicRepository
     YumRepository$PublicRepository-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.YumRepository.PublicRepository.RepositoryBase
     YumRepository$PublicRepository$RepositoryBase-schema,
   :gcp.artifact-registry.v1/RemoteRepositoryConfig.YumRepository.UpstreamCase
     YumRepository$UpstreamCase-schema})