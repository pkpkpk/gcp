;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.AnswerQueryResponse
  {:doc
     "<pre>\nResponse message for\n[DeveloperKnowledge.AnswerQuery][google.developers.knowledge.v1.DeveloperKnowledge.AnswerQuery].\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.AnswerQueryResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.developers.knowledge.v1.AnswerQueryResponse"
   :gcp.dev/certification
     {:base-seed 1798637255346
      :manifest "048ee4b0-fd83-5119-bc12-9fa0ae8c6ef5"
      :passed-stages
        {:smoke 1798637255346 :standard 1798637255347 :stress 1798637255348}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:35.360122329Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.developer-knowledge.v1.Answer :as Answer]
            [gcp.global :as global])
  (:import [com.google.developers.knowledge.v1 AnswerQueryResponse
            AnswerQueryResponse$Builder]))

(declare from-edn to-edn)

(defn ^AnswerQueryResponse from-edn
  [arg]
  (global/strict! :gcp.developer-knowledge.v1/AnswerQueryResponse arg :from-edn)
  (let [builder (AnswerQueryResponse/newBuilder)]
    (when (some? (get arg :answer))
      (.setAnswer builder (Answer/from-edn (get arg :answer))))
    (.build builder)))

(defn to-edn
  [^AnswerQueryResponse arg]
  (when arg
    (let [res (cond-> {}
                (.hasAnswer arg) (assoc :answer
                                   (Answer/to-edn (.getAnswer arg))))]
      (global/strict! :gcp.developer-knowledge.v1/AnswerQueryResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for\n[DeveloperKnowledge.AnswerQuery][google.developers.knowledge.v1.DeveloperKnowledge.AnswerQuery].\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.AnswerQueryResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.developer-knowledge.v1/AnswerQueryResponse}
   [:answer
    {:optional true,
     :getter-doc
       "<pre>\nThe answer to the query.\n</pre>\n\n<code>.google.developers.knowledge.v1.Answer answer = 1;</code>\n\n@return The answer.",
     :setter-doc
       "<pre>\nThe answer to the query.\n</pre>\n\n<code>.google.developers.knowledge.v1.Answer answer = 1;</code>"}
    :gcp.developer-knowledge.v1/Answer]])

(global/include-registry! "gcp.developer-knowledge.v1.AnswerQueryResponse"
                          {:gcp.developer-knowledge.v1/AnswerQueryResponse
                             schema})