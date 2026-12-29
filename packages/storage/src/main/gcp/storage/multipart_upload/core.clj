(ns gcp.storage.multipart-upload.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.storage.MultipartUploadSettings :as MultipartUploadSettings]
   [gcp.storage.RequestBody :as RequestBody]
   [gcp.storage.multipartupload.model.AbortMultipartUploadRequest :as AbortMultipartUploadRequest]
   [gcp.storage.multipartupload.model.AbortMultipartUploadResponse :as AbortMultipartUploadResponse]
   [gcp.storage.multipartupload.model.CompleteMultipartUploadRequest :as CompleteMultipartUploadRequest]
   [gcp.storage.multipartupload.model.CompleteMultipartUploadResponse :as CompleteMultipartUploadResponse]
   [gcp.storage.multipartupload.model.CreateMultipartUploadRequest :as CreateMultipartUploadRequest]
   [gcp.storage.multipartupload.model.CreateMultipartUploadResponse :as CreateMultipartUploadResponse]
   [gcp.storage.multipartupload.model.ListMultipartUploadsRequest :as ListMultipartUploadsRequest]
   [gcp.storage.multipartupload.model.ListMultipartUploadsResponse :as ListMultipartUploadsResponse]
   [gcp.storage.multipartupload.model.ListPartsRequest :as ListPartsRequest]
   [gcp.storage.multipartupload.model.ListPartsResponse :as ListPartsResponse]
   [gcp.storage.multipartupload.model.UploadPartRequest :as UploadPartRequest]
   [gcp.storage.multipartupload.model.UploadPartResponse :as UploadPartResponse])
  (:import
   (com.google.cloud.storage MultipartUploadClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a MultipartUploadClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? MultipartUploadClient arg)
         arg
         (or (get @*clients arg)
             (let [c (MultipartUploadClient/create (MultipartUploadSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.storage.multipart-upload.core/client
   [:or
    {:gcp/key       :gcp.storage.multipart-upload.core/client
     :doc           "A MultipartUploadClient instance, MultipartUploadSettings map/instance, or nil for the default client."
     :error/message "a MultipartUploadClient, MultipartUploadSettings, or nil for default"}
    (g/instance-schema com.google.cloud.storage.MultipartUploadClient)
    :gcp.storage/MultipartUploadSettings]

   :gcp.storage.multipart-upload.core/AbortMultipartUpload
   [:map {:closed true :doc "cmd definition for MultipartUploadClient.abortMultipartUpload"}
    [:op {:optional true} [:= :gcp.storage.multipart-upload.core/AbortMultipartUpload]]
    [:client {:optional true} [:ref :gcp.storage.multipart-upload.core/client]]
    [:request :gcp.storage.multipartupload.model/AbortMultipartUploadRequest]]

   :gcp.storage.multipart-upload.core/CompleteMultipartUpload
   [:map {:closed true :doc "cmd definition for MultipartUploadClient.completeMultipartUpload"}
    [:op {:optional true} [:= :gcp.storage.multipart-upload.core/CompleteMultipartUpload]]
    [:client {:optional true} [:ref :gcp.storage.multipart-upload.core/client]]
    [:request :gcp.storage.multipartupload.model/CompleteMultipartUploadRequest]]

   :gcp.storage.multipart-upload.core/CreateMultipartUpload
   [:map {:closed true :doc "cmd definition for MultipartUploadClient.createMultipartUpload"}
    [:op {:optional true} [:= :gcp.storage.multipart-upload.core/CreateMultipartUpload]]
    [:client {:optional true} [:ref :gcp.storage.multipart-upload.core/client]]
    [:request :gcp.storage.multipartupload.model/CreateMultipartUploadRequest]]

   :gcp.storage.multipart-upload.core/ListMultipartUploads
   [:map {:closed true :doc "cmd definition for MultipartUploadClient.listMultipartUploads"}
    [:op {:optional true} [:= :gcp.storage.multipart-upload.core/ListMultipartUploads]]
    [:client {:optional true} [:ref :gcp.storage.multipart-upload.core/client]]
    [:request :gcp.storage.multipartupload.model/ListMultipartUploadsRequest]]

   :gcp.storage.multipart-upload.core/ListParts
   [:map {:closed true :doc "cmd definition for MultipartUploadClient.listParts"}
    [:op {:optional true} [:= :gcp.storage.multipart-upload.core/ListParts]]
    [:client {:optional true} [:ref :gcp.storage.multipart-upload.core/client]]
    [:listPartsRequest :gcp.storage.multipartupload.model/ListPartsRequest]]

   :gcp.storage.multipart-upload.core/UploadPart
   [:map {:closed true :doc "cmd definition for MultipartUploadClient.uploadPart"}
    [:op {:optional true} [:= :gcp.storage.multipart-upload.core/UploadPart]]
    [:client {:optional true} [:ref :gcp.storage.multipart-upload.core/client]]
    [:request :gcp.storage.multipartupload.model/UploadPartRequest]
    [:requestBody :gcp.storage/RequestBody]]})

(g/include-registry! "gcp.storage.multipart-upload.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! AbortMultipartUpload

(def ^:private AbortMultipartUpload-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage.multipart-upload.core/AbortMultipartUpload]]]
      [:request [:catn [:request :gcp.storage.multipartupload.model/AbortMultipartUploadRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage.multipart-upload.core/client] [:request :gcp.storage.multipartupload.model/AbortMultipartUploadRequest]]]]})

