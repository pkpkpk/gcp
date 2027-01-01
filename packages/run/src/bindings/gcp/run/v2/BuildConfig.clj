;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.BuildConfig
  {:doc
     "<pre>\nDescribes the Build step of the function that builds a container from the\ngiven source.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.BuildConfig}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.BuildConfig"
   :gcp.dev/certification
     {:base-seed 1798637206224
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637206224 :standard 1798637206225 :stress 1798637206226}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:46.239128919Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 BuildConfig BuildConfig$Builder]))

(declare from-edn to-edn)

(defn ^BuildConfig from-edn
  [arg]
  (global/strict! :gcp.run.v2/BuildConfig arg :from-edn)
  (let [builder (BuildConfig/newBuilder)]
    (when (some? (get arg :baseImage))
      (.setBaseImage builder (get arg :baseImage)))
    (when (some? (get arg :enableAutomaticUpdates))
      (.setEnableAutomaticUpdates builder (get arg :enableAutomaticUpdates)))
    (when (seq (get arg :environmentVariables))
      (.putAllEnvironmentVariables builder
                                   (global/stringify-keys
                                     (get arg :environmentVariables))))
    (when (some? (get arg :functionTarget))
      (.setFunctionTarget builder (get arg :functionTarget)))
    (when (some? (get arg :imageUri))
      (.setImageUri builder (get arg :imageUri)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :serviceAccount))
      (.setServiceAccount builder (get arg :serviceAccount)))
    (when (some? (get arg :sourceLocation))
      (.setSourceLocation builder (get arg :sourceLocation)))
    (when (some? (get arg :workerPool))
      (.setWorkerPool builder (get arg :workerPool)))
    (.build builder)))

(defn to-edn
  [^BuildConfig arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getBaseImage arg)
                         (not= ""))
                  (assoc :baseImage (.getBaseImage arg))
                (.getEnableAutomaticUpdates arg) (assoc :enableAutomaticUpdates
                                                   (.getEnableAutomaticUpdates
                                                     arg))
                (seq (.getEnvironmentVariablesMap arg))
                  (assoc :environmentVariables
                    (global/keywordize-keys (.getEnvironmentVariablesMap arg)))
                (some->> (.getFunctionTarget arg)
                         (not= ""))
                  (assoc :functionTarget (.getFunctionTarget arg))
                (some->> (.getImageUri arg)
                         (not= ""))
                  (assoc :imageUri (.getImageUri arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (some->> (.getServiceAccount arg)
                         (not= ""))
                  (assoc :serviceAccount (.getServiceAccount arg))
                (some->> (.getSourceLocation arg)
                         (not= ""))
                  (assoc :sourceLocation (.getSourceLocation arg))
                (some->> (.getWorkerPool arg)
                         (not= ""))
                  (assoc :workerPool (.getWorkerPool arg)))]
      (global/strict! :gcp.run.v2/BuildConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDescribes the Build step of the function that builds a container from the\ngiven source.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.BuildConfig}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/BuildConfig}
   [:baseImage
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The base image used to build the function.\n</pre>\n\n<code>string base_image = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The baseImage.",
     :setter-doc
       "<pre>\nOptional. The base image used to build the function.\n</pre>\n\n<code>string base_image = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The baseImage to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:enableAutomaticUpdates
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Sets whether the function will receive automatic base image\nupdates.\n</pre>\n\n<code>bool enable_automatic_updates = 6 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The enableAutomaticUpdates.",
     :setter-doc
       "<pre>\nOptional. Sets whether the function will receive automatic base image\nupdates.\n</pre>\n\n<code>bool enable_automatic_updates = 6 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The enableAutomaticUpdates to set.\n@return This builder for chaining."}
    :boolean]
   [:environmentVariables
    {:optional true,
     :getter-doc
       "<pre>\nOptional. User-provided build-time environment variables for the function\n</pre>\n\n<code>\nmap&lt;string, string&gt; environment_variables = 8 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
     :setter-doc
       "<pre>\nOptional. User-provided build-time environment variables for the function\n</pre>\n\n<code>\nmap&lt;string, string&gt; environment_variables = 8 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:functionTarget
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The name of the function (as defined in source code) that will be\nexecuted. Defaults to the resource name suffix, if not specified. For\nbackward compatibility, if function with given name is not found, then the\nsystem will try to use function named \"function\".\n</pre>\n\n<code>string function_target = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The functionTarget.",
     :setter-doc
       "<pre>\nOptional. The name of the function (as defined in source code) that will be\nexecuted. Defaults to the resource name suffix, if not specified. For\nbackward compatibility, if function with given name is not found, then the\nsystem will try to use function named \"function\".\n</pre>\n\n<code>string function_target = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The functionTarget to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:imageUri
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Artifact Registry URI to store the built image.\n</pre>\n\n<code>string image_uri = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The imageUri.",
     :setter-doc
       "<pre>\nOptional. Artifact Registry URI to store the built image.\n</pre>\n\n<code>string image_uri = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The imageUri to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The Cloud Build name of the latest successful deployment of\nthe function.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name."}
    [:string {:min 1, :gen/max 1}]]
   [:serviceAccount
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Service account to be used for building the container. The format\nof this field is\n`projects/{projectId}/serviceAccounts/{serviceAccountEmail}`.\n</pre>\n\n<code>string service_account = 9 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The serviceAccount.",
     :setter-doc
       "<pre>\nOptional. Service account to be used for building the container. The format\nof this field is\n`projects/{projectId}/serviceAccounts/{serviceAccountEmail}`.\n</pre>\n\n<code>string service_account = 9 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The serviceAccount to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:sourceLocation
    {:optional true,
     :getter-doc
       "<pre>\nThe Cloud Storage bucket URI where the function source code is located.\n</pre>\n\n<code>string source_location = 2;</code>\n\n@return The sourceLocation.",
     :setter-doc
       "<pre>\nThe Cloud Storage bucket URI where the function source code is located.\n</pre>\n\n<code>string source_location = 2;</code>\n\n@param value The sourceLocation to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:workerPool
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Name of the Cloud Build private pool that should be used to build\nthe Cloud Run function. The format of this field is\n`projects/{project}/locations/{region}/workerPools/{workerPool}` where\n`{project}` and `{region}` are the project id and region respectively where\nthe worker pool is defined and `{workerPool}` is the short name of the\nworker pool.\n</pre>\n\n<code>\nstring worker_pool = 7 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The workerPool.",
     :setter-doc
       "<pre>\nOptional. Name of the Cloud Build private pool that should be used to build\nthe Cloud Run function. The format of this field is\n`projects/{project}/locations/{region}/workerPools/{workerPool}` where\n`{project}` and `{region}` are the project id and region respectively where\nthe worker pool is defined and `{workerPool}` is the short name of the\nworker pool.\n</pre>\n\n<code>\nstring worker_pool = 7 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The workerPool to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.BuildConfig"
                          {:gcp.run.v2/BuildConfig schema})