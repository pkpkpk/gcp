(ns gcp.aot-test
  (:require
    [clojure.java.io :as io]
    [clojure.test :refer [deftest is testing]]
    [clojure.walk :as walk]
    [gcp.dwim :as dwim]
    [gcp.global :as g]
    [gcp.global.anonymize]
    [gcp.global.discovery]
    [gcp.global.manifest]
    [gcp.global.util]
    [malli.core :as m])
  (:import
    (clojure.lang IDeref)
    (java.io File)
    (java.nio.file Files)
    (java.nio.file.attribute FileAttribute)))

(defn- assert-aot-safe-expansion!
  [form]
  (let [expanded (macroexpand form)
        printed  (binding [*print-dup* true]
                   (pr-str expanded))
        bad      (atom [])]
    (is (string? printed))
    (is (pos? (count printed)))
    (walk/postwalk
      (fn [x]
        (cond
          (m/schema? x)       (swap! bad conj {:kind :malli-schema :class (class x)})
          (fn? x)             (swap! bad conj {:kind :fn :class (class x)})
          (instance? IDeref x) (swap! bad conj {:kind :deref :class (class x)}))
        x)
      expanded)
    (is (empty? @bad)
        (str "Macroexpansion of " (pr-str form)
             " embedded non-AOT-safe runtime objects: " (pr-str @bad)))))

(deftest all-public-macros-covered-by-aot-audit-test
  (let [global-ns-syms ['gcp.global
                        'gcp.dwim
                        'gcp.global.discovery
                        'gcp.global.util
                        'gcp.global.anonymize
                        'gcp.global.manifest]
        found-macros   (into #{}
                             (for [ns-sym global-ns-syms
                                   [_ v]  (ns-publics ns-sym)
                                   :when  (:macro (meta v))]
                               (symbol v)))]
    (is (= #{'gcp.global/instance-schema
             'gcp.global/strict!
             'gcp.global/check-return!
             'gcp.global/with-client
             'gcp.dwim/defdwim}
           found-macros)
        "New public macro added to packages/global — add it to macroexpansion-print-dup-and-pure-data-test!")))

(deftest macroexpansion-print-dup-and-pure-data-test
  (doseq [form ['(gcp.dwim/defdwim ->Inline
                   {:facade    gcp.aot-test/inline
                    :cmd       :gcp.aot-test/Inline
                    :arities   {1 [:catn [:x :string]]}
                    :normalize (fn [m] m)
                    :group     :test
                    :semantics #{:read-only}
                    :aliases   nil})
                '(gcp.dwim/defdwim ->Sym
                   {:facade  gcp.aot-test/sym
                    :cmd     :gcp.aot-test/Sym
                    :arities some-arities-sym})
                '(gcp.global/instance-schema java.time.Duration)
                '(gcp.global/instance-schema java.util.Map$Entry)
                '(gcp.global/instance-schema java.lang.String/1)
                '(gcp.global/instance-schema {:doc "custom"} java.lang.String/2)
                '(gcp.global/strict! :string x)
                '(gcp.global/strict! :string x :to-edn)
                '(gcp.global/check-return! {:schema :string} res)
                '(gcp.global/with-client [c (Object.)] c)
                '(gcp.global/with-client {:timeout-ms 1000} [c (Object.)] c)]]
    (testing (pr-str form)
      (assert-aot-safe-expansion! form))))

(deftest defdwim-lazy-deferred-schema-test
  (let [this-ns  (find-ns 'gcp.aot-test)
        fn-sym   '->DeferredOp
        cmd-sym  'DeferredCmd-command
        orig-reg @#'g/*registry*]
    (try
      (binding [*ns*           this-ns
                dwim/*commands* (atom {})]
        (eval '(gcp.dwim/defdwim ->DeferredOp
                 {:facade  gcp.aot-test/deferred-op
                  :cmd     :gcp.aot-test/DeferredCmd
                  :arities {1 [:catn [:val :gcp.aot-test/NotYetRegistered]]}}))
        (is (some? (ns-resolve this-ns fn-sym)))
        (is (not (contains? @(ns-resolve this-ns cmd-sym) :compiled-arities)))
        (binding [g/*registry* (malli.registry/composite-registry
                                orig-reg
                                {:gcp.aot-test/NotYetRegistered :string
                                 :gcp.aot-test/DeferredCmd      [:map [:val :gcp.aot-test/NotYetRegistered]]})]
          (is (= {:val "ok"}
                 ((ns-resolve this-ns fn-sym) ["ok"])))))
      (finally
        (ns-unmap this-ns fn-sym)
        (ns-unmap this-ns cmd-sym)))))

(defn- delete-tree!
  [^File dir]
  (when (.exists dir)
    (doseq [^File f (reverse (file-seq dir))]
      (.delete f))))

(deftest aot-compile-fixture-namespace-test
  (let [tmp-dir (Files/createTempDirectory
                  "gcp-aot-fixture"
                  (into-array FileAttribute []))
        tmp-str (str tmp-dir)]
    (try
      (binding [*compile-path* tmp-str]
        (compile 'gcp.aot-fixture))
      (is (.exists (io/file tmp-str "gcp" "aot_fixture__init.class"))
          "Expected AOT compilation to emit gcp/aot_fixture__init.class")
      (require 'gcp.aot-fixture)
      (is (= {:name "Ada"} ((resolve 'gcp.aot-fixture/->SymOp) ["Ada"])))
      (is (= {:value 42} ((resolve 'gcp.aot-fixture/->InlineOp) [42])))
      (is (= {:verified 2 :target "gcp.aot-fixture"}
             (dwim/verify-commands! 'gcp.aot-fixture)))
      (finally
        (delete-tree! (.toFile tmp-dir))))))

(deftest registered-commands-pure-data-invariant-test
  (doseq [[cmd-kw cmd] (dwim/commands)]
    (testing (str cmd-kw)
      (is (not (contains? cmd :compiled-arities))
          (str cmd-kw " must not carry pre-compiled :compiled-arities"))
      (is (string? (binding [*print-dup* true]
                     (pr-str (:arities cmd))))
          (str cmd-kw " :arities must be print-dup safe")))))
