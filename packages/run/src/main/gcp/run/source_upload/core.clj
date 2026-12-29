(ns gcp.run.source-upload.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.run.SourceUploadSettings :as SourceUploadSettings]
   [gcp.run.v2.UploadSourceRequest :as UploadSourceRequest]
   [gcp.run.v2.UploadSourceResponse :as UploadSourceResponse])
  (:import
   (com.google.cloud.run.v2 SourceUploadClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a SourceUploadClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? SourceUploadClient arg)
         arg
         (or (get @*clients arg)
             (let [c (SourceUploadClient/create (SourceUploadSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.run.source-upload.core/client
   [:or
    {:gcp/key       :gcp.run.source-upload.core/client
     :doc           "A SourceUploadClient instance, SourceUploadSettings map/instance, or nil for the default client."
     :error/message "a SourceUploadClient, SourceUploadSettings, or nil for default"}
    (g/instance-schema com.google.cloud.run.v2.SourceUploadClient)
    :gcp.run/SourceUploadSettings]

   :gcp.run.source-upload.core/UploadSource
   [:map {:closed true :doc "cmd definition for SourceUploadClient.uploadSource"}
    [:op {:optional true} [:= :gcp.run.source-upload.core/UploadSource]]
    [:client {:optional true} [:ref :gcp.run.source-upload.core/client]]
    [:request :gcp.run.v2/UploadSourceRequest]]})

(g/include-registry! "gcp.run.source-upload.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! UploadSource

(def ^:private UploadSource-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.run.source-upload.core/UploadSource]]]
      [:request [:catn [:request :gcp.run.v2/UploadSourceRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.run.source-upload.core/client] [:request :gcp.run.v2/UploadSourceRequest]]]
      [:client-parent [:catn [:client :gcp.run.source-upload.core/client] [:parent :string]]]]})

(dwim/defdwim ->UploadSource
  {:facade      gcp.run.source-upload/upload-source
   :cmd         :gcp.run.source-upload.core/UploadSource
   :group       :source-upload
   :semantics   #{:sync :blocking :create}
   :returns     {:schema :gcp.run.v2/UploadSourceResponse}
   :java/method {:class "com.google.cloud.run.v2.SourceUploadClient" :method "uploadSource"}
   :arities     UploadSource-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.run.source-upload.core/UploadSource))
                      (cond-> {:op      :gcp.run.source-upload.core/UploadSource
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.run.source-upload.core/UploadSource [{c :client :keys [request]}]
  (let [cli (client c)
        response (.uploadSource cli (UploadSourceRequest/from-edn request))]
    (UploadSourceResponse/to-edn response)))
