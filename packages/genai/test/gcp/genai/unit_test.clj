(ns gcp.genai.unit-test
  "Hermetic unit tests for gcp.genai (zero network, zero credentials required)."
  (:require
   [clojure.string :as string]
   [clojure.test :refer [deftest is testing]]
   [gcp.genai :as genai]
   [gcp.genai.async :as genai-async]
   [gcp.genai.batches :as batches]
   [gcp.genai.caches :as caches]
   [gcp.genai.chats :as chats]
   [gcp.genai.decisions :as decisions]
   [gcp.genai.decisions.core :as decisions-core]
   [gcp.genai.file-search-stores :as file-search-stores]
   [gcp.genai.files :as files]
   [gcp.genai.gaos.models.decisions.CreateDecisionRequest :as CreateDecisionRequest]
   [gcp.genai.gaos.models.decisions.CreateDecisionResponse :as CreateDecisionResponse]
   [gcp.genai.live :as live]
   [gcp.genai.local-tokenizer :as local-tokenizer]
   [gcp.genai.operations :as operations]
   [gcp.genai.tokens :as tokens]
   [gcp.genai.tunings :as tunings]
   [gcp.genai.types.BatchJobSource :as BatchJobSource]
   [gcp.genai.types.Content :as Content]
   [gcp.genai.types.CountTokensConfig :as CountTokensConfig]
   [gcp.genai.types.CreateBatchJobConfig :as CreateBatchJobConfig]
   [gcp.genai.types.EmbedContentConfig :as EmbedContentConfig]
   [gcp.genai.types.GenerateContentConfig :as GenerateContentConfig]
   [gcp.genai.types.InlinedRequest :as InlinedRequest]
   [gcp.genai.types.Part :as Part]))

