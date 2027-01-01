(ns gcp.compute.settings
  "Shared HTTP/JSON (gax-httpjson) ClientSettings factory for all gcp.compute.* clients.

   Avoids duplicating per-client *Settings.clj files across Compute Engine's 10-129 clients
   by configuring any `com.google.api.gax.rpc.ClientSettings$Builder` through one
   schema-validated factory."
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.core ExecutorProvider FixedCredentialsProvider)
   (com.google.api.gax.rpc ClientSettings ClientSettings$Builder FixedHeaderProvider TransportChannelProvider)
   (com.google.auth Credentials)
   (java.time Duration)
   (java.util Map)))

(def schema
  "Schema for shared Compute Engine HTTP/JSON ClientSettings options.
   Accepts an existing ClientSettings instance, nil (defaults), or an options map."
  [:or
   {:gcp/key :gcp.compute/Settings
    :doc     "Shared HTTP/JSON client settings map (endpoint, quotaProjectId, headers, credentials, transportChannelProvider, executorProvider, universeDomain, apiKey, watchdogCheckIntervalDuration), a ClientSettings instance, or nil for defaults."}
   'nil?
   (g/instance-schema com.google.api.gax.rpc.ClientSettings)
   [:map {:closed true}
    [:endpoint {:optional true} :string]
    [:quotaProjectId {:optional true} :string]
    [:universeDomain {:optional true} :string]
    [:apiKey {:optional true} :string]
    [:headers {:optional true} [:map-of :string :string]]
    [:credentials {:optional true} (g/instance-schema com.google.auth.Credentials)]
    [:transportChannelProvider {:optional true} (g/instance-schema com.google.api.gax.rpc.TransportChannelProvider)]
    [:executorProvider {:optional true} (g/instance-schema com.google.api.gax.core.ExecutorProvider)]
    [:watchdogCheckIntervalDuration {:optional true} (g/instance-schema java.time.Duration)]]])

(defn ^ClientSettings$Builder apply-options
  "Applies shared HTTP/JSON settings options from `opts` onto a `ClientSettings$Builder`
   and returns the builder."
  [^ClientSettings$Builder builder opts]
  (when (some? opts)
    (let [{:keys [endpoint quotaProjectId universeDomain apiKey headers
                  credentials transportChannelProvider executorProvider
                  watchdogCheckIntervalDuration]} opts]
      (when endpoint
        (.setEndpoint builder ^String endpoint))
      (when quotaProjectId
        (.setQuotaProjectId builder ^String quotaProjectId))
      (when universeDomain
        (.setUniverseDomain builder ^String universeDomain))
      (when apiKey
        (.setApiKey builder ^String apiKey))
      (when (seq headers)
        (.setHeaderProvider builder (FixedHeaderProvider/create ^Map headers)))
      (when credentials
        (.setCredentialsProvider builder (FixedCredentialsProvider/create ^Credentials credentials)))
      (when transportChannelProvider
        (.setTransportChannelProvider builder ^TransportChannelProvider transportChannelProvider))
      (when executorProvider
        (.setExecutorProvider builder ^ExecutorProvider executorProvider))
      (when watchdogCheckIntervalDuration
        (.setWatchdogCheckIntervalDuration builder ^Duration watchdogCheckIntervalDuration))))
  builder)

(defn build-settings
  "Builds a concrete `ClientSettings` instance for `settings-class` using `new-builder-fn`.
   If `arg` is already an instance of `settings-class`, returns it directly; otherwise
   validates against `:gcp.compute/Settings`, applies options, and calls `.build`."
  [^Class settings-class new-builder-fn arg]
  (if (.isInstance settings-class arg)
    arg
    (do
      (g/strict! :gcp.compute/Settings arg)
      (let [^ClientSettings$Builder builder (new-builder-fn)]
        (apply-options builder arg)
        (.build builder)))))

(g/include-registry! "gcp.compute.settings"
                     {:gcp.compute/Settings schema})
