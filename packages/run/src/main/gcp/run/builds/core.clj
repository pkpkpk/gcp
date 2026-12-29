(ns gcp.run.builds.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.run.BuildsSettings :as BuildsSettings]
   [gcp.run.v2.SubmitBuildRequest :as SubmitBuildRequest]
   [gcp.run.v2.SubmitBuildResponse :as SubmitBuildResponse])
  (:import
   (com.google.cloud.run.v2 BuildsClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a BuildsClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? BuildsClient arg)
         arg
         (or (get @*clients arg)
             (let [c (BuildsClient/create (BuildsSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.run.builds.core/client
   [:or
    {:gcp/key       :gcp.run.builds.core/client
     :doc           "A BuildsClient instance, BuildsSettings map/instance, or nil for the default client."
     :error/message "a BuildsClient, BuildsSettings, or nil for default"}
    (g/instance-schema com.google.cloud.run.v2.BuildsClient)
    :gcp.run/BuildsSettings]

   :gcp.run.builds.core/SubmitBuild
   [:map {:closed true :doc "cmd definition for BuildsClient.submitBuild"}
    [:op {:optional true} [:= :gcp.run.builds.core/SubmitBuild]]
    [:client {:optional true} [:ref :gcp.run.builds.core/client]]
    [:request :gcp.run.v2/SubmitBuildRequest]]})

(g/include-registry! "gcp.run.builds.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! SubmitBuild

(def ^:private SubmitBuild-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.builds.core/SubmitBuild]]]
      [:request [:catn [:request :gcp.run.v2/SubmitBuildRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.builds.core/client] [:request :gcp.run.v2/SubmitBuildRequest]]]]})

(dwim/defdwim ->SubmitBuild
  {:facade      gcp.run.builds/submit-build
   :cmd         :gcp.run.builds.core/SubmitBuild
   :group       :builds
   :semantics   #{:sync :blocking :create}
   :returns     {:schema :gcp.run.v2/SubmitBuildResponse}
   :java/method {:class "com.google.cloud.run.v2.BuildsClient" :method "submitBuild"}
   :arities     SubmitBuild-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.run.builds.core/SubmitBuild))
                      (cond-> {:op      :gcp.run.builds.core/SubmitBuild
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.run.builds.core/SubmitBuild [{c :client :keys [request]}]
  (let [cli (client c)
        response (.submitBuild cli (SubmitBuildRequest/from-edn request))]
    (SubmitBuildResponse/to-edn response)))
