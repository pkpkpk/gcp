(ns gcp.global.discovery-test
  (:require
    [clojure.java.io :as io]
    [clojure.test :refer [deftest is testing use-fixtures]]
    [gcp.global.discovery :as disc])
  (:import
    (java.io File)
    (java.nio.file Files)
    (java.nio.file.attribute FileAttribute)))

(defn- temp-cache-fixture
  [f]
  (let [tmp-dir  (.toFile (Files/createTempDirectory "gcp-disc-test-" (into-array FileAttribute [])))
        orig-pkgs @disc/*packages*]
    (try
      (binding [disc/*cache-dir* (.getPath tmp-dir)]
        (disc/clear-cache!)
        (f))
      (finally
        (reset! disc/*packages* orig-pkgs)
        (disc/clear-cache!)
        (doseq [^File file (reverse (file-seq tmp-dir))]
          (.delete file))))))

(use-fixtures :each temp-cache-fixture)

(defn- write-cached-resource!
  [rel-path content]
  (let [^File f (io/file disc/*cache-dir* rel-path)]
    (io/make-parents f)
    (spit f content)
    f))

(deftest readme-and-primer-alias-test
  (testing "loads :readme resource and :primer delegates to it"
    (let [pkg 'gcp.test-readme-pkg
          rel "gcp/test-readme-pkg/README.md"]
      (write-cached-resource! rel "# Test README\nHello offline.\n")
      (disc/register-package! pkg {:readme {:resource rel}})
      (is (= "# Test README\nHello offline.\n" (disc/readme pkg)))
      (is (= "# Test README\nHello offline.\n" (disc/primer pkg)))
      (is (= "# Test README\nHello offline.\n" (disc/discover pkg :readme)))
      (is (= "# Test README\nHello offline.\n" (disc/discover pkg :primer)))))

  (testing "falls back to legacy :primer slot when :readme is absent"
    (let [pkg 'gcp.test-legacy-primer-pkg
          rel "gcp/test-legacy-primer-pkg/primer.md"]
      (write-cached-resource! rel "# Legacy Primer\nStill works.\n")
      (disc/register-package! pkg {:primer {:resource rel}})
      (is (= "# Legacy Primer\nStill works.\n" (disc/readme pkg)))
      (is (= "# Legacy Primer\nStill works.\n" (disc/primer pkg)))
      (is (= "# Legacy Primer\nStill works.\n" (disc/discover pkg :readme)))
      (is (= "# Legacy Primer\nStill works.\n" (disc/discover pkg :primer)))))

  (testing "returns :not-bundled map when neither :readme nor :primer is registered"
    (let [pkg 'gcp.test-missing-readme-pkg]
      (disc/register-package! pkg {:service "missing"})
      (let [res (disc/discover pkg :readme)]
        (is (= :not-bundled (:status res)))
        (is (= pkg (:package res))))
      (is (= (disc/discover pkg :readme) (disc/discover pkg :primer)))))

  (testing "returns :not-bundled map when declared resource is missing"
    (let [pkg 'gcp.test-dangling-readme-pkg]
      (disc/register-package! pkg {:readme {:resource "gcp/does-not-exist/README.md"}})
      (let [res (disc/discover pkg :readme)]
        (is (= :not-bundled (:status res)))
        (is (= pkg (:package res)))
        (is (= "README resource declared but not found." (:message res)))))))

(deftest discover-invalid-action-lists-readme-test
  (let [ex (try
             (disc/discover 'gcp.test-invalid-action :bogus)
             nil
             (catch clojure.lang.ExceptionInfo e e))]
    (is (some? ex))
    (let [valid (:valid (ex-data ex))]
      (is (some #{:readme} valid))
      (is (not-any? #{:primer} valid)))))
