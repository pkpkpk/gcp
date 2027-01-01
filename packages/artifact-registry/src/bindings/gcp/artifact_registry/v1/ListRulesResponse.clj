;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListRulesResponse
  {:doc
     "<pre>\nThe response from listing rules.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListRulesResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListRulesResponse"
   :gcp.dev/certification
     {:base-seed 1798637251268
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637251268 :standard 1798637251269 :stress 1798637251270}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:31.277494208Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.artifact-registry.v1.Rule :as Rule]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListRulesResponse
            ListRulesResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListRulesResponse from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListRulesResponse arg :from-edn)
  (let [builder (ListRulesResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :rules))
      (.addAllRules builder (mapv Rule/from-edn (get arg :rules))))
    (.build builder)))

(defn to-edn
  [^ListRulesResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getRulesList arg))
                  (assoc :rules (mapv Rule/to-edn (.getRulesList arg))))]
      (global/strict! :gcp.artifact-registry.v1/ListRulesResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe response from listing rules.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListRulesResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListRulesResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nThe token to retrieve the next page of rules, or empty if there are no\nmore rules to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nThe token to retrieve the next page of rules, or empty if there are no\nmore rules to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:rules
    {:optional true,
     :getter-doc
       "<pre>\nThe rules returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.Rule rules = 1;</code>",
     :setter-doc
       "<pre>\nThe rules returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.Rule rules = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/Rule]]])

(global/include-registry! "gcp.artifact-registry.v1.ListRulesResponse"
                          {:gcp.artifact-registry.v1/ListRulesResponse schema})