(def all-genai-namespaces
  ['gcp.genai
   'gcp.genai.async
   'gcp.genai.batches
   'gcp.genai.caches
   'gcp.genai.chats
   'gcp.genai.decisions
   'gcp.genai.file-search-stores
   'gcp.genai.files
   'gcp.genai.live
   'gcp.genai.local-tokenizer
   'gcp.genai.operations
   'gcp.genai.tokens
   'gcp.genai.tunings])

(deftest discovery-metadata-test
  (testing "0-arg discover summary returns package metadata and populated ops/schemas counts"
    (let [s (genai/discover)]
      (is (map? s))
      (is (= 'gcp.genai (:package s)))
      (is (pos? (:ops-count s)))
      (is (pos? (:schemas-count s)))))
  (testing "discover :ops, :links, :schemas, :schema, :search"
    (let [ops (genai/discover :ops)]
      (is (map? ops))
      (is (contains? ops 'gcp.genai/generate-content))
      (is (contains? ops 'gcp.genai.decisions/create))
      (is (contains? ops 'gcp.genai.batches/create)))
    (let [links (genai/discover :links)]
      (is (map? links))
      (is (= 'gcp.genai (:package links)))
      (is (string? (:discovery-url links))))
    (let [schs (genai/discover :schemas "GenerateContent")]
      (is (vector? schs))
      (is (some #{:gcp.genai.types/GenerateContentConfig} schs)))
    (let [exp (genai/discover :schema :gcp.genai.types/GenerateContentConfig {:depth 2})]
      (is (map? exp))
      (is (contains? exp :maxOutputTokens))
      (is (contains? exp :systemInstruction)))
    (let [hits (genai/discover :search "batch")]
      (is (seq hits))))
  (testing "build-info returns a map with manifest metadata key"
    (let [bi (genai/build-info)]
      (is (map? bi))
      (is (contains? bi :gcp.genai/manifest)))))

(deftest decisions-round-trip-test
  (testing "->op-request handles Noul, Choice, Score questions and {:api-version \"v1beta\"}"
    (let [req {:model     "gemini-decision-1"
               :input     "Deletes a bucket permanently."
               :questions {:destructive
                           {:type         "noul"
                            :instructions "Is this destructive?"
                            :criteria     {:trueDescription  "Destroys data."
                                           :falseDescription "Non-destructive."}}
                           :semantics
                           {:type         "choice"
                            :instructions "Classify semantics."
                            :criteria     {:sync  "Synchronous blocking."
                                           :async "Asynchronous future."}}
                           :quality
                           {:type         "score"
                            :instructions "Rate clarity (0-2)."
                            :criteria     ["Poor" "Adequate" "Clear"]}}}
          op-req (decisions-core/->op-request req {:api-version "v1beta"})
          body   (CreateDecisionRequest/to-edn (.get (.body op-req)))]
      (is (instance? com.google.genai.gaos.models.operations.CreateDecisionRequest op-req))
      (is (.isPresent (.apiVersion op-req)))
      (is (= "v1beta" (.get (.apiVersion op-req))))
      (is (= "gemini-decision-1" (:model body)))
      (is (= #{"noul" "choice" "score"}
             (set (map :type (vals (:questions body))))))
      (is (every? #(string? (let [inst (:instructions %)]
                              (if (map? inst) (:value inst) inst)))
                  (vals (:questions body))))))
  (testing "unwrap-response handles both empty and populated Optional"
    (let [raw-req    (-> (com.google.genai.gaos.utils.transport.HttpRequest/builder)
                         (.method "POST")
                         (.uri (java.net.URI/create "https://generativelanguage.googleapis.com/v1beta/decisions"))
                         (.build))
          raw-resp   (com.google.genai.gaos.utils.transport.HttpResponse.
                       raw-req 200 (com.google.genai.gaos.utils.Headers.) "{}")
          empty-resp (-> (com.google.genai.gaos.models.operations.CreateDecisionResponse/builder)
                         (.statusCode 200)
                         (.contentType "application/json")
                         (.rawResponse raw-resp)
                         (.build))]
      (is (nil? (decisions-core/unwrap-response empty-resp))))
    (let [raw-req    (-> (com.google.genai.gaos.utils.transport.HttpRequest/builder)
                         (.method "POST")
                         (.uri (java.net.URI/create "https://generativelanguage.googleapis.com/v1beta/decisions"))
                         (.build))
          raw-resp   (com.google.genai.gaos.utils.transport.HttpResponse.
                       raw-req 200 (com.google.genai.gaos.utils.Headers.) "{}")
          inner-edn  {:answers {:destructive {:type "noul" :noul 0.99 :confidence 0.99}}
                      :usage   {:totalInputTokens 12 :totalOutputTokens 0 :totalTokens 12}}
          inner-java (CreateDecisionResponse/from-edn inner-edn)
          wrapped    (-> (com.google.genai.gaos.models.operations.CreateDecisionResponse/builder)
                         (.statusCode 200)
                         (.contentType "application/json")
                         (.rawResponse raw-resp)
                         (.createDecisionResponse inner-java)
                         (.build))
          unwrapped  (decisions-core/unwrap-response wrapped)]
      (is (map? unwrapped))
      (is (= "noul" (get-in unwrapped [:answers :destructive :type])))
      (is (= 0 (get-in unwrapped [:usage :totalOutputTokens]))))))

(deftest batches-coercion-test
  (testing "BatchJobSource round-trips inline requests, GCS URIs, and fileName"
    (let [inlined-src {:inlinedRequests [{:contents [{:role "user" :parts [{:text "Hello"}]}]
                                          :metadata {:cache-key "k1"}}]}
          inlined-rt  (BatchJobSource/to-edn (BatchJobSource/from-edn inlined-src))]
      (is (= "Hello" (get-in inlined-rt [:inlinedRequests 0 :contents 0 :parts 0 :text])))
      (is (= "user" (get-in inlined-rt [:inlinedRequests 0 :contents 0 :role]))))
    (let [gcs-src {:gcsUri ["gs://my-bucket/input.jsonl"] :format "jsonl"}
          gcs-rt  (BatchJobSource/to-edn (BatchJobSource/from-edn gcs-src))]
      (is (= ["gs://my-bucket/input.jsonl"] (:gcsUri gcs-rt)))
      (is (= "jsonl" (:format gcs-rt))))
    (let [file-src {:fileName "files/batch-123"}
          file-rt  (BatchJobSource/to-edn (BatchJobSource/from-edn file-src))]
      (is (= "files/batch-123" (:fileName file-rt)))))
  (testing "InlinedRequest keeps Content parts intact"
    (let [ir-java (InlinedRequest/from-edn {:contents [{:role "user" :parts [{:text "Ping"}]}]})
          ir-edn  (InlinedRequest/to-edn ir-java)]
      (is (= "Ping" (get-in ir-edn [:contents 0 :parts 0 :text])))))
  (testing "CreateBatchJobConfig round-trips displayName"
    (let [cfg {:displayName "doc-enrichment-batch"}
          rt  (CreateBatchJobConfig/to-edn (CreateBatchJobConfig/from-edn cfg))]
      (is (= "doc-enrichment-batch" (:displayName rt))))))

(deftest content-and-config-coercion-test
  (testing "Content and Part preserve thought vs non-thought text parts"
    (let [content-edn {:role  "model"
                       :parts [{:thought true :text "internal reasoning"}
                               {:text "final answer"}]}
          rt          (Content/to-edn (Content/from-edn content-edn))
          parts       (:parts rt)
          non-thought (filter #(and (string? (:text %)) (not (:thought %))) parts)]
      (is (= 2 (count parts)))
      (is (true? (:thought (first parts))))
      (is (= "final answer" (:text (first non-thought)))))
    (let [p-rt (Part/to-edn (Part/from-edn {:text "hello"}))]
      (is (= "hello" (:text p-rt)))))
  (testing "GenerateContentConfig, EmbedContentConfig, CountTokensConfig round-trip"
    (let [gc-cfg {:temperature 0.2 :maxOutputTokens 512 :responseMimeType "text/plain"}
          gc-rt  (GenerateContentConfig/to-edn (GenerateContentConfig/from-edn gc-cfg))]
      (is (= 512 (:maxOutputTokens gc-rt)))
      (is (= "text/plain" (:responseMimeType gc-rt))))
    (let [ec-cfg {:outputDimensionality 768 :title "Doc title"}
          ec-rt  (EmbedContentConfig/to-edn (EmbedContentConfig/from-edn ec-cfg))]
      (is (= 768 (:outputDimensionality ec-rt)))
      (is (= "Doc title" (:title ec-rt))))
    (let [ct-cfg {:generationConfig {:maxOutputTokens 128}}
          ct-rt  (CountTokensConfig/to-edn (CountTokensConfig/from-edn ct-cfg))]
      (is (= 128 (get-in ct-rt [:generationConfig :maxOutputTokens]))))))

(deftest subfacades-loaded-and-documented-test
  (testing "All 13 gcp.genai namespaces load and every public var has a non-blank docstring and arglists"
    (let [all-vars (for [ns-sym all-genai-namespaces
                         :let [ns-obj (find-ns ns-sym)
                               _      (is (some? ns-obj) (str "Missing namespace: " ns-sym))]
                         [sym v] (when ns-obj (ns-publics ns-obj))]
                     [ns-sym sym v])]
      (is (>= (count all-vars) 80))
      (doseq [[ns-sym sym v] all-vars]
        (let [m (meta v)]
          (is (not (string/blank? (:doc m)))
              (str "Blank docstring on " ns-sym "/" sym))
          (is (seq (:arglists m))
              (str "Missing arglists on " ns-sym "/" sym)))))))
