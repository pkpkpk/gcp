(ns gcp.agentplatform.core
  "Core client lifecycle and shared schema definitions for gcp.agentplatform."
  (:require
   [gcp.genai.types.HttpOptions :as HttpOptions]
   [gcp.global :as g])
  (:import
   (com.google.auth.oauth2 GoogleCredentials)
   (com.google.cloud.agentplatform Client Client$Builder)
   (com.google.genai.types ClientOptions HttpOptions)))

(def client-config-schema
  [:or
   {:gcp/key :gcp.agentplatform/ClientConfig
    :doc     "Agent Platform client configuration map, a Client instance, or nil for ADC defaults."}
   'nil?
   (g/instance-schema com.google.cloud.agentplatform.Client)
   [:map {:closed true}
    [:project {:optional true} :string]
    [:location {:optional true} :string]
    [:apiKey {:optional true} :string]
    [:credentials {:optional true} (g/instance-schema com.google.auth.oauth2.GoogleCredentials)]
    [:httpOptions {:optional true} [:or
                                    (g/instance-schema com.google.genai.types.HttpOptions)
                                    :gcp.genai.types/HttpOptions]]
    [:clientOptions {:optional true} (g/instance-schema com.google.genai.types.ClientOptions)]]])

(g/include-registry! "gcp.agentplatform.core"
                     {:gcp.agentplatform/ClientConfig client-config-schema})

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn ^Client new-client
  "Creates a fresh, uncached, AutoCloseable `com.google.cloud.agentplatform.Client`.
   Close with `gcp.global/close!` or manage via `gcp.global/with-client`."
  ([]
   (new-client nil))
  ([arg]
   (if (instance? Client arg)
     arg
     (do
       (g/strict! :gcp.agentplatform/ClientConfig arg)
       (let [{:keys [project location apiKey credentials httpOptions clientOptions]} arg
             ^Client$Builder b (Client/builder)]
         (when project (.project b ^String project))
         (when location (.location b ^String location))
         (when apiKey (.apiKey b ^String apiKey))
         (when credentials (.credentials b ^GoogleCredentials credentials))
         (when httpOptions
           (.httpOptions b ^HttpOptions (if (instance? HttpOptions httpOptions)
                                          httpOptions
                                          (HttpOptions/from-edn httpOptions))))
         (when clientOptions (.clientOptions b ^ClientOptions clientOptions))
         (.build b))))))

(defn ^Client client
  "Returns a cached shared `com.google.cloud.agentplatform.Client` singleton for `arg`
   (or `*client*` if bound, or `arg` directly if already a `Client` instance).
   Do NOT close the returned singleton with `with-open` or `g/close!`; use `new-client`
   with `gcp.global/with-client` for scoped disposable clients, or `close-clients!` on shutdown."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? Client arg)
         arg
         (or (get @*clients arg)
             (let [c (new-client arg)]
               (swap! *clients assoc arg c)
               c))))))

(defn close-clients!
  "Closes and evicts all cached clients in `*clients`. Optional `opts` forwarded to `g/close!`."
  ([]
   (close-clients! nil))
  ([opts]
   (let [[old _] (reset-vals! *clients {})]
     (doseq [c (vals old)]
       (g/close! c opts)))
   nil))
