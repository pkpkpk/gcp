;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.UpdateInstanceRequest
  {:doc
     "<pre>\nA request message for Instances.Update. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.UpdateInstanceRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.UpdateInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798810105366
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810105366 :standard 1798810105367 :stress 1798810105368}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:25.479772331Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.Instance :as Instance]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 UpdateInstanceRequest
            UpdateInstanceRequest$Builder UpdateInstanceRequest$MinimalAction
            UpdateInstanceRequest$MostDisruptiveAllowedAction]))

(declare from-edn
         to-edn
         MinimalAction-from-edn
         MinimalAction-to-edn
         MostDisruptiveAllowedAction-from-edn
         MostDisruptiveAllowedAction-to-edn)

(def MinimalAction-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nSpecifies the action to take when updating an instance even if the\nupdated properties do not require it. If not specified, then\nCompute Engine acts based on the minimum action that the updated\nproperties require.\nAdditional supported values which may be not listed in the enum directly due to technical reasons:\nINVALID\nNO_EFFECT\nREFRESH\nRESTART\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.UpdateInstanceRequest.MinimalAction}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/UpdateInstanceRequest.MinimalAction}
   "UNDEFINED_MINIMAL_ACTION"])

(def MostDisruptiveAllowedAction-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nSpecifies the most disruptive action that can be taken on the instance\nas part of the update. Compute Engine returns an error if the\ninstance properties require a more disruptive action as part of the\ninstance update. Valid options from lowest to highest are\nNO_EFFECT, REFRESH, and RESTART.\nAdditional supported values which may be not listed in the enum directly due to technical reasons:\nINVALID\nNO_EFFECT\nREFRESH\nRESTART\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.UpdateInstanceRequest.MostDisruptiveAllowedAction}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/UpdateInstanceRequest.MostDisruptiveAllowedAction}
   "UNDEFINED_MOST_DISRUPTIVE_ALLOWED_ACTION"])

