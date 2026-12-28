(ns gcp.dwim-test
  (:require [clojure.string :as string]
            [clojure.test :refer :all]
            [gcp.dwim :as dwim]
            [gcp.global :as g]
            [gcp.global.util :as gu]
            [malli.core :as m]
            [malli.registry :as mr]))

#_(do (require :reload 'gcp.dwim 'gcp.dwim-test) (in-ns 'gcp.dwim-test))

(defn test-registry [registry]
  (let [global-registry (mr/schemas g/*registry*)]
    (mr/registry (merge global-registry registry))))

(defmacro with-test-registry [reg form]
  `(binding [g/*registry* (test-registry ~reg)]
     ~form))

(def ^:private compile-arity-schemas
  (deref (ns-resolve 'gcp.dwim 'compile-arity-schemas)))

(defn induce-parse-error
  ([{:keys [arities argv label]}]
   (let [arity            (count argv)
         compiled-arities (compile-arity-schemas arities)
         _                (assert (contains? compiled-arities arity) (str "missing schemas for arity " arity " for fixture '" label "'"))
         arity-schema     (get compiled-arities arity)
         _                (assert (= ::m/invalid (m/parse arity-schema argv)) (str "fixture '" label "' parses ok and is not an error"))
         call             {:label        label
                           :facade       'gcp.dwim-test/facade
                           :arity        arity
                           :argv         argv
                           :cmd          ::test
                           :arity-schema arity-schema}]
     (dwim/parse-error call))))

(def fp (juxt :in :normalized-path :local-path :type :message))

(def fp-set (fn [errs] (into #{} (map fp) errs)))

(deftest terminal-schemas-test
  (and
    (testing "terminal scalar"
      (let [arities {2 [:catn [:a [:string {:min 1}]] [:b [:string {:min 1}]]]}
            {[{{{a []} 0
                {b []} 1} :param-candidates}] :arity-candidates :as pe} (induce-parse-error {:arities arities :argv [9 ""]})]
        (and
          (is (= 1 (count (:param-candidate/errors a))))
          (is (= [[] [] [] nil "should be a string"] (fp (first (:param-candidate/errors a)))))
          (is (= 1 (count (:param-candidate/errors b))))
          (is (= [[] [] [] nil "should be at least 1 character"] (fp (first (:param-candidate/errors b)))))
          (testing "evidence collection"
            (let [{:as ape} (dwim/collect-evidence pe)
                  ev-0 (get-in ape [:arity-candidates 0 :param-candidates 0 [] :param-candidate/evidence])
                  ev-1 (get-in ape [:arity-candidates 0 :param-candidates 1 [] :param-candidate/evidence])]
              (and
                (is (= [{:schema/path []
                         :input/path []
                         :evidence/type :type
                         :evidence/polarity :contradicts
                         :expected/type :string
                         :actual/type :int
                         :relation :mismatch}]
                       (:type-observations ev-0)))
                (is (= [{:schema/path []
                         :input/path []
                         :evidence/type :type
                         :evidence/polarity :supports
                         :expected/type :string
                         :actual/type :string
                         :relation :match}]
                       (:type-observations ev-1)))))))))
    (testing "terminal scalar via registered key"
      (with-test-registry {::schema [:string {:min 1}]}
        (let [arities {2 [:catn [:a ::schema] [:b ::schema]]}
              {[{{{a []} 0
                  {b []} 1} :param-candidates}] :arity-candidates} (induce-parse-error {:arities arities :argv [9 ""]})]
          (and
            (is (= 1 (count (:param-candidate/errors a))))
            (is (= [[] [] [] nil "should be a string"] (fp (first (:param-candidate/errors a)))))
            (is (= 1 (count (:param-candidate/errors b))))
            (is (= [[] [] [] nil "should be at least 1 character"] (fp (first (:param-candidate/errors b)))))))))
    (testing "terminal flat map"
      (let [param-schema [:and [:map {:closed true} [:a :string] [:b :string]] [:fn '(fn [arg] (= (:a arg) "foo"))]]
            arities      {1 [:altn [:map [:catn [:map param-schema]]]]}
            {:as pe}     (induce-parse-error {:arities arities :argv [{:a 42 :c :foo}]})
            param        (get-in pe [:arity-candidates 0 :param/by-pos 0])
            [schema-path {:keys [param-candidate/errors] :as param-candidate}] (first (get-in pe [:arity-candidates 0 :param-candidates 0]))]
        (and
          (is (= 1 (count (get-in pe [:arity-candidates]))) "only one arity candidate")
          (is (= 1 (count (get-in pe [:arity-candidates 0 :param-candidates]))) "only one parameter")
          (is (= 1 (count (get-in pe [:arity-candidates 0 :param-candidates 0]))) "map schema does not split, only one")
          (is (= [] schema-path (:param-candidate/schema-path param-candidate)))
          (is (identical? param (:param-candidate/parent param-candidate)))
          (is (= 4 (count errors)))
          (is (= #{[[:a] [0 :a] [0 :a] nil "should be a string"]
                   [[:b] [0 :b] [0 :b] :malli.core/missing-key "missing required key"]
                   [[:c] [0 :c] [0 :c] :malli.core/extra-key "disallowed key"]
                   [[] [1] [1] nil "unknown error"]}
                 (into #{} (map fp) errors))))))
    (testing "terminal flat map via registered key"
      (with-test-registry {::schema [:and [:map {:closed true} [:a :string] [:b :string]] [:fn '(fn [arg] (= (:a arg) "foo"))]]}
        (let [arities {1 [:catn [:map ::schema]]}
              {[{{{pc []} 0} :param-candidates}] :arity-candidates} (induce-parse-error {:arities arities :argv [{:a 42 :c :foo}]})]
          (and
            (is (= 4 (count (:param-candidate/errors pc))))
            (is (= #{[[:a] [0 :a] [0 :a] nil "should be a string"]
                     [[:b] [0 :b] [0 :b] :malli.core/missing-key "missing required key"]
                     [[:c] [0 :c] [0 :c] :malli.core/extra-key "disallowed key"]
                     [[] [1] [1] nil "unknown error"]}
                   (fp-set (:param-candidate/errors pc))))))))
    (testing "terminal flat sequence"
      (let [arities {4 [:catn
                        [:a [:vector [:string {:min 1}]]]
                        [:b [:sequential {:min 1} [:string {:min 1}]]]
                        [:c [:set {:max 2} [:string {:max 1}]]]
                        [:d [:set {:max 2} [:string {:max 1}]]]]}
            argv [42 [] #{"a" "bb" "cc"} #{"a" "bb"}]
            {[{{a 0 b 1 c 2 d 3} :param-candidates}] :arity-candidates} (induce-parse-error {:arities arities :argv argv})]
        (and
          (is (= 1 (count a) (count b) (count c) (count d)))
          (is (= 1 (count (get-in a [[] :param-candidate/errors]))))
          (is (= 1 (count (get-in b [[] :param-candidate/errors]))))
          (is (= 1 (count (get-in c [[] :param-candidate/errors]))))
          (is (= 1 (count (get-in d [[] :param-candidate/errors]))))
          (is (= [[] [] [] :malli.core/invalid-type "invalid type"]              (fp (get-in a [[] :param-candidate/errors 0]))))
          (is (= [[] [] [] :malli.core/limits "should have at least 1 elements"] (fp (get-in b [[] :param-candidate/errors 0]))))
          (is (= [[] [] [] :malli.core/limits "should have at most 2 elements"]  (fp (get-in c [[] :param-candidate/errors 0]))))
          (is (= [["bb"] [0] [0] nil "should be at most 1 character"]            (fp (get-in d [[] :param-candidate/errors 0])))))))
    (testing "sequence element reference paths"
      (with-test-registry {::string [:string {:min 1}]
                           ::direct [:set [:string {:min 1}]]
                           ::ref    [:set [:ref ::string]]
                           ::key    [:set ::string]}
        (let [schemas [[:direct [:set [:string {:min 1}]]]
                       [:explicit-ref [:set [:ref ::string]]]
                       [:registered-key [:set ::string]]
                       [:registered-root ::direct]
                       [:registered-root-ref ::ref]
                       [:registered-root-key ::key]]
              results (into {}
                            (map (fn [[label schema]]
                                   (let [result (induce-parse-error
                                                  {:arities {1 [:catn [:value schema]]}
                                                   :argv [#{""}]})]
                                     [label
                                      (get-in result
                                              [:arity-candidates 0
                                               :param-candidates 0 []
                                               :param-candidate/errors])])))
                            schemas)
              errors (fn [label] (get results label))
              raw-paths (fn [label] (mapv :path (errors label)))
              normalized-paths (fn [label]
                                 (mapv :normalized-path (errors label)))]
          (and
            (is (= [[0]]     (raw-paths :direct)))
            (is (= [[0 0 0]] (raw-paths :explicit-ref)))
            (is (= [[0 0]]   (raw-paths :registered-key)))
            (is (= [[0]]     (raw-paths :registered-root)))
            (is (= [[0 0 0]] (raw-paths :registered-root-ref)))
            (is (= [[0 0]]   (raw-paths :registered-root-key)))
            (is (= [[0]] (normalized-paths :direct)))
            (is (= [[0]] (normalized-paths :explicit-ref)))
            (is (= [[0]] (normalized-paths :registered-key)))
            (is (= [[0]] (normalized-paths :registered-root)))
            (is (= [[0]] (normalized-paths :registered-root-ref)))
            (is (= [[0]] (normalized-paths :registered-root-key)))))))
    (testing "nested and composed schema reference paths"
      (with-test-registry {::string [:string {:min 1}]
                           ::alias  [:ref ::string]}
        (let [schemas [[:nested-ref
                        [:set [:ref ::alias]]
                        #{""}]
                       [:and-explicit-ref
                        [:and [:vector [:ref ::string]] :any]
                        ["" ]]
                       [:and-nested-ref
                        [:and [:vector [:ref ::alias]] :any]
                        ["" ]]
                       [:and-registered-key
                        [:and [:vector ::string] :any]
                        ["" ]]]
              results (into {}
                            (map (fn [[label schema value]]
                                   (let [result (induce-parse-error
                                                  {:arities {1 [:catn [:value schema]]}
                                                   :argv [value]})]
                                     [label
                                      (get-in result
                                              [:arity-candidates 0
                                               :param-candidates 0 []
                                               :param-candidate/errors])])))
                            schemas)
              errors (fn [label] (get results label))
              raw-paths (fn [label] (mapv :path (errors label)))
              normalized-paths (fn [label] (mapv :normalized-path (errors label)))]
          (and
            (is (= [[0]] (normalized-paths :nested-ref)))
            (is (= [[0 0]] (normalized-paths :and-explicit-ref)))
            (is (= [[0 0]] (normalized-paths :and-nested-ref)))
            (is (= [[0 0]] (normalized-paths :and-registered-key)))
            (is (not= (raw-paths :nested-ref) (normalized-paths :nested-ref)))
            (is (not= (raw-paths :and-explicit-ref) (normalized-paths :and-explicit-ref)))
            (is (not= (raw-paths :and-nested-ref) (normalized-paths :and-nested-ref)))
            (is (not= (raw-paths :and-registered-key) (normalized-paths :and-registered-key)))))))
    (testing "terminal flat sequence via registered key"
      (with-test-registry {::string [:string {:min 1}]
                           ::a      [:vector [:ref ::string]]
                           ::b      [:sequential {:min 1} [:ref ::string]]
                           ::c      [:set {:max 2} [:ref ::string]]
                           ::d      [:set {:max 2} [:ref ::string]]}
        (let [arities {4 [:catn
                          [:a ::a]
                          [:b ::b]
                          [:c ::c]
                          [:d ::d]]}
              argv [42 [] #{"" "a" "b"} #{"" "a"}]
              {[{{a 0 b 1 c 2 d 3} :param-candidates}] :arity-candidates} (induce-parse-error {:arities arities :argv argv})]
          (and
            (is (= 1 (count a) (count b) (count c) (count d)))
            (is (= 1 (count (get-in a [[] :param-candidate/errors]))))
            (is (= 1 (count (get-in b [[] :param-candidate/errors]))))
            (is (= 1 (count (get-in c [[] :param-candidate/errors]))))
            (is (= 1 (count (get-in d [[] :param-candidate/errors]))))
            (is (= [[] [] [] :malli.core/invalid-type "invalid type"]              (fp (get-in a [[] :param-candidate/errors 0]))))
            (is (= [[] [] [] :malli.core/limits "should have at least 1 elements"] (fp (get-in b [[] :param-candidate/errors 0]))))
            (is (= [[] [] [] :malli.core/limits "should have at most 2 elements"]  (fp (get-in c [[] :param-candidate/errors 0]))))
            (is (= [[""] [0] [0] nil "should be at least 1 character"]             (fp (get-in d [[] :param-candidate/errors 0]))))))))
    (testing "terminal deep-map"
      (let [terminal-map-schema [:and
                                 [:map {:closed true} [:a :string] [:b :string]]
                                 [:fn {:error/message "invariant error msg"} '(fn [arg] (= (:a arg) "foo"))]]
            seq-of-seq [:sequential {:min 1} [:sequential {:min 1} terminal-map-schema]]
            deep [:map {:closed true} ["0" [:map {:closed true} ["1" [:map {:closed true} ["2" seq-of-seq]]]]]]]
        (with-test-registry {::terminal-map terminal-map-schema
                             ::seq-of       [:sequential {:min 1} ::terminal-map]
                             ::seq-of-seq   [:sequential {:min 1} [:ref ::seq-of]]
                             :deep/by-ref   [:map {:closed true} ["0" [:map {:closed true} ["1" [:map {:closed true} ["2" [:ref ::seq-of-seq]]]]]]]}
          (let [arities {2 [:catn [:by-value deep] [:by-ref :deep/by-ref]]}
                errant-terminal           {:a 42 :c :foo}
                errant-seq-of-seq         [[errant-terminal]]
                errant-deep               {"0" {"1" {"2" errant-seq-of-seq}}}
                argv                      [errant-deep errant-deep]
                {[{{a 0 b 1} :param-candidates}] :arity-candidates} (induce-parse-error {:arities arities :argv argv})]
            (and
              (is (= 1 (count a) (count b)))
              (is (= 4 (count (get-in a [[] :param-candidate/errors]))
                       (count (get-in b [[] :param-candidate/errors]))))
              (is (= #{[["0" "1" "2" 0 0 :a] ["0" "1" "2" 0 0 0 :a] ["0" "1" "2" 0 0 0 :a] nil "should be a string"]
                       [["0" "1" "2" 0 0 :b] ["0" "1" "2" 0 0 0 :b] ["0" "1" "2" 0 0 0 :b] :malli.core/missing-key "missing required key"]
                       [["0" "1" "2" 0 0 :c] ["0" "1" "2" 0 0 0 :c] ["0" "1" "2" 0 0 0 :c] :malli.core/extra-key "disallowed key"]
                       [["0" "1" "2" 0 0] ["0" "1" "2" 0 0 1] ["0" "1" "2" 0 0 1] nil "invariant error msg"]}
                     (fp-set (get-in a [[] :param-candidate/errors]))
                     (fp-set (get-in b [[] :param-candidate/errors])))))))))
    (testing "arrays and lazy sequences"
      (let [lazy-value (take 2 (iterate inc 0))]
        (and
          (is (not (realized? lazy-value)) "lazy input starts unrealized")
          (let [arities          {3 [:catn
                                     [:primitive-array [:vector :int]]
                                     [:object-array [:vector :string]]
                                     [:lazy-seq [:vector :int]]]}
                argv             [(int-array [1 2])
                                  (into-array String ["a" "b"])
                                  lazy-value]
                result           (induce-parse-error {:arities arities :argv argv})
                param-candidates (get-in result [:arity-candidates 0 :param-candidates])
                errors-at        (fn [index]
                                   (get-in param-candidates [index [] :param-candidate/errors]))
                expected         #{[[] [] [] :malli.core/invalid-type "invalid type"]}]
            (and
              (is (= #{0 1 2} (set (keys param-candidates))))
              (is (= expected (fp-set (errors-at 0))))
              (is (= expected (fp-set (errors-at 1))))
              (is (= expected (fp-set (errors-at 2))))
              (is (identical? lazy-value (get-in result [:argv 2])))
              (is (not (realized? lazy-value)) "type validation does not force the lazy sequence"))))))))

(deftest schema-info-registered-wrapper-properties-test
  (with-test-registry
    {::map-b [:maybe [:map {:closed true} [:b {:optional true} :any]]]}
    (let [result (induce-parse-error
                   {:arities {1 [:catn [:param ::map-b]]}
                    :argv ["foo"]})
          input-info (dwim/schema-info ::map-b)
          candidate-info (get-in result
                                 [:arity-candidates 0
                                  :param-candidates 0 []
                                  :param-candidate/schema-info])
          referent (dwim/schema-referent (:schema/compiled input-info))
          referent-info (dwim/schema-info referent)]
      (testing "registered schema identity survives expansion"
        (is (some? candidate-info))
        (is (= ::map-b (:schema/key input-info)))
        (is (= ::map-b (:schema/key candidate-info)))
        (is (= ::map-b (:schema/form candidate-info)))
        (is (= :malli.core/schema (:schema/type candidate-info)))
        (is (dwim/schema-info= input-info candidate-info)))
      (testing "nested properties remain at their schema boundary"
        (is (nil? (:schema/props input-info)))
        (is (nil? (:schema/props candidate-info)))
        (is (= :map (:schema/type referent-info)))
        (is (= {:closed true} (:schema/props referent-info)))))))

(deftype Client [])
(deftype ClientOpts [])

(deftest expand-union-schemas-test
  (and
    (testing "flat union by value"
      (let [schema [:or :string 'number? [:fn {:error/message "pred msg"} '(fn [arg] (map? arg))] :map]
            arities {1 [:catn [:param schema]]}
            argv    [[]]
            {[{{param-candidates 0} :param-candidates}] :arity-candidates} (induce-parse-error {:arities arities :argv argv})]
        (and
          (is (= 4 (count param-candidates)) "or schema is split into 4 candidates")
          (is (= #{[0] [1] [2] [3]}
                 (set (keys param-candidates))
                 (set (map :param-candidate/schema-path (vals param-candidates)))))
          (testing "or schema is decomposed in order"
            (and
              (is (dwim/schema-info= (dwim/schema-info (nth schema 1)) (get-in param-candidates [[0] :param-candidate/schema-info])))
              (is (dwim/schema-info= (dwim/schema-info (nth schema 2)) (get-in param-candidates [[1] :param-candidate/schema-info])))
              (is (dwim/schema-info= (dwim/schema-info (nth schema 3)) (get-in param-candidates [[2] :param-candidate/schema-info])))
              (is (dwim/schema-info= (dwim/schema-info (nth schema 4)) (get-in param-candidates [[3] :param-candidate/schema-info])))))
          (is (= #{[[] [0] [] nil "should be a string"]} (fp-set (get-in param-candidates [[0] :param-candidate/errors]))))
          (is (= #{[[] [1] [] nil "should be a number"]} (fp-set (get-in param-candidates [[1] :param-candidate/errors]))))
          (is (= #{[[] [2] [] nil "pred msg"]}           (fp-set (get-in param-candidates [[2] :param-candidate/errors]))))
          (is (= #{[[] [3] [] :malli.core/invalid-type "invalid type"]} (fp-set (get-in param-candidates [[3] :param-candidate/errors])))))))
    (testing "flat union by key"
      (with-test-registry {::client (g/instance-schema gcp.dwim_test.Client)
                           ::map-a  [:map {:closed true} [:a [:= 42]]]
                           ::map-b  [:maybe [:map {:closed true} [:b {:optional true} :any]]]
                           ::vec    [:vector [:map-of {:min 2} :string [:set :any]]]}
        (let [schema [:or ::client ::map-a ::map-b ::vec]
              arities {1 [:catn [:param schema]]}
              {[{{param-candidates 0} :param-candidates}] :arity-candidates} (induce-parse-error {:arities arities :argv ["foo"]})]
          (and
            (is (= 4 (count param-candidates)) "or schema is split into 4 candidates")
            (is (= #{[0] [1] [2] [3]}
                   (set (keys param-candidates))
                   (set (map :param-candidate/schema-path (vals param-candidates)))))
            (testing ":or schema is decomposed in order"
              (and
                (is (dwim/schema-info= (dwim/schema-info (nth schema 1)) (get-in param-candidates [[0] :param-candidate/schema-info])))
                (is (dwim/schema-info= (dwim/schema-info (nth schema 2)) (get-in param-candidates [[1] :param-candidate/schema-info])))
                (is (dwim/schema-info= (dwim/schema-info (nth schema 3)) (get-in param-candidates [[2] :param-candidate/schema-info])))
                (is (dwim/schema-info= (dwim/schema-info (nth schema 4)) (get-in param-candidates [[3] :param-candidate/schema-info])))))
            (is (= #{[[] [0] [] nil "not an instance of gcp.dwim_test.Client"]} (fp-set (get-in param-candidates [[0] :param-candidate/errors]))))
            (is (= #{[[] [1] [] :malli.core/invalid-type "invalid type"]}        (fp-set (get-in param-candidates [[1] :param-candidate/errors]))))
            (is (= #{[[] [2 0] [0] :malli.core/invalid-type "invalid type"]}     (fp-set (get-in param-candidates [[2] :param-candidate/errors]))))
            (is (= #{[[] [3] [] :malli.core/invalid-type "invalid type"]}        (fp-set (get-in param-candidates [[3] :param-candidate/errors]))))))))
    (testing "nested union"
      (let [schema [:or
                    [:or :string :int]
                    [:or
                     [:map {:closed true}
                      [:id :int]]
                     [:vector :int]]]
            arities {1 [:catn [:param schema]]}
            {[{{param-candidates 0} :param-candidates}] :arity-candidates} (induce-parse-error {:arities arities :argv [{:id "bad"}]})]
        (and
          (is (= 4 (count param-candidates)) "or schema is split into 4 candidates")
          (is (= #{[0 0] [0 1] [1 0] [1 1]}
                 (set (keys param-candidates))
                 (set (map :param-candidate/schema-path (vals param-candidates)))))
          (testing ":or schema is decomposed in order"
            (and
              (is (dwim/schema-info= (dwim/schema-info (get-in schema [1 1])) (get-in param-candidates [[0 0] :param-candidate/schema-info])))
              (is (dwim/schema-info= (dwim/schema-info (get-in schema [1 2])) (get-in param-candidates [[0 1] :param-candidate/schema-info])))
              (is (dwim/schema-info= (dwim/schema-info (get-in schema [2 1])) (get-in param-candidates [[1 0] :param-candidate/schema-info])))
              (is (dwim/schema-info= (dwim/schema-info (get-in schema [2 2])) (get-in param-candidates [[1 1] :param-candidate/schema-info])))))
          (is (= #{[[] [0 0] [] nil "should be a string"]} (fp-set (get-in param-candidates [[0 0] :param-candidate/errors]))))
          (is (= #{[[] [0 1] [] nil "should be an integer"]}        (fp-set (get-in param-candidates [[0 1] :param-candidate/errors]))))
          (is (= #{[[:id] [1 0 :id] [:id] nil "should be an integer"]}     (fp-set (get-in param-candidates [[1 0] :param-candidate/errors]))))
          (is (= #{[[] [1 1] [] :malli.core/invalid-type "invalid type"]}        (fp-set (get-in param-candidates [[1 1] :param-candidate/errors])))))))
    (testing "nested unions via registered key"
      (with-test-registry {::a [:or :string :int]
                           ::b [:or [:map {:closed true} [:id :int]] [:vector :int]]
                           ::schema [:or ::a ::b]}
        (let [arities {2 [:catn [:param-0 [:or ::a ::b]] [:param-1 ::schema]]}
              {[{{param-candidates-0 0
                  param-candidates-1 1} :param-candidates}] :arity-candidates} (induce-parse-error {:arities arities :argv [{:id "bad"} {:id "bad"}]})]
          (and
            (is (= 4 (count param-candidates-0)
                     (count param-candidates-1)) "or schema is split into 4 candidates")
            (is (= #{[0 0] [0 1] [1 0] [1 1]}
                   (set (keys param-candidates-0))
                   (set (map :param-candidate/schema-path (vals param-candidates-0)))
                   (set (keys param-candidates-1))
                   (set (map :param-candidate/schema-path (vals param-candidates-1)))))
            (is (= #{[[] [0 0] [] nil "should be a string"]}
                   (fp-set (get-in param-candidates-0 [[0 0] :param-candidate/errors]))
                   (fp-set (get-in param-candidates-1 [[0 0] :param-candidate/errors]))))
            (is (= #{[[] [0 1] [] nil "should be an integer"]}
                   (fp-set (get-in param-candidates-0 [[0 1] :param-candidate/errors]))
                   (fp-set (get-in param-candidates-1 [[0 1] :param-candidate/errors]))))
            (is (= #{[[:id] [1 0 :id] [:id] nil "should be an integer"]}
                   (fp-set (get-in param-candidates-0 [[1 0] :param-candidate/errors]))
                   (fp-set (get-in param-candidates-1 [[1 0] :param-candidate/errors]))))
            (is (= #{[[] [1 1] [] :malli.core/invalid-type "invalid type"]}
                   (fp-set (get-in param-candidates-0 [[1 1] :param-candidate/errors]))
                   (fp-set (get-in param-candidates-1 [[1 1] :param-candidate/errors]))))))))
    (testing ":or map interactions"
      (let [schema-0 [:or
                      [:map {:closed true} [:id :int]]
                      [:map {:closed true} [:id :string]]]
            schema-1 [:map {:closed true}
                      [:id [:or :int :string]]]]
        (with-test-registry {::schema-0 schema-0
                             ::schema-1 schema-1}
          (let [arities {4 [:catn
                            [:param-0 schema-0]
                            [:param-1 schema-1]
                            [:param-2 ::schema-0]
                            [:param-3 ::schema-1]]}
                argv [{:id :bad} {:id :bad} {:id :bad} {:id :bad}]
                {[{{param-0-candidates 0
                    param-1-candidates 1
                    param-2-candidates 2
                    param-3-candidates 3} :param-candidates}] :arity-candidates}
                (induce-parse-error {:arities arities :argv argv})]
            (and
              (testing "inline :or of maps"
                (and
                  (is (= 2 (count param-0-candidates)))
                  (is (= #{[0] [1]}
                         (set (keys param-0-candidates))
                         (set (map :param-candidate/schema-path (vals param-0-candidates)))))
                  (is (= #{[[:id] [0 :id] [:id] nil "should be an integer"]}
                         (fp-set (get-in param-0-candidates [[0] :param-candidate/errors]))))
                  (is (= #{[[:id] [1 :id] [:id] nil "should be a string"]}
                         (fp-set (get-in param-0-candidates [[1] :param-candidate/errors]))))))
              (testing "map containing :or"
                (and
                  (is (= 1 (count param-1-candidates)))
                  (is (= #{[]}
                         (set (keys param-1-candidates))
                         (set (map :param-candidate/schema-path (vals param-1-candidates)))))
                  (is (= #{[[:id] [:id 0] [:id 0] nil "should be an integer"]
                           [[:id] [:id 1] [:id 1] nil "should be a string"]}
                         (fp-set (get-in param-1-candidates [[] :param-candidate/errors]))))))
              (testing "registered :or of maps"
                (and
                  (is (= 2 (count param-2-candidates)))
                  (is (= #{[0] [1]}
                         (set (keys param-2-candidates))
                         (set (map :param-candidate/schema-path (vals param-2-candidates)))))
                  (is (= #{[[:id] [0 :id] [:id] nil "should be an integer"]}
                         (fp-set (get-in param-2-candidates [[0] :param-candidate/errors]))))
                  (is (= #{[[:id] [1 :id] [:id] nil "should be a string"]}
                         (fp-set (get-in param-2-candidates [[1] :param-candidate/errors]))))))
              (testing "registered map containing :or"
                (and
                  (is (= 1 (count param-3-candidates)))
                  (is (= #{[]}
                         (set (keys param-3-candidates))
                         (set (map :param-candidate/schema-path (vals param-3-candidates)))))
                  (is (= #{[[:id] [:id 0] [:id 0] nil "should be an integer"]
                           [[:id] [:id 1] [:id 1] nil "should be a string"]}
                         (fp-set (get-in param-3-candidates [[] :param-candidate/errors])))))))))))
    (testing "arrays and lazy sequences"
      (let [schema [:or [:vector :int] :string]
            lazy-value (take 2 (iterate inc 0))]
        (is (not (realized? lazy-value)) "lazy input starts unrealized")
        (let [arities {2 [:catn
                          [:array schema]
                          [:lazy-seq schema]]}
              argv [(int-array [1 2])
                    lazy-value]
              result (induce-parse-error {:arities arities :argv argv})
              array-candidates (get-in result [:arity-candidates 0 :param-candidates 0])
              lazy-candidates (get-in result [:arity-candidates 0 :param-candidates 1])
              expected-vector-error
              #{[[] [0] [] :malli.core/invalid-type "invalid type"]}
              expected-string-error
              #{[[] [1] [] nil "should be a string"]}]
          (and
            (is (= #{[0] [1]}
                   (set (keys array-candidates))
                   (set (keys lazy-candidates))))
            (is (= expected-vector-error
                   (fp-set (get-in array-candidates [[0] :param-candidate/errors]))
                   (fp-set (get-in lazy-candidates [[0] :param-candidate/errors]))))
            (is (= expected-string-error
                   (fp-set (get-in array-candidates [[1] :param-candidate/errors]))
                   (fp-set (get-in lazy-candidates [[1] :param-candidate/errors]))))
            (is (identical? lazy-value (get-in result [:argv 1])))
            (is (not (realized? lazy-value))
                "union expansion does not force the lazy sequence")))))))

(deftest shallow-count-filter-candidates-test
  (and
    (testing "retains arity candidates with the fewest failed argument positions"
      (let [arities  {2 [:altn
                         [:few
                          [:catn
                           [:a :string]
                           [:b :int]]]
                         [:many
                          [:catn
                           [:a :string]
                           [:b :string]]]]}
            argv     [42 43]
            parsed   (induce-parse-error {:arities arities :argv argv})
            filtered (dwim/shallow-count-filter-candidates parsed)]
        (and
          (is (= 2 (count (:arity-candidates parsed))))
          (is (= 1 (count (:arity-candidates filtered))))
          (is (= #{0} (set (keys (get-in filtered [:arity-candidates 0 :param-candidates])))))
          (is (= 1 (count (get-in filtered [:arity-candidates 0 :param-candidates 0]))))
          (is (= 1 (count (get-in filtered [:arity-candidates 0 :param-candidates 0 [] :param-candidate/errors])))))))
    (testing "retains ties"
      (let [arities  {2 [:altn
                         [:a [:catn [:a :int] [:b :boolean]]]
                         [:b [:catn [:a :keyword] [:b :double]]]]}
            argv     ["x" "y"]
            parsed   (induce-parse-error {:arities arities :argv argv})
            filtered (dwim/shallow-count-filter-candidates parsed)]
        (and
          (is (= 2 (count (:arity-candidates parsed))))
          (is (= 2 (count (:arity-candidates filtered)))))))))

(deftest shallow-type-filter-candidates-test
  (and
    (testing "prefers candidates with outer-type agreement at every failed position"
      (let [arities   {2 [:altn
                          [:matching
                           [:catn
                            [:a [:int {:min 100}]]
                            [:b [:string {:min 5}]]]]
                          [:mismatching
                           [:catn
                            [:a [:string {:min 5}]]
                            [:b [:int {:min 100}]]]]]}
            argv      [42 "x"]
            parsed    (induce-parse-error {:arities arities :argv argv})
            filtered  (dwim/shallow-type-filter-candidates parsed)
            candidate (first (:arity-candidates filtered))]
        (and
          (is (= 2 (count (:arity-candidates parsed))))
          (is (= 1 (count (:arity-candidates filtered))))
          (is (= #{0 1} (set (keys (:param-candidates candidate)))) "both argument positions remain represented")
          (is (= :int (get-in candidate [:param-candidates 0 [] :param-candidate/schema-info :schema/type])))
          (is (= :string (get-in candidate [:param-candidates 1 [] :param-candidate/schema-info :schema/type]))))))
    (testing "preserves candidates when no candidate has complete type agreement"
      (let [arities  {2 [:altn
                         [:a
                          [:catn
                           [:a [:string {:min 5}]]
                           [:b [:int {:min 100}]]]]
                         [:b
                          [:catn
                           [:a [:keyword {:min 5}]]
                           [:b [:boolean]]]]]}
            parsed   (induce-parse-error {:arities arities :argv [42 "x"]})
            filtered (dwim/shallow-type-filter-candidates parsed)]
        (and
          (is (= 2 (count (:arity-candidates parsed))))
          (is (= 2 (count (:arity-candidates filtered))) "does not discard every interpretation when none matches"))))
    (testing "uses GCP :scalar metadata on instance predicates"
      (let [client-schema (g/instance-schema gcp.dwim_test.Client)
            arities {1 [:altn
                        [:client
                         [:catn [:arg client-schema]]]
                        [:map
                         [:catn [:arg [:map [:required :string]]]]]]}
            scalar-parsed  (induce-parse-error {:arities arities :argv ["not-a-client"]})
            scalar-filtered (dwim/shallow-type-filter-candidates scalar-parsed)
            map-parsed     (induce-parse-error {:arities arities :argv [{}]})
            map-filtered   (dwim/shallow-type-filter-candidates map-parsed)]
        (and
          (is (= :scalar
                 (get-in scalar-parsed
                         [:arity-candidates 0 :param/by-pos 0
                          :param/schema-info :schema/props :gcp/outer-type])))
          (is (= [:client] (mapv :name (:arity-candidates scalar-filtered)))
              "scalar values remain compatible with GCP instance predicates")
          (is (= [:map] (mapv :name (:arity-candidates map-filtered)))
              "aggregate values are incompatible with GCP scalar predicates"))))))

(deftest collect-evidence-test
  (testing "root and nested schema-input-paths discovery"
    (let [arities {4 [:catn
                      [:scalar [:string {:min 1}]]
                      [:nested-map [:map {:closed true}
                                    [:ok :string]
                                    [:bad :int]
                                    [:nilable [:maybe :string]]]]
                      [:vec-of-maps [:vector [:map [:k :int]]]]
                      [:tuple-of-sets [:tuple [:set :string] :int]]]}
          argv [9
                {:ok "hi" :bad "nope" :nilable nil}
                [{:k 1} {:k "bad"}]
                [#{"a"} "bad"]]
          ape (dwim/collect-evidence (induce-parse-error {:arities arities :argv argv}))
          pcs (get-in ape [:arity-candidates 0 :param-candidates])
          type-obs (fn [pos] (get-in pcs [pos [] :param-candidate/evidence :type-observations]))]
      (and
        (is (= #{{:schema/path [] :input/path [] :expected/type :string :actual/type :int}}
               (into #{} (map #(select-keys % [:schema/path :input/path :expected/type :actual/type])) (type-obs 0))))
        (is (= #{[[] [] :map :map :match]
                 [[:ok] [:ok] :string :string :match]
                 [[:bad] [:bad] :int :string :mismatch]
                 [[:nilable] [:nilable] :maybe :nil :match]}
               (into #{}
                     (map (juxt :schema/path :input/path :expected/type :actual/type :relation))
                     (type-obs 1))))
        (is (= #{[[] [] :vector :vector :match]
                 [[0] [0] :map :map :match]
                 [[0] [1] :map :map :match]
                 [[0 :k] [0 :k] :int :int :match]
                 [[0 :k] [1 :k] :int :string :mismatch]}
               (into #{}
                     (map (juxt :schema/path :input/path :expected/type :actual/type :relation))
                     (type-obs 2))))
        (is (= #{[[] [] :tuple :vector :match]
                 [[0] [0] :set :set :match]
                 [[0 0] [0 "a"] :string :string :match]
                 [[1] [1] :int :string :mismatch]}
               (into #{}
                     (map (juxt :schema/path :input/path :expected/type :actual/type :relation))
                     (type-obs 3)))))))
  (testing "type-observations edge cases"
    (let [arities {7 [:catn
                      [:vec-vs-list [:vector :int]]
                      [:seq-vs-vec [:sequential {:min 3} :int]]
                      [:tuple-vs-list [:tuple :int :string]]
                      [:tuple-vs-vec [:tuple :int :string]]
                      [:map-of-map [:map-of :string :int]]
                      [:re-str [:re #"^a+$"]]
                      [:sym-pred 'number?]]}
          argv ['(1 2)
                [1 2]
                '(1 "a")
                [1 2]
                {"a" "bad"}
                "bbb"
                "not-a-number"]
          re-fail-arities {1 [:catn [:re-int [:re #"^a+$"]]]}
          ape (dwim/collect-evidence (induce-parse-error {:arities arities :argv argv}))
          re-ape (dwim/collect-evidence (induce-parse-error {:arities re-fail-arities :argv [42]}))
          pcs (get-in ape [:arity-candidates 0 :param-candidates])
          root-type (fn [pos]
                      (first (get-in pcs [pos [] :param-candidate/evidence :type-observations])))]
      (and
        (is (= [:vector :sequential :mismatch :contradicts]
               ((juxt :expected/type :actual/type :relation :evidence/polarity) (root-type 0))))
        (is (= [:sequential :vector :match :supports]
               ((juxt :expected/type :actual/type :relation :evidence/polarity) (root-type 1))))
        (is (= [:tuple :sequential :mismatch :contradicts]
               ((juxt :expected/type :actual/type :relation :evidence/polarity) (root-type 2))))
        (is (= [:tuple :vector :match :supports]
               ((juxt :expected/type :actual/type :relation :evidence/polarity) (root-type 3))))
        (is (= [:map-of :map :match :supports]
               ((juxt :expected/type :actual/type :relation :evidence/polarity) (root-type 4))))
        (is (= [:re :string :match :supports]
               ((juxt :expected/type :actual/type :relation :evidence/polarity) (root-type 5))))
        (is (= ['number? :string :unknown :neutral]
               ((juxt :expected/type :actual/type :relation :evidence/polarity) (root-type 6))))
        (is (= [:re :int :mismatch :contradicts]
               ((juxt :expected/type :actual/type :relation :evidence/polarity)
                (first (get-in re-ape [:arity-candidates 0 :param-candidates 0 [] :param-candidate/evidence :type-observations]))))))))
  (testing "map-observations polarity and key classification"
    (let [arities {3 [:catn
                      [:supports [:map {:closed true} [:a :string] [:b :int]]]
                      [:contradicts-missing [:map [:a :string] [:b :int]]]
                      [:neutral-open [:map [:a {:optional true} :string]]]]}
          argv [{:a "ok" :b "bad" :extra 1}
                {:extra 1}
                {:extra 1}]
          ape (dwim/collect-evidence (induce-parse-error {:arities arities :argv argv}))
          pcs (get-in ape [:arity-candidates 0 :param-candidates])
          map-ev (fn [pos] (first (get-in pcs [pos [] :param-candidate/evidence :map-observations])))]
      (and
        (is (= {:schema/path []
                :input/path []
                :evidence/type :map
                :evidence/polarity :supports
                :closed? true
                :recognized-keys #{:a :b}
                :unrecognized-keys #{:extra}
                :missing-required-keys #{}}
               (map-ev 0)))
        (is (= {:schema/path []
                :input/path []
                :evidence/type :map
                :evidence/polarity :contradicts
                :closed? false
                :recognized-keys #{}
                :unrecognized-keys #{:extra}
                :missing-required-keys #{:a :b}}
               (map-ev 1)))
        (testing "open map with only optional keys and unrecognized keys is neutral (no required keys missing)"
          (let [arities-open {1 [:catn [:m [:and [:map [:a {:optional true} :string]] [:fn (constantly false)]]]]}
                ape-open (dwim/collect-evidence (induce-parse-error {:arities arities-open :argv [{:extra 1}]}))
                ev (first (get-in ape-open [:arity-candidates 0 :param-candidates 0 [] :param-candidate/evidence :map-observations]))]
            (is (= {:schema/path [0]
                    :input/path []
                    :evidence/type :map
                    :evidence/polarity :neutral
                    :closed? false
                    :recognized-keys #{}
                    :unrecognized-keys #{:extra}
                    :missing-required-keys #{}}
                   ev)))))))

  (testing "sequential, set, tuple observations and unrealized lazy-seq safety"
    (let [lazy-vec-val (take 2 (iterate inc 0))
          lazy-seq-val (take 2 (iterate inc 0))
          _ (is (not (realized? lazy-vec-val)))
          _ (is (not (realized? lazy-seq-val)))
          arities {6 [:catn
                      [:vec-ok-bounds [:vector {:min 1 :max 3} :string]]
                      [:vec-bad-bounds [:vector {:min 2} :int]]
                      [:set-ok-bounds [:set {:min 1 :max 3} :string]]
                      [:set-bad-bounds [:set {:max 1} :int]]
                      [:tuple-bad-size [:tuple :int :string]]
                      [:lazy-vec [:vector :int]]]}
          argv [[1]
                [1]
                #{1}
                #{1 2}
                [1]
                lazy-vec-val]
          ape (dwim/collect-evidence (induce-parse-error {:arities arities :argv argv}))
          pcs (get-in ape [:arity-candidates 0 :param-candidates])
          seq-ev (fn [pos] (first (get-in pcs [pos [] :param-candidate/evidence :sequential-observations])))
          set-ev (fn [pos] (first (get-in pcs [pos [] :param-candidate/evidence :set-observations])))
          tup-ev (fn [pos] (first (get-in pcs [pos [] :param-candidate/evidence :tuple-observations])))
          seq-pe (-> (induce-parse-error {:arities {1 [:catn [:s [:sequential {:min 5} :int]]]}
                                          :argv [[1]]})
                     (assoc-in [:argv 0] lazy-seq-val))
          seq-ape (dwim/collect-evidence seq-pe)
          lazy-seq-ev (first (get-in seq-ape [:arity-candidates 0 :param-candidates 0 [] :param-candidate/evidence :sequential-observations]))]
      (and
        (is (= {:schema/path [] :input/path [] :evidence/type :sequential :evidence/polarity :supports :value/count 1 :min 1 :max 3}
               (seq-ev 0)))
        (is (= {:schema/path [] :input/path [] :evidence/type :sequential :evidence/polarity :contradicts :value/count 1 :min 2}
               (seq-ev 1)))
        (is (= {:schema/path [] :input/path [] :evidence/type :set :evidence/polarity :supports :value/count 1 :min 1 :max 3}
               (set-ev 2)))
        (is (= {:schema/path [] :input/path [] :evidence/type :set :evidence/polarity :contradicts :value/count 2 :max 1}
               (set-ev 3)))
        (is (= {:schema/path [] :input/path [] :evidence/type :tuple :evidence/polarity :contradicts :schema/count 2 :value/count 1}
               (tup-ev 4)))
        (is (not (realized? lazy-vec-val)) "collect-evidence must not force an unrealized LazySeq on vector schema")
        (is (= {:schema/path [] :input/path [] :evidence/type :sequential :evidence/polarity :neutral :min 5}
               lazy-seq-ev))
        (is (not (realized? lazy-seq-val)) "collect-evidence must not force an unrealized LazySeq on sequential schema"))))

  (testing "nilability-evidence"
    (with-test-registry {::nullable [:maybe :string]}
      (let [arities {5 [:catn
                        [:and-nullable [:and [:or :string :nil] :int]]
                        [:or-non-nil [:or :string :int]]
                        [:orn-non-nil [:orn [:a :string] [:b :int]]]
                        [:or-map-nested-nil [:or [:map [:a :string]] :int]]
                        [:map-with-or-nil [:map [:a [:or :string :nil]] [:b ::nullable] [:c :int]]]]}
            argv [nil nil nil {:a nil} {:a nil :b nil :c "bad"}]
            ape (dwim/collect-evidence (induce-parse-error {:arities arities :argv argv}))
            pcs (get-in ape [:arity-candidates 0 :param-candidates])
            nil-ev (fn [pos path]
                     (get-in pcs [pos path :param-candidate/evidence :nilability-evidence]))]
        (and
          (is (= [{:evidence/type :nilability
                   :evidence/polarity :contradicts
                   :schema/path []
                   :input/path []
                   :governing/schema-path []}]
                 (nil-ev 0 [])))
          (is (= [{:evidence/type :nilability
                   :evidence/polarity :contradicts
                   :schema/path [0]
                   :input/path []
                   :governing/schema-path []}]
                 (nil-ev 1 [0])))
          (is (= [{:evidence/type :nilability
                   :evidence/polarity :contradicts
                   :schema/path [1]
                   :input/path []
                   :governing/schema-path []}]
                 (nil-ev 1 [1])))
          (is (= [{:evidence/type :nilability
                   :evidence/polarity :contradicts
                   :schema/path [:a]
                   :input/path []
                   :governing/schema-path []}]
                 (nil-ev 2 [:a])))
          (is (= [{:evidence/type :nilability
                   :evidence/polarity :contradicts
                   :schema/path [0 :a]
                   :input/path [:a]
                   :governing/schema-path [0 :a]}]
                 (nil-ev 3 [0]))
              "nested nil inside map is NOT hijacked by root :or at []")
          (is (= #{{:evidence/type :nilability
                    :evidence/polarity :supports
                    :schema/path [:a]
                    :input/path [:a]
                    :governing/schema-path [:a]}
                   {:evidence/type :nilability
                    :evidence/polarity :supports
                    :schema/path [:b]
                    :input/path [:b]
                    :governing/schema-path [:b]}}
                 (set (nil-ev 4 []))))))))

  (testing "absent optional keys instead of nil values"
    (let [ape (dwim/collect-evidence
                (induce-parse-error {:arities {1 [:catn [:s :string]]}
                                     :argv [(->Client)]}))
          candidate (first (:arity-candidates ape))
          obs (first (get-in candidate [:param-candidates 0 [] :param-candidate/evidence :type-observations]))]
      (and
        (is (not (contains? candidate :name))
            "non-:altn arity candidate omits :name")
        (is (not (contains? obs :actual/type))
            "opaque object omits :actual/type instead of storing nil")
        (is (= {:schema/path []
                :input/path []
                :evidence/type :type
                :evidence/polarity :neutral
                :expected/type :string
                :relation :unknown}
               obs))))))

(deftest fix-ref-union-test
  (testing "fix scenario: :ref union expansion, wrapper shallow filtering, and nested co-traversal"
    (with-test-registry
      {::cmd        [:map [:a :string] [:b :string]]
       ::opts       [:maybe [:map [:field :string]]]
       ::ClientOpts [:or
                     (g/instance-schema gcp.dwim_test.ClientOpts)
                     [:maybe
                      [:map
                       [:y :string]
                       [:z :string]]]]
       ::client     [:or
                     (g/instance-schema gcp.dwim_test.Client)
                     [:ref ::ClientOpts]]}
      (let [arities {1 [:altn
                        [:cmd [:catn [:cmd ::cmd]]]
                        [:project [:catn [:projectId :string]]]
                        [:opts [:catn [:opts ::opts]]]
                        [:client [:catn [:client ::client]]]]}
            parsed   (induce-parse-error {:arities arities :argv [{:z 42}]})
            filtered (-> parsed
                         dwim/shallow-count-filter-candidates
                         dwim/shallow-type-filter-candidates)
            ape      (dwim/collect-evidence filtered)
            by-name  (into {} (map (juxt :name identity)) (:arity-candidates ape))
            client-pcs (get-in by-name [:client :param-candidates 0])
            cmd-ev     (get-in by-name [:cmd :param-candidates 0 [] :param-candidate/evidence])
            opts-ev    (get-in by-name [:opts :param-candidates 0 [] :param-candidate/evidence])
            map-ev     (get-in client-pcs [[1 1] :param-candidate/evidence])
            int-parsed (induce-parse-error {:arities arities :argv [42]})
            int-filtered (-> int-parsed
                             dwim/shallow-count-filter-candidates
                             dwim/shallow-type-filter-candidates)
            str-arities {1 [:altn
                            [:cmd [:catn [:cmd ::cmd]]]
                            [:opts [:catn [:opts ::opts]]]
                            [:project [:catn [:projectId [:string {:min 20}]]]]]}
            str-parsed (induce-parse-error {:arities str-arities :argv ["not-a-map"]})
            str-filtered (-> str-parsed
                             dwim/shallow-count-filter-candidates
                             dwim/shallow-type-filter-candidates)
            nil-map-ape (dwim/collect-evidence
                          (induce-parse-error {:arities {1 [:catn [:m [:map [:c ::client] [:bad :int]]]]}
                                               :argv    [{:c nil :bad "nope"}]}))
            nil-and-ape (dwim/collect-evidence
                          (induce-parse-error {:arities {1 [:catn [:c [:and ::client :int]]]}
                                               :argv    [nil]}))]
        (and
          (is (= #{[0] [1 0] [1 1]}
                 (set (keys (get-in parsed [:arity-candidates 3 :param-candidates 0]))))
              ":ref ::ClientOpts union splits into [1 0] and [1 1]")
          (is (= [:cmd :opts :client]
                 (mapv :name (:arity-candidates filtered)))
              ":project is eliminated for map input while wrapper/union map candidates survive")
          (is (= [:client]
                 (mapv :name (:arity-candidates int-filtered)))
              "registered :map, [:maybe :map], and :string are eliminated for integer input")
          (is (= [:project]
                 (mapv :name (:arity-candidates str-filtered)))
              "registered :map and [:maybe :map] wrappers are eliminated for string input")
          (is (= [{:schema/path []
                   :input/path []
                   :evidence/type :map
                   :evidence/polarity :contradicts
                   :closed? false
                   :recognized-keys #{}
                   :unrecognized-keys #{:z}
                   :missing-required-keys #{:a :b}}]
                 (:map-observations cmd-ev)))
          (is (= [{:schema/path [0]
                   :input/path []
                   :evidence/type :map
                   :evidence/polarity :contradicts
                   :closed? false
                   :recognized-keys #{}
                   :unrecognized-keys #{:z}
                   :missing-required-keys #{:field}}]
                 (:map-observations opts-ev)))
          (is (= [{:schema/path [1 1 0]
                   :input/path []
                   :evidence/type :map
                   :evidence/polarity :supports
                   :closed? false
                   :recognized-keys #{:z}
                   :unrecognized-keys #{}
                   :missing-required-keys #{:y}}]
                 (:map-observations map-ev)))
          (is (= #{[[1 1] [] :maybe :map :unknown :neutral]
                   [[1 1 0] [] :map :map :match :supports]
                   [[1 1 0 :z] [:z] :string :int :mismatch :contradicts]}
                 (into #{}
                       (map (juxt :schema/path :input/path :expected/type :actual/type :relation :evidence/polarity))
                       (:type-observations map-ev))))
          (is (= [{:evidence/type :nilability
                   :evidence/polarity :supports
                   :schema/path [:c]
                   :input/path [:c]
                   :governing/schema-path [:c]}]
                 (get-in nil-map-ape [:arity-candidates 0 :param-candidates 0 [] :param-candidate/evidence :nilability-evidence]))
              "nilability sees through ::client and [:ref ::ClientOpts] to [:maybe ...]")
          (is (= [{:evidence/type :nilability
                   :evidence/polarity :contradicts
                   :schema/path []
                   :input/path []
                   :governing/schema-path []}]
                 (get-in nil-and-ape [:arity-candidates 0 :param-candidates 0 [] :param-candidate/evidence :nilability-evidence]))
              "[:and ::client :int] rejects nil because :int rejects nil"))))))

(deftest deep-by-ref-evidence-test
  (testing "deep/by-ref produces identical map-observations to inline deep schema"
    (let [terminal-map-schema [:and
                               [:map {:closed true} [:a :string] [:b :string]]
                               [:fn {:error/message "invariant error msg"} '(fn [arg] (= (:a arg) "foo"))]]
          seq-of-seq [:sequential {:min 1} [:sequential {:min 1} terminal-map-schema]]
          deep [:map {:closed true} ["0" [:map {:closed true} ["1" [:map {:closed true} ["2" seq-of-seq]]]]]]]
      (with-test-registry {::terminal-map terminal-map-schema
                           ::seq-of       [:sequential {:min 1} ::terminal-map]
                           ::seq-of-seq   [:sequential {:min 1} [:ref ::seq-of]]
                           :deep/by-ref   [:map {:closed true} ["0" [:map {:closed true} ["1" [:map {:closed true} ["2" [:ref ::seq-of-seq]]]]]]]}
        (let [errant-deep {"0" {"1" {"2" [[{:a 42 :c :foo}]]}}}
              ape (dwim/collect-evidence
                    (induce-parse-error {:arities {2 [:catn [:by-value deep] [:by-ref :deep/by-ref]]}
                                         :argv    [errant-deep errant-deep]}))
              pcs (get-in ape [:arity-candidates 0 :param-candidates])]
          (is (= (get-in pcs [0 [] :param-candidate/evidence :map-observations])
                 (get-in pcs [1 [] :param-candidate/evidence :map-observations]))))))))

(deftest recursive-ref-evidence-test
  (testing "recursive :ref schema terminates cleanly at finite depth"
    (with-test-registry {::node [:map [:val :int] [:next {:optional true} [:ref ::node]]]}
      (let [ape1 (dwim/collect-evidence
                   (induce-parse-error {:arities {1 [:catn [:n ::node]]}
                                        :argv    [{:val 1 :next {:val "bad"}}]}))
            ape2 (dwim/collect-evidence
                   (induce-parse-error {:arities {1 [:catn [:n ::node]]}
                                        :argv    [{:val 1 :next {:val 2 :next {:val "bad"}}}]}))
            ev1  (get-in ape1 [:arity-candidates 0 :param-candidates 0 [] :param-candidate/evidence])
            ev2  (get-in ape2 [:arity-candidates 0 :param-candidates 0 [] :param-candidate/evidence])]
        (and
          (is (= #{[[] []]
                   [[:next] [:next]]}
                 (into #{} (map (juxt :schema/path :input/path)) (:map-observations ev1))))
          (is (= #{[[] [] :map :map :match]
                   [[:val] [:val] :int :int :match]
                   [[:next] [:next] :map :map :match]
                   [[:next :val] [:next :val] :int :string :mismatch]}
                 (into #{} (map (juxt :schema/path :input/path :expected/type :actual/type :relation)) (:type-observations ev1))))
          (is (= #{[[] []]
                   [[:next] [:next]]
                   [[:next :next] [:next :next]]}
                 (into #{} (map (juxt :schema/path :input/path)) (:map-observations ev2))))
          (is (= #{[[:next :next :val] [:next :next :val] :int :string :mismatch]}
                 (into #{}
                       (comp
                         (filter #(= :contradicts (:evidence/polarity %)))
                         (map (juxt :schema/path :input/path :expected/type :actual/type :relation)))
                       (:type-observations ev2)))))))))

(deftest shallow-type-wrapper-peeling-test
  (testing "schema-outer-type wrapper peeling in shallow-type-filter-candidates"
    (with-test-registry {::inner-map   [:and [:map [:a :int]] [:fn (constantly true)]]
                         ::wrapped-map [:maybe [:ref ::inner-map]]}
      (let [arities {1 [:altn
                        [:wrapped-map [:catn [:x ::wrapped-map]]]
                        [:map-of      [:catn [:x [:map-of :string :int]]]]
                        [:tuple       [:catn [:x [:tuple :int :string]]]]
                        [:re          [:catn [:x [:re #"^ok$"]]]]]}]
        (and
          (is (= [:wrapped-map :map-of]
                 (mapv :name (:arity-candidates
                                (dwim/shallow-type-filter-candidates
                                  (induce-parse-error {:arities arities :argv [{:a "bad"}]}))))))
          (is (= [:tuple]
                 (mapv :name (:arity-candidates
                                (dwim/shallow-type-filter-candidates
                                  (induce-parse-error {:arities arities :argv [[1]]}))))))
          (is (= [:re]
                 (mapv :name (:arity-candidates
                                (dwim/shallow-type-filter-candidates
                                  (induce-parse-error {:arities arities :argv ["nope"]})))))))))))

(deftest predicate-evidence-test
  (testing "valid Client instance and leaf constraints inside failing map produce :supports"
    (with-test-registry {:gcp.dwim-test/client-inst (g/instance-schema gcp.dwim_test.Client)}
      (let [schema [:map
                    [:client :gcp.dwim-test/client-inst]
                    [:mode [:enum :fast :safe]]
                    [:ver [:= 2]]
                    [:tag [:re #"^v\d+$"]]
                    [:n 'number?]
                    [:even [:fn {:error/message "must be even"} 'even?]]
                    [:timeout :int]]
            ape    (dwim/collect-evidence
                     (induce-parse-error {:arities {1 [:catn [:cfg schema]]}
                                          :argv    [{:client  (->Client)
                                                     :mode    :fast
                                                     :ver     2
                                                     :tag     "v1"
                                                     :n       3.5
                                                     :even    4
                                                     :timeout "bad"}]}))
            preds  (get-in ape [:arity-candidates 0 :param-candidates 0 [] :param-candidate/evidence :predicate-observations])
            by-in  (into {} (map (juxt :input/path identity)) preds)]
        (and
          (is (= {:schema/path       [:client]
                  :input/path        [:client]
                  :evidence/type     :predicate
                  :evidence/polarity :supports
                  :predicate/type    :fn
                  :schema/key        :gcp.dwim-test/client-inst}
                 (get by-in [:client])))
          (is (not (contains? (get by-in [:client]) :message)))
          (is (= :supports (get-in by-in [[:mode] :evidence/polarity])))
          (is (= :enum (get-in by-in [[:mode] :predicate/type])))
          (is (= :supports (get-in by-in [[:ver] :evidence/polarity])))
          (is (= := (get-in by-in [[:ver] :predicate/type])))
          (is (= :supports (get-in by-in [[:tag] :evidence/polarity])))
          (is (= :re (get-in by-in [[:tag] :predicate/type])))
          (is (= :supports (get-in by-in [[:n] :evidence/polarity])))
          (is (= 'number? (get-in by-in [[:n] :predicate/type])))
          (is (= :supports (get-in by-in [[:even] :evidence/polarity])))
          (is (= :fn (get-in by-in [[:even] :predicate/type])))))))

  (testing "failing leaf constraints and :scalar vs aggregate mismatch"
    (let [client-schema (g/instance-schema gcp.dwim_test.Client)
          schema [:map
                  [:client client-schema]
                  [:mode [:enum :fast :safe]]
                  [:ver [:= 2]]
                  [:tag-str [:re #"^v\d+$"]]
                  [:tag-int [:re #"^v\d+$"]]
                  [:n 'number?]
                  [:even [:fn {:error/message "must be even"} 'even?]]]
          ape    (dwim/collect-evidence
                   (induce-parse-error {:arities {1 [:catn [:cfg schema]]}
                                        :argv    [{:client  {:z 42}
                                                   :mode    :other
                                                   :ver     9
                                                   :tag-str "bad"
                                                   :tag-int 123
                                                   :n       "nope"
                                                   :even    3}]}))
          ev     (get-in ape [:arity-candidates 0 :param-candidates 0 [] :param-candidate/evidence])
          preds  (into {} (map (juxt :input/path identity)) (:predicate-observations ev))
          types  (into {} (map (juxt :input/path identity)) (:type-observations ev))]
      (and
        (is (= :mismatch (get-in types [[:client] :relation])))
        (is (= :contradicts (get-in types [[:client] :evidence/polarity])))
        (is (= {:schema/path       [:client]
                :input/path        [:client]
                :evidence/type     :predicate
                :evidence/polarity :contradicts
                :predicate/type    :fn
                :message           "not an instance of gcp.dwim_test.Client"}
               (get preds [:client])))
        (is (= :contradicts (get-in preds [[:mode] :evidence/polarity])))
        (is (= :contradicts (get-in preds [[:ver] :evidence/polarity])))
        (is (= :contradicts (get-in preds [[:tag-str] :evidence/polarity])))
        (is (not (contains? preds [:tag-int]))
            "non-string :re omits predicate observation because type-observations records mismatch")
        (is (= :mismatch (get-in types [[:tag-int] :relation])))
        (is (= :contradicts (get-in preds [[:n] :evidence/polarity])))
        (is (= "must be even" (get-in preds [[:even] :message]))))))

  (testing "passing-:or sibling guard avoids false :supports on unvisited failing branches"
    (let [schema [:map
                  [:c [:or (g/instance-schema gcp.dwim_test.Client) [:map [:x :int]]]]
                  [:bad :int]]
          ape-map    (dwim/collect-evidence
                       (induce-parse-error {:arities {1 [:catn [:m schema]]}
                                            :argv    [{:c {:x 1} :bad "nope"}]}))
          ape-client (dwim/collect-evidence
                       (induce-parse-error {:arities {1 [:catn [:m schema]]}
                                            :argv    [{:c (->Client) :bad "nope"}]}))
          preds-map    (:predicate-observations (get-in ape-map [:arity-candidates 0 :param-candidates 0 [] :param-candidate/evidence]))
          preds-client (:predicate-observations (get-in ape-client [:arity-candidates 0 :param-candidates 0 [] :param-candidate/evidence]))]
      (and
        (is (= [{:schema/path       [:c 0]
                 :input/path        [:c]
                 :evidence/type     :predicate
                 :evidence/polarity :contradicts
                 :predicate/type    :fn}]
               preds-map))
        (is (= [{:schema/path       [:c 0]
                 :input/path        [:c]
                 :evidence/type     :predicate
                 :evidence/polarity :supports
                 :predicate/type    :fn}]
               preds-client)))))

  (testing "unrealized LazySeq is not realized by collect-predicate-evidence"
    (let [lazy-val (take 2 (iterate inc 0))
          _        (is (not (realized? lazy-val)))
          ape      (dwim/collect-evidence
                     (induce-parse-error {:arities {1 [:catn [:v [:and [:fn (constantly true)] [:vector :int]]]]}
                                          :argv    [lazy-val]}))
          ev       (get-in ape [:arity-candidates 0 :param-candidates 0 [] :param-candidate/evidence])]
      (and
        (is (not (contains? ev :predicate-observations)))
        (is (not (realized? lazy-val))))))

  (testing "mixed map observation retains all key-set facets alongside coarse polarity"
    (let [ape (dwim/collect-evidence
                (induce-parse-error {:arities {1 [:catn [:m [:map [:a :string] [:b :int]]]]}
                                     :argv    [{:a "ok" :extra 1}]}))
          map-ev (first (get-in ape [:arity-candidates 0 :param-candidates 0 [] :param-candidate/evidence :map-observations]))]
      (is (= {:schema/path           []
              :input/path            []
              :evidence/type         :map
              :evidence/polarity     :supports
              :closed?               false
              :recognized-keys       #{:a}
              :unrecognized-keys     #{:extra}
              :missing-required-keys #{:b}}
             map-ev)))))

(deftest fix-scalar-mismatch-evidence-test
  (testing "fix scenario: instance-schema branches record :scalar mismatch and :predicate contradictions"
    (with-test-registry
      {::cmd        [:map [:a :string] [:b :string]]
       ::opts       [:maybe [:map [:field :string]]]
       ::ClientOpts [:or
                     (g/instance-schema gcp.dwim_test.ClientOpts)
                     [:maybe
                      [:map
                       [:y :string]
                       [:z :string]]]]
       ::client     [:or
                     (g/instance-schema gcp.dwim_test.Client)
                     [:ref ::ClientOpts]]}
      (let [arities    {1 [:altn
                           [:cmd [:catn [:cmd ::cmd]]]
                           [:project [:catn [:projectId :string]]]
                           [:opts [:catn [:opts ::opts]]]
                           [:client [:catn [:client ::client]]]]}
            ape        (-> (induce-parse-error {:arities arities :argv [{:z 42}]})
                           dwim/shallow-count-filter-candidates
                           dwim/shallow-type-filter-candidates
                           dwim/collect-evidence)
            by-name    (into {} (map (juxt :name identity)) (:arity-candidates ape))
            client-pcs (get-in by-name [:client :param-candidates 0])
            ev-0       (get-in client-pcs [[0] :param-candidate/evidence])
            ev-1-0     (get-in client-pcs [[1 0] :param-candidate/evidence])]
        (and
          (is (= [{:schema/path       [0]
                   :input/path        []
                   :evidence/type     :type
                   :evidence/polarity :contradicts
                   :expected/type     :fn
                   :actual/type       :map
                   :relation          :mismatch}]
                 (:type-observations ev-0)))
          (is (= [{:schema/path       [0]
                   :input/path        []
                   :evidence/type     :predicate
                   :evidence/polarity :contradicts
                   :predicate/type    :fn
                   :message           "not an instance of gcp.dwim_test.Client"}]
                 (:predicate-observations ev-0)))
          (is (= [{:schema/path       [1 0]
                   :input/path        []
                   :evidence/type     :type
                   :evidence/polarity :contradicts
                   :expected/type     :fn
                   :actual/type       :map
                   :relation          :mismatch}]
                 (:type-observations ev-1-0)))
          (is (= [{:schema/path       [1 0]
                   :input/path        []
                   :evidence/type     :predicate
                   :evidence/polarity :contradicts
                   :predicate/type    :fn
                   :message           "not an instance of gcp.dwim_test.ClientOpts"}]
                 (:predicate-observations ev-1-0))))))))

(deftest deep-filter-fix-pipeline-test
  (testing "full fix pipeline narrows {:z 42} to :client and its ::ClientOpts map branch"
    (with-test-registry
      {::cmd        [:map [:a :string] [:b :string]]
       ::opts       [:maybe [:map [:field :string]]]
       ::ClientOpts [:or
                     (g/instance-schema gcp.dwim_test.ClientOpts)
                     [:maybe
                      [:map
                       [:y :string]
                       [:z :string]]]]
       ::client     [:or
                     (g/instance-schema gcp.dwim_test.Client)
                     [:ref ::ClientOpts]]}
      (let [arities  {1 [:altn
                         [:cmd [:catn [:cmd ::cmd]]]
                         [:project [:catn [:projectId :string]]]
                         [:opts [:catn [:opts ::opts]]]
                         [:client [:catn [:client ::client]]]]}
            filtered (-> (induce-parse-error {:arities arities :argv [{:z 42}]})
                         dwim/shallow-count-filter-candidates
                         dwim/shallow-type-filter-candidates
                         dwim/collect-evidence
                         dwim/deep-filter-candidates)
            winner   (first (:arity-candidates filtered))
            pcs      (get-in winner [:param-candidates 0])
            ev       (get-in pcs [[1 1] :param-candidate/evidence])]
        (and
          (is (= [:client] (mapv :name (:arity-candidates filtered))))
          (is (= #{[1 1]} (set (keys pcs))))
          (is (= #{:z} (get-in ev [:map-observations 0 :recognized-keys])))
          (is (some #(and (= [1 1 0 :z] (:schema/path %))
                          (= :mismatch (:relation %)))
                    (:type-observations ev)))))))

  (testing "required map recognizing supplied key dominates all-optional closed options map"
    (with-test-registry
      {::opts [:map {:closed true} [:field {:optional true} :string]]
       ::req  [:map [:projectId :string] [:datasetId :string]]}
      (let [arities  {1 [:altn
                         [:opts [:catn [:opts ::opts]]]
                         [:req [:catn [:req ::req]]]]}
            filtered (-> (induce-parse-error {:arities arities :argv [{:projectId 42}]})
                         dwim/shallow-count-filter-candidates
                         dwim/shallow-type-filter-candidates
                         dwim/collect-evidence
                         dwim/deep-filter-candidates)]
        (is (= [:req] (mapv :name (:arity-candidates filtered))))))))

(deftest deep-filter-pareto-properties-test
  (let [run-deep (fn [arities argv]
                   (-> (induce-parse-error {:arities arities :argv argv})
                       dwim/shallow-count-filter-candidates
                       dwim/shallow-type-filter-candidates
                       dwim/collect-evidence
                       dwim/deep-filter-candidates))]
    (testing "intra-position union pruning within a single arity candidate"
      (let [schema   [:or (g/instance-schema gcp.dwim_test.Client) [:map [:a :string] [:b :int]]]
            filtered (run-deep {1 [:catn [:arg schema]]} [{:a "ok" :b "bad"}])
            pcs      (get-in filtered [:arity-candidates 0 :param-candidates 0])]
        (is (= #{[1]} (set (keys pcs))))))

    (testing "incomparable recognized map keys preserve both candidates"
      (let [arities  {1 [:altn
                         [:a [:catn [:m [:map [:a :string]]]]]
                         [:b [:catn [:m [:map [:b :string]]]]]]}
            filtered (run-deep arities [{:a 1 :b 2}])]
        (is (= [:a :b] (mapv :name (:arity-candidates filtered))))))

    (testing "disjoint failing positions remain incomparable"
      (let [arities  {2 [:altn
                         [:fail-pos-1 [:catn [:x :int] [:y :string]]]
                         [:fail-pos-0 [:catn [:x :string] [:y :int]]]]}
            filtered (run-deep arities [1 2])]
        (is (= [:fail-pos-1 :fail-pos-0] (mapv :name (:arity-candidates filtered))))))

    (testing "stacked wrappers at same :input/path do not inflate support"
      (let [arities  {1 [:altn
                         [:wrapped [:catn [:m [:maybe [:maybe [:map [:a :string]]]]]]]
                         [:plain   [:catn [:m [:map [:a :string]]]]]]}
            filtered (run-deep arities [{:a 42}])]
        (is (= [:wrapped :plain] (mapv :name (:arity-candidates filtered))))))

    (testing "nested predicate support breaks root map tie"
      (let [arities  {1 [:altn
                         [:client-arity [:catn [:m [:map [:client (g/instance-schema gcp.dwim_test.Client)] [:timeout :int]]]]]
                         [:opts-arity   [:catn [:m [:map [:client (g/instance-schema gcp.dwim_test.ClientOpts)] [:timeout :int]]]]]]}
            filtered (run-deep arities [{:client (->Client) :timeout "bad"}])]
        (is (= [:client-arity] (mapv :name (:arity-candidates filtered))))))

    (testing "missing-required-key comparison applies only when recognized keys are shared"
      (let [fewer-missing (run-deep {1 [:altn
                                        [:a-only [:catn [:m [:map [:a :string]]]]]
                                        [:a-b    [:catn [:m [:map [:a :string] [:b :string]]]]]]}
                                    [{:a 42}])
            incomp-missing (run-deep {1 [:altn
                                         [:a-b [:catn [:m [:map [:a :string] [:b :string]]]]]
                                         [:a-c [:catn [:m [:map [:a :string] [:c :string]]]]]]}
                                     [{:a 42}])
            zero-recognized (run-deep {1 [:altn
                                          [:a   [:catn [:m [:map [:a :string]]]]]
                                          [:b-c [:catn [:m [:map [:b :string] [:c :string]]]]]]}
                                      [{:z 42}])]
        (and
          (is (= [:a-only] (mapv :name (:arity-candidates fewer-missing))))
          (is (= [:a-b :a-c] (mapv :name (:arity-candidates incomp-missing))))
          (is (= [:a :b-c] (mapv :name (:arity-candidates zero-recognized)))))))))

(deftest render-safe-str-test
  (testing "bounded, cycle-aware, lazy-safe printing"
    (let [long-s   (apply str (repeat 30 "a"))
          byte-arr (.getBytes "abcdefghijklmnopqrstuvwxyz" "UTF-8")
          prim-arr (int-array [1 2 3])
          cyclic   (doto (java.util.ArrayList.) (.add "x"))
          _        (.add cyclic cyclic)
          lazy-val (take 2 (iterate inc 0))]
      (and
        (is (= "\"aaaaaaaaaaaaaaaa…\"" (dwim/safe-str long-s)))
        (is (clojure.string/starts-with? (dwim/safe-str byte-arr) "#bytes[26]("))
        (is (= "#array[1 2 3]" (dwim/safe-str prim-arr)))
        (is (= "[\"x\" #ref]" (dwim/safe-str cyclic)))
        (is (= "#<LazySeq (unrealized)>" (dwim/safe-str lazy-val)))
        (is (not (realized? lazy-val)) "safe-str must not force unrealized LazySeq")))))

(deftest render-unambiguous-fix-test
  (testing "full pipeline render on fix scenario highlights recognized keys and failures"
    (with-test-registry
      {::cmd        [:map [:a :string] [:b :string]]
       ::opts       [:maybe [:map [:field :string]]]
       ::ClientOpts [:or
                     (g/instance-schema gcp.dwim_test.ClientOpts)
                     [:maybe
                      [:map
                       [:y :string]
                       [:z :string]]]]
       ::client     [:or
                     (g/instance-schema gcp.dwim_test.Client)
                     [:ref ::ClientOpts]]}
      (let [arities  {1 [:altn
                         [:cmd [:catn [:cmd ::cmd]]]
                         [:project [:catn [:projectId :string]]]
                         [:opts [:catn [:opts ::opts]]]
                         [:client [:catn [:client ::client]]]]}
            analyzed (-> (induce-parse-error {:arities arities :argv [{:z 42}]})
                         dwim/shallow-count-filter-candidates
                         dwim/shallow-type-filter-candidates
                         dwim/collect-evidence
                         dwim/deep-filter-candidates)
            model    (dwim/build-render-model analyzed)
            rendered (dwim/format-render-model model)]
        (and
          (is (true? (:unambiguous? model)))
          (is (not (contains? model :where)))
          (is (= :gcp.dwim-test/ClientOpts
                 (get-in model [:arities 0 :params 0 :branches 0 :schema/key])))
          (is (= "(gcp.dwim-test/facade ❌)" (:markers model)))
          (is (clojure.string/includes? rendered "(gcp.dwim-test/facade ❌)"))
          (is (clojure.string/includes? rendered "    where <client> is :gcp.dwim-test/client"))
          (is (clojure.string/includes? rendered "    ❌ <client: ClientOpts>"))
          (is (clojure.string/includes? rendered "        schema: :gcp.dwim-test/ClientOpts"))
          (is (clojure.string/includes? rendered "        expected any of:\n          - map (:y, :z)\n          - nil"))
          (is (clojure.string/includes? rendered "        matched:\n          - recognized keys:\n              - :z ❌ — should be a string (got 42)"))
          (is (clojure.string/includes? rendered "        errors:\n          - :y — missing required key (expected string)"))
          (is (clojure.string/includes? rendered "implicated: {:z 42}"))
          (is (clojure.string/includes? rendered "(gcp.global/get-schema :gcp.dwim-test/ClientOpts)"))
          (is (clojure.string/includes? rendered "(clojure.repl/doc gcp.dwim-test/facade)"))))))

  (testing "describe-schema sorts required map keys ahead of optional keys"
    (is (= "closed map (:req, :opt1?, :opt2?, :opt3?, :opt4?, …)"
           (dwim/describe-schema
             [:map {:closed true}
              [:opt1 {:optional true} :string]
              [:opt2 {:optional true} :string]
              [:opt3 {:optional true} :string]
              [:opt4 {:optional true} :string]
              [:opt5 {:optional true} :string]
              [:req :int]]))))

  (testing "multi-arg unambiguous invocation shows per-arg ✅/❌ markers and aligned where block"
    (let [arities  {3 [:catn [:id :int] [:name [:string {:min 5}]] [:flag :boolean]]}
          rendered (dwim/render-parse-error
                     {:facade       'gcp.dwim-test/facade
                      :cmd          ::test
                      :arity        3
                      :argv         [42 "bad" true]
                      :arity-schema (get (compile-arity-schemas arities) 3)})]
      (and
        (is (clojure.string/includes? rendered "(gcp.dwim-test/facade ✅ ❌ ✅)"))
        (is (clojure.string/includes? rendered "    where <id>   is :int\n          <name> is string (min 5 chars)\n          <flag> is :boolean"))
        (is (clojure.string/includes? rendered "✅ <id>"))
        (is (clojure.string/includes? rendered "❌ <name>"))
        (is (clojure.string/includes? rendered "✅ <flag>"))))))

(deftest render-ambiguous-and-edge-cases-test
  (testing "ambiguous arity tie with identical markers hoists markers globally once"
    (let [arities  {1 [:altn
                       [:a [:catn [:cfg [:map [:a :string]]]]]
                       [:b [:catn [:cfg [:map [:b :string]]]]]]}
          analyzed (dwim/analyze-parse-error
                     {:facade       'gcp.dwim-test/facade
                      :cmd          ::test
                      :arity        1
                      :argv         [{:a 1 :b 2}]
                      :arity-schema (get (compile-arity-schemas arities) 1)})
          model    (dwim/build-render-model analyzed)
          rendered (dwim/format-render-model model)]
      (and
        (is (false? (:unambiguous? model)))
        (is (not (contains? model :where)))
        (is (= "(gcp.dwim-test/facade ❌)" (:markers model)))
        (is (= 1 (count (re-seq #"\(gcp\.dwim-test/facade ❌\)" rendered))))
        (is (clojure.string/includes? rendered "    where <cfg> is map (:a)"))
        (is (clojure.string/includes? rendered "    where <cfg> is map (:b)"))
        (is (= 2 (count (:arities model))))
        (is (clojure.string/includes? rendered "Could not uniquely determine signature"))
        (is (clojure.string/includes? rendered "              - :a ❌ — should be a string (got 1)"))
        (is (clojure.string/includes? rendered "              - :b ❌ — should be a string (got 2)")))))

  (testing "ambiguous arity tie with consistent placeholder bindings hoists deduplicated Where: section"
    (with-test-registry
      {::client [:or (g/instance-schema gcp.dwim_test.Client) [:map [:host :string]]]
       ::opts   [:map [:pageSize :int]]}
      (let [arities  {2 [:altn
                         [:by-proj [:catn [:client ::client] [:projectId :string]]]
                         [:by-opts [:catn [:client ::client] [:opts ::opts]]]]}
            analyzed (dwim/analyze-parse-error
                       {:facade       'gcp.dwim-test/facade
                        :cmd          ::test
                        :arity        2
                        :argv         [nil 42]
                        :arity-schema (get (compile-arity-schemas arities) 2)})
            model    (dwim/build-render-model analyzed)
            rendered (dwim/format-render-model model)]
        (and
          (is (false? (:unambiguous? model)))
          (is (= [{:label "<client>" :schema ":gcp.dwim-test/client"}
                  {:label "<projectId>" :schema ":string"}
                  {:label "<opts>" :schema ":gcp.dwim-test/opts"}]
                 (:where model)))
          (is (clojure.string/includes? rendered "Where:\n  <client>    is :gcp.dwim-test/client\n  <projectId> is :string\n  <opts>      is :gcp.dwim-test/opts"))
          (is (= 1 (count (re-seq #"<client>\s+is :gcp\.dwim-test/client" rendered))))
          (is (not (clojure.string/includes? rendered "    where ")))
          (is (not (clojure.string/includes? rendered "<opts: opts>")))
          (is (not (clojure.string/includes? rendered "schema: :gcp.dwim-test/opts")))))))

  (testing "multiple surviving named union branches label each branch with its schema key"
    (with-test-registry
      {::OptsA  [:map [:a :string]]
       ::OptsB  [:map [:b :string]]
       ::client [:or [:ref ::OptsA] [:ref ::OptsB]]}
      (let [arities  {1 [:catn [:client ::client]]}
            rendered (dwim/render-parse-error
                       {:facade       'gcp.dwim-test/facade
                        :cmd          ::test
                        :arity        1
                        :argv         [{:a 1 :b 2}]
                        :arity-schema (get (compile-arity-schemas arities) 1)})]
        (and
          (is (clojure.string/includes? rendered "❌ <client> — could match any of:"))
          (is (clojure.string/includes? rendered "        [1] :gcp.dwim-test/OptsA"))
          (is (clojure.string/includes? rendered "        [2] :gcp.dwim-test/OptsB"))
          (is (clojure.string/includes? rendered "(gcp.global/get-schema :gcp.dwim-test/OptsA)"))
          (is (clojure.string/includes? rendered "(gcp.global/get-schema :gcp.dwim-test/OptsB)"))))))

  (testing "ambiguous arity tie with diverging markers renders markers per candidate"
    (let [arities  {2 [:altn
                       [:string-first [:catn [:a :string] [:b :int]]]
                       [:string-second [:catn [:a :int] [:b :string]]]]}
          analyzed (dwim/analyze-parse-error
                     {:facade       'gcp.dwim-test/facade
                      :cmd          ::test
                      :arity        2
                      :argv         ["x" "y"]
                      :arity-schema (get (compile-arity-schemas arities) 2)})
          model    (dwim/build-render-model analyzed)
          rendered (dwim/format-render-model model)]
      (and
        (is (false? (:unambiguous? model)))
        (is (not (contains? model :markers)))
        (is (not (contains? model :where)))
        (is (clojure.string/includes? rendered "(gcp.dwim-test/facade ✅ ❌)"))
        (is (clojure.string/includes? rendered "(gcp.dwim-test/facade ❌ ✅)"))
        (is (clojure.string/includes? rendered "    where <a> is :string\n          <b> is :int"))
        (is (clojure.string/includes? rendered "    where <a> is :int\n          <b> is :string")))))

  (testing "ambiguous union within single arity renders all surviving branches"
    (let [arities  {1 [:catn [:cfg [:or [:map [:a :string]] [:map [:b :string]]]]]}
          rendered (dwim/render-parse-error
                     {:facade       'gcp.dwim-test/facade
                      :cmd          ::test
                      :arity        1
                      :argv         [{:a 1 :b 2}]
                      :arity-schema (get (compile-arity-schemas arities) 1)})]
      (and
        (is (clojure.string/includes? rendered "(gcp.dwim-test/facade ❌)"))
        (is (clojure.string/includes? rendered "could match any of:"))
        (is (clojure.string/includes? rendered "                  - :a ❌ — should be a string (got 1)"))
        (is (clojure.string/includes? rendered "                  - :b ❌ — should be a string (got 2)")))))

  (testing "unrealized LazySeq and recursive :ref schema render without forcing or looping"
    (with-test-registry {::node [:map [:val :int] [:next {:optional true} [:ref ::node]]]}
      (let [lazy-val (take 2 (iterate inc 0))
            _        (is (not (realized? lazy-val)))
            lazy-msg (dwim/render-parse-error
                       {:facade       'gcp.dwim-test/facade
                        :cmd          ::test
                        :arity        1
                        :argv         [lazy-val]
                        :arity-schema (get (compile-arity-schemas {1 [:catn [:xs [:vector :int]]]}) 1)})
            rec-ex   (dwim/ParseException
                       {:facade       'gcp.dwim-test/facade
                        :cmd          ::test
                        :arity        1
                        :argv         [{:val 1 :next {:val "bad"}}]
                        :arity-schema (get (compile-arity-schemas {1 [:catn [:n ::node]]}) 1)})]
        (and
          (is (not (realized? lazy-val)))
          (is (clojure.string/includes? lazy-msg "#<LazySeq (unrealized)>"))
          (is (instance? clojure.lang.ExceptionInfo rec-ex))
          (is (clojure.string/includes? (ex-message rec-ex) "              - :next\n              - :val ✅"))
          (is (clojure.string/includes? (ex-message rec-ex) "          - recognized keys at :next:\n              - :val ❌ — should be an integer (got \"bad\")"))
          (is (clojure.string/includes? (ex-message rec-ex) "should be an integer"))
          (is (= 1 (:arity (ex-data rec-ex)))))))))
(defn randomize-altn-candidate-order
  "Randomly permutes :arity-candidates in a ParseError result."
  [{:keys [arity-candidates] :as parse-result}]
  (let [shuffled (vec (shuffle arity-candidates))
        shuffled (if (and (< 1 (count arity-candidates))
                          (= arity-candidates shuffled))
                   (vec (reverse shuffled))
                   shuffled)]
    (assoc parse-result :arity-candidates shuffled)))

(def legacy-fixtures
  [
   {:label ":or containing :and resolves winner through sibling map structure"
    :comment "The payload union contains conjunctive map alternatives, but the supplied payload is a string and fails the union. Both candidates therefore fail parsing. Structural comparison must not accumulate evidence across the mutually exclusive alternatives; the sibling details map independently identifies the string-detail candidate."
    :argv [{:payload "invalid"
            :details {:id "Ada"}}]
    :winner :string-detail
    :filter {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :arities
    {1 [:altn
        [:int-detail
         [:catn
          [:request
           [:map
            [:payload
             [:or
              [:and
               [:map [:id :int]]
               [:map [:name :string]]]
              [:and
               [:map [:id :string]]
               [:map [:name :int]]]]]
            [:details
             [:map [:id :int]]]]]]]
        [:string-detail
         [:catn
          [:request
           [:map
            [:payload
             [:or
              [:and
               [:map [:id :int]]
               [:map [:name :string]]]
              [:and
               [:map [:id :string]]
               [:map [:name :int]]]]]
            [:details
             [:map [:id :string]]]]]]]]}}

   {:label ":and containing :or resolves winner through collection elements"
    :comment "The payload intersection fails because its boolean conjunct rejects the supplied string, even though the nested union accepts it. Both candidates fail parsing. The vector element's id schema distinguishes them structurally, so the string-item candidate wins without interpreting the intersection as alternatives."
    :argv [{:payload "invalid"
            :items [{:id "Ada"}]}]
    :winner :string-item
    :filter {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :arities
    {1 [:altn
        [:int-item
         [:catn
          [:request
           [:map
            [:payload
             [:and
              [:or :int :string]
              :boolean]]
            [:items
             [:vector
              [:map [:id :int]]]]]]]]
        [:string-item
         [:catn
          [:request
           [:map
            [:payload
             [:and
              [:or :int :string]
              :boolean]]
            [:items
             [:vector
              [:map [:id :string]]]]]]]]]}}

   {:label ":nested :or and :and interactions resolve winner independent of candidate order"
    :comment "Both candidates contain a failing :and with a nested :or and a failing :or whose alternatives contain :and. Those combinators must not contribute invented cumulative evidence. The record schemas differ structurally: the first candidate requires a missing name and expects an integer id, while the second expects the supplied string id. Reverse the candidate order in a companion fixture to verify the same winner."
    :argv [{:payload "invalid"
            :constraints "invalid"
            :record {:id "Ada"}}]
    :winner :string-record
    :filter {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :arities
    {1 [:altn
        [:int-record
         [:catn
          [:request
           [:map
            [:payload
             [:and
              [:or :int :string]
              :boolean]]
            [:constraints
             [:or
              [:and
               [:map [:value :int]]
               [:map [:other :string]]]
              [:and
               [:map [:value :string]]
               [:map [:other :int]]]]]
            [:record
             [:map
              [:id :int]
              [:name :string]]]]]]]
        [:string-record
         [:catn
          [:request
           [:map
            [:payload
             [:and
              [:or :int :string]
              :boolean]]
            [:constraints
             [:or
              [:and
               [:map [:value :int]]
               [:map [:other :string]]]
              [:and
               [:map [:value :string]]
               [:map [:other :int]]]]]
            [:record
             [:map [:id :string]]]]]]]]}}

   {:label        ":or mutually exclusive branches do not accumulate evidence"
    ;; Semantic delta from legacy dwim: nested :or evidence is normalized per :input/path
    ;; across branches (:id matches :string, :name matches :string), so :union dominates :concrete.
    :argv         [{:payload {:id "Ada" :name "Ada"}
                    :marker  "ok"}]
    :winner       :union
    :filter       {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :arities      {1 [:altn
                      [:union
                       [:catn
                        [:request
                         [:map
                          [:payload
                           [:or
                            [:map
                             [:id :int]
                             [:name :string]]
                            [:map
                             [:id :string]
                             [:name :int]]]]
                          [:marker :string]]]]]
                      [:concrete
                       [:catn
                        [:request
                         [:map
                          [:payload
                           [:map
                            [:id :string]
                            [:name :int]]]
                          [:marker :string]]]]]]}}

   {:label        ":and every conjunct constrains the supplied value"
    ;; Semantic delta from legacy dwim: :and conjuncts are co-traversed rather than opaque;
    ;; :intersection matches [:id :string] in one conjunct while :concrete rejects string on :boolean.
    :argv         [{:payload {:id "wrong"}}]
    :winner       :intersection
    :filter       {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :arities      {1 [:altn
                      [:intersection
                       [:catn
                        [:request
                         [:map
                          [:payload
                           [:and
                            [:map [:id :int]]
                            [:map [:id :string]]]]]]]]
                      [:concrete
                       [:catn
                        [:request
                         [:map
                          [:payload
                           [:map [:id :boolean]]]]]]]]}}

   {:label        ":and containing :or containing :and preserves ambiguity"
    ;; Semantic delta from legacy dwim: co-traversing nested combinators yields matching type
    ;; evidence for string keys in :nested-combination whereas :concrete fails both keys.
    :argv         [{:payload {:id "Ada" :name "Ada"}}]
    :winner       :nested-combination
    :filter       {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :arities      {1 [:altn
                      [:nested-combination
                       [:catn
                        [:request
                         [:map
                          [:payload
                           [:and
                            [:or
                             [:and
                              [:map [:id :int]]
                              [:map [:name :string]]]
                             [:and
                              [:map [:id :string]]
                              [:map [:name :int]]]]
                            [:map [:id :string]]]]]]]]
                      [:concrete
                       [:catn
                        [:request
                         [:map
                          [:payload
                           [:map
                            [:id :int]
                            [:name :int]]]]]]]]}}

   {:label        ":or branch permutation preserves structural outcome"
    :comment      "The candidates contain the same scalar alternatives in opposite orders. A boolean satisfies neither branch. Permuting equivalent :or branches must not change the surviving candidate set or manufacture a structural preference."
    :argv         [false]
    :survivors    #{:int-first :string-first}
    :irreducible? true
    :filter       {:parse 2 :shallow-count 2 :shallow-type 2 :structural 2}
    :arities      {1 [:altn
                      [:int-first
                       [:catn
                        [:value [:or :int :string]]]]
                      [:string-first
                       [:catn
                        [:value [:or :string :int]]]]]}}

   {:label "nested map required and extra keys distinguish candidates after shallow filters tie"
    :argv [{:id "wrong" :name "ok"}]
    :winner :name-key
    :filter {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :arities
    {1 [:altn
        [:name-key
         [:catn
          [:request
           [:map
            [:id :int]
            [:name {:optional false} :string]]]]]
        [:token-key
         [:catn
          [:request
           [:map
            [:id :int]
            [:token {:optional false} :string]]]]]]}}

   {:label "nested tuple positions distinguish candidates after shallow filters tie"
    :argv [["ok" "wrong"]]
    :winner :string-first
    :filter {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :arities
    {1 [:altn
        [:string-first
         [:catn
          [:pair [:tuple :string :int]]]]
        [:int-first
         [:catn
          [:pair [:tuple :int :int]]]]]}}

   {:label "nested map values distinguish candidates after shallow filters tie"
    :argv [{:request {:id "wrong"
                      :options {:enabled true
                                :retries "wrong"}}}]
    :winner :string-id
    :filter {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :arities
    {1 [:altn
        [:string-id
         [:catn
          [:request
           [:map
            [:request
             [:map
              [:id :string]
              [:options
               [:map
                [:enabled :boolean]
                [:retries :int]]]]]]]]]
         [:int-id
          [:catn
           [:request
            [:map
             [:request
              [:map
               [:id :int]
               [:options
                [:map
                 [:enabled :boolean]
                 [:retries :int]]]]]]]]]]}}

   {:label "nested collection element map keys distinguish candidates after shallow filters tie"
    :argv [[{:left "wrong" :right "wrong"}
            {:left "wrong" :right "wrong"}]]
    :winner :left-string
    :filter {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :arities
    {1 [:altn
        [:left-string
         [:catn
          [:records
           [:vector
            [:map
             [:left :string]
             [:right :int]]]]]]
        [:left-int
         [:catn
          [:records
           [:vector
            [:map
             [:left :int]
             [:right :int]]]]]]]}}

   {:label "multiple nested collection levels distinguish candidates after shallow filters tie"
    :argv [[[{:name "wrong" :score "wrong"}]
            [{:name "wrong" :score 42}]]]
    :winner :numeric-score
    :filter {:parse 2
             :shallow-count 2
             :shallow-type 2
             :structural 1}
    :arities
    {1 [:altn
        [:numeric-score
         [:catn
          [:groups
           [:vector
            [:vector
             [:map
              [:name :string]
              [:score :int]]]]]]]
        [:map-score
         [:catn
          [:groups
           [:vector
            [:vector
             [:map
              [:name :string]
              [:score :map]]]]]]]]}}

   {:label "conflicting map-key discrepancies preserve incomparable candidates"
    ;; Semantic delta from legacy dwim: lexicographic recognized-keys dominance
    ;; gives #{:common :extra} strict superset precedence over #{:common}, selecting :fewer-extra.
    :argv [{:common "ok" :extra "ok"}]
    :winner :fewer-extra
    :filter {:parse 2
             :shallow-count 2
             :shallow-type 2
             :structural 1}
    :arities
    {1 [:altn
        [:fewer-missing
         [:catn
          [:value
           [:map
            [:common :string]
            [:required-a :int]]]]]
        [:fewer-extra
         [:catn
          [:value
           [:map
            [:common :string]
            [:extra :string]
            [:required-a :int]
            [:required-b :int]]]]]]}}

   {:label "conflicting evidence across collection elements preserves incomparable candidates"
    :argv [[{:left "x"} {:right "y"}]]
    :survivors #{:left-string :right-string}
    :filter {:parse 2
             :shallow-count 2
             :shallow-type 2
             :structural 2}
    :arities
    {1 [:altn
        [:left-string
         [:catn
          [:value
           [:vector
            [:map
             [:left :string]
             [:right :int]]]]]]
        [:right-string
         [:catn
          [:value
           [:vector
            [:map
             [:left :int]
             [:right :string]]]]]]]}}

   {:label "conflicting evidence across positional arguments preserves incomparable candidates"
    :argv ["x" "y"]
    :survivors #{:string-first :string-second}
    :filter {:parse 2
             :shallow-count 2
             :shallow-type 2
             :structural 2}
    :arities
    {2 [:altn
        [:string-first
         [:catn
          [:first :string]
          [:second :int]]]
        [:string-second
         [:catn
          [:first :int]
          [:second :string]]]]}}

   {:label "neither structurally incompatible candidate wins when both mismatch"
    :argv [42]
    :survivors #{:expects-string :expects-map}
    :filter {:parse 2
             :shallow-count 2
             :shallow-type 2
             :structural 2}
    :arities
    {1 [:altn
        [:expects-string
         [:catn
          [:value :string]]]
        [:expects-map
         [:catn
          [:value
           [:map
            [:x :int]]]]]]}}

   {:label "conflicting nested map evidence preserves incomparable candidates"
    :argv [{:left "wrong" :right "wrong"}]
    :survivors #{:left-string :right-string}
    :filter {:parse 2
             :shallow-count 2
             :shallow-type 2
             :structural 2}
    :arities
    {1 [:altn
        [:left-string
         [:catn
          [:value
           [:map
            [:left :string]
            [:right :int]]]]]
        [:right-string
         [:catn
          [:value
           [:map
            [:left :int]
            [:right :string]]]]]]}}

   {:label "conflicting nested map evidence eliminates dominated third candidate"
    :argv [{:left "wrong" :right "wrong"}]
    :survivors #{:left-string :right-string}
    :filter {:parse 3
             :shallow-count 3
             :shallow-type 3
             :structural 2}
    :arities
    {1 [:altn
        [:left-string
         [:catn
          [:value
           [:map
            [:left :string]
            [:right :int]]]]]
        [:right-string
         [:catn
          [:value
           [:map
            [:left :int]
            [:right :string]]]]]
        [:both-integer
         [:catn
          [:value
           [:map
            [:left :int]
            [:right :int]]]]]]}}

   {:label "conflicting evidence across collection elements preserves incomparable candidates"
    :argv [[{:left "wrong" :right "wrong"}
            {:left "wrong" :right "wrong"}]]
    :survivors #{:left-string :right-string}
    :filter {:parse 2
             :shallow-count 2
             :shallow-type 2
             :structural 2}
    :arities
    {1 [:altn
        [:left-string
         [:catn
          [:value
           [:vector
            [:map
             [:left :string]
             [:right :int]]]]]]
        [:right-string
         [:catn
          [:value
           [:vector
            [:map
             [:left :int]
             [:right :string]]]]]]]}}

   {:label "structural nested scalar type distinguishes map candidates"
    :comment "Both candidates fail at the nested :other key, while the value at :id matches the string schema rather than the integer schema. Structural filtering should favor the string candidate based on the :id value."
    :argv [{:id "wrong" :other false}]
    :winner :string-id
    :filter {:parse 2
             :shallow-count 2
             :shallow-type 2
             :structural 1}
    :arities
    {1 [:altn
        [:integer-id
         [:catn
          [:value
           [:map
            [:id :int]
            [:other :int]]]]]
        [:string-id
         [:catn
          [:value
           [:map
            [:id :string]
            [:other :int]]]]]]}}

   {:label "structural opaque predicates do not distinguish candidates"
    :comment "Different predicates under the same map key are opaque to structural filtering. The structural stage must not evaluate them or infer a winner from predicate semantics. The supplied value fails both predicates."
    :argv [{:value -3}]
    :irreducible? true
    :survivors #{:positive :even}
    :filter {:parse 2
             :shallow-count 2
             :shallow-type 2
             :structural 2}
    :arities
    {1 [:altn
        [:positive
         [:catn
          [:value
           [:map
            [:value [:fn pos?]]]]]]
        [:even
         [:catn
          [:value
           [:map
            [:value [:fn even?]]]]]]]}}

   {:label "structural absent optional map key"
    :comment "The absent optional key provides no discrepancy. Both candidates fail at the second argument, leaving the structural filter to compare their map schemas."
    :argv [{:id 1} 42]
    :irreducible? true
    :survivors #{:candidate-a :candidate-b}
    :filter {:parse 2
             :shallow-count 2
             :shallow-type 2
             :structural 2}
    :arities
    {2 [:altn
        [:candidate-a
         [:catn
          [:value
           [:map
            [:id :int]
            [:name {:optional true} :string]]]
          [:name :string]]]
        [:candidate-b
         [:catn
          [:value
           [:map
            [:id :int]
            [:alias {:optional true} :string]]]
          [:name :string]]]]}}

   {:label "structural empty nested collection provides no element evidence"
    :comment "The shared map key establishes the same outer structure, but an empty collection provides no evidence favoring either element schema. Both candidates fail at the second argument."
    :argv [{:items []} 42]
    :irreducible? true
    :survivors #{:records :strings}
    :filter {:parse 2
             :shallow-count 2
             :shallow-type 2
             :structural 2}
    :arities
    {2 [:altn
        [:records
         [:catn
          [:value
           [:map
            [:items
             [:vector
              [:map
               [:id :int]]]]]]
          [:name :string]]]
        [:strings
         [:catn
          [:value
           [:map
            [:items
             [:vector :string]]]]
          [:name :string]]]]}}

   {:label "structural nested heterogeneous collection conflict"
     :comment "Conflicting evidence inside a collection nested under a shared map key must preserve both candidates. The map element favors :records; the string element favors :strings."
     :argv [{:items [{:id "wrong"} "Ada"]}]
     :irreducible? true
     :survivors #{:records :strings}
     :filter {:parse 2
              :shallow-count 2
              :shallow-type 2
              :structural 2}
     :arities
     {1 [:altn
         [:records
          [:catn
           [:value
            [:map
             [:items
              [:vector
               [:map
                [:id :int]]]]]]]]
         [:strings
          [:catn
           [:value
            [:map
             [:items
              [:vector :string]]]]]]]}}

   {:label "structural strict dominance with tied position"
    ;; Semantic delta from legacy dwim: ParamCandidates are created only for erroring positions;
    ;; error-free position 0 is treated as Top tie, so candidates tie on failing position 1.
    :argv [{:id 42 :name "Ada"} "Ada"]
    :survivors #{:record :other}
    :filter {:parse 2
             :shallow-count 2
             :shallow-type 2
             :structural 2}
    :arities
    {2 [:altn
        [:record
         [:catn
          [:value [:map [:id :int] [:name {:optional true} :string]]]
          [:name :int]]]
        [:other
         [:catn
          [:value [:map [:id :int] [:alias {:optional true} :string]]]
          [:name :int]]]]}}

   {:label "structural strict dominance with reversed candidate order"
    ;; Semantic delta from legacy dwim: error-free position 0 is treated as Top tie,
    ;; so candidates tie on failing position 1 regardless of declaration order.
    :argv [{:id 42 :name "Ada"} "Ada"]
    :survivors #{:record :other}
    :filter {:parse 2
             :shallow-count 2
             :shallow-type 2
             :structural 2}
    :arities
    {2 [:altn
        [:other
         [:catn
          [:value [:map
                   [:id :int]
                   [:alias {:optional true} :string]]]
          [:name :int]]]
        [:record
         [:catn
          [:value [:map
                   [:id :int]
                   [:name {:optional true} :string]]]
          [:name :int]]]]}}

   {:label "structural three candidates retain incomparable winners"
    :comment "The first two candidates have equal discrepancy counts but are structurally incomparable because each requires a different absent key and rejects the other candidate's supplied key as extra. The third candidate has three discrepancies: one missing required key and two unexpected supplied keys. Each of the first two candidates has only two discrepancies, so eliminate the third. The two incomparable candidates remain, making the result irreducible."
    :argv [{:a 1 :b 2} "wrong"]
    :irreducible? true
    :survivors #{:accept-a :accept-b}
    :filter {:parse 3
             :shallow-count 3
             :shallow-type 3
             :structural 2}
    :arities
    {2 [:altn
        [:accept-a
         [:catn
          [:value
           [:map
            [:a :int]
            [:x :int]]]
          [:tail :int]]]
        [:accept-b
         [:catn
          [:value
           [:map
            [:b :int]
            [:y :int]]]
          [:tail :int]]]
        [:dominated
         [:catn
          [:value
           [:map
            [:z :int]]]
          [:tail :int]]]]}}

   {:label   "structural tuple positions"
    :comment "Tuple element positions distinguish candidates even when both fail validation. The first candidate matches the map at position zero."
    :argv    [[{:id "wrong"} "Ada"]]
    :winner  :record-tuple
    :filter  {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :arities
    {1 [:altn
        [:record-tuple
         [:catn
          [:value [:tuple [:map [:id :int]] :string]]]]
        [:reversed-tuple
         [:catn
          [:value [:tuple :string [:map [:id :int]]]]]]]}}

   {:label     "structural heterogeneous collection conflict"
    :comment   "Different elements favor different candidates. Neither candidate dominates across the entire collection, so preserve both."
    :argv      [[{:id "wrong"} "Ada"]]
    :survivors #{:records :strings}
    :filter    {:parse 2 :shallow-count 2 :shallow-type 2 :structural 2}
    :arities
    {1 [:altn
        [:records
         [:catn [:value [:vector [:map [:id :int]]]]]]
        [:strings
         [:catn [:value [:vector :string]]]]]}}

   {:label     "structural empty collection supplies no element evidence"
    :comment   "Both candidates reject the second argument. The empty first collection cannot distinguish their element schemas."
    :argv      [[] "wrong"]
    :survivors #{:map-elements :string-elements}
    :filter    {:parse 2 :shallow-count 2 :shallow-type 2 :structural 2}
    :arities
    {2 [:altn
        [:map-elements
         [:catn
          [:values [:vector [:map [:id :int]]]]
          [:number :int]]]
        [:string-elements
         [:catn
          [:values [:vector :string]]
          [:number :int]]]]}}

   {:label     "structural empty map with incomparable missing keys"
    :comment   "Each candidate requires a different absent key. Neither missing-key set dominates the other."
    :argv      [{}]
    :survivors #{:requires-name :requires-id}
    :filter    {:parse 2 :shallow-count 2 :shallow-type 2 :structural 2}
    :arities
    {1 [:altn
        [:requires-name
         [:catn [:value [:map [:name :string]]]]]
        [:requires-id
         [:catn [:value [:map [:id :int]]]]]]}}

   {:label     "structural equivalent maps with opaque predicates"
    :comment   "The candidates have identical map structure but different predicates. Structural filtering must not evaluate predicates or select a winner."
    :argv      [{:x 0 :y 1}]
    :survivors #{:positive :negative}
    :filter    {:parse 2 :shallow-count 2 :shallow-type 2 :structural 2}
    :arities
    {1 [:altn
        [:positive
         [:catn [:value [:map [:x pos?] [:y :int]]]]]
        [:negative
         [:catn [:value [:map [:x neg?] [:y :int]]]]]]}}

   {:label     "structural conflicting positional evidence"
    :comment   "The first candidate wins structurally at argument zero; the second wins at argument one. Preserve both rather than aggregate by majority."
    :argv      [{:payload {:x "wrong"}}
                {:payload {:x "wrong"}}]
    :survivors #{:map-first :map-second}
    :filter    {:parse 2 :shallow-count 2 :shallow-type 2 :structural 2}
    :arities
    {2 [:altn
        [:map-first
         [:catn
          [:first [:map [:payload [:map [:x :int]]]]]
          [:second [:map [:payload [:vector :int]]]]]]
        [:map-second
         [:catn
          [:first [:map [:payload [:vector :int]]]]
          [:second [:map [:payload [:map [:x :int]]]]]]]]}}

   {:label     "structural all candidates incompatible at nested container"
    :comment   "The supplied nested value is a map, but neither candidate expects a map at that level. Do not fabricate a winner."
    :argv      [{:payload {:x 1}}]
    :survivors #{:vector-payload :set-payload}
    :filter    {:parse 2 :shallow-count 2 :shallow-type 2 :structural 2}
    :arities
    {1 [:altn
        [:vector-payload
         [:catn [:value [:map [:payload [:vector :int]]]]]]
        [:set-payload
         [:catn [:value [:map [:payload [:set :int]]]]]]]}}


   {:label     "structural extra keys do not outweigh missing required keys by count"
    :comment   "Both candidates have one missing required key and one distinct extra key. Neither candidate should dominate on both dimensions."
    :argv      [{:name  "Ada"
                 :age   "thirty-seven"
                 :email "ada@example.com"
                 :role  :admin}]
    :survivors #{:department :team}
    :filter    {:parse 2 :shallow-count 2 :shallow-type 2 :structural 2}
    :arities
    {1 [:altn
        [:department [:catn
                      [:department
                       [:map
                        [:name :string]
                        [:age :int]
                        [:email :string]
                        [:department :keyword]]]]]
        [:team
         [:catn
          [:team
           [:map
            [:name :string]
            [:age :int]
            [:role :keyword]
            [:team :keyword]]]]]]}}

   #!-------------------------------------------------------------------------------------------------------------------
   #! structural

   {:label   "deep structural nested optional versus required keys"
    :comment "Both candidates fail. The optional candidate has one wrong-typed value; the competing candidate has a missing required key. Structural filtering should prefer the optional candidate."
    :argv    [{:config {:name "Ada" :timeout "wrong"}}]
    :winner  :optional-timeout
    :filter  {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :arities
    {1 [:altn
        [:optional-timeout
         [:catn
          [:value [:map
                   [:config [:map
                             [:name :string]
                             [:timeout {:optional true} :int]]]]]]]
        [:required-retries
         [:catn
          [:value [:map
                   [:config [:map
                             [:name :string]
                             [:retries :int]]]]]]]]}}

   {:label   "deep structural keys distinguish predicate schemas"
    :comment "Both predicates reject zero, but the supplied map keys match the positive candidate's structure. Structural filtering should prefer that candidate without evaluating predicates."
    :argv    [{:value {:x 0 :y 1}}]
    :winner  :xy
    :filter  {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :arities {1 [:altn
                 [:xy
                  [:catn
                   [:value [:map [:value [:map [:x pos?] [:y :int]]]]]]]
                 [:negative
                  [:catn [:value [:map [:value [:map [:latitude neg?] [:longitude :int]]]]]]]]}}

   {:label   "deep structural map keys"
    :comment "Both candidates fail validation, but the supplied map's keys match the person schema."
    :argv    [{:name "Ada" :age "thirty-seven"}]
    :winner  :person
    :filter  {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :arities {1 [:altn
                 [:person [:catn [:value [:map [:name :string] [:age :int]]]]]
                 [:coordinates [:catn [:value [:map [:x number?] [:y number?]]]]]]}}

   {:label   "deep structural nested values"
    :comment "Both candidates expect nested maps, but the supplied value structurally matches postal-address more closely despite an invalid zip value."
    :argv    [{:address {:location {:city "San Juan" :zip "wrong"}}}]
    :winner  :postal-address
    :filter  {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :arities
    {1 [:altn
        [:postal-address [:catn [:value [:map [:address [:map [:location [:map [:city :string] [:zip :int]]]]]]]]]
        [:coordinate-address [:catn [:value [:map [:address [:map [:location [:map [:latitude number?] [:longitude number?]]]]]]]]]]}}

   {:label   "deep structural collection elements"
    :comment "Both candidates fail validation, but the vector elements' map structure favors records over names."
    :argv    [[{:id "wrong"} {:id 2}]]
    :filter  {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :winner  :records
    :arities {1 [:altn
                 [:records [:catn [:value [:vector [:map [:id :int]]]]]]
                 [:names [:catn [:value [:vector :string]]]]]}}

   {:label   "deep structural missing versus extra map keys"
    :comment "One candidate requires a missing key; the other has compatible keys but an invalid nested value."
    :argv    [{:profile {:name "Ada" :age "wrong"}}]
    :filter  {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :winner  :record
    :arities {1 [:altn
                 [:person [:catn [:value [:map [:profile [:map [:name :string] [:age :int] [:email :string]]]]]]]
                 [:record [:catn [:value [:map [:profile [:map [:name :string] [:age :int]]]]]]]]}}

   {:label   "deep structural optional versus required nested keys"
    :comment "Candidates share the same outer shape, but differ in required nested keys and optionality."
    :argv    [{:config {:name "Ada" :timeout "wrong"}}]
    :winner  :named-config
    :filter  {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :arities
    {1 [:altn
        [:named-config
         [:catn
          [:value [:map
                   [:config [:map
                             [:name :string]
                             [:timeout {:optional true} :int]]]]]]]
        [:timed-config
         [:catn
          [:value [:map
                   [:config [:map
                             [:name :string]
                             [:timeout :int]
                             [:retries :int]]]]]]]]}}

   {:label   "deep structural nested container versus keys"
    :comment "The first candidate matches the nested container type but has different keys; the second matches the keys but expects a different container type."
    :argv    [{:payload {:x 1 :y 2}}]
    :filter  {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :winner  :nested-map
    :arities {1 [:altn
                 [:nested-map
                  [:catn
                   [:value [:map [:payload [:map [:latitude number?] [:longitude number?]]]]]]]
                 [:nested-vector
                  [:catn
                   [:value [:map [:payload [:vector :int]]]]]]]}}

   {:label   "deep structural extra versus missing keys"
    :comment "One candidate matches most supplied keys but has an extra key; the other requires a missing key but matches a distinctive supplied key. Tests the precedence of missing required keys versus extra keys."
    :argv    [{:name "Ada" :age "thirty-seven" :email "ada@example.com" :role :admin}]
    :winner  :expected-keys
    :filter  {:parse 2 :shallow-count 2 :shallow-type 2 :structural 1}
    :arities {1 [:altn
                 [:expected-keys
                  [:catn [:value [:map [:name :string] [:age :int] [:email :string]]]]]
                 [:required-key
                  [:catn [:value [:map [:name :string] [:age :int] [:department :keyword]]]]]]}}

   #!-------------------------------------------------------------------------------------------------------------------
   #! shallow type filtered

   {:label   "altn nested-map errors and candidate grouping"
    :argv    [{:x 4 :y "wrong"}]
    :winner  :options
    :filter  {:parse 2 :shallow-count 2 :shallow-type 1 :structural 1}
    :arities {1 [:altn {:error/message "options or string"}
                 [:options {:error/message "Expected options"} [:catn [:opts [:map [:x :string] [:y :int]]]]]
                 [:string [:catn [:s :string]]]]}}

   #!-------------------------------------------------------------------------------------------------------------------
   #! shallow count filtered

   {:label   "alternates fail at different positions"
    :comment "Tests whether errors remain associated with the correct candidate when alternatives fail at different argument positions."
    :argv    [42 true]
    :winner  :numbers
    :filter  {:parse 2 :shallow-count 1 :shallow-type 1 :structural 1}
    :arities {2 [:altn
                 [:strings [:catn [:name :string] [:value :string]]]
                 [:numbers [:catn [:first :int] [:second :int]]]]}}

   #!-------------------------------------------------------------------------------------------------------------------

   {:label   "single catn, single scalar error"
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [4]
    :arities {1 [:catn {:error/message "catn msg"} [:string {:error/message "positional message"} :string]]}}

   {:label   "single collection error"
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [[]]
    :arities {1 [:catn [:value [:map [:x :int]]]]}}

   {:label   "multiple scalar errors at one argument position"
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [[42 "wrong"]]
    :arities {1 [:catn [:value [:tuple :string :int]]]}}

   {:label   "mixed scalar and collection errors at one argument position"
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [[42 []]]
    :arities {1 [:catn [:value [:tuple :string [:map [:x :int]]]]]}}

   {:label   "multiple nested-map errors at one argument position"
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [{:x 42 :y "wrong"}]
    :arities {1 [:catn [:value [:map [:x :string] [:y :int]]]]}}

   {:label   "multiple positional arguments fail independently"
    :comment "Tests error grouping across distinct top-level argument positions."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [42 "wrong" []]
    :arities {3 [:catn [:name :string] [:age :int] [:options [:map [:x :int]]]]}}

   {:label   "nested map and vector errors"
    :comment "Explores deep error paths and whether nested failures remain grouped by top-level argument while retaining precise paths."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [{:users [{:age "wrong"}]}]
    :arities {1 [:catn [:options [:map [:users [:vector [:map [:age :int]]]]]]]}}

   {:label   "multiple positional arguments with later failures"
    :comment "Unlike the existing fixture, the first positional argument is valid. Tests whether errors are reported for subsequent invalid arguments or whether parsing stops at the first failure."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    ["alice" "wrong" []]
    :arities {3 [:catn [:name :string] [:age :int] [:options [:map [:x :int]]]]}}

   {:label   "vector invalid element"
    :comment "Tests classification of an element that violates the homogeneous vector's element schema."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [["ok" 42 "still ok"]]
    :arities {1 [:catn [:value [:vector :string]]]}}

   {:label   "vector multiple invalid elements"
    :comment "Tests multiple invalid elements within one positional argument."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [[42 true "ok"]]
    :arities {1 [:catn [:value [:vector :string]]]}}

   {:label   "vector invalid nested element"
    :comment "Tests structural error classification across nested vectors."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [[[1] []]]
    :arities {1 [:catn [:value [:vector [:vector :string]]]]}}

   {:label   "vector violates minimum items"
    :comment "Tests classification when vector cardinality falls below the schema's minimum."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [[]]
    :arities {1 [:catn [:value [:vector {:min 1} :string]]]}}

   {:label   "vector violates maximum items"
    :comment "Tests classification when vector cardinality exceeds the schema's maximum."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [["a" "b" "c"]]
    :arities {1 [:catn [:value [:vector {:max 2} :string]]]}}

   {:label   "vector violates minimum items and element schema"
    :comment "Tests simultaneous cardinality and element-schema failures."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [[42]]
    :arities {1 [:catn [:value [:vector {:min 2} :string]]]}}

   {:label   "tuple too short"
    :comment "Tests tuple cardinality failure when required positional elements are absent."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [["alice"]]
    :arities {1 [:catn [:value [:tuple :string :int]]]}}

   {:label   "tuple too long"
    :comment "Tests tuple cardinality failure when extra positional elements are present."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [["alice" 42 :extra]]
    :arities {1 [:catn [:value [:tuple :string :int]]]}}

   {:label   "or scalar no branch matched"
    :comment "Tests a disjunction where the value satisfies none of its scalar alternatives."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [true]
    :arities {1 [:catn [:value [:or :string :int]]]}}

   {:label   "or map branches diverge"
    :comment "Tests a disjunction whose map alternatives fail for different structural reasons."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [{:x "wrong"}]
    :arities {1 [:catn [:value [:or [:map [:x :int]] [:map [:y :string]]]]]}}

   {:label   "and constraint failure"
    :comment "Tests a value that satisfies the integer schema but fails a positive-value predicate."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [-3]
    :arities {1 [:catn [:value [:and :int pos?]]]}}

   {:label   "and type mismatch"
    :comment "Tests a value that fails the integer constituent of a conjunction."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    ["3"]
    :arities {1 [:catn [:value [:and :int [:>= 0]]]]}}

   {:label   "closed map has extra key"
    :comment "Tests rejection of an unrecognized key in a closed map."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [{:x 1 :y 2}]
    :arities {1 [:catn [:value [:map {:closed true} [:x :int]]]]}}

   {:label   "map is missing required key"
    :comment "Tests rejection of a map that omits a required key."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [{}]
    :arities {1 [:catn [:value [:map [:x :int]]]]}}

   {:label   "closed map has missing and extra keys"
    :comment "Tests simultaneous missing-required-key and disallowed-extra-key failures."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [{:y 2}]
    :arities {1 [:catn [:value [:map {:closed true} [:x :int]]]]}}

   {:label   "map-of invalid value"
    :comment "Tests classification of an invalid value in a homogeneous map-of schema."
    :filter  {:parse 1 :shallow-count 1 :shallow-type 1 :structural 1}
    :argv    [{:a "1" :b 2}]
    :arities {1 [:catn [:value [:map-of :keyword :int]]]}}

   #!-------------------------------------------------------------------------------------------------------------------
   #! :irreducible? true

   {:label        "deep structural heterogeneous collection"
    :comment      "Each candidate matches a different element in the heterogeneous vector. Neither should dominate solely by element count."
    :irreducible? true
    :filter       {:parse 2 :shallow-count 2 :shallow-type 2 :structural 2}
    :argv         [[{:person {:name "Ada"}}
                    {:coordinates {:x 1 :y 2}}
                    {:person {:name "Grace"}}
                    {:coordinates {:x 3 :y 4}}]]
    :arities      {1 [:altn
                      [:people
                       [:catn
                        [:value [:vector [:map [:person [:map [:name :string]]]]]]]]
                      [:coordinates
                       [:catn
                        [:value [:vector [:map [:coordinates [:map [:x number?] [:y number?]]]]]]]]]}}

   {:label        "deep structural indistinguishable predicate schemas"
    :comment      "Both candidates have identical map structure and both predicates reject zero. Structural filtering should preserve ambiguity rather than evaluating predicates to infer intent."
    :argv         [{:value 0}]
    :irreducible? true
    :filter       {:parse 2 :shallow-count 2 :shallow-type 2 :structural 2}
    :arities      {1 [:altn
                      [:positive
                       [:catn [:value [:map [:value pos?]]]]]
                      [:negative
                       [:catn [:value [:map [:value neg?]]]]]]}}

   {:label        "deep structural mixed collection compatibility"
    :comment      "Each candidate structurally matches one vector element better than the other; neither should dominate solely by element count."
    :argv         [[{:person {:name "Ada"}}
                    {:coordinates {:x "wrong" :y 2}}]]
    :irreducible? true
    :filter       {:parse 2 :shallow-count 2 :shallow-type 2 :structural 2}
    :arities      {1 [:altn
                      [:people
                       [:catn
                        [:value [:vector [:map [:person [:map [:name :string]]]]]]]]
                      [:coordinates
                       [:catn
                        [:value [:vector [:map [:coordinates [:map [:x number?] [:y number?]]]]]]]]]}}

   {:label        "deep structural empty vector elements"
    :comment      "An empty vector supplies no evidence about its element schema; neither candidate should win."
    :argv         [[]]
    :irreducible? true
    :filter       {:parse 2 :shallow-count 2 :shallow-type 2 :structural 2}
    :arities      {1 [:altn
                      [:string-elements
                       [:catn [:value [:vector {:min 1} :string]]]]
                      [:map-elements
                       [:catn [:value [:vector {:min 1} [:map [:id :int]]]]]]]}}


   {:label        "altn metadata and candidate grouping"
    :argv         [4]
    :irreducible? true
    :filter       {:parse 2 :shallow-count 2 :shallow-type 2 :structural 2}
    :arities
    {1 [:altn
        {:error/message "shared message over alternates"}
        [:string
         {:error/message "named alternate specific"}
         [:catn
          {:error/message "named alternate specific"}
          [:string {:error/message "positional message"} :string]]]
        [:keyword
         {:error/message "named alternate specific"}
         [:catn
          [:keyword {:error/message "positional message"} :keyword]]]]}}

   {:label        "metadata at every schema level with all alternates failing"
    :comment      "Unlike the existing metadata fixture, the vector argument fails both the string and integer alternatives. This makes it possible to inspect whether shared alternate, candidate, candidate-schema, and positional metadata are all preserved when induce-parse-error handles an actual failed invocation."
    :argv         [[]]
    :irreducible? true
    :filter       {:parse         2
                   :shallow-count 2
                   :shallow-type  2
                   :structural    2}
    :arities
    {1 [:altn
        {:error/message "No invocation matched"}
        [:string
         {:error/message "Expected string invocation"}
         [:catn
          {:error/message "Expected positional arguments"}
          [:value
           {:error/message "Expected string value"}
           :string]]]
        [:integer
         {:error/message "Expected integer invocation"}
         [:catn
          {:error/message "Expected positional arguments"}
          [:value
           {:error/message "Expected integer value"}
           :int]]]]}}
   ])

(deftest legacy-adversarial-fixtures-test
  (doseq [{:keys [winner irreducible? survivors label] :as fixture
           {:keys [parse shallow-count shallow-type structural]} :filter} legacy-fixtures]
    (assert (not (and winner irreducible?)))
    (assert (not (and winner survivors)))
    (testing label
      (let [err      (induce-parse-error fixture)
            by-count (dwim/shallow-count-filter-candidates err)
            by-type  (dwim/shallow-type-filter-candidates by-count)
            with-ev  (dwim/collect-evidence by-type)
            final    (dwim/deep-filter-candidates with-ev)
            actual   (into #{} (map :name) (:arity-candidates final))
            rendered (dwim/render final)]
        (is (= parse (count (:arity-candidates err))))
        (is (= shallow-count (count (:arity-candidates by-count))))
        (is (= shallow-type (count (:arity-candidates by-type))))
        (is (= structural (count (:arity-candidates final))))
        (when (some? irreducible?)
          (is (= irreducible? (> (count (:arity-candidates final)) 1))))
        (when survivors
          (is (= survivors actual)))
        (when winner
          (is (= #{winner} actual)))
        (is (string? rendered))
        (is (pos? (count rendered)))
        ;; Verify candidate-order invariance under :altn permutations
        (when (< 1 (count (:arity-candidates err)))
          (dotimes [_ 5]
            (let [shuffled-final (-> err
                                     randomize-altn-candidate-order
                                     dwim/shallow-count-filter-candidates
                                     randomize-altn-candidate-order
                                     dwim/shallow-type-filter-candidates
                                     randomize-altn-candidate-order
                                     dwim/collect-evidence
                                     randomize-altn-candidate-order
                                     dwim/deep-filter-candidates)]
              (is (= actual (into #{} (map :name) (:arity-candidates shuffled-final)))))))))))

(dwim/defdwim sample-dwim-op
  {:facade  gcp.dwim-test/sample-op
   :cmd     :gcp.dwim-test/sample-op-cmd
   :arities {1 [:catn [:name :string]]
             2 [:altn
                [:by-id [:catn [:id :int] [:opts [:map [:limit :int]]]]]
                [:by-name [:catn [:name :string] [:opts [:map [:prefix :string]]]]]]}})

(deftest match-arity-and-defdwim-test
  (let [compiled (compile-arity-schemas
                   {1 [:catn [:x :string]]
                    2 [:altn
                       [:by-id [:catn [:id :int] [:opts [:map [:limit :int]]]]]
                       [:by-name [:catn [:name :string] [:opts [:map [:prefix :string]]]]]]})
        base-call {:facade           'gcp.dwim-test/sample-op
                   :cmd              :gcp.dwim-test/match-op-cmd
                   :compiled-arities compiled
                   :normalize        identity}]
    (testing "_match-arity happy path returns {:ok normalized}"
      (with-test-registry {:gcp.dwim-test/match-op-cmd [:map [:x :string]]}
        (is (= {:ok {:x "hello"}}
               (dwim/_match-arity (assoc base-call :argv ["hello"]))))))

    (testing "_match-arity unsupported arity returns ArityException"
      (let [{:keys [error]} (dwim/_match-arity (assoc base-call :argv []))
            msg             (ex-message error)
            data            (ex-data error)]
        (is (instance? clojure.lang.ExceptionInfo error))
        (is (string/includes? msg "Invalid arity for gcp.dwim-test/sample-op"))
        (is (string/includes? msg "Supported signatures:"))
        (is (string/includes? msg "(clojure.repl/doc gcp.dwim-test/sample-op)"))
        (is (= 'gcp.dwim-test/sample-op (:facade data)))
        (is (= :gcp.dwim-test/match-op-cmd (:cmd data)))
        (is (= 0 (:arity data)))
        (is (= [1 2] (:supported-arities data)))
        (is (= {1 [:catn [:x :string]]
                2 [:altn
                   [:by-id [:catn [:id :int] [:opts [:map [:limit :int]]]]]
                   [:by-name [:catn [:name :string] [:opts [:map [:prefix :string]]]]]]}
               (:arities data)))
        (is (= '[(clojure.repl/doc gcp.dwim-test/sample-op)]
               (:suggested-forms data)))))

    (testing "_match-arity unambiguous parse error returns ParseException with markers"
      (let [{:keys [error]} (dwim/_match-arity (assoc base-call :argv [42 {:limit "bad"}]))
            msg             (ex-message error)
            data            (ex-data error)]
        (is (instance? clojure.lang.ExceptionInfo error))
        (is (string/includes? msg "(gcp.dwim-test/sample-op ✅ ❌)"))
        (is (= 2 (:arity data)))
        (is (= [42 {:limit "bad"}] (:argv data)))
        (is (= 'gcp.dwim-test/sample-op (:facade data)))
        (is (= :gcp.dwim-test/match-op-cmd (:cmd data)))))

    (testing "_match-arity ambiguous parse error preserves incomparable interpretations"
      (let [{:keys [error]} (dwim/_match-arity (assoc base-call :argv [:wrong {:unknown 1}]))
            msg             (ex-message error)]
        (is (instance? clojure.lang.ExceptionInfo error))
        (is (string/includes? msg "Could not uniquely determine signature"))
        (is (string/includes? msg "(gcp.dwim-test/sample-op <id> <opts>)"))
        (is (string/includes? msg "(gcp.dwim-test/sample-op <name> <opts>)"))))

    (testing "_match-arity internal error attaches issue-url and cause"
      (with-test-registry {:gcp.dwim-test/match-op-cmd [:map [:x :int]]}
        (let [{:keys [error]} (dwim/_match-arity (assoc base-call :argv ["hello"]))
              data            (ex-data error)]
          (is (instance? clojure.lang.ExceptionInfo error))
          (is (string? (:issue-url data)))
          (is (string/includes? (:issue-url data) dwim/issue-url-base))
          (is (some? (ex-cause error))))))

    (testing "defdwim wrapper and discover-commands integration"
      (let [commands (dwim/discover-commands 'gcp.dwim-test)
            cmd-spec (get commands :gcp.dwim-test/sample-op-cmd)]
        (is (sorted? commands))
        (is (map? cmd-spec))
        (is (= 'gcp.dwim-test/sample-op (:facade cmd-spec)))
        (is (= 'gcp.dwim-test/sample-dwim-op (:impl cmd-spec)))
        (is (= #{1 2} (set (keys (:arities cmd-spec)))))
        (is (not (contains? cmd-spec :compiled-arities))))
      (with-test-registry {:gcp.dwim-test/sample-op-cmd [:map [:name :string]]}
        (is (= {:name "Ada"} (sample-dwim-op ["Ada"]))))
      (is (thrown-with-msg? clojure.lang.ExceptionInfo #"Invalid arity"
            (sample-dwim-op [])))
      (is (thrown-with-msg? clojure.lang.ExceptionInfo #"Invalid arguments"
            (sample-dwim-op [123]))))))

(deftest lazy-arity-compilation-and-cache-invalidation-test
  (let [compiled-arities-for (deref (ns-resolve 'gcp.dwim 'compiled-arities-for))
        raw-arities          {1 [:catn [:x :gcp.dwim-test/dyn-arg]]
                              2 [:catn [:a :string] [:b :int]]}
        base-call            {:facade    'gcp.dwim-test/lazy-op
                              :cmd       :gcp.dwim-test/lazy-op-cmd
                              :arities   raw-arities
                              :normalize identity}]
    (dwim/clear-arity-cache!)

    (testing "_match-arity works with pure EDN :arities (no :compiled-arities)"
      (with-test-registry {:gcp.dwim-test/dyn-arg     :string
                           :gcp.dwim-test/lazy-op-cmd [:map [:x :string]]}
        (do
          (is (= {:ok {:x "hello"}}
                 (dwim/_match-arity (assoc base-call :argv ["hello"]))))
          (let [{:keys [error]} (dwim/_match-arity (assoc base-call :argv []))]
            (is (instance? clojure.lang.ExceptionInfo error))
            (is (string/includes? (ex-message error) "Invalid arity")))
          (let [{:keys [error]} (dwim/_match-arity (assoc base-call :argv [42]))]
            (is (instance? clojure.lang.ExceptionInfo error))
            (is (string/includes? (ex-message error) "Invalid arguments")))))
      (with-test-registry {:gcp.dwim-test/dyn-arg     :string
                           :gcp.dwim-test/lazy-op-cmd [:map [:x :int]]}
        (let [{:keys [error]} (dwim/_match-arity (assoc base-call :argv ["hello"]))
              data            (ex-data error)]
          (is (instance? clojure.lang.ExceptionInfo error))
          (is (string? (:issue-url data)))
          (is (some? (ex-cause error))))))

    (testing "backwards compatibility when :compiled-arities is explicitly provided"
      (let [precompiled (compile-arity-schemas {1 [:catn [:x :string]]})]
        (is (identical? precompiled
                        (compiled-arities-for {:cmd              :gcp.dwim-test/precompiled-cmd
                                               :arities          raw-arities
                                               :compiled-arities precompiled})))))

    (testing "cache hit returns identical compiled schema map under unchanged registry"
      (with-test-registry {:gcp.dwim-test/dyn-arg :int}
        (let [c1 (compiled-arities-for base-call)
              c2 (compiled-arities-for base-call)]
          (is (identical? c1 c2))
          (is (identical? (get c1 1) (get c2 1))))))

    (testing "rebinding g/*registry* invalidates the lazy arity cache"
      (with-test-registry {:gcp.dwim-test/dyn-arg     :int
                           :gcp.dwim-test/lazy-op-cmd [:map [:x :int]]}
        (do
          (is (= {:ok {:x 7}}
                 (dwim/_match-arity (assoc base-call :argv [7]))))
          (is (contains? (dwim/_match-arity (assoc base-call :argv ["seven"])) :error))))
      (with-test-registry {:gcp.dwim-test/dyn-arg     :string
                           :gcp.dwim-test/lazy-op-cmd [:map [:x :string]]}
        (do
          (is (= {:ok {:x "seven"}}
                 (dwim/_match-arity (assoc base-call :argv ["seven"]))))
          (is (contains? (dwim/_match-arity (assoc base-call :argv [7])) :error)))))

    (testing "re-registering or changing :arities under the same :cmd invalidates cache"
      (with-test-registry {:gcp.dwim-test/dyn-arg     :string
                           :gcp.dwim-test/lazy-op-cmd [:map [:x :string]]}
        (do
          (let [c1 (compiled-arities-for base-call)
                updated (assoc base-call :arities {1 [:catn [:x :int]]})
                c2 (compiled-arities-for updated)]
            (is (not (identical? c1 c2)))
            (is (= [:catn [:x :int]] (g/form (get c2 1)))))
          (binding [dwim/*commands* (atom {})]
            (let [c1 (compiled-arities-for base-call)]
              (dwim/register-command! (assoc base-call :arities raw-arities))
              (let [c2 (compiled-arities-for base-call)]
                (is (not (identical? c1 c2)))))))))))

(deftest verify-commands-test
  (testing "0-arity, prefix 1-arity, and map 1-arity succeed for valid commands"
    (let [valid-cmd {:facade  'gcp.dwim-test/valid-op
                     :cmd     :gcp.dwim-test/valid-op-cmd
                     :impl    'gcp.dwim-test/->valid-op
                     :arities {1 [:catn [:x :string]]}}]
      (binding [dwim/*commands* (atom {:gcp.dwim-test/valid-op-cmd valid-cmd})]
        (is (= {:verified 1 :target "*commands*"}
               (dwim/verify-commands!)))
        (is (= {:verified 1 :target "gcp.dwim-test"}
               (dwim/verify-commands! "gcp.dwim-test")))
        (is (= {:verified 1 :target "gcp.dwim-test"}
               (dwim/verify-commands! 'gcp.dwim-test)))
        (is (= {:verified 1 :target "<command-map>"}
               (dwim/verify-commands! (dwim/discover-commands 'gcp.dwim-test)))))))

  (testing "rejects malformed command maps and invalid arity definitions"
    (doseq [[label bad-cmd]
            [["non-int arity key"
              {:facade 'gcp.dwim-test/bad1 :cmd :gcp.dwim-test/bad1 :arities {"1" [:catn [:x :string]]}}]
             ["non-vector arity schema"
              {:facade 'gcp.dwim-test/bad2 :cmd :gcp.dwim-test/bad2 :arities {1 :string}}]
             ["mismatched positional arg count"
              {:facade 'gcp.dwim-test/bad3 :cmd :gcp.dwim-test/bad3 :arities {2 [:catn [:x :string]]}}]
             ["optional top-level arg"
              {:facade 'gcp.dwim-test/bad4 :cmd :gcp.dwim-test/bad4 :arities {1 [:catn [:x {:optional true} :string]]}}]
             ["variadic top-level arg"
              {:facade 'gcp.dwim-test/bad5 :cmd :gcp.dwim-test/bad5 :arities {1 [:catn [:x [:* :string]]]}}]
             ["duplicate :altn branch signatures"
              {:facade 'gcp.dwim-test/bad6 :cmd :gcp.dwim-test/bad6
               :arities {1 [:altn
                            [:a [:catn [:x :string]]]
                            [:b [:catn [:y :string]]]]}}]
             ["missing schema reference in registry"
              {:facade 'gcp.dwim-test/bad7 :cmd :gcp.dwim-test/bad7 :arities {1 [:catn [:x :gcp.dwim-test/does-not-exist]]}}]
             ["pre-compiled :compiled-arities present"
              {:facade 'gcp.dwim-test/bad8 :cmd :gcp.dwim-test/bad8
               :arities {1 [:catn [:x :string]]}
               :compiled-arities (compile-arity-schemas {1 [:catn [:x :string]]})}]]]
      (testing label
        (try
          (dwim/verify-commands! bad-cmd)
          (is false (str "expected verify-commands! to throw for " label))
          (catch clojure.lang.ExceptionInfo e
            (is (contains? (:failures (ex-data e)) (:cmd bad-cmd))
                (str "expected failure entry for " label))))))))