(dwim/defdwim ->AbortMultipartUpload
  {:facade    gcp.storage.multipart-upload/abort-multipart-upload
   :cmd       :gcp.storage.multipart-upload.core/AbortMultipartUpload
   :returns   {:schema :gcp.storage.multipartupload.model/AbortMultipartUploadResponse}
   :arities   AbortMultipartUpload-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage.multipart-upload.core/AbortMultipartUpload))
                    (cond-> {:op :gcp.storage.multipart-upload.core/AbortMultipartUpload
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.storage.multipart-upload.core/AbortMultipartUpload [{c :client :keys [request]}]
  (let [cli (client c)
        response (.abortMultipartUpload cli (AbortMultipartUploadRequest/from-edn request))]
    (AbortMultipartUploadResponse/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! CompleteMultipartUpload

(def ^:private CompleteMultipartUpload-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage.multipart-upload.core/CompleteMultipartUpload]]]
      [:request [:catn [:request :gcp.storage.multipartupload.model/CompleteMultipartUploadRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage.multipart-upload.core/client] [:request :gcp.storage.multipartupload.model/CompleteMultipartUploadRequest]]]]})

(dwim/defdwim ->CompleteMultipartUpload
  {:facade    gcp.storage.multipart-upload/complete-multipart-upload
   :cmd       :gcp.storage.multipart-upload.core/CompleteMultipartUpload
   :returns   {:schema :gcp.storage.multipartupload.model/CompleteMultipartUploadResponse}
   :arities   CompleteMultipartUpload-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage.multipart-upload.core/CompleteMultipartUpload))
                    (cond-> {:op :gcp.storage.multipart-upload.core/CompleteMultipartUpload
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.storage.multipart-upload.core/CompleteMultipartUpload [{c :client :keys [request]}]
  (let [cli (client c)
        response (.completeMultipartUpload cli (CompleteMultipartUploadRequest/from-edn request))]
    (CompleteMultipartUploadResponse/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateMultipartUpload

(def ^:private CreateMultipartUpload-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage.multipart-upload.core/CreateMultipartUpload]]]
      [:request [:catn [:request :gcp.storage.multipartupload.model/CreateMultipartUploadRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage.multipart-upload.core/client] [:request :gcp.storage.multipartupload.model/CreateMultipartUploadRequest]]]]})

