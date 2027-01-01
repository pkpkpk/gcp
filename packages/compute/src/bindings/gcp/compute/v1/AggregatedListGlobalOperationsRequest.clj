;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.AggregatedListGlobalOperationsRequest
  {:doc
     "<pre>\nA request message for GlobalOperations.AggregatedList. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AggregatedListGlobalOperationsRequest}"
   :file-git-sha "e250d1a16e480b91630553dcc8bf9ac823db5b6a"
   :fqcn "com.google.cloud.compute.v1.AggregatedListGlobalOperationsRequest"
   :gcp.dev/certification
     {:base-seed 1798810099944
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810099944 :standard 1798810099945 :stress 1798810099946}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:19.949378794Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let long some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 AggregatedListGlobalOperationsRequest
            AggregatedListGlobalOperationsRequest$Builder]))

(declare from-edn to-edn)

(defn ^AggregatedListGlobalOperationsRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/AggregatedListGlobalOperationsRequest
                  arg
                  :from-edn)
  (let [builder (AggregatedListGlobalOperationsRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :includeAllScopes))
      (.setIncludeAllScopes builder (get arg :includeAllScopes)))
    (when (some? (get arg :maxResults))
      (.setMaxResults builder (int (get arg :maxResults))))
    (when (some? (get arg :orderBy)) (.setOrderBy builder (get arg :orderBy)))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :serviceProjectNumber))
      (.setServiceProjectNumber builder (long (get arg :serviceProjectNumber))))
    (.build builder)))

