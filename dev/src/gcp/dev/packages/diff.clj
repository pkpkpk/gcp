(ns gcp.dev.packages.diff
  "Commit classification, comment/format-insensitive Java AST diffing,
   public API surface comparison, and change triage for SDK updates."
  (:require
   [clojure.java.io :as io]
   [clojure.set :as set]
   [clojure.string :as string]
   [gcp.dev.packages.git :as git]
   [gcp.dev.packages.package :as pkg-ops])
  (:import
   (com.github.javaparser StaticJavaParser)
   (com.github.javaparser.ast CompilationUnit)
   (com.github.javaparser.ast.body
    AnnotationDeclaration
    ClassOrInterfaceDeclaration
    ConstructorDeclaration
    EnumConstantDeclaration
    EnumDeclaration
    FieldDeclaration
    MethodDeclaration
    Parameter
    TypeDeclaration
    VariableDeclarator)
   (com.github.javaparser.ast.comments Comment)
   (com.github.javaparser.ast.expr AnnotationExpr)))

#!--------------------------------------------------------------------------------------
#! Conventional commit classification

(defn classify-commit
  "Parses a `git log --format=%h %s` line and classifies it by conventional commit type."
  [commit-line]
  (let [[sha subject] (string/split (string/trim commit-line) #"\s+" 2)
        subject (or subject "")
        kind (cond
               (re-find #"^(?i)chore(\([^)]*\))?:\s*release\b" subject) :release
               (re-find #"^(?i)(chore|build)\(deps[^)]*\):|^deps:" subject) :deps
               (or (re-find #"^[a-zA-Z]+(\([^)]*\))?!:" subject)
                   (string/includes? subject "BREAKING CHANGE")) :breaking
               (re-find #"^(?i)feat(\([^)]*\))?:" subject) :features
               (re-find #"^(?i)(fix|perf|refactor|revert)(\([^)]*\))?:" subject) :fixes
               (re-find #"^(?i)(docs|style)(\([^)]*\))?:" subject) :docs
               (re-find #"^(?i)(chore|test|ci|build)(\([^)]*\))?:" subject) :chore
               :else :other)]
    {:sha sha
     :subject subject
     :kind kind}))

(defn summarize-commits
  "Groups commit lines into actionable categories (:breaking, :features, :fixes, :other)
   and collapses noise categories into :ignored-counts."
  [commit-lines]
  (let [classified (map classify-commit commit-lines)
        grouped (group-by :kind classified)
        fmt-list (fn [k]
                   (mapv #(str (:sha %) " " (:subject %)) (get grouped k)))
        ignored-counts (into (sorted-map)
                             (keep (fn [k]
                                     (let [n (count (get grouped k))]
                                       (when (pos? n) [k n]))))
                             [:docs :chore :release :deps])]
    {:breaking (fmt-list :breaking)
     :features (fmt-list :features)
     :fixes    (fmt-list :fixes)
     :other    (fmt-list :other)
     :ignored-counts ignored-counts}))

#!--------------------------------------------------------------------------------------
#! Java AST normalization and public API surface extraction

(defn parse-java-source
  "Parses Java source text into a CompilationUnit, returning nil on failure."
  [^String src]
  (when src
    (StaticJavaParser/parse src)))

(defn strip-comments-and-print
  "Removes all comments from a CompilationUnit and returns its normalized string."
  [^CompilationUnit cu]
  (let [top-comment (.getComment cu)]
    (when (.isPresent top-comment)
      (.remove ^Comment (.get top-comment))))
  (doseq [^Comment c (vec (.getAllContainedComments cu))]
    (.remove c))
  (.toString cu))

(defn- visibility-of
  [node]
  (cond
    (.isPublic node) :public
    (.isProtected node) :protected
    (.isPrivate node) :private
    :else :package-private))

(defn- internal-annotation?
  [^TypeDeclaration type-decl]
  (let [ann-names (into #{} (map #(.getNameAsString ^AnnotationExpr %)) (.getAnnotations type-decl))]
    (contains? ann-names "InternalApi")))

(defn- type-fqcn
  [^TypeDeclaration type-decl parent-fqcn pkg-name]
  (let [opt (.getFullyQualifiedName type-decl)]
    (if (.isPresent opt)
      (.get opt)
      (let [simple (.getNameAsString type-decl)]
        (cond
          parent-fqcn (str parent-fqcn "." simple)
          (not (string/blank? pkg-name)) (str pkg-name "." simple)
          :else simple)))))

(defn- format-parameter
  [^Parameter p]
  (str (.asString (.getType p))
       (when (.isVarArgs p) "...")))

(defn- format-method-sig
  [^MethodDeclaration m]
  (let [type-params (.getTypeParameters m)
        tp-prefix (when (seq type-params)
                    (str "<" (string/join ", " (map #(.asString %) type-params)) "> "))
        params (string/join ", " (map format-parameter (.getParameters m)))
        static-prefix (when (.isStatic m) "static ")]
    (str static-prefix tp-prefix (.asString (.getType m)) " " (.getNameAsString m) "(" params ")")))

(defn- format-ctor-sig
  [^ConstructorDeclaration c]
  (let [params (string/join ", " (map format-parameter (.getParameters c)))]
    (str (.getNameAsString c) "(" params ")")))

(defn- format-field-sigs
  [^FieldDeclaration f]
  (let [static-prefix (when (.isStatic f) "static ")]
    (map (fn [^VariableDeclarator v]
           (str static-prefix (.asString (.getType v)) " " (.getNameAsString v)))
         (.getVariables f))))

(defn- extract-type-surface
  [^TypeDeclaration type-decl parent-fqcn parent-internal? pkg-name]
  (let [vis (visibility-of type-decl)]
    (when (not= vis :private)
      (let [fqcn (type-fqcn type-decl parent-fqcn pkg-name)
            simple (.getNameAsString type-decl)
            internal? (boolean (or parent-internal?
                                   (internal-annotation? type-decl)
                                   (= vis :package-private)
                                   (string/ends-with? simple "Impl")))
            kind (cond
                   (instance? EnumDeclaration type-decl) :enum
                   (instance? AnnotationDeclaration type-decl) :annotation
                   (instance? ClassOrInterfaceDeclaration type-decl)
                   (if (.isInterface ^ClassOrInterfaceDeclaration type-decl) :interface :class)
                   :else :type)
            abstract? (if (instance? ClassOrInterfaceDeclaration type-decl)
                        (.isAbstract ^ClassOrInterfaceDeclaration type-decl)
                        false)
            extends (if (instance? ClassOrInterfaceDeclaration type-decl)
                      (into (sorted-set)
                            (map #(.asString %))
                            (.getExtendedTypes ^ClassOrInterfaceDeclaration type-decl))
                      (sorted-set))
            implements (if (instance? ClassOrInterfaceDeclaration type-decl)
                         (into (sorted-set)
                               (map #(.asString %))
                               (.getImplementedTypes ^ClassOrInterfaceDeclaration type-decl))
                         (sorted-set))
            enum-constants (if (instance? EnumDeclaration type-decl)
                             (into (sorted-set)
                                   (map #(.getNameAsString ^EnumConstantDeclaration %))
                                   (.getEntries ^EnumDeclaration type-decl))
                             (sorted-set))
            constructors (into (sorted-set)
                               (comp (remove #(.isPrivate ^ConstructorDeclaration %))
                                     (map format-ctor-sig))
                               (.getConstructors type-decl))
            methods (into (sorted-set)
                          (comp (remove #(.isPrivate ^MethodDeclaration %))
                                (map format-method-sig))
                          (.getMethods type-decl))
            fields (into (sorted-set)
                         (comp (remove #(.isPrivate ^FieldDeclaration %))
                               (mapcat format-field-sigs))
                         (.getFields type-decl))
            self-entry [fqcn {:kind kind
                              :visibility vis
                              :abstract? abstract?
                              :internal? internal?
                              :extends extends
                              :implements implements
                              :enum-constants enum-constants
                              :constructors constructors
                              :methods methods
                              :fields fields}]
            nested-types (->> (.getMembers type-decl)
                              (filter #(instance? TypeDeclaration %))
                              (mapcat #(extract-type-surface % fqcn internal? pkg-name)))]
        (cons self-entry nested-types)))))

(defn extract-api-surface
  "Extracts a map of {fqcn surface-map} for all non-private types in cu."
  [^CompilationUnit cu]
  (let [pkg-opt (.getPackageDeclaration cu)
        pkg-name (if (.isPresent pkg-opt)
                   (.getNameAsString (.get pkg-opt))
                   "")]
    (into (sorted-map)
          (mapcat #(extract-type-surface % nil false pkg-name))
          (.getTypes cu))))

(defn- diff-set-field
  [old-set new-set added-k removed-k]
  (let [added (into (sorted-set) (set/difference new-set old-set))
        removed (into (sorted-set) (set/difference old-set new-set))]
    (cond-> {}
      (seq added) (assoc added-k (vec added))
      (seq removed) (assoc removed-k (vec removed)))))

(defn- diff-type-entry
  [old-entry new-entry]
  (let [base (merge
               (diff-set-field (:methods old-entry) (:methods new-entry) :methods-added :methods-removed)
               (diff-set-field (:constructors old-entry) (:constructors new-entry) :constructors-added :constructors-removed)
               (diff-set-field (:fields old-entry) (:fields new-entry) :fields-added :fields-removed)
               (diff-set-field (:enum-constants old-entry) (:enum-constants new-entry) :enum-constants-added :enum-constants-removed)
               (diff-set-field (:extends old-entry) (:extends new-entry) :extends-added :extends-removed)
               (diff-set-field (:implements old-entry) (:implements new-entry) :implements-added :implements-removed))
        meta-diffs (cond-> base
                     (not= (:visibility old-entry) (:visibility new-entry))
                     (assoc :visibility-changed [(:visibility old-entry) (:visibility new-entry)])

                     (not= (:abstract? old-entry) (:abstract? new-entry))
                     (assoc :abstract-changed [(:abstract? old-entry) (:abstract? new-entry)])

                     (not= (:kind old-entry) (:kind new-entry))
                     (assoc :kind-changed [(:kind old-entry) (:kind new-entry)]))]
    (when (seq meta-diffs)
      meta-diffs)))

(defn diff-api-surfaces
  "Computes public API surface differences between old-surface and new-surface.
   Returns nil if the surfaces are identical."
  [old-surface new-surface]
  (let [old-keys (set (keys old-surface))
        new-keys (set (keys new-surface))
        types-added (vec (sort (set/difference new-keys old-keys)))
        types-removed (vec (sort (set/difference old-keys new-keys)))
        common-keys (sort (set/intersection old-keys new-keys))
        changed (into (sorted-map)
                      (keep (fn [fqcn]
                              (when-let [d (diff-type-entry (get old-surface fqcn)
                                                            (get new-surface fqcn))]
                                [fqcn d])))
                      common-keys)
        result (cond-> {}
                 (seq types-added) (assoc :types-added types-added)
                 (seq types-removed) (assoc :types-removed types-removed)
                 (seq changed) (assoc :changed changed))]
    (when (seq result)
      result)))

#!--------------------------------------------------------------------------------------
#! Binding role lookup and file-level analysis

(defn bound-fqcn?
  "Returns true if a generated or custom Clojure binding file already exists for fqcn."
  [pkg fqcn]
  (boolean
    (when (and pkg fqcn)
      (try
        (let [fqcn-str (str fqcn)
              custom-ns (get (:custom-namespace-mappings pkg) (symbol fqcn-str))]
          (if custom-ns
            (let [rel-path (str (string/replace (name custom-ns) "." "/") ".clj")]
              (or (some? (io/resource rel-path))
                  (.exists (io/file (:package-root pkg) "src" "custom" rel-path))))
            (.exists (pkg-ops/fqcn->target-file pkg fqcn-str))))
        (catch Exception _ false)))))

(defn binding-role
  "Determines how gcp maps fqcn (:custom, :exempt, :internal, or :generated),
   whether it is a declared :api-root?, and whether a local binding file exists (:bound?)."
  [pkg fqcn internal?]
  (let [fqcn-str (when fqcn (str fqcn))
        custom? (boolean (and fqcn-str
                              (contains? (:custom-namespace-mappings pkg) (symbol fqcn-str))))
        exempt? (boolean (and fqcn-str
                              (contains? (:exempt-types pkg) fqcn-str)))
        api-root? (boolean (and fqcn-str
                                (some #(= % fqcn-str) (:api-roots pkg))))
        role (cond
               custom? :custom
               exempt? :exempt
               api-root? :generated
               internal? :internal
               :else :generated)
        bound? (when (contains? #{:generated :custom} role)
                 (bound-fqcn? pkg fqcn-str))]
    (cond-> {:role role}
      api-root? (assoc :api-root? true)
      bound? (assoc :bound? true))))

(defn- primary-type-info
  [surface]
  (when (seq surface)
    ;; Top-level type has the shortest FQCN (or first public entry)
    (let [[fqcn entry] (first (sort-by (comp count key) surface))]
      {:fqcn fqcn
       :internal? (:internal? entry)})))

(defn- split-rename-entry
  [entry]
  (if (string/includes? entry "\t")
    (string/split entry #"\t" 2)
    [entry entry]))

(defn- java-file? [path]
  (string/ends-with? path ".java"))

(defn- inspect-single-rev-java
  [pkg repo-path rev path]
  (let [src (git/show-file repo-path rev path)]
    (try
      (if-let [cu (parse-java-source src)]
        (let [surface (extract-api-surface cu)
              {:keys [fqcn internal?]} (primary-type-info surface)
              role-info (binding-role pkg fqcn internal?)]
          (cond-> (merge {:path path} role-info)
            fqcn (assoc :fqcn fqcn)
            internal? (assoc :internal? true)))
        {:path path :role :generated})
      (catch Exception e
        {:path path :role :generated :parse-error (.getMessage e)}))))

(defn- analyze-modified-java
  [pkg repo-path old-rev new-rev old-path new-path]
  (let [old-src (git/show-file repo-path old-rev old-path)
        new-src (git/show-file repo-path new-rev new-path)]
    (try
      (let [old-cu (parse-java-source old-src)
            new-cu (parse-java-source new-src)]
        (if (and old-cu new-cu)
          (let [old-surface (extract-api-surface old-cu)
                new-surface (extract-api-surface new-cu)
                {:keys [fqcn internal?]} (or (primary-type-info new-surface)
                                             (primary-type-info old-surface))
                role-info (binding-role pkg fqcn internal?)
                ast-diff (diff-api-surfaces old-surface new-surface)]
            (if (and (= old-path new-path)
                     (= (strip-comments-and-print old-cu)
                        (strip-comments-and-print new-cu)))
              {:classification :docs-or-format-only}
              (if ast-diff
                {:classification :api-changed
                 :entry (cond-> (merge {:path new-path} role-info {:diff ast-diff})
                          (not= old-path new-path) (assoc :old-path old-path)
                          fqcn (assoc :fqcn fqcn)
                          internal? (assoc :internal? true))}
                {:classification :impl-only
                 :entry (cond-> (merge {:path new-path} role-info)
                          (not= old-path new-path) (assoc :old-path old-path)
                          fqcn (assoc :fqcn fqcn)
                          internal? (assoc :internal? true))})))
          {:classification :api-changed
           :entry {:path new-path :role :generated :parse-error "Missing source at revision"}}))
      (catch Exception e
        {:classification :api-changed
         :entry {:path new-path :role :generated :parse-error (.getMessage e)}}))))

(defn analyze-java-changes
  "Analyzes added, deleted, modified, renamed, and copied files in files-map.
   Classifies Java changes by AST surface impact and preserves non-Java files."
  [pkg repo-path old-rev new-rev files-map]
  (let [added-java (filter java-file? (:added files-map))
        deleted-java (filter java-file? (:deleted files-map))
        mod-pairs (concat
                    (for [p (:modified files-map) :when (java-file? p)] [p p])
                    (for [entry (:renamed files-map)
                          :let [[op np] (split-rename-entry entry)]
                          :when (or (java-file? op) (java-file? np))]
                      [op np])
                    (for [entry (:copied files-map)
                          :let [[op np] (split-rename-entry entry)]
                          :when (or (java-file? op) (java-file? np))]
                      [op np]))
        other-files (->> (concat (:added files-map)
                                 (:modified files-map)
                                 (:deleted files-map)
                                 (map #(second (split-rename-entry %)) (:renamed files-map))
                                 (map #(second (split-rename-entry %)) (:copied files-map)))
                         (remove java-file?)
                         distinct
                         sort
                         vec)
        added-entries (mapv #(inspect-single-rev-java pkg repo-path new-rev %) added-java)
        deleted-entries (mapv #(inspect-single-rev-java pkg repo-path old-rev %) deleted-java)
        mod-results (map (fn [[op np]] (analyze-modified-java pkg repo-path old-rev new-rev op np))
                         mod-pairs)]
    (reduce
      (fn [acc {:keys [classification entry]}]
        (case classification
          :docs-or-format-only (update acc :docs-or-format-only-count inc)
          :api-changed (update acc :api-changed conj entry)
          :impl-only (update acc :impl-only conj entry)))
      {:added added-entries
       :deleted deleted-entries
       :api-changed []
       :impl-only []
       :docs-or-format-only-count 0
       :other-files other-files}
      mod-results)))

#!--------------------------------------------------------------------------------------
#! Triage (3-tier protocol: :superficial | :regenerate | :interpret)

(def ^:private destructive-diff-keys
  #{:methods-removed
    :constructors-removed
    :fields-removed
    :enum-constants-removed
    :extends-removed
    :implements-removed
    :visibility-changed
    :abstract-changed
    :kind-changed})

(defn additive-only-diff?
  "Returns true if ast-diff contains no removed types or destructive member/hierarchy changes."
  [ast-diff]
  (and (empty? (:types-removed ast-diff))
       (not-any? (fn [type-diff]
                   (some #(contains? type-diff %) destructive-diff-keys))
                 (vals (:changed ast-diff)))))

(defn- public-non-exempt?
  [entry]
  (not (contains? #{:exempt :internal} (:role entry))))

(defn triage
  "Classifies SDK changes into a 3-tier update protocol:
   - :superficial : docs, formatting, tests, or internal/exempt implementation changes only;
                    no binding regeneration or human/LLM interpretation required.
   - :regenerate  : purely additive public API changes on existing bound generated classes
                    (non-api-root, non-custom); recompiling + fuzz-certifying bindings is sufficient.
   - :interpret   : new/deleted public classes, custom override changes, api-root changes,
                    breaking/non-additive API changes, parse errors, non-Java source changes,
                    or unexplained feature commits; requires HIL or LLM interpretation."
  [commits-summary changes]
  (let [new-public-classes (filter public-non-exempt? (:added changes))
        deleted-public-classes (filter public-non-exempt? (:deleted changes))
        api-roots-affected (filter :api-root? (:api-changed changes))
        custom-touched (->> (concat (:added changes)
                                    (:deleted changes)
                                    (:api-changed changes)
                                    (:impl-only changes))
                            (filter #(= :custom (:role %))))
        bound-generated-api (filter #(and (= :generated (:role %))
                                          (not (:api-root? %))
                                          (:bound? %))
                                    (:api-changed changes))
        additive-generated (filter #(and (not (:parse-error %))
                                         (additive-only-diff? (:diff %)))
                                   bound-generated-api)
        breaking-generated (filter #(or (:parse-error %)
                                        (not (additive-only-diff? (:diff %))))
                                   bound-generated-api)
        unbound-public-api (filter #(and (= :generated (:role %))
                                         (not (:api-root? %))
                                         (not (:bound? %)))
                                   (:api-changed changes))

        unexplained-features? (and (seq (:features commits-summary))
                                   (empty? additive-generated))
        interpret? (boolean (or (seq new-public-classes)
                                (seq deleted-public-classes)
                                (seq api-roots-affected)
                                (seq custom-touched)
                                (seq breaking-generated)
                                (seq (:breaking commits-summary))
                                (seq (:other-files changes))
                                unexplained-features?))
        regenerate-targets (->> (concat additive-generated breaking-generated api-roots-affected)
                                (filter #(= :generated (:role %)))
                                (keep :fqcn)
                                distinct
                                sort
                                vec)
        tier (cond
               interpret? :interpret
               (seq additive-generated) :regenerate
               :else :superficial)
        needs-recompile? (boolean (or (= tier :regenerate)
                                      (seq regenerate-targets)
                                      (seq new-public-classes)
                                      (seq deleted-public-classes)))
        needs-interpretation? (= tier :interpret)

        fqcns-of (fn [xs] (->> xs (keep :fqcn) distinct sort vec))
        new-public-fqcns (fqcns-of new-public-classes)
        deleted-public-fqcns (fqcns-of deleted-public-classes)
        api-root-fqcns (fqcns-of api-roots-affected)
        custom-fqcns (fqcns-of custom-touched)
        breaking-fqcns (fqcns-of breaking-generated)
        unbound-api-fqcns (fqcns-of unbound-public-api)

        reasons (cond-> []
                  (seq new-public-classes)
                  (conj (str (count new-public-classes) " new public class(es) added: "
                             (string/join ", " new-public-fqcns)))

                  (seq deleted-public-classes)
                  (conj (str (count deleted-public-classes) " public class(es) deleted: "
                             (string/join ", " deleted-public-fqcns)))

                  (seq api-roots-affected)
                  (conj (str (count api-roots-affected) " API root(s) changed: "
                             (string/join ", " api-root-fqcns)))

                  (seq custom-touched)
                  (conj (str (count custom-touched) " custom binding target(s) touched: "
                             (string/join ", " custom-fqcns)))

                  (seq breaking-generated)
                  (conj (str (count breaking-generated) " non-additive API change(s) on bound class(es): "
                             (string/join ", " breaking-fqcns)))

                  (seq additive-generated)
                  (conj (str (count additive-generated) " additive API change(s) on bound generated class(es): "
                             (string/join ", " (fqcns-of additive-generated))))

                  (seq unbound-public-api)
                  (conj (str (count unbound-public-api) " API change(s) on unbound public class(es): "
                             (string/join ", " unbound-api-fqcns)))

                  (seq (:breaking commits-summary))
                  (conj (str (count (:breaking commits-summary)) " breaking commit(s)"))

                  unexplained-features?
                  (conj (str (count (:features commits-summary)) " feature commit(s) without additive bound-class diffs"))

                  (seq (:other-files changes))
                  (conj (str (count (:other-files changes)) " non-Java source file(s) changed")))]
    (cond-> {:tier tier
             :needs-recompile? needs-recompile?
             :needs-interpretation? needs-interpretation?
             :reasons reasons}
      (seq regenerate-targets) (assoc :regenerate-targets regenerate-targets)
      (seq custom-fqcns) (assoc :custom-affected custom-fqcns)
      (seq api-root-fqcns) (assoc :api-roots-affected api-root-fqcns)
      (seq new-public-fqcns) (assoc :new-public-classes new-public-fqcns)
      (seq deleted-public-fqcns) (assoc :deleted-public-classes deleted-public-fqcns)
      (seq breaking-fqcns) (assoc :breaking-api-changes breaking-fqcns)
      (seq unbound-api-fqcns) (assoc :unbound-api-changes unbound-api-fqcns))))
