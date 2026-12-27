;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.AnswerQueryResponse
  {:doc
     "<pre>\nResponse message for\n[DeveloperKnowledge.AnswerQuery][google.developers.knowledge.v1.DeveloperKnowledge.AnswerQuery].\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.AnswerQueryResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.developers.knowledge.v1.AnswerQueryResponse"
   :gcp.dev/certification
     {:base-seed 1798405060395
      :manifest "048ee4b0-fd83-5119-bc12-9fa0ae8c6ef5"
      :passed-stages
        {:smoke 1798405060395 :standard 1798405060396 :stress 1798405060397}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:57:42.612661643Z"}}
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
  {:post [(global/strict! :gcp.developer-knowledge.v1/AnswerQueryResponse
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.hasAnswer arg) (assoc :answer (Answer/to-edn (.getAnswer arg))))))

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