(defn to-edn
  [^AggregatedListGlobalOperationsRequest arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg)}
                (.hasFilter arg) (assoc :filter (.getFilter arg))
                (.hasIncludeAllScopes arg) (assoc :includeAllScopes
                                             (.getIncludeAllScopes arg))
                (.hasMaxResults arg) (assoc :maxResults (.getMaxResults arg))
                (.hasOrderBy arg) (assoc :orderBy (.getOrderBy arg))
                (.hasPageToken arg) (assoc :pageToken (.getPageToken arg))
                (.hasServiceProjectNumber arg)
                  (assoc :serviceProjectNumber (.getServiceProjectNumber arg)))]
      (global/strict! :gcp.compute.v1/AggregatedListGlobalOperationsRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA request message for GlobalOperations.AggregatedList. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AggregatedListGlobalOperationsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/AggregatedListGlobalOperationsRequest}
   [:filter
    {:optional true,
     :getter-doc
       "<pre>\nA filter expression that filters resources listed in the response. Most\nCompute resources support two types of filter expressions:\nexpressions that support regular expressions and expressions that follow\nAPI improvement proposal AIP-160.\nThese two types of filter expressions cannot be mixed in one request.\n\nIf you want to use AIP-160, your expression must specify the field name, an\noperator, and the value that you want to use for filtering. The value\nmust be a string, a number, or a boolean. The operator\nmust be either `=`, `!=`, `&gt;`, `&lt;`, `&lt;=`, `&gt;=` or `:`.\n\nFor example, if you are filtering Compute Engine instances, you can\nexclude instances named `example-instance` by specifying\n`name != example-instance`.\n\nThe `:*` comparison can be used to test whether a key has been defined.\nFor example, to find all objects with `owner` label use:\n```\nlabels.owner:*\n```\n\nYou can also filter nested fields. For example, you could specify\n`scheduling.automaticRestart = false` to include instances only\nif they are not scheduled for automatic restarts. You can use filtering\non nested fields to filter based onresource labels.\n\nTo filter on multiple expressions, provide each separate expression within\nparentheses. For example:\n```\n(scheduling.automaticRestart = true)\n(cpuPlatform = \"Intel Skylake\")\n```\nBy default, each expression is an `AND` expression. However, you\ncan include `AND` and `OR` expressions explicitly.\nFor example:\n```\n(cpuPlatform = \"Intel Skylake\") OR\n(cpuPlatform = \"Intel Broadwell\") AND\n(scheduling.automaticRestart = true)\n```\n\nIf you want to use a regular expression, use the `eq` (equal) or `ne`\n(not equal) operator against a single un-parenthesized expression with or\nwithout quotes or against multiple parenthesized expressions. Examples:\n\n`fieldname eq unquoted literal`\n`fieldname eq 'single quoted literal'`\n`fieldname eq \"double quoted literal\"`\n`(fieldname1 eq literal) (fieldname2 ne \"literal\")`\n\nThe literal value is interpreted as a regular expression using GoogleRE2 library syntax.\nThe literal value must match the entire field.\n\nFor example, to filter for instances that do not end with name \"instance\",\nyou would use `name ne .*instance`.\n\nYou cannot combine constraints on multiple fields using regular\nexpressions.\n</pre>\n\n<code>optional string filter = 336120696;</code>\n\n@return The filter.",
     :setter-doc
       "<pre>\nA filter expression that filters resources listed in the response. Most\nCompute resources support two types of filter expressions:\nexpressions that support regular expressions and expressions that follow\nAPI improvement proposal AIP-160.\nThese two types of filter expressions cannot be mixed in one request.\n\nIf you want to use AIP-160, your expression must specify the field name, an\noperator, and the value that you want to use for filtering. The value\nmust be a string, a number, or a boolean. The operator\nmust be either `=`, `!=`, `&gt;`, `&lt;`, `&lt;=`, `&gt;=` or `:`.\n\nFor example, if you are filtering Compute Engine instances, you can\nexclude instances named `example-instance` by specifying\n`name != example-instance`.\n\nThe `:*` comparison can be used to test whether a key has been defined.\nFor example, to find all objects with `owner` label use:\n```\nlabels.owner:*\n```\n\nYou can also filter nested fields. For example, you could specify\n`scheduling.automaticRestart = false` to include instances only\nif they are not scheduled for automatic restarts. You can use filtering\non nested fields to filter based onresource labels.\n\nTo filter on multiple expressions, provide each separate expression within\nparentheses. For example:\n```\n(scheduling.automaticRestart = true)\n(cpuPlatform = \"Intel Skylake\")\n```\nBy default, each expression is an `AND` expression. However, you\ncan include `AND` and `OR` expressions explicitly.\nFor example:\n```\n(cpuPlatform = \"Intel Skylake\") OR\n(cpuPlatform = \"Intel Broadwell\") AND\n(scheduling.automaticRestart = true)\n```\n\nIf you want to use a regular expression, use the `eq` (equal) or `ne`\n(not equal) operator against a single un-parenthesized expression with or\nwithout quotes or against multiple parenthesized expressions. Examples:\n\n`fieldname eq unquoted literal`\n`fieldname eq 'single quoted literal'`\n`fieldname eq \"double quoted literal\"`\n`(fieldname1 eq literal) (fieldname2 ne \"literal\")`\n\nThe literal value is interpreted as a regular expression using GoogleRE2 library syntax.\nThe literal value must match the entire field.\n\nFor example, to filter for instances that do not end with name \"instance\",\nyou would use `name ne .*instance`.\n\nYou cannot combine constraints on multiple fields using regular\nexpressions.\n</pre>\n\n<code>optional string filter = 336120696;</code>\n\n@param value The filter to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:includeAllScopes
    {:optional true,
     :getter-doc
       "<pre>\nIndicates whether every visible scope for each scope type (zone, region,\nglobal) should be included in the response. For new resource types added\nafter this field, the flag has no effect as new resource types will always\ninclude every visible scope for each scope type in response. For resource\ntypes which predate this field, if this flag is omitted or false, only\nscopes of the scope types where the resource type is expected to be found\nwill be included.\n</pre>\n\n<code>optional bool include_all_scopes = 391327988;</code>\n\n@return The includeAllScopes.",
     :setter-doc
       "<pre>\nIndicates whether every visible scope for each scope type (zone, region,\nglobal) should be included in the response. For new resource types added\nafter this field, the flag has no effect as new resource types will always\ninclude every visible scope for each scope type in response. For resource\ntypes which predate this field, if this flag is omitted or false, only\nscopes of the scope types where the resource type is expected to be found\nwill be included.\n</pre>\n\n<code>optional bool include_all_scopes = 391327988;</code>\n\n@param value The includeAllScopes to set.\n@return This builder for chaining."}
    :boolean]
   [:maxResults
    {:optional true,
     :getter-doc
       "<pre>\nThe maximum number of results per page that should be returned.\nIf the number of available results is larger than `maxResults`,\nCompute Engine returns a `nextPageToken` that can be used to get\nthe next page of results in subsequent list requests. Acceptable values are\n`0` to `500`, inclusive. (Default: `500`)\n</pre>\n\n<code>optional uint32 max_results = 54715419;</code>\n\n@return The maxResults.",
     :setter-doc
       "<pre>\nThe maximum number of results per page that should be returned.\nIf the number of available results is larger than `maxResults`,\nCompute Engine returns a `nextPageToken` that can be used to get\nthe next page of results in subsequent list requests. Acceptable values are\n`0` to `500`, inclusive. (Default: `500`)\n</pre>\n\n<code>optional uint32 max_results = 54715419;</code>\n\n@param value The maxResults to set.\n@return This builder for chaining."}
    :i32]
   [:orderBy
    {:optional true,
     :getter-doc
       "<pre>\nSorts list results by a certain order. By default, results\nare returned in alphanumerical order based on the resource name.\n\nYou can also sort results in descending order based on the creation\ntimestamp using `orderBy=\"creationTimestamp desc\"`. This sorts\nresults based on the `creationTimestamp` field in\nreverse chronological order (newest result first). Use this to sort\nresources like operations so that the newest operation is returned first.\n\nCurrently, only sorting by `name` or\n`creationTimestamp desc` is supported.\n</pre>\n\n<code>optional string order_by = 160562920;</code>\n\n@return The orderBy.",
     :setter-doc
       "<pre>\nSorts list results by a certain order. By default, results\nare returned in alphanumerical order based on the resource name.\n\nYou can also sort results in descending order based on the creation\ntimestamp using `orderBy=\"creationTimestamp desc\"`. This sorts\nresults based on the `creationTimestamp` field in\nreverse chronological order (newest result first). Use this to sort\nresources like operations so that the newest operation is returned first.\n\nCurrently, only sorting by `name` or\n`creationTimestamp desc` is supported.\n</pre>\n\n<code>optional string order_by = 160562920;</code>\n\n@param value The orderBy to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies a page token to use. Set `pageToken` to the\n`nextPageToken` returned by a previous list request to get\nthe next page of results.\n</pre>\n\n<code>optional string page_token = 19994697;</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nSpecifies a page token to use. Set `pageToken` to the\n`nextPageToken` returned by a previous list request to get\nthe next page of results.\n</pre>\n\n<code>optional string page_token = 19994697;</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:project
    {:getter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>string project = 227560217 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The project.",
     :setter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>string project = 227560217 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The project to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:serviceProjectNumber
    {:optional true,
     :getter-doc
       "<pre>\nThe Shared VPC service project id or service project number for which\naggregated list request is invoked for subnetworks list-usable api.\n</pre>\n\n<code>optional int64 service_project_number = 316757497;</code>\n\n@return The serviceProjectNumber.",
     :setter-doc
       "<pre>\nThe Shared VPC service project id or service project number for which\naggregated list request is invoked for subnetworks list-usable api.\n</pre>\n\n<code>optional int64 service_project_number = 316757497;</code>\n\n@param value The serviceProjectNumber to set.\n@return This builder for chaining."}
    :i64]])

(global/include-registry! "gcp.compute.v1.AggregatedListGlobalOperationsRequest"
                          {:gcp.compute.v1/AggregatedListGlobalOperationsRequest
                             schema})