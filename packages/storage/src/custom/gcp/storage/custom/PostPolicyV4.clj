(ns gcp.storage.custom.PostPolicyV4
  {:fqcn "com.google.cloud.storage.PostPolicyV4"}
  (:require [gcp.global :as g])
  (:import (com.google.cloud.storage
             PostPolicyV4
             PostPolicyV4$ConditionV4
             PostPolicyV4$ConditionV4Type
             PostPolicyV4$PostConditionsV4
             PostPolicyV4$PostFieldsV4
             PostPolicyV4$PostPolicyV4Document)))

(def ^:private string-map-schema
  [:map-of [:or 'simple-keyword? [:string {:min 1}]] :string])

(def ConditionV4Type-schema
  [:enum
   {:closed true
    :gcp/key :gcp.storage/PostPolicyV4.ConditionV4Type}
   "MATCHES" "STARTS_WITH" "CONTENT_LENGTH_RANGE"])

(def ConditionV4-schema
  [:or
   {:gcp/key :gcp.storage/PostPolicyV4.ConditionV4}
   [:map {:closed true}
    [:type [:= "CONTENT_LENGTH_RANGE"]]
    [:min :int]
    [:max :int]]
   [:map {:closed true}
    [:type [:enum "MATCHES" "STARTS_WITH"]]
    [:field [:enum "acl" "bucket" "cache-control" "content-disposition"
             "content-encoding" "content-type" "key" "success_action_redirect"]]
    [:value :string]]
   [:map {:closed true}
    [:type {:optional true} [:= "MATCHES"]]
    [:field [:= "expires"]]
    [:value [:or :string :int]]]
   [:map {:closed true}
    [:type {:optional true} [:= "MATCHES"]]
    [:field [:= "success_action_status"]]
    [:value :int]]])

(def PostFieldsV4-schema
  [:or
   {:gcp/key :gcp.storage/PostPolicyV4.PostFieldsV4}
   (g/instance-schema com.google.cloud.storage.PostPolicyV4$PostFieldsV4)
   [:map {:closed true}
    [:fieldsMap string-map-schema]]
   [:and
    [:map {:closed true}
     [:acl {:optional true} :string]
     [:cacheControl {:optional true} :string]
     [:contentDisposition {:optional true} :string]
     [:contentEncoding {:optional true} :string]
     [:contentType {:optional true} :string]
     [:expires {:optional true} :string]
     [:successActionRedirect {:optional true} :string]
     [:successActionStatus {:optional true} :int]
     [:customMetadata {:optional true} string-map-schema]]
    ;; Reject empty {} so PostFieldsV4 stays disjoint from Storage.PostPolicyV4Option in dwim arities.
    [:fn {:error/message "must specify at least one PostFieldsV4 field"} '(fn [m] (boolean (seq m)))]]])

(def PostConditionsV4-schema
  [:or
   {:gcp/key :gcp.storage/PostPolicyV4.PostConditionsV4}
   (g/instance-schema com.google.cloud.storage.PostPolicyV4$PostConditionsV4)
   [:map {:closed true}
    [:conditions [:sequential [:ref :gcp.storage/PostPolicyV4.ConditionV4]]]]
   [:sequential {:min 1} [:ref :gcp.storage/PostPolicyV4.ConditionV4]]])

(def PostPolicyV4Document-schema
  [:or
   {:gcp/key :gcp.storage/PostPolicyV4.PostPolicyV4Document}
   (g/instance-schema com.google.cloud.storage.PostPolicyV4$PostPolicyV4Document)
   [:map {:closed true}
    [:expiration :string]
    [:conditions [:ref :gcp.storage/PostPolicyV4.PostConditionsV4]]]])

(def schema
  [:or
   {:gcp/key :gcp.storage/PostPolicyV4}
   (g/instance-schema com.google.cloud.storage.PostPolicyV4)
   [:map {:closed true}
    [:url [:re #"^https?://.+"]]
    [:fields string-map-schema]]])

(defn- stringify-map [m]
  (into {} (map (fn [[k v]] [(name k) v])) m))

(defn- keywordize-map [m]
  (into {} (map (fn [[k v]] [(keyword k) v])) m))

(defn ConditionV4-to-edn
  [^PostPolicyV4$ConditionV4 arg]
  (when arg
    (cond
      (= PostPolicyV4$ConditionV4Type/CONTENT_LENGTH_RANGE (.type arg))
      {:type "CONTENT_LENGTH_RANGE"
       :min  (Integer/parseInt (.operand1 arg))
       :max  (Integer/parseInt (.operand2 arg))}

      (= "success_action_status" (.operand1 arg))
      {:type  (.name (.type arg))
       :field "success_action_status"
       :value (Integer/parseInt (.operand2 arg))}

      :else
      {:type  (.name (.type arg))
       :field (.operand1 arg)
       :value (.operand2 arg)})))

(defn ^PostPolicyV4$PostFieldsV4 PostFieldsV4-from-edn
  [arg]
  (when (some? arg)
    (g/strict! :gcp.storage/PostPolicyV4.PostFieldsV4 arg)
    (cond
      (instance? PostPolicyV4$PostFieldsV4 arg)
      arg

      (contains? arg :fieldsMap)
      (PostPolicyV4$PostFieldsV4/of ^java.util.Map (stringify-map (:fieldsMap arg)))

      :else
      (let [builder (PostPolicyV4$PostFieldsV4/newBuilder)]
        (some->> (:acl arg) (.setAcl builder))
        (some->> (:cacheControl arg) (.setCacheControl builder))
        (some->> (:contentDisposition arg) (.setContentDisposition builder))
        (some->> (:contentEncoding arg) (.setContentEncoding builder))
        (some->> (:contentType arg) (.setContentType builder))
        (some->> (:expires arg) (.setExpires builder))
        (some->> (:successActionRedirect arg) (.setSuccessActionRedirect builder))
        (when-some [status (:successActionStatus arg)]
          (.setSuccessActionStatus builder (int status)))
        (doseq [[k v] (:customMetadata arg)]
          (.setCustomMetadataField builder (name k) v))
        (.build builder)))))

(defn PostFieldsV4-to-edn
  [^PostPolicyV4$PostFieldsV4 arg]
  (when arg
    {:fieldsMap (keywordize-map (.getFieldsMap arg))}))

(defn ^PostPolicyV4$PostConditionsV4 PostConditionsV4-from-edn
  [arg]
  (when (some? arg)
    (g/strict! :gcp.storage/PostPolicyV4.PostConditionsV4 arg)
    (if (instance? PostPolicyV4$PostConditionsV4 arg)
      arg
      (let [conditions (if (map? arg) (:conditions arg) arg)
            builder    (PostPolicyV4$PostConditionsV4/newBuilder)]
        (doseq [{:keys [type field value min max]} conditions]
          (if (= "CONTENT_LENGTH_RANGE" type)
            (.addContentLengthRangeCondition builder (int min) (int max))
            (let [ctype (some-> type PostPolicyV4$ConditionV4Type/valueOf)]
              (case field
                "acl"                     (.addAclCondition builder ctype value)
                "bucket"                  (.addBucketCondition builder ctype value)
                "cache-control"           (.addCacheControlCondition builder ctype value)
                "content-disposition"     (.addContentDispositionCondition builder ctype value)
                "content-encoding"        (.addContentEncodingCondition builder ctype value)
                "content-type"            (.addContentTypeCondition builder ctype value)
                "key"                     (.addKeyCondition builder ctype value)
                "success_action_redirect" (.addSuccessActionRedirectUrlCondition builder ctype value)
                "expires"                 (if (string? value)
                                            (.addExpiresCondition builder ^String value)
                                            (.addExpiresCondition builder (long value)))
                "success_action_status"   (.addSuccessActionStatusCondition builder (int value))))))
        (.build builder)))))

(defn PostConditionsV4-to-edn
  [^PostPolicyV4$PostConditionsV4 arg]
  (when arg
    {:conditions (mapv ConditionV4-to-edn (.getConditions arg))}))

(defn ^PostPolicyV4$PostPolicyV4Document PostPolicyV4Document-from-edn
  [arg]
  (when (some? arg)
    (g/strict! :gcp.storage/PostPolicyV4.PostPolicyV4Document arg)
    (if (instance? PostPolicyV4$PostPolicyV4Document arg)
      arg
      (PostPolicyV4$PostPolicyV4Document/of
        (:expiration arg)
        (PostConditionsV4-from-edn (:conditions arg))))))

(defn ^PostPolicyV4 from-edn
  [arg]
  (when (some? arg)
    (g/strict! :gcp.storage/PostPolicyV4 arg)
    (if (instance? PostPolicyV4 arg)
      arg
      (PostPolicyV4/of (:url arg) ^java.util.Map (stringify-map (:fields arg))))))

(defn to-edn
  [^PostPolicyV4 arg]
  (when arg
    {:url    (.getUrl arg)
     :fields (keywordize-map (.getFields arg))}))

(g/include-registry!
  "gcp.storage.custom.PostPolicyV4"
  {:gcp.storage/PostPolicyV4                      schema
   :gcp.storage/PostPolicyV4.PostFieldsV4         PostFieldsV4-schema
   :gcp.storage/PostPolicyV4.PostConditionsV4     PostConditionsV4-schema
   :gcp.storage/PostPolicyV4.ConditionV4Type      ConditionV4Type-schema
   :gcp.storage/PostPolicyV4.ConditionV4          ConditionV4-schema
   :gcp.storage/PostPolicyV4.PostPolicyV4Document PostPolicyV4Document-schema})
