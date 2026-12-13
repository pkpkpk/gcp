;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.AnswerQueryResponse
  {:doc
     "<pre>\nResponse message for\n[DeveloperKnowledge.AnswerQuery][google.developers.knowledge.v1.DeveloperKnowledge.AnswerQuery].\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.AnswerQueryResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.developers.knowledge.v1.AnswerQueryResponse"
   :gcp.dev/certification
     {:base-seed 1797169755146
      :manifest "3e3b1b62-a116-5a3d-a366-d47cf5a317c4"
      :passed-stages
        {:smoke 1797169755146 :standard 1797169755147 :stress 1797169755148}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T13:49:15.955947692Z"}}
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