;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.ListSandboxEnvironmentTemplatesResponse
  {:doc "Response for listing sandbox templates."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.ListSandboxEnvironmentTemplatesResponse"
   :gcp.dev/certification
     {:base-seed 1798888671049
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888671049 :standard 1798888671050 :stress 1798888671051}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:51.080155695Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.agentplatform.types.SandboxEnvironmentTemplate :as
             SandboxEnvironmentTemplate]
            [gcp.genai.types.HttpResponse :as HttpResponse]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            ListSandboxEnvironmentTemplatesResponse
            ListSandboxEnvironmentTemplatesResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListSandboxEnvironmentTemplatesResponse from-edn
  [arg]
  (global/strict!
    :gcp.agentplatform.types/ListSandboxEnvironmentTemplatesResponse
    arg
    :from-edn)
  (let [builder (ListSandboxEnvironmentTemplatesResponse/builder)]
    (when (some? (get arg :nextPageToken))
      (.nextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :sandboxEnvironmentTemplates))
      (.sandboxEnvironmentTemplates builder
                                    (mapv SandboxEnvironmentTemplate/from-edn
                                      (get arg :sandboxEnvironmentTemplates))))
    (when (some? (get arg :sdkHttpResponse))
      (.sdkHttpResponse builder
                        (HttpResponse/from-edn (get arg :sdkHttpResponse))))
    (.build builder)))

(defn to-edn
  [^ListSandboxEnvironmentTemplatesResponse arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.nextPageToken arg))
                  (assoc :nextPageToken
                    (when (.isPresent (.nextPageToken arg))
                      (.get (.nextPageToken arg))))
                (.isPresent (.sandboxEnvironmentTemplates arg))
                  (assoc :sandboxEnvironmentTemplates
                    (when (.isPresent (.sandboxEnvironmentTemplates arg))
                      (mapv SandboxEnvironmentTemplate/to-edn
                        (.get (.sandboxEnvironmentTemplates arg)))))
                (.isPresent (.sdkHttpResponse arg))
                  (assoc :sdkHttpResponse
                    (when (.isPresent (.sdkHttpResponse arg))
                      (HttpResponse/to-edn (.get (.sdkHttpResponse arg))))))]
      (global/strict!
        :gcp.agentplatform.types/ListSandboxEnvironmentTemplatesResponse
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Response for listing sandbox templates.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/ListSandboxEnvironmentTemplatesResponse}
   [:nextPageToken
    {:optional true,
     :doc
       "Setter for nextPageToken.\n\nnextPageToken: A token, which can be sent as\nListSandboxEnvironmentTemplatesRequest.page_token to retrieve the next page. Absence of this\nfield indicates there are no subsequent pages."}
    [:string {:min 1, :gen/max 1}]]
   [:sandboxEnvironmentTemplates
    {:optional true,
     :doc
       "Setter for sandboxEnvironmentTemplates.\n\nsandboxEnvironmentTemplates: The SandboxEnvironmentTemplates matching the request."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.agentplatform.types/SandboxEnvironmentTemplate]]
   [:sdkHttpResponse
    {:optional true,
     :doc
       "Setter for sdkHttpResponse.\n\nsdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]])

(global/include-registry!
  "gcp.agentplatform.types.ListSandboxEnvironmentTemplatesResponse"
  {:gcp.agentplatform.types/ListSandboxEnvironmentTemplatesResponse schema})