(defn ^UpdateInstanceRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/UpdateInstanceRequest arg :from-edn)
  (let [builder (UpdateInstanceRequest/newBuilder)]
    (when (some? (get arg :discardLocalSsd))
      (.setDiscardLocalSsd builder (get arg :discardLocalSsd)))
    (when (some? (get arg :instance))
      (.setInstance builder (get arg :instance)))
    (when (some? (get arg :instanceResource))
      (.setInstanceResource builder
                            (Instance/from-edn (get arg :instanceResource))))
    (when (some? (get arg :minimalAction))
      (.setMinimalAction builder (get arg :minimalAction)))
    (when (some? (get arg :mostDisruptiveAllowedAction))
      (.setMostDisruptiveAllowedAction builder
                                       (get arg :mostDisruptiveAllowedAction)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^UpdateInstanceRequest arg]
  (when arg
    (let [res (cond-> {:instance (.getInstance arg),
                       :instanceResource (Instance/to-edn (.getInstanceResource
                                                            arg)),
                       :project (.getProject arg),
                       :zone (.getZone arg)}
                (.hasDiscardLocalSsd arg) (assoc :discardLocalSsd
                                            (.getDiscardLocalSsd arg))
                (.hasMinimalAction arg) (assoc :minimalAction
                                          (.getMinimalAction arg))
                (.hasMostDisruptiveAllowedAction arg)
                  (assoc :mostDisruptiveAllowedAction
                    (.getMostDisruptiveAllowedAction arg))
                (.hasRequestId arg) (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.compute.v1/UpdateInstanceRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA request message for Instances.Update. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.UpdateInstanceRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/UpdateInstanceRequest}
   [:discardLocalSsd
    {:optional true,
     :getter-doc
       "<pre>\nWhether to discard local SSDs from the instance during restart\ndefault value is false.\n</pre>\n\n<code>optional bool discard_local_ssd = 319517903;</code>\n\n@return The discardLocalSsd.",
     :setter-doc
       "<pre>\nWhether to discard local SSDs from the instance during restart\ndefault value is false.\n</pre>\n\n<code>optional bool discard_local_ssd = 319517903;</code>\n\n@param value The discardLocalSsd to set.\n@return This builder for chaining."}
    :boolean]
   [:instance
    {:getter-doc
       "<pre>\nName of the instance resource to update.\n</pre>\n\n<code>string instance = 18257045 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The instance.",
     :setter-doc
       "<pre>\nName of the instance resource to update.\n</pre>\n\n<code>string instance = 18257045 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The instance to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:instanceResource
    {:getter-doc
       "<pre>\nThe body resource for this request\n</pre>\n\n<code>\n.google.cloud.compute.v1.Instance instance_resource = 215988344 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The instanceResource.",
     :setter-doc
       "<pre>\nThe body resource for this request\n</pre>\n\n<code>\n.google.cloud.compute.v1.Instance instance_resource = 215988344 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.compute.v1/Instance]
   [:minimalAction
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the action to take when updating an instance even if the\nupdated properties do not require it. If not specified, then\nCompute Engine acts based on the minimum action that the updated\nproperties require.\nCheck the MinimalAction enum for the list of possible values.\n</pre>\n\n<code>optional string minimal_action = 270567060;</code>\n\n@return The minimalAction.",
     :setter-doc
       "<pre>\nSpecifies the action to take when updating an instance even if the\nupdated properties do not require it. If not specified, then\nCompute Engine acts based on the minimum action that the updated\nproperties require.\nCheck the MinimalAction enum for the list of possible values.\n</pre>\n\n<code>optional string minimal_action = 270567060;</code>\n\n@param value The minimalAction to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:mostDisruptiveAllowedAction
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the most disruptive action that can be taken on the instance\nas part of the update. Compute Engine returns an error if the\ninstance properties require a more disruptive action as part of the\ninstance update. Valid options from lowest to highest are\nNO_EFFECT, REFRESH, and RESTART.\nCheck the MostDisruptiveAllowedAction enum for the list of possible values.\n</pre>\n\n<code>optional string most_disruptive_allowed_action = 66103053;</code>\n\n@return The mostDisruptiveAllowedAction.",
     :setter-doc
       "<pre>\nSpecifies the most disruptive action that can be taken on the instance\nas part of the update. Compute Engine returns an error if the\ninstance properties require a more disruptive action as part of the\ninstance update. Valid options from lowest to highest are\nNO_EFFECT, REFRESH, and RESTART.\nCheck the MostDisruptiveAllowedAction enum for the list of possible values.\n</pre>\n\n<code>optional string most_disruptive_allowed_action = 66103053;</code>\n\n@param value The mostDisruptiveAllowedAction to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:project
    {:getter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>\nstring project = 227560217 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"project\"];\n</code>\n\n@return The project.",
     :setter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>\nstring project = 227560217 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"project\"];\n</code>\n\n@param value The project to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nAn optional request ID to identify requests. Specify a unique request ID so\nthat if you must retry your request, the server will know to ignore the\nrequest if it has already been completed.\n\nFor example, consider a situation where you make an initial request and\nthe request times out. If you make the request again with the same\nrequest ID, the server can check if original operation with the same\nrequest ID was received, and if so, will ignore the second request. This\nprevents clients from accidentally creating duplicate commitments.\n\nThe request ID must be\na valid UUID with the exception that zero UUID is not supported\n(00000000-0000-0000-0000-000000000000).\n</pre>\n\n<code>optional string request_id = 37109963;</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nAn optional request ID to identify requests. Specify a unique request ID so\nthat if you must retry your request, the server will know to ignore the\nrequest if it has already been completed.\n\nFor example, consider a situation where you make an initial request and\nthe request times out. If you make the request again with the same\nrequest ID, the server can check if original operation with the same\nrequest ID was received, and if so, will ignore the second request. This\nprevents clients from accidentally creating duplicate commitments.\n\nThe request ID must be\na valid UUID with the exception that zero UUID is not supported\n(00000000-0000-0000-0000-000000000000).\n</pre>\n\n<code>optional string request_id = 37109963;</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:zone
    {:getter-doc
       "<pre>\nThe name of the zone for this request.\n</pre>\n\n<code>\nstring zone = 3744684 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"zone\"];\n</code>\n\n@return The zone.",
     :setter-doc
       "<pre>\nThe name of the zone for this request.\n</pre>\n\n<code>\nstring zone = 3744684 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"zone\"];\n</code>\n\n@param value The zone to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.UpdateInstanceRequest"
  {:gcp.compute.v1/UpdateInstanceRequest schema,
   :gcp.compute.v1/UpdateInstanceRequest.MinimalAction MinimalAction-schema,
   :gcp.compute.v1/UpdateInstanceRequest.MostDisruptiveAllowedAction
     MostDisruptiveAllowedAction-schema})