(dwim/defdwim ->CreateMultipartUpload
  {:facade    gcp.storage.multipart-upload/create-multipart-upload
   :cmd       :gcp.storage.multipart-upload.core/CreateMultipartUpload
   :returns   {:schema :gcp.storage.multipartupload.model/CreateMultipartUploadResponse}
   :arities   CreateMultipartUpload-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage.multipart-upload.core/CreateMultipartUpload))
                    (cond-> {:op :gcp.storage.multipart-upload.core/CreateMultipartUpload
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.storage.multipart-upload.core/CreateMultipartUpload [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createMultipartUpload cli (CreateMultipartUploadRequest/from-edn request))]
    (CreateMultipartUploadResponse/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListMultipartUploads

(def ^:private ListMultipartUploads-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage.multipart-upload.core/ListMultipartUploads]]]
      [:request [:catn [:request :gcp.storage.multipartupload.model/ListMultipartUploadsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage.multipart-upload.core/client] [:request :gcp.storage.multipartupload.model/ListMultipartUploadsRequest]]]]})

(dwim/defdwim ->ListMultipartUploads
  {:facade    gcp.storage.multipart-upload/list-multipart-uploads
   :cmd       :gcp.storage.multipart-upload.core/ListMultipartUploads
   :returns   {:schema :gcp.storage.multipartupload.model/ListMultipartUploadsResponse}
   :arities   ListMultipartUploads-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage.multipart-upload.core/ListMultipartUploads))
                    (cond-> {:op :gcp.storage.multipart-upload.core/ListMultipartUploads
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.storage.multipart-upload.core/ListMultipartUploads [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listMultipartUploads cli (ListMultipartUploadsRequest/from-edn request))]
    (ListMultipartUploadsResponse/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListParts

(def ^:private ListParts-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage.multipart-upload.core/ListParts]]]
      [:listPartsRequest [:catn [:listPartsRequest :gcp.storage.multipartupload.model/ListPartsRequest]]]]
   2 [:altn
      [:client-listPartsRequest [:catn [:client :gcp.storage.multipart-upload.core/client] [:listPartsRequest :gcp.storage.multipartupload.model/ListPartsRequest]]]]})

(dwim/defdwim ->ListParts
  {:facade    gcp.storage.multipart-upload/list-parts
   :cmd       :gcp.storage.multipart-upload.core/ListParts
   :returns   {:schema :gcp.storage.multipartupload.model/ListPartsResponse}
   :arities   ListParts-arities
   :normalize (fn [{:keys [cmd client listPartsRequest]}]
                (or (some-> cmd (assoc :op :gcp.storage.multipart-upload.core/ListParts))
                    (cond-> {:op :gcp.storage.multipart-upload.core/ListParts
                             :listPartsRequest listPartsRequest}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.storage.multipart-upload.core/ListParts [{c :client :keys [listPartsRequest]}]
  (let [cli (client c)
        response (.listParts cli (ListPartsRequest/from-edn listPartsRequest))]
    (ListPartsResponse/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UploadPart

(def ^:private UploadPart-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage.multipart-upload.core/UploadPart]]]]
   2 [:altn
      [:params [:catn [:request :gcp.storage.multipartupload.model/UploadPartRequest] [:requestBody :gcp.storage/RequestBody]]]]
   3 [:altn
      [:client-params [:catn [:client :gcp.storage.multipart-upload.core/client] [:request :gcp.storage.multipartupload.model/UploadPartRequest] [:requestBody :gcp.storage/RequestBody]]]]})

(dwim/defdwim ->UploadPart
  {:facade    gcp.storage.multipart-upload/upload-part
   :cmd       :gcp.storage.multipart-upload.core/UploadPart
   :returns   {:schema :gcp.storage.multipartupload.model/UploadPartResponse}
   :arities   UploadPart-arities
   :normalize (fn [{:keys [cmd client request requestBody]}]
                (or (some-> cmd (assoc :op :gcp.storage.multipart-upload.core/UploadPart))
                    (cond-> {:op :gcp.storage.multipart-upload.core/UploadPart
                             :request request
                             :requestBody requestBody}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.storage.multipart-upload.core/UploadPart [{c :client :keys [request requestBody]}]
  (let [cli (client c)
        response (.uploadPart cli (UploadPartRequest/from-edn request) (RequestBody/from-edn requestBody))]
    (UploadPartResponse/to-edn response)))
