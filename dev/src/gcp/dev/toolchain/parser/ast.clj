(ns gcp.dev.toolchain.parser.ast
  "Core AST extraction logic using JavaParser.
   Responsible for traversing Java source files and extracting structural information
   into Clojure data structures."
  (:require
   [clojure.java.io :as io]
   [clojure.string :as string]
   [gcp.dev.util :as u]
   [taoensso.telemere :as tel])
  (:import
   (com.github.javaparser StaticJavaParser)
   (com.github.javaparser.ast CompilationUnit ImportDeclaration Modifier$Keyword PackageDeclaration)
   (com.github.javaparser.ast.body AnnotationDeclaration BodyDeclaration ClassOrInterfaceDeclaration ConstructorDeclaration EnumConstantDeclaration EnumDeclaration FieldDeclaration MethodDeclaration Parameter TypeDeclaration VariableDeclarator)
   (com.github.javaparser.ast.comments JavadocComment)
   (com.github.javaparser.ast.expr AssignExpr BinaryExpr BinaryExpr$Operator DoubleLiteralExpr EnclosedExpr FieldAccessExpr IntegerLiteralExpr LongLiteralExpr MethodCallExpr NameExpr NormalAnnotationExpr NullLiteralExpr ObjectCreationExpr SingleMemberAnnotationExpr StringLiteralExpr ThisExpr UnaryExpr UnaryExpr$Operator)
   (com.github.javaparser.ast.stmt BlockStmt ExplicitConstructorInvocationStmt ExpressionStmt IfStmt ReturnStmt ThrowStmt)
   (com.github.javaparser.ast.type ArrayType ClassOrInterfaceType PrimitiveType Type TypeParameter VoidType WildcardType)
   (com.github.javaparser.javadoc Javadoc)
   (java.io File FileInputStream)))

;; Bumped on every reload of parser.ast (intentionally def, not defonce).
(def LOADED (System/nanoTime))

(defn extract-type-parameters
  "Extracts type parameter names from a type declaration."
  [^TypeDeclaration type-decl]
  (if (instance? ClassOrInterfaceDeclaration type-decl)
    (mapv #(.getNameAsString %) (.getTypeParameters ^ClassOrInterfaceDeclaration type-decl))
    []))

(defn type-parameter?
  "Checks if a given Type is a generic type parameter."
  [^Type t]
  (or (instance? TypeParameter t)
      (and (instance? ClassOrInterfaceType t)
           (or (.isTypeParameter (.asClassOrInterfaceType t))
               ;; Heuristic: Single uppercase letter is likely a type parameter
               (let [n (.getNameAsString t)]
                 (and (= 1 (count n))
                      (Character/isUpperCase (first n))))))))

(defn extract-javadoc
  "Extracts the Javadoc text from a node, if present.
   Handles both structured Javadoc and Javadoc comments."
  [node]
  (try
    (let [text (if (.isPresent (.getJavadoc node))
                 (.toText (.get (.getJavadoc node)))
                 (let [comment (.getComment node)]
                   (if (and (.isPresent comment)
                            (instance? JavadocComment (.get comment)))
                     (.toText (.parse (.asJavadocComment ^JavadocComment (.get comment))))
                     nil)))]
      (when text (string/trim text)))
    (catch IllegalArgumentException _ nil)))

(defn extract-modifiers
  "Extracts modifiers from a node as a vector of trimmed strings."
  [node]
  (mapv #(string/trim (.toString %)) (.getModifiers node)))

(defn safe-fqcn [^TypeDeclaration t]
  (try
    (if (.isPresent (.getFullyQualifiedName t))
      (.get (.getFullyQualifiedName t))
      nil)
    (catch Exception _ nil)))

(defn extract-local-types
  "Extracts locally defined types (self and nested) to shadow imports."
  [^TypeDeclaration type-decl]
  (let [self-name (.getNameAsString type-decl)
        self-fqcn (safe-fqcn type-decl)
        nested (->> (.getMembers type-decl)
                    (filter #(instance? TypeDeclaration %)))]
    (cond-> {}
      self-fqcn (assoc self-name self-fqcn)
      :always (into (keep (fn [t]
                            (let [n (.getNameAsString t)
                                  f (safe-fqcn t)]
                              (when f [n f])))
                          nested)))))

(defn scan-nested-types
  "Scans a CompilationUnit for nested types within top-level types.
   Returns a map {TopLevelSimpleName #{NestedSimpleName ...}}."
  [^CompilationUnit cu]
  (let [types (.getTypes cu)]
    (reduce (fn [acc ^TypeDeclaration t]
              (let [top-name (.getNameAsString t)
                    nested (->> (.getMembers t)
                                (filter #(instance? TypeDeclaration %))
                                (map #(.getNameAsString ^TypeDeclaration %))
                                set)]
                (if (seq nested)
                  (assoc acc top-name nested)
                  acc)))
            {}
            types)))

(defn build-type-solver
  "Creates a function that resolves simple class names to their fully qualified names
   based on the package declaration, imports, and locally defined types."
  [package imports local-overrides type-parameters package-peers nested-peers extended-peers]
  (let [class-type-params (set type-parameters)
        import-map (reduce (fn [acc ^String i]
                             (let [parts (string/split i #"\.")
                                   simple (last parts)]
                               (assoc acc simple i)))
                           {}
                           (map :name imports))
        java-lang-types #{"String" "Integer" "Boolean" "Long" "Double" "Float" "Short" "Byte" "Character" "Object" "Class" "Void" "Enum" "AutoCloseable" "Iterable" "Runnable" "Throwable" "Error" "Exception" "Cloneable" "Comparable"}
        known-prefixes #{"java" "javax" "com" "org" "net" "io"}
        known-types (into java-lang-types known-prefixes)
        implicit-util-types {"Entry" "java.util.Map.Entry"
                             "Map.Entry" "java.util.Map.Entry"}]
    (fn solver
      ([simple-name] (solver simple-name class-type-params))
      ([simple-name all-type-params]
       (or (get local-overrides simple-name)
           (get import-map simple-name)
           (get implicit-util-types simple-name)
           (if (contains? known-types simple-name)
             (str (if (contains? java-lang-types simple-name) "java.lang." "") simple-name)
             (if (and package (not (or (contains? #{"T" "E" "K" "V" "?"} simple-name)
                                     (contains? all-type-params simple-name))))
               (cond
                 (contains? package-peers simple-name)
                 (str package "." simple-name)

                 ;; Check if it is a nested type of a peer class that we extend
                 (some (fn [extended-peer]
                         (when-let [nested-set (get nested-peers extended-peer)]
                           (contains? nested-set simple-name)))
                       extended-peers)
                 (let [owner (some (fn [extended-peer]
                                     (when (contains? (get nested-peers extended-peer) simple-name)
                                       extended-peer))
                                   extended-peers)]
                   (str package "." owner "." simple-name))

                 :else (str package "." simple-name))
               simple-name)))))))

(defn resolve-type
  "Resolves a type string (including generics and arrays) to a symbol using the solver."
  ([type-str solver] (resolve-type type-str solver #{}))
  ([type-str solver all-type-params]
   (cond
     (string/includes? type-str "<")
     (let [base-end (.indexOf type-str "<")
           base (subs type-str 0 base-end)
           generics (subs type-str (inc base-end) (dec (count type-str)))]
       (symbol (str (solver base all-type-params) "<" generics ">")))
     (string/ends-with? type-str "[]")
     (let [base (subs type-str 0 (- (count type-str) 2))]
       [(resolve-type base solver all-type-params)])
     :else
     (symbol (solver type-str all-type-params)))))

(defn parse-type-ast
  "Parses a JavaParser Type object into a Clojure-friendly representation (symbol or vector).
   Handles primitives, arrays, generics, wildcards, and void."
  [^Type t solver type-params]
  (let [res (cond
              (instance? ClassOrInterfaceType t)
              (let [name (.getNameAsString t)
                    scope (.getScope t)
                    base (if (.isPresent scope)
                           (let [scope-ast (parse-type-ast (.get scope) solver type-params)
                                 scope-sym (if (sequential? scope-ast) (first scope-ast) scope-ast)]
                             (symbol (str scope-sym "." name)))
                           (resolve-type name solver type-params))
                    ret (if-let [args (.getTypeArguments t)]
                          (if (.isPresent args)
                            (let [arg-types (mapv #(parse-type-ast % solver type-params) (.get args))]
                              (into [base] arg-types))
                            base)
                          base)]
                (when (and (vector? ret) (= 1 (count ret)))
                  (throw (Exception. (str "Ambiguous type representation:" ret ", vector representations require [type element...]"))))
                ret)

              (instance? PrimitiveType t)
              (symbol (.asString t))

              (instance? ArrayType t)
              (let [component (.getComponentType t)]
                [:array (parse-type-ast component solver type-params)])

              (instance? VoidType t)
              'void

              (instance? WildcardType t)
              (let [extended (.getExtendedType t)
                    super (.getSuperType t)]
                (cond
                  (.isPresent extended) (vector '? :extends (parse-type-ast (.get extended) solver type-params))
                  (.isPresent super) (vector '? :super (parse-type-ast (.get super) solver type-params))
                  :else '?))

              :else
              (symbol (.asString t)))]
    (if (or (type-parameter? t)
            (contains? type-params (str res)))
      [:type-parameter res]
      res)))

(defn visible?
  "Determines if a node should be included in the analysis based on its visibility modifiers
   and the provided options (:include-private?, :include-package-private?)."
  ([node options] (visible? node options false false))
  ([node options ignore-deprecated? ignore-private?]
   (let [include-private? (or ignore-private? (:include-private? options))
         include-package? (:include-package-private? options)
         modifiers (.getModifiers node)
         annotations (.getAnnotations node)
         has-mod? (fn [kw] (some #(and (= (.getKeyword %) kw)) modifiers))
         internal? (some (fn [a]
                           (let [n (.getNameAsString a)]
                             (= n "InternalApi")))
                         annotations)
         deprecated? (some (fn [a]
                             (= (.getNameAsString a) "Deprecated"))
                           annotations)
         is-impl-type? (and (instance? TypeDeclaration node)
                            (u/excluded-type-name? (.getNameAsString node)))
         is-private? (has-mod? Modifier$Keyword/PRIVATE)
         is-public? (has-mod? Modifier$Keyword/PUBLIC)
         is-protected? (has-mod? Modifier$Keyword/PROTECTED)
         is-package? (not (or is-private? is-public? is-protected?))]
     (cond
       is-impl-type? false
       internal? false
       (and deprecated? (not ignore-deprecated?)) false
       is-private? include-private?
       is-public? true
       is-protected? true
       is-package? (if (and (instance? BodyDeclaration node)
                            (.isPresent (.getParentNode node))
                            (let [parent (.get (.getParentNode node))]
                              (and (instance? ClassOrInterfaceDeclaration parent)
                                   (.isInterface parent))))
                     true
                     include-package?)
       :else true))))

(defn extract-annotations
  "Extracts annotations from a node."
  [node]
  (mapv (fn [a]
          {:name      (.getNameAsString a)
           :arguments (if (instance? NormalAnnotationExpr a)
                        (mapv (fn [p]
                                {:key   (.getNameAsString p)
                                 :value (.toString (.getValue p))})
                              (.getPairs a))
                        (if (instance? SingleMemberAnnotationExpr a)
                          [{:value (.toString (.getMemberValue a))}]
                          []))})
        (.getAnnotations node)))

(defn extract-extends
  "Extracts extended types from a class or interface declaration."
  [^ClassOrInterfaceDeclaration type-decl solver type-params]
  (mapv #(parse-type-ast % solver type-params) (.getExtendedTypes type-decl)))

(defn extract-implements
  "Extracts implemented types from a class or interface declaration."
  [^ClassOrInterfaceDeclaration type-decl solver type-params]
  (mapv #(parse-type-ast % solver type-params) (.getImplementedTypes type-decl)))

(def known-annotations
  #{{:name "BetaApi", :arguments []}
    {:name "CanIgnoreReturnValue", :arguments []}
    {:name "Override", :arguments []}
    {:name "java.lang.Override", :arguments []}
    {:name "Nullable", :arguments []}
    {:name "NonNull", :arguments []}
    {:name "SuppressWarnings", :arguments [{:value "\"PatternMatchingInstanceof\""}]}
    {:name "SuppressWarnings", :arguments [{:value "\"unchecked\""}]}
    {:name "SuppressWarnings", :arguments [{:value "\"NotPresentToEmptyOptional\""}]}
    {:name "ExcludeFromGeneratedCoverageReport", :arguments []}
    {:name "VisibleForTesting", :arguments []}})

(defn annotated-beta? [annotations]
  (some #(= "BetaApi" %) (map :name annotations)))

(defn annotated-deprecated? [annotations]
  (when (seq annotations)
    (assert (every? string? (mapv :name annotations)) (str " => " annotations))
    (some #(= "java.lang.Deprecated" %) (map :name annotations))))

(defn annotated-nullable? [annotations]
  (some #(= "Nullable" %) (map :name annotations)))

(defn annotated-non-null? [annotations]
  (some #(= "NonNull" %) (map :name annotations)))

(defn annotated-obsolete? [annotations]
  (some #(= "ObsoleteApi" %) (map :name annotations)))

(defn annotated-autovalue? [annotations]
  (some #(or (= "AutoValue" %)
             (= "com.google.auto.value.AutoValue" %))
        (map :name annotations)))

(defn parameter->edn
  [solver type-params ^Parameter p]
  (let [annotations (extract-annotations p)
        nullable? (annotated-nullable? annotations)
        annotations' annotations
        non-null? (annotated-non-null? annotations)
        t (parse-type-ast (.getType p) solver type-params)
        base {:name (.getNameAsString p)
              :type (if (.isVarArgs p) [:array t] t)}]
    (cond-> base
            nullable? (assoc :nullable? nullable?)
            non-null? (assoc :non-null? non-null?)
            (.isVarArgs p) (assoc :varArgs? true)
            (not-empty annotations') (assoc :annotations annotations'))))

(defn check-args-for-variant [args]
  (some (fn [arg]
          (let [name (cond
                       (instance? FieldAccessExpr arg)
                       (.getIdentifier (.getName ^FieldAccessExpr arg))

                       (instance? NameExpr arg)
                       (.getNameAsString ^NameExpr arg)

                       :else nil)
                type (when (instance? FieldAccessExpr arg)
                       (let [scope (.getScope ^FieldAccessExpr arg)]
                         (when scope
                           (.toString scope))))]
            (when (and name (re-matches #"^[A-Z0-9_]+$" name))
              {:variant name :variant-type type})))
        args))

(defn extract-factory-variant
  "Analyzes a static factory method body to determine the variant it produces.
   Looks for 'return new Class(Variant.ENUM, ...)' patterns, checking both direct instantiation
   and inner subclass constructors."
  [^MethodDeclaration m ^TypeDeclaration parent-decl]
  (when (and (.isStatic m) (.isPresent (.getBody m)))
    (let [body (.get (.getBody m))
          stmts (.getStatements body)]
      (some (fn [stmt]
              (when (instance? ReturnStmt stmt)
                (let [expr (.getExpression ^ReturnStmt stmt)]
                  (when (.isPresent expr)
                    (let [e (.get expr)]
                      (when (instance? com.github.javaparser.ast.expr.ObjectCreationExpr e)
                        (let [oce ^com.github.javaparser.ast.expr.ObjectCreationExpr e
                              args (.getArguments oce)
                              type-name (.getNameAsString (.getType oce))]
                          ;; Strategy 1: Check arguments directly
                          (or (check-args-for-variant args)
                              ;; Strategy 2: Check inner class constructor
                              (let [inner-decl (some (fn [member]
                                                       (when (and (instance? com.github.javaparser.ast.body.TypeDeclaration member)
                                                                  (= (.getNameAsString member) type-name))
                                                         member))
                                                     (.getMembers parent-decl))]
                                (when inner-decl
                                  (some (fn [^ConstructorDeclaration ctor]
                                          (let [cbody (.getBody ctor)
                                                cstmts (.getStatements cbody)]
                                            (when (and (not (.isEmpty cstmts))
                                                       (instance? ExplicitConstructorInvocationStmt (.get cstmts 0)))
                                              (let [super-call ^ExplicitConstructorInvocationStmt (.get cstmts 0)]
                                                (when (not (.isThis super-call))
                                                  (check-args-for-variant (.getArguments super-call)))))))
                                        (.getConstructors inner-decl))))))))))))
            stmts))))

(defn extract-factory-field
  "Analyzes a static factory method body to determine if it passes its single parameter
   to a constructor, and returns the name of the corresponding constructor parameter."
  [^MethodDeclaration m ^TypeDeclaration parent-decl]
  (when (and (.isStatic m) (.isPresent (.getBody m)))
    (let [params (mapv #(.getNameAsString %) (.getParameters m))
          body (.get (.getBody m))
          stmts (vec (.getStatements body))
          last-stmt (last stmts)]
      (when (and last-stmt (instance? ReturnStmt last-stmt))
        (let [expr (.getExpression ^ReturnStmt last-stmt)]
          (when (.isPresent expr)
            (let [e (.get expr)]
              (when (instance? ObjectCreationExpr e)
                (let [oce ^ObjectCreationExpr e
                      args (.getArguments oce)
                      type-name (.getNameAsString (.getType oce))
                      ;; Find if any arg matches a parameter
                      matched-idx (first (keep-indexed (fn [idx arg]
                                                         (when (and (instance? NameExpr arg)
                                                                    ((set params) (.getNameAsString ^NameExpr arg)))
                                                           idx))
                                                       args))]
                  (when matched-idx
                    ;; Try to find the matching constructor declaration
                    (let [target-decl (if (= type-name (.getNameAsString parent-decl))
                                        parent-decl
                                        (some (fn [member]
                                                (when (and (instance? TypeDeclaration member)
                                                           (= type-name (.getNameAsString member)))
                                                  member))
                                              (.getMembers parent-decl)))]
                      (when target-decl
                        (let [ctors (filter #(instance? ConstructorDeclaration %) (.getMembers target-decl))
                              ctor (first (filter #(= (.size (.getParameters %)) (.size args)) ctors))]
                          (when ctor
                            (let [ctor-param (.get (.getParameters ctor) matched-idx)]
                              (.getNameAsString ctor-param))))))))))))))))

(defn extract-returned-field
  "Extracts the name of the field returned by a simple getter method.
   Matches 'return field;' or 'return this.field;'. Falls back to looking for a single accessed class field."
  ([^MethodDeclaration m]
   (extract-returned-field m nil))
  ([^MethodDeclaration m ^TypeDeclaration parent-decl]
   (let [body (when (.isPresent (.getBody m)) (.get (.getBody m)))
         stmts (when body (.getStatements body))]
     (or
       ;; First pass: the original, strict pattern-matching heuristic.
       ;; This is fast and reliable for standard POJO getters (e.g. `return field;` or `return this.field;`).
       ;; We preserve this because many downstream classes rely on its specific constraints.
       (when (and stmts (= 1 (.size stmts)))
         (let [stmt (.get stmts 0)]
           (when (instance? ReturnStmt stmt)
             (let [expr (when (.isPresent (.getExpression ^ReturnStmt stmt))
                          (.get (.getExpression ^ReturnStmt stmt)))]
               (when expr
                 (cond
                   (instance? FieldAccessExpr expr) (.getNameAsString ^FieldAccessExpr expr)
                   (instance? NameExpr expr) (.getNameAsString ^NameExpr expr)
                   :else nil))))))
       ;; Second pass: the generalized AST fallback.
       ;; Used for complex generated getters (like Protobuf's) where the method body might contain
       ;; intermediate variable assignments or conditional logic (e.g. checking bitfields).
       ;; This dynamically verifies if there is exactly ONE class field accessed within the method body.
       (when (and parent-decl body)
         (let [fields (set (keep (fn [member]
                                   (when (instance? FieldDeclaration member)
                                     (let [vars (.getVariables ^FieldDeclaration member)]
                                       (when (seq vars)
                                         (.getNameAsString (.get vars 0))))))
                                 (.getMembers parent-decl)))
               names (map #(.getNameAsString %) (.findAll m NameExpr))
               field-accesses (map #(.getNameAsString %) (.findAll m FieldAccessExpr))
               all-accessed (concat names field-accesses)
               accessed-fields (filter fields all-accessed)
               unique-accessed-fields (set accessed-fields)]
           (when (= 1 (count unique-accessed-fields))
             (first unique-accessed-fields))))))))

(defn- instance-fields
  "Returns the set of non-static field names declared on `type-decl`."
  [^TypeDeclaration type-decl]
  (into #{}
        (mapcat (fn [member]
                  (when (and (instance? FieldDeclaration member)
                             (not (.isStatic ^FieldDeclaration member)))
                    (map #(.getNameAsString ^VariableDeclarator %)
                         (.getVariables ^FieldDeclaration member)))))
        (.getMembers type-decl)))

(defn- this-field-name
  "Resolves `expr` to a declared instance field name on `this`, returning nil if
   `expr` is a bare NameExpr shadowed by a local variable or parameter."
  [expr fields shadowed]
  (cond
    (instance? FieldAccessExpr expr)
    (let [^FieldAccessExpr fa expr]
      (when (instance? ThisExpr (.getScope fa))
        (let [n (.getNameAsString fa)]
          (when (contains? fields n) n))))

    (instance? NameExpr expr)
    (let [n (.getNameAsString ^NameExpr expr)]
      (when (and (contains? fields n)
                 (not (contains? shadowed n)))
        n))))

(defn- expr-uses-any?
  "Returns true if any identifier in `var-names` appears in `expr`."
  [expr var-names]
  (boolean
    (some (fn [^NameExpr ne]
            (contains? var-names (.getNameAsString ne)))
          (.findAll expr NameExpr))))

(defn- null-check-expr?
  "Returns true if `expr` is a `!= null` or `== null` comparison."
  [expr]
  (and (instance? BinaryExpr expr)
       (let [^BinaryExpr be expr]
         (or (instance? NullLiteralExpr (.getLeft be))
             (instance? NullLiteralExpr (.getRight be))))))

(defn- normalize-protobuf-builder-field
  "Maps a Protobuf companion sub-builder field (e.g. `summaryDetailsBuilder_`)
   back to its canonical storage field (`summaryDetails_`) when declared."
  [fname fields]
  (if (and fname
           (string/ends-with? fname "Builder_")
           (> (count fname) (count "Builder_")))
    (let [base (str (subs fname 0 (- (count fname) (count "Builder_"))) "_")]
      (if (contains? fields base)
        base
        fname))
    fname))

(defn- compute-tainted
  "Fixed-point intra-procedural forward taint over local variables starting from `init-names`.
   Excludes unshadowed instance-field writes so assigning one field never taints another."
  [body fields locals init-names]
  (let [vds (.findAll body VariableDeclarator)
        assigns (.findAll body AssignExpr)]
    (loop [tainted (set init-names)]
      (let [t1 (reduce (fn [acc ^VariableDeclarator vd]
                         (if (and (.isPresent (.getInitializer vd))
                                  (expr-uses-any? (.get (.getInitializer vd)) acc))
                           (conj acc (.getNameAsString vd))
                           acc))
                       tainted
                       vds)
            t2 (reduce (fn [acc ^AssignExpr a]
                         (if (and (instance? NameExpr (.getTarget a))
                                  (let [n (.getNameAsString ^NameExpr (.getTarget a))]
                                    (not (and (contains? fields n)
                                              (not (contains? locals n)))))
                                  (expr-uses-any? (.getValue a) acc))
                           (conj acc (.getNameAsString ^NameExpr (.getTarget a)))
                           acc))
                       t1
                       assigns)]
        (if (= t2 tainted)
          tainted
          (recur t2))))))

(defn- direct-assigned-fields
  "Case 1: Returns declared instance fields written by AssignExpr whose RHS uses `tainted`.
   When multiple fields are written (e.g. a value field plus a `param != null` flag),
   excludes secondary null-check assignments if that uniquely identifies the primary field."
  [body fields locals tainted]
  (let [hits (keep (fn [^AssignExpr a]
                     (when-let [fname (this-field-name (.getTarget a) fields locals)]
                       (when (expr-uses-any? (.getValue a) tainted)
                         {:field (normalize-protobuf-builder-field fname fields)
                          :null-check? (null-check-expr? (.getValue a))})))
                   (.findAll body AssignExpr))
        all-fields (set (map :field hits))]
    (if (> (count all-fields) 1)
      (let [non-null-checks (set (map :field (remove :null-check? hits)))]
        (if (= 1 (count non-null-checks))
          non-null-checks
          all-fields))
      all-fields)))

(defn- trace-ctor-param
  "Traces constructor parameter `param-idx` on `decl` to its written instance field(s),
   following `this(...)` explicit constructor delegation up to depth 4."
  [^TypeDeclaration decl ^ConstructorDeclaration ctor param-idx depth]
  (if (or (> depth 4) (nil? (.getBody ctor)))
    #{}
    (let [fields (instance-fields decl)
          cparams (mapv #(.getNameAsString %) (.getParameters ctor))
          pname (nth cparams param-idx)
          body (.getBody ctor)
          locals (into (set cparams)
                       (map #(.getNameAsString ^VariableDeclarator %)
                            (.findAll body VariableDeclarator)))
          tainted (compute-tainted body fields locals #{pname})
          direct (direct-assigned-fields body fields locals tainted)]
      (if (seq direct)
        direct
        (let [ecis (filter #(and (instance? ExplicitConstructorInvocationStmt %)
                                 (.isThis ^ExplicitConstructorInvocationStmt %))
                           (.getStatements body))]
          (if-let [^ExplicitConstructorInvocationStmt eci (first ecis)]
            (let [args (.getArguments eci)
                  matched (keep-indexed (fn [i arg]
                                          (when (expr-uses-any? arg tainted) i))
                                        args)]
              (if (= 1 (count matched))
                (let [next-idx (first matched)
                      ctors (filter #(and (instance? ConstructorDeclaration %)
                                          (not= % ctor)
                                          (= (.size args) (.size (.getParameters ^ConstructorDeclaration %))))
                                    (.getMembers decl))]
                  (into #{} (mapcat #(trace-ctor-param decl % next-idx (inc depth))) ctors))
                #{}))
            #{}))))))

(defn- ctor-assigned-fields
  "Case 2: Immutable `return new SameClass(...)` where a single tainted argument slot
   maps unambiguously across matching-arity constructors of `decl` to one instance field."
  [body ^TypeDeclaration decl tainted]
  (let [self-name (.getNameAsString decl)
        rets (.findAll body ReturnStmt)]
    (into #{}
          (mapcat (fn [^ReturnStmt rs]
                    (when (.isPresent (.getExpression rs))
                      (let [e (.get (.getExpression rs))]
                        (when (instance? ObjectCreationExpr e)
                          (let [^ObjectCreationExpr oce e
                                tname (.getNameAsString (.getType oce))]
                            (when (= tname self-name)
                              (let [args (.getArguments oce)
                                    matched (keep-indexed (fn [i arg]
                                                            (when (expr-uses-any? arg tainted) i))
                                                          args)]
                                (when (= 1 (count matched))
                                  (let [idx (first matched)
                                        ctors (filter #(and (instance? ConstructorDeclaration %)
                                                            (= (.size args) (.size (.getParameters ^ConstructorDeclaration %))))
                                                      (.getMembers decl))
                                        per-ctor (map #(trace-ctor-param decl % idx 0) ctors)]
                                    (when (and (seq per-ctor)
                                               (every? #(= 1 (count %)) per-ctor)
                                               (= 1 (count (set per-ctor))))
                                      (first per-ctor))))))))))))
          rets)))

(defn- receiver-mutated-fields
  "Case 3: Top-level ExpressionStmt method calls whose root receiver is a `this` field
   (e.g. `items.add(x)`, `builder_.addMessage(x)`), or static/utility `addAll` calls
   transferring a tainted argument into a `this` field (`Collections.addAll`, `Iterables.addAll`,
   Protobuf `AbstractMessageLite.Builder.addAll`). Structurally excludes guards like
   `Preconditions.checkArgument(...)` and `if (this.field.equals(x))`."
  [body fields locals tainted]
  (into #{}
        (keep (fn [^ExpressionStmt stmt]
                (let [e (.getExpression stmt)]
                  (when (instance? MethodCallExpr e)
                    (let [^MethodCallExpr mce e
                          root-scope (loop [cur mce]
                                       (if (and (instance? MethodCallExpr cur)
                                                (.isPresent (.getScope ^MethodCallExpr cur)))
                                         (recur (.get (.getScope ^MethodCallExpr cur)))
                                         cur))]
                      (some-> (or (when-let [fname (this-field-name root-scope fields locals)]
                                    (when (expr-uses-any? mce tainted)
                                      fname))
                                  (when (= "addAll" (.getNameAsString mce))
                                    (let [args (vec (.getArguments mce))
                                          nargs (count args)]
                                      (when (>= nargs 2)
                                        (or (when-let [fname (this-field-name (first args) fields locals)]
                                              (when (some #(expr-uses-any? % tainted) (rest args))
                                                fname))
                                            (when (= 2 nargs)
                                              (when-let [fname (this-field-name (second args) fields locals)]
                                                (when (expr-uses-any? (first args) tainted)
                                                  fname))))))))
                              (normalize-protobuf-builder-field fields)))))))
        (.findAll body ExpressionStmt)))

(defn- self-delegated-fields
  "Case 4: Top-level `ReturnStmt` / `ExpressionStmt` 1-arg delegation to another non-static
   1-arg method on `decl` (`this.setOther(param)` / `setOther(param)`), returning a field
   only when all matching sibling candidates agree on the same single field."
  [body ^TypeDeclaration decl tainted visited extract-fn]
  (let [stmts (vec (.getStatements body))
        calls (keep (fn [stmt]
                      (cond
                        (instance? ReturnStmt stmt)
                        (when (.isPresent (.getExpression ^ReturnStmt stmt))
                          (let [e (.get (.getExpression ^ReturnStmt stmt))]
                            (when (instance? MethodCallExpr e) e)))

                        (instance? ExpressionStmt stmt)
                        (let [e (.getExpression ^ExpressionStmt stmt)]
                          (when (instance? MethodCallExpr e) e))))
                    stmts)]
    (into #{}
          (mapcat (fn [^MethodCallExpr mce]
                    (when (and (= 1 (.size (.getArguments mce)))
                               (or (not (.isPresent (.getScope mce)))
                                   (instance? ThisExpr (.get (.getScope mce))))
                               (expr-uses-any? (.get (.getArguments mce) 0) tainted))
                      (let [target-name (.getNameAsString mce)
                            candidates (filter (fn [mem]
                                                 (and (instance? MethodDeclaration mem)
                                                      (not (.isStatic ^MethodDeclaration mem))
                                                      (= target-name (.getNameAsString ^MethodDeclaration mem))
                                                      (= 1 (.size (.getParameters ^MethodDeclaration mem)))
                                                      (not (contains? visited mem))))
                                               (.getMembers decl))
                            results (keep #(extract-fn % decl (conj visited %)) candidates)]
                        (when (and (seq results) (= 1 (count (set results))))
                          [(first results)])))))
          calls)))

(defn extract-assigned-field
  "Analytically extracts the unique instance field written by a 1-arg mutator/wither method.
   When `parent-decl` is nil, handles simple 1-or-2-statement `this.field = arg;` setters.
   When `parent-decl` is provided, propagates local taint forward from the parameter and checks:
   1. Direct field assignments (`AssignExpr`, filtering secondary `!= null` flags),
   2. Immutable copy-constructor calls (`return new Self(...)` traced into constructor),
   3. Statement-level receiver mutations / `addAll` calls on a `this` field,
   4. Single-hop delegation to sibling 1-arg methods on `parent-decl`.
   Returns nil when no unique target field can be proved (never guesses)."
  ([^MethodDeclaration m]
   (extract-assigned-field m nil))
  ([^MethodDeclaration m ^TypeDeclaration parent-decl]
   (extract-assigned-field m parent-decl #{m}))
  ([^MethodDeclaration m ^TypeDeclaration parent-decl visited]
   (let [body (when (.isPresent (.getBody m)) (.get (.getBody m)))
         stmts (when body (.getStatements body))]
     (if-not parent-decl
       (when stmts
         (let [size (.size stmts)
               valid-setter? (or (= size 1)
                                 (and (= size 2)
                                      (let [stmt1 (.get stmts 1)]
                                        (and (instance? ReturnStmt stmt1)
                                             (let [expr (.getExpression ^ReturnStmt stmt1)]
                                               (and (.isPresent expr)
                                                    (instance? ThisExpr (.get expr))))))))]
           (when valid-setter?
             (let [stmt (.get stmts 0)]
               (when (instance? ExpressionStmt stmt)
                 (let [expr (.getExpression ^ExpressionStmt stmt)]
                   (when (instance? AssignExpr expr)
                     (let [target (.getTarget ^AssignExpr expr)]
                       (cond
                         (instance? FieldAccessExpr target) (.getNameAsString ^FieldAccessExpr target)
                         (instance? NameExpr target) (.getNameAsString ^NameExpr target)
                         :else nil)))))))))
       (when (and body
                  (<= (count visited) 4)
                  (= 1 (.size (.getParameters m))))
         (let [fields (instance-fields parent-decl)
               params (mapv #(.getNameAsString %) (.getParameters m))
               locals (into (set params)
                            (map #(.getNameAsString ^VariableDeclarator %)
                                 (.findAll body VariableDeclarator)))
               tainted (compute-tainted body fields locals params)
               c1 (direct-assigned-fields body fields locals tainted)]
           (cond
             (= 1 (count c1)) (first c1)
             (> (count c1) 1) nil
             :else
             (let [c2 (ctor-assigned-fields body parent-decl tainted)]
               (cond
                 (= 1 (count c2)) (first c2)
                 (> (count c2) 1) nil
                 :else
                 (let [c3 (receiver-mutated-fields body fields locals tainted)]
                   (cond
                     (= 1 (count c3)) (first c3)
                     (> (count c3) 1) nil
                     :else
                     (let [c4 (self-delegated-fields body parent-decl tainted visited extract-assigned-field)]
                       (when (= 1 (count c4))
                         (first c4))))))))))))))

(defn extract-parameter-mappings
  "Analyzes a builder factory method body to map parameters to their corresponding setter methods.
   Looks for 'return new Builder().setX(param).setY(param2);' patterns."
  [^MethodDeclaration m]
  (let [params (set (map #(.getNameAsString %) (.getParameters m)))
        body (when (.isPresent (.getBody m)) (.get (.getBody m)))
        stmts (when body (.getStatements body))]
    (when (and stmts (= 1 (.size stmts)))
      (let [stmt (.get stmts 0)]
        (when (instance? ReturnStmt stmt)
          (let [expr (when (.isPresent (.getExpression ^ReturnStmt stmt))
                       (.get (.getExpression ^ReturnStmt stmt)))]
            (when expr
              (loop [e expr mappings {}]
                (if (instance? MethodCallExpr e)
                  (let [mce ^MethodCallExpr e
                        name (.getNameAsString mce)
                        args (.getArguments mce)
                        new-mappings (if (and (string/starts-with? name "set")
                                              (= 1 (.size args)))
                                       (let [arg (.get args 0)]
                                         (if (and (instance? NameExpr arg)
                                                  (contains? params (.getNameAsString ^NameExpr arg)))
                                           (assoc mappings (.getNameAsString ^NameExpr arg) name)
                                           mappings))
                                       mappings)]
                    (if (.isPresent (.getScope mce))
                      (recur (.get (.getScope mce)) new-mappings)
                      new-mappings))
                  mappings)))))))))

(defn- escape-regex-literal [s]
  (string/replace s #"([\\^$.|?*+()\[\]{}])" "\\\\$1"))

(defn- expand-path-template-pattern [pat]
  (loop [i 0
         sb (StringBuilder.)]
    (if (>= i (count pat))
      (str sb)
      (cond
        (and (< (inc i) (count pat))
             (= \* (.charAt pat i))
             (= \* (.charAt pat (inc i))))
        (do (.append sb ".+")
            (recur (+ i 2) sb))

        (= \* (.charAt pat i))
        (do (.append sb "[^/]+")
            (recur (inc i) sb))

        :else
        (let [c (subs pat i (inc i))]
          (.append sb (escape-regex-literal c))
          (recur (inc i) sb))))))

(defn- path-template->regex
  "Converts a com.google.api.pathtemplate.PathTemplate string into an anchored regex."
  [tpl]
  (when (string? tpl)
    (let [sb (StringBuilder. "^")
          n (count tpl)]
      (loop [i 0]
        (if (>= i n)
          (do (.append sb "$")
              (str sb))
          (let [open (.indexOf ^String tpl (int \{) (int i))]
            (if (neg? open)
              (do (.append sb (escape-regex-literal (subs tpl i)))
                  (.append sb "$")
                  (str sb))
              (let [close (.indexOf ^String tpl (int \}) (inc open))]
                (if (neg? close)
                  (do (.append sb (escape-regex-literal (subs tpl i)))
                      (.append sb "$")
                      (str sb))
                  (do
                    (when (> open i)
                      (.append sb (escape-regex-literal (subs tpl i open))))
                    (let [inner (subs tpl (inc open) close)
                          eq-idx (.indexOf ^String inner (int \=))
                          rhs (when (>= eq-idx 0) (subs inner (inc eq-idx)))]
                      (.append sb (cond
                                    (nil? rhs) "[^/]+"
                                    (= rhs "**") ".+"
                                    (= rhs "*") "[^/]+"
                                    :else (expand-path-template-pattern rhs))))
                    (recur (inc close))))))))))))

(defn- extract-regex-from-expr [expr parent-decl]
  (cond
    (instance? StringLiteralExpr expr)
    (.getValue ^StringLiteralExpr expr)

    (instance? MethodCallExpr expr)
    (let [mce ^MethodCallExpr expr
          m-name (.getNameAsString mce)
          scope-str (when (.isPresent (.getScope mce))
                      (let [scope (.get (.getScope mce))]
                        (if (instance? NameExpr scope)
                          (.getNameAsString ^NameExpr scope)
                          (.toString scope))))
          args (.getArguments mce)]
      (cond
        (and (= "compile" m-name)
             (or (nil? scope-str) (= "Pattern" scope-str) (= "java.util.regex.Pattern" scope-str))
             (seq args))
        (extract-regex-from-expr (first args) parent-decl)

        (and (contains? #{"create" "createWithoutUrlEncoding"} m-name)
             (or (= "PathTemplate" scope-str) (= "com.google.api.pathtemplate.PathTemplate" scope-str))
             (seq args))
        (some-> (extract-regex-from-expr (first args) parent-decl)
                path-template->regex)))

    (instance? NameExpr expr)
    (let [name (.getNameAsString ^NameExpr expr)]
      (some (fn [member]
              (when (and (instance? FieldDeclaration member)
                         (some #(= name (.getNameAsString %)) (.getVariables ^FieldDeclaration member)))
                (let [v (first (filter #(= name (.getNameAsString %)) (.getVariables ^FieldDeclaration member)))]
                  (when (.isPresent (.getInitializer v))
                    (extract-regex-from-expr (.get (.getInitializer v)) parent-decl)))))
            (.getMembers parent-decl)))

    (instance? FieldAccessExpr expr)
    (let [fae ^FieldAccessExpr expr]
      (let [name (.getIdentifier (.getName fae))]
        (some (fn [member]
                (when (and (instance? FieldDeclaration member)
                           (some #(= name (.getNameAsString %)) (.getVariables ^FieldDeclaration member)))
                  (let [v (first (filter #(= name (.getNameAsString %)) (.getVariables ^FieldDeclaration member)))]
                    (when (.isPresent (.getInitializer v))
                      (extract-regex-from-expr (.get (.getInitializer v)) parent-decl)))))
              (.getMembers parent-decl))))

    :else nil))

(defn- extract-parameter-regexes
  ([^MethodDeclaration m ^TypeDeclaration parent-decl]
   (extract-parameter-regexes m parent-decl #{}))
  ([^MethodDeclaration m ^TypeDeclaration parent-decl visited]
   (let [body (when (.isPresent (.getBody m)) (.get (.getBody m)))
         mce-calls (when body (.findAll body MethodCallExpr))
         params (mapv #(.getNameAsString %) (.getParameters m))
         param-set (set params)]
     (reduce
       (fn [acc ^MethodCallExpr mce]
         (let [m-name (.getNameAsString mce)
               args (.getArguments mce)
               has-scope? (.isPresent (.getScope mce))
               scope-node (when has-scope? (.get (.getScope mce)))]
           (cond
             (and has-scope?
                  (or (and (= "matcher" m-name) (= 1 (count args)))
                      (and (contains? #{"validatedMatch" "matches" "match"} m-name) (seq args)))
                  (instance? NameExpr (first args))
                  (contains? param-set (.getNameAsString ^NameExpr (first args))))
             (let [param-name (.getNameAsString ^NameExpr (first args))
                   regex (extract-regex-from-expr scope-node parent-decl)]
               (if regex
                 (assoc acc param-name regex)
                 acc))

             (and (or (not has-scope?) (= "this" (.toString scope-node)))
                  (seq args))
             (let [arity (count args)
                   sig [m-name arity]]
               (if (contains? visited sig)
                 acc
                 (let [helpers (filter (fn [member]
                                         (and (instance? MethodDeclaration member)
                                              (= m-name (.getNameAsString ^MethodDeclaration member))
                                              (= arity (.size (.getParameters ^MethodDeclaration member)))))
                                       (.getMembers parent-decl))]
                   (reduce
                     (fn [acc2 ^MethodDeclaration helper]
                       (let [helper-params (mapv #(.getNameAsString %) (.getParameters helper))
                             helper-regexes (extract-parameter-regexes helper parent-decl (conj visited sig))]
                         (reduce-kv
                           (fn [acc3 idx arg]
                             (if (instance? NameExpr arg)
                               (let [caller-param (.getNameAsString ^NameExpr arg)
                                     helper-param (nth helper-params idx)]
                                 (if (and (contains? param-set caller-param)
                                          (contains? helper-regexes helper-param))
                                   (assoc acc3 caller-param (get helper-regexes helper-param))
                                   acc3))
                               acc3))
                           acc2
                           (vec args))))
                     acc
                     helpers))))

             :else acc)))
       {}
       mce-calls))))

(defn- find-field-initializer
  "Searches decl and its enclosing TypeDeclarations for a field named field-name with an initializer."
  [^String field-name ^TypeDeclaration decl]
  (loop [cur decl]
    (when cur
      (or (some (fn [member]
                  (when (instance? FieldDeclaration member)
                    (some (fn [^VariableDeclarator v]
                            (when (and (= field-name (.getNameAsString v))
                                       (.isPresent (.getInitializer v)))
                              (.get (.getInitializer v))))
                          (.getVariables ^FieldDeclaration member))))
                (.getMembers cur))
          (let [parent (.getParentNode cur)]
            (when (and (.isPresent parent) (instance? TypeDeclaration (.get parent)))
              (recur (.get parent))))))))

(defn- eval-numeric-expr
  "Evaluates a constant numeric AST expression, resolving static/final fields on decl or enclosing classes."
  ([expr ^TypeDeclaration decl]
   (eval-numeric-expr expr decl #{}))
  ([expr ^TypeDeclaration decl visited]
   (try
     (cond
       (instance? EnclosedExpr expr)
       (eval-numeric-expr (.getInner ^EnclosedExpr expr) decl visited)

       (instance? IntegerLiteralExpr expr)
       (.longValue (.asNumber ^IntegerLiteralExpr expr))

       (instance? LongLiteralExpr expr)
       (.longValue (.asNumber ^LongLiteralExpr expr))

       (instance? DoubleLiteralExpr expr)
       (.asDouble ^DoubleLiteralExpr expr)

       (instance? UnaryExpr expr)
       (let [ue ^UnaryExpr expr
             op (.getOperator ue)
             v  (eval-numeric-expr (.getExpression ue) decl visited)]
         (when v
           (cond
             (= op UnaryExpr$Operator/MINUS) (- v)
             (= op UnaryExpr$Operator/PLUS) v
             :else nil)))

       (or (instance? NameExpr expr) (instance? FieldAccessExpr expr))
       (let [fname (if (instance? NameExpr expr)
                     (.getNameAsString ^NameExpr expr)
                     (.getIdentifier (.getName ^FieldAccessExpr expr)))]
         (when-not (contains? visited fname)
           (when-let [init-expr (find-field-initializer fname decl)]
             (eval-numeric-expr init-expr decl (conj visited fname)))))

       :else nil)
     (catch Exception _ nil))))

(defn- extract-param-target
  "Returns {:param name [:unit :millis]} if expr is a parameter or Duration accessor on it."
  [expr param-set]
  (cond
    (and (instance? NameExpr expr)
         (contains? param-set (.getNameAsString ^NameExpr expr)))
    {:param (.getNameAsString ^NameExpr expr)}

    (and (instance? MethodCallExpr expr)
         (empty? (.getArguments ^MethodCallExpr expr))
         (.isPresent (.getScope ^MethodCallExpr expr)))
    (let [mce   ^MethodCallExpr expr
          scope (.get (.getScope mce))
          mname (.getNameAsString mce)]
      (when (and (instance? NameExpr scope)
                 (contains? param-set (.getNameAsString ^NameExpr scope)))
        (case mname
          "toMillis" {:param (.getNameAsString ^NameExpr scope) :unit :millis}
          ("toSeconds" "getSeconds") {:param (.getNameAsString ^NameExpr scope) :unit :seconds}
          nil)))

    :else nil))

(def ^:private flip-comparison-op
  {BinaryExpr$Operator/LESS          BinaryExpr$Operator/GREATER
   BinaryExpr$Operator/LESS_EQUALS   BinaryExpr$Operator/GREATER_EQUALS
   BinaryExpr$Operator/GREATER       BinaryExpr$Operator/LESS
   BinaryExpr$Operator/GREATER_EQUALS BinaryExpr$Operator/LESS_EQUALS})

(def ^:private negate-comparison-op
  {BinaryExpr$Operator/LESS          BinaryExpr$Operator/GREATER_EQUALS
   BinaryExpr$Operator/LESS_EQUALS   BinaryExpr$Operator/GREATER
   BinaryExpr$Operator/GREATER       BinaryExpr$Operator/LESS_EQUALS
   BinaryExpr$Operator/GREATER_EQUALS BinaryExpr$Operator/LESS})

(defn- collect-conjunctive-predicates
  "Extracts normalized {:param :unit :op :val} valid-domain predicates from a guard expression.
   When negate? is true (e.g. `if (cond) throw ...`), applies De Morgan negation."
  [expr negate? param-set ^TypeDeclaration decl]
  (cond
    (instance? EnclosedExpr expr)
    (collect-conjunctive-predicates (.getInner ^EnclosedExpr expr) negate? param-set decl)

    (instance? BinaryExpr expr)
    (let [be ^BinaryExpr expr
          op (.getOperator be)
          l  (.getLeft be)
          r  (.getRight be)]
      (cond
        (or (and negate? (= op BinaryExpr$Operator/OR))
            (and (not negate?) (= op BinaryExpr$Operator/AND)))
        (into (collect-conjunctive-predicates l negate? param-set decl)
              (collect-conjunctive-predicates r negate? param-set decl))

        (contains? flip-comparison-op op)
        (let [l-target (extract-param-target l param-set)
              r-target (extract-param-target r param-set)
              [target raw-op num-val]
              (cond
                l-target (when-let [v (eval-numeric-expr r decl)]
                           [l-target op v])
                r-target (when-let [v (eval-numeric-expr l decl)]
                           [r-target (get flip-comparison-op op) v])
                :else nil)]
          (if target
            (let [final-op (if negate? (get negate-comparison-op raw-op) raw-op)
                  unit     (if (= :seconds (:unit target)) :millis (:unit target))
                  val*     (if (= :seconds (:unit target)) (* 1000 (long num-val)) num-val)]
              [(cond-> {:param (:param target)
                        :op    final-op
                        :val   val*}
                 unit (assoc :unit unit))])
            []))

        :else []))

    :else []))

(defn- then-throws?
  "Returns true if an IfStmt's then-branch unconditionally throws an exception."
  [stmt]
  (cond
    (instance? ThrowStmt stmt) true
    (instance? BlockStmt stmt) (boolean (some #(instance? ThrowStmt %) (.getStatements ^BlockStmt stmt)))
    :else false))

(defn- merge-param-predicates
  "Combines conjunctive predicates for a parameter into {:min :max :min-exclusive? :max-exclusive? :unit}."
  [preds integer-param?]
  (reduce
    (fn [acc {:keys [op val unit]}]
      (let [acc      (if unit (assoc acc :unit unit) acc)
            discrete? (or integer-param? (= :millis unit))]
        (cond
          (or (= op BinaryExpr$Operator/GREATER)
              (= op BinaryExpr$Operator/GREATER_EQUALS))
          (let [excl? (and (not discrete?) (= op BinaryExpr$Operator/GREATER))
                lo    (if (and discrete? (= op BinaryExpr$Operator/GREATER))
                        (inc (long val))
                        (if discrete? (long val) val))]
            (if (or (nil? (:min acc)) (> lo (:min acc)))
              (cond-> (assoc acc :min lo)
                excl? (assoc :min-exclusive? true)
                (not excl?) (dissoc :min-exclusive?))
              acc))

          (or (= op BinaryExpr$Operator/LESS)
              (= op BinaryExpr$Operator/LESS_EQUALS))
          (let [excl? (and (not discrete?) (= op BinaryExpr$Operator/LESS))
                hi    (if (and discrete? (= op BinaryExpr$Operator/LESS))
                        (dec (long val))
                        (if discrete? (long val) val))]
            (if (or (nil? (:max acc)) (< hi (:max acc)))
              (cond-> (assoc acc :max hi)
                excl? (assoc :max-exclusive? true)
                (not excl?) (dissoc :max-exclusive?))
              acc))

          :else acc)))
    {}
    preds))

(defn- extract-parameter-constraints
  "Extracts numeric/Duration range constraints from `if (...) throw ...` and
   `Preconditions.checkArgument(...)` guards in method m."
  [^MethodDeclaration m ^TypeDeclaration parent-decl]
  (when (.isPresent (.getBody m))
    (let [body       (.get (.getBody m))
          params     (.getParameters m)
          param-set  (into #{} (map #(.getNameAsString %)) params)
          param-int? (into {}
                           (map (fn [^Parameter p]
                                  [(.getNameAsString p)
                                   (contains? #{"int" "long" "short" "byte"
                                                "Integer" "Long" "Short" "Byte"}
                                              (.asString (.getType p)))]))
                           params)
          if-preds   (mapcat (fn [^IfStmt if-stmt]
                               (when (and (not (.isPresent (.getElseStmt if-stmt)))
                                          (then-throws? (.getThenStmt if-stmt)))
                                 (collect-conjunctive-predicates (.getCondition if-stmt) true param-set parent-decl)))
                             (.findAll body IfStmt))
          arg-preds  (mapcat (fn [^MethodCallExpr mce]
                               (when (and (= "checkArgument" (.getNameAsString mce))
                                          (seq (.getArguments mce))
                                          (or (not (.isPresent (.getScope mce)))
                                              (contains? #{"Preconditions" "com.google.common.base.Preconditions"}
                                                         (.toString (.get (.getScope mce))))))
                                 (collect-conjunctive-predicates (.get (.getArguments mce) 0) false param-set parent-decl)))
                             (.findAll body MethodCallExpr))
          by-param   (group-by :param (concat if-preds arg-preds))]
      (into {}
            (keep (fn [[pname preds]]
                    (let [merged (merge-param-predicates preds (get param-int? pname))]
                      (when (or (some? (:min merged)) (some? (:max merged)))
                        [pname merged]))))
            by-param))))

(defn- builder-constructor? [^ConstructorDeclaration c]
  (let [params (.getParameters c)]
    (when (and (= 1 (.size params)))
      (let [p (.get params 0)
            t (.getType p)
            t-str (.asString t)]
        (string/ends-with? (string/lower-case t-str) "builder")))))

(defn extract-checked-fields
  "Extracts field names that are validated using Preconditions checks.
   Supports:
   1. Standalone: checkNotNull(field)
   2. Assignment: field = checkNotNull(arg)
   3. Builder getter: field = checkNotNull(builder.getField())
   4. Static method: checkNotNull(param)
   5. Non-empty collection guard: checkArgument(!field.isEmpty())"
  [^BodyDeclaration decl]
  (let [body (cond
               (instance? MethodDeclaration decl) (when (.isPresent (.getBody ^MethodDeclaration decl)) (.get (.getBody ^MethodDeclaration decl)))
               (instance? ConstructorDeclaration decl) (.getBody ^ConstructorDeclaration decl)
               :else nil)
        stmts (when body (.getStatements body))
        preconditions-call? (fn [target-name ^MethodCallExpr mce]
                              (let [n     (.getNameAsString mce)
                                    scope (when (.isPresent (.getScope mce)) (.get (.getScope mce)))]
                                (and (= n target-name)
                                     (or (nil? scope)
                                         (= (.toString scope) "Preconditions")
                                         (= (.toString scope) "com.google.common.base.Preconditions")))))
        check-not-null? (partial preconditions-call? "checkNotNull")
        ;; Captures builder.build() guards like checkArgument(!sourceBlobs.isEmpty())
        check-arg?      (partial preconditions-call? "checkArgument")]
    (when stmts
      (into (sorted-set)
            (comp
              (mapcat (fn [stmt]
                        (cond
                          (instance? ExpressionStmt stmt)
                          (let [expr (.getExpression ^ExpressionStmt stmt)]
                            (cond
                              ;; Direct call: checkNotNull(x) or checkArgument(!x.isEmpty())
                              (and (instance? MethodCallExpr expr)
                                   (or (check-not-null? expr)
                                       (check-arg? expr)))
                              [expr]

                              ;; Assignment: x = checkNotNull(y) or x = Optional.ofNullable(y).orElseThrow(...)
                              (instance? AssignExpr expr)
                              (let [rhs (.getValue ^AssignExpr expr)]
                                (cond
                                  (and (instance? MethodCallExpr rhs)
                                       (check-not-null? rhs))
                                  [rhs]

                                  (and (instance? MethodCallExpr rhs)
                                       (= "orElseThrow" (.getNameAsString ^MethodCallExpr rhs))
                                       (.isPresent (.getScope ^MethodCallExpr rhs))
                                       (instance? MethodCallExpr (.get (.getScope ^MethodCallExpr rhs))))
                                  (let [of-call ^MethodCallExpr (.get (.getScope ^MethodCallExpr rhs))]
                                    (if (and (= "ofNullable" (.getNameAsString of-call))
                                             (= 1 (.size (.getArguments of-call)))
                                             (.isPresent (.getScope of-call))
                                             (contains? #{"Optional" "java.util.Optional"}
                                                        (.toString (.get (.getScope of-call)))))
                                      [(.get (.getArguments of-call) 0)]
                                      []))

                                  :else []))
                              :else []))
                          :else [])))
              (mapcat (fn [check-call]
                        (if (instance? NameExpr check-call)
                          [(keyword (u/property-name (.getNameAsString ^NameExpr check-call)))]
                          (let [^MethodCallExpr check-call check-call
                                args (.getArguments check-call)]
                          (when (seq args)
                            (let [arg (.get args 0)]
                              (cond
                                ;; checkArgument(!field.isEmpty()) / checkArgument(!this.field.isEmpty()) -> :field
                                (and (check-arg? check-call)
                                     (instance? UnaryExpr arg)
                                     (= UnaryExpr$Operator/LOGICAL_COMPLEMENT (.getOperator ^UnaryExpr arg)))
                                (let [inner (.getExpression ^UnaryExpr arg)]
                                  (if (and (instance? MethodCallExpr inner)
                                           (= "isEmpty" (.getNameAsString ^MethodCallExpr inner))
                                           (.isEmpty (.getArguments ^MethodCallExpr inner))
                                           (.isPresent (.getScope ^MethodCallExpr inner)))
                                    (let [target (.get (.getScope ^MethodCallExpr inner))]
                                      (cond
                                        (instance? NameExpr target)
                                        [(keyword (u/property-name (.getNameAsString ^NameExpr target)))]

                                        (instance? FieldAccessExpr target)
                                        [(keyword (u/property-name (.getIdentifier (.getName ^FieldAccessExpr target))))]

                                        :else []))
                                    []))

                                (check-arg? check-call)
                                []

                                ;; checkNotNull(project) -> :project
                                (instance? NameExpr arg)
                                [(keyword (u/property-name (.getNameAsString ^NameExpr arg)))]

                                ;; checkNotNull(builder.getProject()) -> :project
                                (instance? MethodCallExpr arg)
                                (let [inner-call ^MethodCallExpr arg
                                      n (.getNameAsString inner-call)]
                                  (if (or (string/starts-with? n "get")
                                          (string/starts-with? n "is"))
                                    [(u/property-key n)]
                                    [(keyword (u/property-name n))]))

                                ;; checkNotNull(this.project) -> :project
                                (instance? FieldAccessExpr arg)
                                [(keyword (u/property-name (.getIdentifier (.getName ^FieldAccessExpr arg))))]

                                :else [])))))))
              (remove nil?))
            stmts))))

(defn method->edn
  [solver type-params ^TypeDeclaration parent-decl ^MethodDeclaration m]
  (let [method-type-params (set (map #(.getNameAsString %) (.getTypeParameters m)))
        all-type-params (into (set type-params) method-type-params)
        annotations (extract-annotations m)
        nullable? (annotated-nullable? annotations)
        non-null? (annotated-non-null? annotations)
        beta? (annotated-beta? annotations)
        factory-variant (extract-factory-variant m parent-decl)
        parameter-mappings (extract-parameter-mappings m)
        parameter-regexes (extract-parameter-regexes m parent-decl)
        parameter-constraints (extract-parameter-constraints m parent-decl)
        checked (extract-checked-fields m)
        annotations' (remove (fn [{:keys [name] :as annotation}]
                               (or (known-annotations annotation)
                                   (string/starts-with?  name "Json")
                                   (= "ObsoleteApi" name)
                                   (= "BetaApi" name)
                                   (= "TransportCompatibility" name)))
                             annotations)
        doc (extract-javadoc m)
        field-name (if (.isStatic m)
                     (when (= 1 (.size (.getParameters m)))
                       (extract-factory-field m parent-decl))
                     (if (empty? (.getParameters m))
                       (extract-returned-field m parent-decl)
                       (when (= 1 (.size (.getParameters m)))
                         (extract-assigned-field m parent-decl))))
        base {:name (.getNameAsString m)
              ; :modifiers (extract-modifiers m)
              :returnType (parse-type-ast (.getType m) solver all-type-params)
              :parameters (mapv (fn [p]
                                  (let [p-edn (parameter->edn solver all-type-params p)
                                        pname (:name p-edn)
                                        re    (get parameter-regexes pname)
                                        c     (get parameter-constraints pname)]
                                    (cond-> p-edn
                                      re (assoc :regex re)
                                      c  (assoc :constraints c))))
                                (.getParameters m))
              :static? (.isStatic m)
              :private? (not (.isPublic m))
              :abstract? (.isAbstract m)}
        throws (mapv #(parse-type-ast % solver all-type-params) (.getThrownExceptions m))]
    (when (not-empty annotations')
      (println "WARN novel annotations for "(.getNameAsString m) ":" annotations'))
    (cond-> base
            doc (assoc :doc doc)
            (:variant factory-variant) (assoc :variant (:variant factory-variant))
            (:variant-type factory-variant) (assoc :variant-type (:variant-type factory-variant))
            field-name (assoc :field-name field-name)
            (seq checked) (assoc :checked-fields checked)
            parameter-mappings (assoc :parameter-mappings parameter-mappings)
            (not-empty annotations') (assoc :annotations annotations')
            (seq throws) (assoc :throws throws)
            nullable? (assoc :nullable? nullable?)
            non-null? (assoc :non-null? non-null?)
            beta? (assoc :beta? beta?))))

(def protobuf-types
  '#{com.google.protobuf.Descriptors.FieldDescriptor})

(defn extract-methods
  "Extracts method details (name, modifiers, return type, parameters, doc, annotations) from a type declaration."
  [^TypeDeclaration type-decl solver options type-params]
  (let [methods (.getMethods type-decl)]
    (->> methods
         (filter #(visible? % options))
         (remove (fn [^MethodDeclaration m]
                   (or
                     (.isProtected m)
                     (.isPrivate m)
                     (let [methodName  (.getNameAsString m)
                           annotations (extract-annotations m)]
                       (or (annotated-deprecated? annotations)
                           (annotated-obsolete? annotations)
                           (#{"toString" "equals" "hashCode" "toBuilder"
                              "toPb" "fromPb" "clone" "setField"
                              "mergeFrom" "buildPartial"
                              "getClass" "wait" "notify" "notifyAll"
                              "mergeReadMask" "getReadMask" "setReadMask" "hasReadMask"
                              "mergeUpdateMask"
                              "getDescriptorForType" "getDescriptor" "setRepeatedField" "getDefaultInstanceForType"
                              "addRepeatedField" "mergeUnknownFields" "setUnknownFields"
                              "getParserForType" "parser" "parseDelimitedFrom" "writeTo"
                              "isInitialized"} methodName)
                           (string/starts-with? methodName "clear")
                           (string/starts-with? methodName "remove")
                           (string/starts-with? methodName "merge")
                           (string/ends-with? methodName "Callable")
                           ;; Keep add* out of :methods so protobuf/setter builders stay canonical;
                           ;; builder-only add* methods (e.g. ComposeRequest.Builder.addSource) are
                           ;; extracted separately via extract-builder-adders.
                           (and (string/starts-with? methodName "add")
                                (not (string/starts-with? methodName "addAll"))
                                (not (string/ends-with? (.getNameAsString type-decl) "Client")))
                           (string/includes? methodName "$")
                           (and (not (.isStatic m))
                                (string/includes? methodName "Builder")))))))
         (mapv (partial method->edn solver type-params type-decl))
         (remove (fn [{parameters :parameters :as m}]
                   (or
                     (some #(or (protobuf-types %)
                                (= % "builderForValue")
                                (string/includes? % "Callable")
                                (string/includes? % "ReadMask"))
                           (map :name parameters))
                     (and (or (string/starts-with? (:name m) "add")
                              (string/starts-with? (:name m) "set")
                              (string/starts-with? (:name m) "get"))
                          (= "index" (get-in parameters [0 :name])))
                     (protobuf-types (:returnType m))))))))

(defn extract-builder-adders
  "Extracts fluent builder add*(...) methods for :nested/builder classes and
   annotates each with the mutated builder field name (:field-name).
   Kept separate from :methods so standard protobuf/setter classes are unaffected."
  [^TypeDeclaration type-decl solver options type-params]
  (let [builder-name   (.getNameAsString type-decl)
        declared-fields (into #{}
                              (mapcat (fn [^FieldDeclaration f]
                                        (map #(.getNameAsString ^VariableDeclarator %)
                                             (.getVariables f))))
                              (.getFields type-decl))
        adder-field    (fn [^MethodDeclaration m]
                         (when (.isPresent (.getBody m))
                           (some (fn [^MethodCallExpr mce]
                                   (when (and (= "add" (.getNameAsString mce))
                                              (.isPresent (.getScope mce)))
                                     (let [s (.get (.getScope mce))
                                           fname (cond
                                                   (instance? NameExpr s)
                                                   (.getNameAsString ^NameExpr s)

                                                   (instance? FieldAccessExpr s)
                                                   (.getIdentifier (.getName ^FieldAccessExpr s)))]
                                       (when (contains? declared-fields fname)
                                         fname))))
                                 (.findAll (.get (.getBody m)) MethodCallExpr))))]
    (->> (.getMethods type-decl)
         (filter #(visible? % options))
         (keep (fn [^MethodDeclaration m]
                 (let [methodName  (.getNameAsString m)
                       annotations (extract-annotations m)
                       params      (.getParameters m)
                       ret-str     (.asString (.getType m))]
                   (when (and (.isPublic m)
                              (not (.isStatic m))
                              (not (annotated-deprecated? annotations))
                              (not (annotated-obsolete? annotations))
                              (string/starts-with? methodName "add")
                              (not (string/starts-with? methodName "addAll"))
                              (not= "addRepeatedField" methodName)
                              (not (some #(.isVarArgs ^Parameter %) params))
                              (or (= ret-str builder-name)
                                  (string/ends-with? ret-str (str "." builder-name))))
                     (when-let [fname (adder-field m)]
                       (let [m-edn (method->edn solver type-params type-decl m)]
                         (when-not (or (= "index" (get-in m-edn [:parameters 0 :name]))
                                       (protobuf-types (:returnType m-edn)))
                           (assoc m-edn :field-name fname))))))))
         vec)))

(defn extract-fields
  "Extracts field details (name, type, modifiers, doc, annotations) from a type declaration."
  [^TypeDeclaration type-decl solver options type-params]
  (let [fields (.getFields type-decl)]
    (->> fields
         (mapcat (fn [^FieldDeclaration f]
                   (let [vars (.getVariables f)]
                     (if (empty? vars)
                       []
                       (let [modifiers   (into #{} (remove #{"private" "static" "final"}) (extract-modifiers f))
                             annotations (extract-annotations f)
                             common (cond-> {:doc (extract-javadoc f)
                                             :static? (.isStatic f)
                                             :private? (not (.isPublic f))
                                             :final? (.isFinal f)}
                                      (seq annotations) (assoc :annotations  annotations)
                                      (seq modifiers) (assoc :modifiers modifiers))]
                         (into []
                               (comp
                                 (map (fn [^VariableDeclarator v]
                                        (let [base (merge common
                                                          {:name (.getNameAsString v)
                                                           :type (parse-type-ast (.getType v) solver type-params)})]
                                          (if (and (.isPresent (.getInitializer v))
                                                   (.isStringLiteralExpr (.get (.getInitializer v))))
                                            (assoc base :value (.getValue (.asStringLiteralExpr (.get (.getInitializer v)))))
                                            base))))
                                 (remove #(contains? #{"serialVersionUID" "TO_PB_FUNCTION" "FROM_PB_FUNCTION"
                                                       "INSTANCE"}
                                                     (:name %))))
                               vars))))))
         vec)))

(defn type-contains-hidden? [type-ast hidden-fqcns]
  (cond
    (symbol? type-ast) (contains? hidden-fqcns (str type-ast))
    (vector? type-ast) (some #(type-contains-hidden? % hidden-fqcns) type-ast)
    :else false))

(defn extract-constructors
  "Extracts constructor details (name, modifiers, parameters, doc, annotations) from a class declaration."
  [^ClassOrInterfaceDeclaration type-decl solver options type-params hidden-types]
  (let [constructors (.getConstructors type-decl)]
    (->> constructors
         (filter (fn [c]
                   (let [v (visible? c options)
                         b (builder-constructor? c)
                         ;; If it's a builder-constructor, we might want to see it even if @Deprecated or private
                         v-extra (when (and (not v) b) (visible? c options true true))]
                     (or v v-extra))))
         ;; Note: This only filters constructors using hidden *nested* types.
         ;; Constructors using package-private types from *peer* classes (same package)
         ;; are not currently detected because we don't have visibility into peer classes here.
         (remove (fn [^ConstructorDeclaration c]
                   (let [ctor-type-params (set (map #(.getNameAsString %) (.getTypeParameters c)))
                         all-type-params (into (set type-params) ctor-type-params)]
                     (some (fn [p]
                             (let [t (parse-type-ast (.getType p) solver all-type-params)]
                               (type-contains-hidden? t hidden-types)))
                           (.getParameters c)))))
         (mapv (fn [^ConstructorDeclaration c]
                 (let [ctor-type-params (set (map #(.getNameAsString %) (.getTypeParameters c)))
                       all-type-params (into (set type-params) ctor-type-params)
                       annotations (extract-annotations c)
                       doc         (extract-javadoc c)
                       checked     (extract-checked-fields c)]
                   (cond->
                     {:name        (.getNameAsString c)
                      :modifiers   (extract-modifiers c)
                      :parameters  (mapv (fn [^Parameter p]
                                           (let [annotations (extract-annotations p)]
                                             (cond->
                                               {:name (.getNameAsString p)
                                                :type (parse-type-ast (.getType p) solver all-type-params)}
                                               (seq annotations) (assoc :annotations annotations))))
                                         (.getParameters c))}
                     doc (assoc :doc doc)
                     (seq checked) (assoc :checked-fields checked)
                     (seq (.getThrownExceptions c)) (assoc :throws (mapv #(parse-type-ast % solver all-type-params) (.getThrownExceptions c)))
                     (seq annotations) (assoc :annotations annotations)))))
         (remove
           (fn [{:keys [parameters checked-fields] :as ctor}]
             (and (= 1 (count parameters))
                  (= "builder" (get-in parameters [0 :name]))
                  (empty? checked-fields)))))))

(defn extract-enum-constants
  "Extracts enum constants (name, doc, arguments, annotations) from an enum declaration."
  [^EnumDeclaration type-decl]
  (into []
        (comp
          (remove
            (fn [^EnumConstantDeclaration c]
              (let [annotations (extract-annotations c)]
                (annotated-deprecated? annotations))))
          (map (fn [^EnumConstantDeclaration c]
                 (let [annotations (extract-annotations c)
                       args (.getArguments c)
                       value (when (and (= 1 (.size args))
                                        (.isStringLiteralExpr (.get args 0)))
                               (.getValue (.asStringLiteralExpr (.get args 0))))
                       #_ #_ arguments   (mapv #(.toString %) (.getArguments c))]
                   (cond-> {:name  (.getNameAsString c)
                            :doc (extract-javadoc c)}
                     value (assoc :value value)
                     (seq annotations) (assoc :annotations annotations))))))
        (.getEntries type-decl)))

(defn json-type-info-interface?
  "Detects if a type declaration is a Jackson @JsonTypeInfo polymorphic interface."
  [^TypeDeclaration type-decl]
  (and (instance? ClassOrInterfaceDeclaration type-decl)
       (.isInterface ^ClassOrInterfaceDeclaration type-decl)
       (some #(= "JsonTypeInfo" (:name %)) (extract-annotations type-decl))
       (boolean
         (some (fn [^MethodDeclaration m]
                 (and (.isEmpty (.getParameters m))
                      (= "String" (.asString (.getType m)))))
               (.getMethods ^ClassOrInterfaceDeclaration type-decl)))))

(defn functional-interface?
  "Detects if a type declaration represents a functional interface (single abstract method)."
  [^TypeDeclaration type-decl]
  (and (instance? ClassOrInterfaceDeclaration type-decl)
       (.isInterface type-decl)
       (not (json-type-info-interface? type-decl))
       (= 1 (count (filter (fn [^MethodDeclaration m]
                             (and (.isAbstract m)
                                  (not (contains? #{"toString" "equals" "hashCode"} (.getNameAsString m)))))
                           (.getMethods type-decl))))))

(defn stub?
  "Detects if a class is a stub (name ends with Stub)."
  [^TypeDeclaration type-decl]
  (string/ends-with? (.getNameAsString type-decl) "Stub"))

(defn lifecycle-client?
  "Heuristic to determine if a class is a service client (e.g., has shutdown methods, extends Service)."
  [^TypeDeclaration type-decl]
  (let [methods (if (instance? ClassOrInterfaceDeclaration type-decl)
                  (.getMethods type-decl)
                  [])
        name (.getNameAsString type-decl)
        is-auxiliary? (or (string/ends-with? name "Options")
                          (string/ends-with? name "Exception")
                          (string/ends-with? name "Factory")
                          (string/ends-with? name "Provider")
                          (string/ends-with? name "Settings"))
        has-lifecycle-methods? (some #(let [n (.getNameAsString %)]
                                        (or (= n "close")
                                            (= n "shutdown")
                                            (= n "shutdownNow")
                                            (= n "startAsync")
                                            (= n "stopAsync")))
                                     methods)
        extends-service? (and (instance? ClassOrInterfaceDeclaration type-decl)
                              (some #(let [n (.asString %)]
                                       (or (string/starts-with? n "ApiService")
                                           (string/starts-with? n "Service")
                                           (string/includes? n "AutoCloseable")
                                           (string/includes? n "Closeable")))
                                    (concat (.getImplementedTypes type-decl)
                                            (.getExtendedTypes type-decl))))]
    (and (not is-auxiliary?)
         (or has-lifecycle-methods? extends-service?))))

(defn extract-discriminator
  "Scans for a discriminator setting.
   Strategy 1: Check 'newBuilder' for .setType(Type.X)
   Strategy 2: Check constructors for super(Type.X)
   Strategy 3: Check nested 'Builder' class constructors for super(Type.X)"
  [^TypeDeclaration type-decl]
  (let [methods (if (instance? ClassOrInterfaceDeclaration type-decl) (.getMethods type-decl) [])
        constructors (if (instance? ClassOrInterfaceDeclaration type-decl) (.getConstructors type-decl) [])
        valid-discriminator? (fn [s]
                               (and (string? s)
                                    (not (string/blank? s))
                                    ;; Heuristic: Discriminators are usually enum constants (UPPER_CASE)
                                    (re-matches #"^[A-Z0-9_]+$" s)))

        ;; Strategy 1: newBuilder().setType(...) or builder().setType(...)
        from-builder-method
        (some (fn [m]
                (let [n (.getNameAsString m)]
                  (when (and (or (= n "newBuilder") (= n "builder"))
                             (.isStatic m)
                             (empty? (.getParameters m)))
                    (let [calls (.findAll m MethodCallExpr)]
                      (some (fn [^MethodCallExpr call]
                              (when (= (.getNameAsString call) "setType")
                                (let [args (.getArguments call)]
                                  (when (= 1 (.size args))
                                    (let [arg (.get args 0)]
                                      (when (instance? FieldAccessExpr arg)
                                        (let [res (.getIdentifier (.getName ^FieldAccessExpr arg))]
                                          (when (valid-discriminator? res) res))))))))
                            calls)))))
              methods)

        check-constructor
        (fn [ctors]
          (some (fn [^ConstructorDeclaration c]
                  (let [body (.getBody c)
                        stmts (.getStatements body)]
                    (if (and (not (.isEmpty stmts))
                             (instance? ExplicitConstructorInvocationStmt (.get stmts 0)))
                      (let [super-call ^ExplicitConstructorInvocationStmt (.get stmts 0)]
                        (if (not (.isThis super-call)) ;; it is super(...)
                          (let [args (.getArguments super-call)]
                            (some (fn [arg]
                                    (let [res (cond
                                                (instance? FieldAccessExpr arg)
                                                (.getIdentifier (.getName ^FieldAccessExpr arg))

                                                (instance? NameExpr arg)
                                                (let [n (.getNameAsString ^NameExpr arg)]
                                                  (last (string/split n #"\.")))

                                                :else nil)]
                                      (when (valid-discriminator? res) res)))
                                  args))
                          nil))
                      nil)))
                ctors))

        ;; Strategy 2: Constructor super(...) call
        from-constructor (check-constructor constructors)

        ;; Strategy 3: Nested Builder constructor super(...) call
        from-nested-builder
        (when (instance? ClassOrInterfaceDeclaration type-decl)
          (let [members (.getMembers type-decl)
                builder (some (fn [m]
                                (when (and (instance? ClassOrInterfaceDeclaration m)
                                           (= (.getNameAsString m) "Builder"))
                                  m))
                              members)]
            (when builder
              (check-constructor (.getConstructors builder)))))]
    (or from-builder-method from-constructor from-nested-builder)))

(defn extract-singleton-discriminator
  "Extracts [discriminator discriminator-key] from Speakeasy Builder._SINGLETON_VALUE_Type / EventType."
  [^TypeDeclaration type-decl]
  (when (and (instance? ClassOrInterfaceDeclaration type-decl)
             (seq (.getImplementedTypes ^ClassOrInterfaceDeclaration type-decl)))
    (let [string-method-keys (into #{}
                                   (keep (fn [^MethodDeclaration m]
                                           (when (and (not (.isStatic m))
                                                      (.isEmpty (.getParameters m))
                                                      (= "String" (.asString (.getType m))))
                                             (u/property-key (.getNameAsString m)))))
                                   (.getMethods ^ClassOrInterfaceDeclaration type-decl))
          builder (some (fn [m]
                          (when (and (instance? ClassOrInterfaceDeclaration m)
                                     (= "Builder" (.getNameAsString ^ClassOrInterfaceDeclaration m)))
                            m))
                        (.getMembers ^ClassOrInterfaceDeclaration type-decl))]
      (when builder
        (some (fn [^FieldDeclaration f]
                (some (fn [^VariableDeclarator v]
                        (let [vname (.getNameAsString v)]
                          (when (string/starts-with? vname "_SINGLETON_VALUE_")
                            (let [k (u/property-key (subs vname (count "_SINGLETON_VALUE_")))]
                              (when (and (contains? #{:type :eventType} k)
                                         (contains? string-method-keys k)
                                         (.isPresent (.getInitializer v))
                                         (instance? ObjectCreationExpr (.get (.getInitializer v))))
                                (let [^ObjectCreationExpr oce (.get (.getInitializer v))
                                      args (.getArguments oce)]
                                  (when (and (= "LazySingletonValue" (.getNameAsString (.getType oce)))
                                             (>= (.size args) 2)
                                             (instance? StringLiteralExpr (.get args 1)))
                                    (let [raw (.getValue (.asStringLiteralExpr (.get args 1)))
                                          unquoted (cond
                                                     (and (string/starts-with? raw "\\\"")
                                                          (string/ends-with? raw "\\\"")
                                                          (>= (count raw) 4))
                                                     (subs raw 2 (- (count raw) 2))

                                                     (and (string/starts-with? raw "\"")
                                                          (string/ends-with? raw "\"")
                                                          (>= (count raw) 2))
                                                     (subs raw 1 (dec (count raw)))

                                                     :else raw)]
                                      [unquoted (when (not= k :type) k)]))))))))
                      (.getVariables f)))
              (.getFields ^ClassOrInterfaceDeclaration builder))))))

(defn public-constructors?
  "Checks if a class has any public constructors."
  [^TypeDeclaration type-decl]
  (if (instance? ClassOrInterfaceDeclaration type-decl)
    (not-empty (filter (fn [^ConstructorDeclaration c]
                         (.isPublic c))
                       (.getConstructors type-decl)))
    false))

(defn has-static-factories? [type-decl]
  (let [self-name (.getNameAsString type-decl)
        ;; Also recognize public static factories returning direct nested subclasses of self-name
        ;; (e.g. FlushPolicy.maxFlushSize() -> MaxFlushSizeFlushPolicy) so sealed abstract factory
        ;; families categorize as :static-factory rather than falling back to :read-only.
        nested-subclasses (if (instance? ClassOrInterfaceDeclaration type-decl)
                            (into #{}
                                  (keep (fn [member]
                                          (when (and (instance? ClassOrInterfaceDeclaration member)
                                                     (some (fn [^ClassOrInterfaceType ext]
                                                             (= self-name (.getNameAsString ext)))
                                                           (.getExtendedTypes ^ClassOrInterfaceDeclaration member)))
                                            (.getNameAsString ^ClassOrInterfaceDeclaration member))))
                                  (.getMembers type-decl))
                            #{})
        valid-target? (fn [rt-name]
                        (or (= rt-name self-name)
                            (string/ends-with? rt-name (str "." self-name))
                            (some (fn [sub]
                                    (or (= rt-name sub)
                                        (string/ends-with? rt-name (str "." sub))))
                                  nested-subclasses)))]
    (some (fn [^MethodDeclaration m]
            (and (.isStatic m)
                 (.isPublic m)
                 (valid-target? (.asString (.getType m)))))
          (.getMethods type-decl))))

(defn has-nested-builder? [type-decl]
  (some (fn [member]
          (and (instance? TypeDeclaration member)
               (string/ends-with? (.getNameAsString member) "Builder")))
        (.getMembers type-decl)))

(defn union-type?
  "Detects if a class is a union type (has a getType() method)."
  [^TypeDeclaration type-decl]
  (and (instance? ClassOrInterfaceDeclaration type-decl)
       (let [methods (.getMethods type-decl)]
         (some (fn [^MethodDeclaration m]
                 (and (= (.getNameAsString m) "getType")
                      (= 0 (.size (.getParameters m)))
                      (let [ret (.getType m)]
                        (and (instance? ClassOrInterfaceType ret)
                             (or (= (.getNameAsString ret) "Type")
                                 (= (.getNameAsString ret) "String")
                                 (string/ends-with? (.getNameAsString ret) ".Type"))))))
               methods))))

(defn abstract-union?
  [^TypeDeclaration type-decl]
  (and (union-type? type-decl)
       (.isAbstract type-decl)
       (not (has-static-factories? type-decl))))

(defn concrete-union?
  [^TypeDeclaration type-decl]
  (and (union-type? type-decl)
       (not (.isAbstract type-decl))))

(defn collection-wrapper?
  "Detects if a class is a collection wrapper (constructed via static 'of' taking Iterable/Array/Varargs)."
  [^TypeDeclaration type-decl]
  (and (instance? ClassOrInterfaceDeclaration type-decl)
       (not (.isInterface type-decl))
       (not (public-constructors? type-decl))
       (some (fn [t]
               (let [n (.getNameAsString t)]
                 (or (string/includes? n "List")
                     (string/includes? n "Iterable")
                     (string/includes? n "Collection")
                     (string/includes? n "Set"))))
             (concat (.getImplementedTypes ^ClassOrInterfaceDeclaration type-decl)
                     (.getExtendedTypes ^ClassOrInterfaceDeclaration type-decl)))
       (let [methods (.getMethods type-decl)
             of-methods (filter #(and (.isStatic %)
                                      (.isPublic %)
                                      (= "of" (.getNameAsString %)))
                                methods)]
         (and (seq of-methods)
              (every? (fn [^MethodDeclaration m]
                        (let [params (.getParameters m)]
                          (and (= 1 (.size params))
                               (let [p (.get params 0)
                                     t (.getType p)]
                                 (or (.isArrayType t)
                                     (.isVarArgs p)
                                     (and (.isClassOrInterfaceType t)
                                          (let [n (.getNameAsString t)]
                                            (or (= n "Iterable")
                                                (= n "List")
                                                (string/ends-with? n ".Iterable")
                                                (string/ends-with? n ".List")))))))))
                      of-methods)))))

(defn union-tagged?
  "Detects a tagged union type:
   - Must be a union type (has getType() discriminator).
   - Not a builder owner, has static factories.
   - No public constructors.
   - Exactly two instance fields (discriminator + payload)."
  [^TypeDeclaration type-decl]
  (and (union-type? type-decl)
       (not (has-nested-builder? type-decl))
       (has-static-factories? type-decl)
       (not (public-constructors? type-decl))
       (let [fields (.getFields type-decl)
             vars (->> fields
                       (remove #(.isStatic %))
                       (mapcat #(.getVariables %)))]
         (= 2 (count vars)))))

(defn client-options?
  "Detects if a class acts as a client option factory (name ends with Option/Options, or extends Option, has static factories returning itself)."
  [^TypeDeclaration type-decl]
  (and (instance? ClassOrInterfaceDeclaration type-decl)
       (not (.isInterface type-decl))
       (not (.isAbstract type-decl))
       (not (public-constructors? type-decl))
       (let [name (.getNameAsString type-decl)
             types (concat (.getExtendedTypes type-decl)
                           (.getImplementedTypes type-decl))]
         (or (clojure.string/ends-with? name "Option")
             (clojure.string/ends-with? name "Options")
             (some #(clojure.string/includes? (.getNameAsString %) "Option") types)))
       (some (fn [^MethodDeclaration m]
               (and (.isStatic m)
                    (let [rt (.getType m)
                          rt-name (cond
                                    (instance? com.github.javaparser.ast.type.ArrayType rt)
                                    (.getNameAsString (.getComponentType ^com.github.javaparser.ast.type.ArrayType rt))
                                    (instance? com.github.javaparser.ast.type.ClassOrInterfaceType rt)
                                    (.getNameAsString ^com.github.javaparser.ast.type.ClassOrInterfaceType rt)
                                    :else "")]
                      (= rt-name (.getNameAsString type-decl)))))
             (.getMethods type-decl))))

(defn- ambiguous-static-factory-signatures?
  [^TypeDeclaration type-decl]
  (let [self-name (.getNameAsString type-decl)
        sigs (keep (fn [^MethodDeclaration m]
                     (when (and (.isPublic m)
                                (.isStatic m)
                                (= self-name (.asString (.getType m))))
                       (mapv #(-> ^com.github.javaparser.ast.body.Parameter % .getType .asString)
                             (.getParameters m))))
                   (.getMethods type-decl))]
    (not= (count sigs) (count (distinct sigs)))))

(defn static-factory?
  "Detects if a class is a static factory (no public constructors, has static factories returning self)."
  [^TypeDeclaration type-decl]
  (and (instance? ClassOrInterfaceDeclaration type-decl)
       (not (union-type? type-decl))
       (not (.isInterface type-decl))
       (not (has-nested-builder? type-decl))
       (not (collection-wrapper? type-decl))
       (not (client-options? type-decl))
       ;; No public constructors
       (empty? (filter (fn [^ConstructorDeclaration c]
                         (.isPublic c))
                       (.getConstructors type-decl)))
       (has-static-factories? type-decl)))

(defn resource-identifier?
  "Detects if a class is a resource identifier.
   1. Handwritten: Static factory ending in 'Id' (e.g. TableId).
   2. GAPIC: Implements ResourceName (e.g. TopicName)."
  [^TypeDeclaration type-decl]
  (or (and (static-factory? type-decl)
           (string/ends-with? (.getNameAsString type-decl) "Id"))
      (and (instance? ClassOrInterfaceDeclaration type-decl)
           (not (.isInterface type-decl))
           (some (fn [t]
                   (let [n (.getNameAsString t)]
                     (or (= n "ResourceName")
                         (= n "com.google.api.resourcenames.ResourceName"))))
                 (.getImplementedTypes type-decl)))))

(defn factory?
  "Detects if a class is a factory/namespace (no public constructors, specific naming patterns)."
  [^TypeDeclaration type-decl]
  (let [name (.getNameAsString type-decl)]
    (and (instance? ClassOrInterfaceDeclaration type-decl)
         (not (.isInterface type-decl))
         (not (public-constructors? type-decl))
         (or (string/ends-with? name "Configs")
             (string/ends-with? name "Roles")
             (string/ends-with? name "Factory")
             (string/ends-with? name "Factories")))))

(defn resource-extended?
  "Detects if a class extends a '...Info' class, indicating it is a resource with behavior."
  [^TypeDeclaration type-decl]
  (if (instance? ClassOrInterfaceDeclaration type-decl)
    (let [extended (.getExtendedTypes type-decl)]
      (some (fn [^ClassOrInterfaceType t]
              (string/ends-with? (.getNameAsString t) "Info"))
            extended))
    false))

(defn string-enum?
  "Detects if a class extends StringEnumValue or is a Known-enum String wrapper."
  [^TypeDeclaration type-decl]
  (if (instance? ClassOrInterfaceDeclaration type-decl)
    (let [extended (.getExtendedTypes type-decl)]
      (or (some (fn [^ClassOrInterfaceType t]
                  (= (.getNameAsString t) "StringEnumValue"))
                extended)
          (and (some #(and (instance? EnumDeclaration %)
                           (= (.getNameAsString ^EnumDeclaration %) "Known"))
                     (.getMembers type-decl))
               (some #(and (= 1 (count (.getParameters ^ConstructorDeclaration %)))
                           (= "String" (.asString (.getType (.getParameter ^ConstructorDeclaration % 0)))))
                     (.getConstructors ^ClassOrInterfaceDeclaration type-decl))
               (some #(and (= "knownEnum" (.getNameAsString ^MethodDeclaration %))
                           (empty? (.getParameters ^MethodDeclaration %)))
                     (.getMethods ^ClassOrInterfaceDeclaration type-decl)))
          (let [self-name (.getNameAsString type-decl)
                enum-name (str self-name "Enum")]
            (and (some #(and (instance? EnumDeclaration %)
                             (= (.getNameAsString ^EnumDeclaration %) enum-name))
                       (.getMembers type-decl))
                 (some #(and (.isPublic ^MethodDeclaration %)
                             (.isStatic ^MethodDeclaration %)
                             (= "of" (.getNameAsString ^MethodDeclaration %))
                             (= 1 (count (.getParameters ^MethodDeclaration %)))
                             (= "String" (.asString (.getType (.getParameter ^MethodDeclaration % 0))))
                             (let [rt (.asString (.getType ^MethodDeclaration %))]
                               (or (= rt self-name)
                                   (string/ends-with? rt (str "." self-name)))))
                       (.getMethods ^ClassOrInterfaceDeclaration type-decl))
                 (some #(and (.isPublic ^MethodDeclaration %)
                             (not (.isStatic ^MethodDeclaration %))
                             (= "value" (.getNameAsString ^MethodDeclaration %))
                             (empty? (.getParameters ^MethodDeclaration %))
                             (= "String" (.asString (.getType ^MethodDeclaration %))))
                       (.getMethods ^ClassOrInterfaceDeclaration type-decl))))))
    false))

(defn union-protobuf-oneof?
  "Detects a Protobuf oneof union type (has a [Something]Case enum and get[Something]Case() method)."
  [^TypeDeclaration type-decl]
  (and (instance? ClassOrInterfaceDeclaration type-decl)
       (let [members (.getMembers type-decl)
             enums (filter #(instance? EnumDeclaration %) members)
             methods (.getMethods type-decl)]
         (some (fn [^EnumDeclaration e]
                 (let [enum-name (.getNameAsString e)]
                   (and (string/ends-with? enum-name "Case")
                        (some (fn [^MethodDeclaration m]
                                (let [method-name (.getNameAsString m)]
                                  (and (= method-name (str "get" enum-name))
                                       (= 0 (.size (.getParameters m))))))
                              methods))))
               enums))))

(defn protobuf-message?
  "Detects if a class is a generated Protobuf message."
  [^TypeDeclaration type-decl]
  (and (not (union-protobuf-oneof? type-decl))
       (if (instance? ClassOrInterfaceDeclaration type-decl)
         (let [extended (.getExtendedTypes type-decl)
               implements (.getImplementedTypes type-decl)]
           (or (some (fn [^ClassOrInterfaceType t]
                       (or (= (.getNameAsString t) "GeneratedMessageV3")
                           (= (.getNameAsString t) "GeneratedMessage")
                           (= (.getNameAsString t) "MessageOrBuilder")
                           (= (.getNameAsString t) "GeneratedMessage.Builder")
                           (= (.getNameAsString t) "GeneratedMessageV3.Builder")))
                     extended)
               (some (fn [^ClassOrInterfaceType t]
                       (or (= (.getNameAsString t) "MessageOrBuilder")
                           (= (.getNameAsString t) "Message.Builder")))
                     implements)))
         false)))

(defn has-accessors? [^TypeDeclaration type-decl]
  (or (some (fn [^FieldDeclaration f] (and (.isPublic f) (not (.isStatic f)))) (.getFields type-decl))
      (some (fn [^MethodDeclaration m]
              (and (.isPublic m)
                   (not (.isStatic m))
                   (empty? (.getParameters m))
                   (let [n (.getNameAsString m)]
                     (or (string/starts-with? n "get")
                         (string/starts-with? n "is")
                         (string/starts-with? n "has")))))
            (.getMethods type-decl))))

(defn exception?
  "Detects if a class is an exception (extends Throwable via reflection)."
  [^TypeDeclaration type-decl]
  (try
    (if (.isPresent (.getFullyQualifiedName type-decl))
      (let [fqcn (.get (.getFullyQualifiedName type-decl))
            c (u/as-class fqcn)]
        (.isAssignableFrom Throwable c))
      false)
    (catch Throwable _ false)))

(defn public-no-arg-constructor?
  "Checks if a class has a public no-arg constructor (either explicit or implicit)."
  [^TypeDeclaration type-decl]
  (if (instance? ClassOrInterfaceDeclaration type-decl)
    (let [ctors (.getConstructors type-decl)]
      (if (empty? ctors)
        (.isPublic type-decl)
        (some (fn [^ConstructorDeclaration c]
                (and (.isPublic c) (empty? (.getParameters c))))
              ctors)))
    false))

(defn has-mutable-setters?
  "Checks if a class has at least one mutable setter (public instance method starting with 'set' returning itself)."
  [^TypeDeclaration type-decl]
  (let [self-name (.getNameAsString type-decl)]
    (some (fn [^MethodDeclaration m]
            (and (.isPublic m)
                 (not (.isStatic m))
                 (string/starts-with? (.getNameAsString m) "set")
                 (= 1 (.size (.getParameters m)))
                 (= self-name (.asString (.getType m)))))
          (.getMethods type-decl))))

(declare has-builder?)

(defn mutable-pojo?
  "Detects if a class is a mutable POJO (has public no-arg constructor, no builder, and mutable setters)."
  [^TypeDeclaration type-decl]
  (and (instance? ClassOrInterfaceDeclaration type-decl)
       (not (.isInterface type-decl))
       (not (.isAbstract type-decl))
       (not (exception? type-decl))
       (nil? (extract-discriminator type-decl))
       (not (has-builder? type-decl))
       (public-no-arg-constructor? type-decl)
       (has-mutable-setters? type-decl)))

(defn pojo?
  "Detects if a class is a POJO (has public constructors, no builder).
   Relaxed to include classes without explicit accessors (e.g. exceptions),
   but explicitly excludes Exceptions to enforce :read-only semantics."
  [^TypeDeclaration type-decl]
  (and (instance? ClassOrInterfaceDeclaration type-decl)
       (not (.isInterface type-decl))
       (not (.isAbstract type-decl))
       (public-constructors? type-decl)
       (not (exception? type-decl))
       (nil? (extract-discriminator type-decl))
       (not (mutable-pojo? type-decl))))

(defn variant-pojo?
  "Detects if a class is a variant POJO (a POJO that also has a discriminator)."
  [^TypeDeclaration type-decl]
  (and (instance? ClassOrInterfaceDeclaration type-decl)
       (not (.isInterface type-decl))
       (not (.isAbstract type-decl))
       (public-constructors? type-decl)
       (not (exception? type-decl))
       (some? (extract-discriminator type-decl))))

(defn sentinel?
  "Detects if a class is a sentinel (no fields, no methods, no public constructors, not abstract)."
  [^TypeDeclaration type-decl]
  (and (instance? ClassOrInterfaceDeclaration type-decl)
       (not (.isInterface type-decl))
       (not (.isAbstract type-decl))
       (not (public-constructors? type-decl))
       (empty? (.getFields type-decl))
       (empty? (.getMethods type-decl))))

(defn static-variants?
  "Detects if a class is a collection of static variants (all static members, has static factories that produce variants)."
  [^TypeDeclaration type-decl]
  (and (instance? ClassOrInterfaceDeclaration type-decl)
       (not (.isInterface type-decl))
       (not (.isAbstract type-decl))
       (not (public-constructors? type-decl))
       (not (client-options? type-decl))
       (nil? (extract-discriminator type-decl))
       (or (seq (.getMethods type-decl))
           (seq (.getFields type-decl)))
       (every? #(.isStatic %) (.getMethods type-decl))
       (every? #(.isStatic %) (.getFields type-decl))
       (boolean (some (fn [m] (and (.isStatic m) (extract-factory-variant m type-decl))) (.getMethods type-decl)))))

(defn static-utilities?
  "Detects if a class is a collection of static utility members (no public constructors, all static members, not abstract, no variants).
   Must have at least one method or field to distinguish from sentinel."
  [^TypeDeclaration type-decl]
  (and (instance? ClassOrInterfaceDeclaration type-decl)
       (not (.isInterface type-decl))
       (not (.isAbstract type-decl))
       (not (public-constructors? type-decl))
       (not (client-options? type-decl))
       (nil? (extract-discriminator type-decl))
       (or (seq (.getMethods type-decl))
           (seq (.getFields type-decl)))
       (every? #(.isStatic %) (.getMethods type-decl))
       (every? #(.isStatic %) (.getFields type-decl))
       (not (some (fn [m] (and (.isStatic m) (extract-factory-variant m type-decl))) (.getMethods type-decl)))))

(defn interface? [^TypeDeclaration type-decl]
  (and (instance? ClassOrInterfaceDeclaration type-decl) (.isInterface type-decl)))

(defn has-builder?
  "Detects if a class has a public static 'newBuilder' (or 'builder') method."
  [^TypeDeclaration type-decl]
  (let [methods (.getMethods type-decl)]
    (some (fn [^MethodDeclaration m]
            (and (.isStatic m)
                 (.isPublic m)
                 (let [n (.getNameAsString m)]
                   (or (= n "newBuilder")
                       (= n "builder")))))
          methods)))

(defn accessor?
  "Must have nested useful Builder AND (be concrete OR have a builder static factory)"
  [^TypeDeclaration type-decl]
  (and (instance? ClassOrInterfaceDeclaration type-decl)
       (has-builder? type-decl)
       (nil? (extract-discriminator type-decl))
       (not (union-protobuf-oneof? type-decl))
       (not (protobuf-message? type-decl))))

(defn read-only?
  "Detects if a class is read-only (no public constructors, has instance methods)."
  [^TypeDeclaration type-decl]
  (and (instance? ClassOrInterfaceDeclaration type-decl)
       (not (.isInterface type-decl))
       (not (has-builder? type-decl))
       (not  (instance? EnumDeclaration type-decl))
       (not (string-enum? type-decl))
       (nil? (extract-discriminator type-decl))
       (not (public-constructors? type-decl))
       (not (client-options? type-decl))
       (not (static-factory? type-decl))
       (not (collection-wrapper? type-decl))
       (not (union-type? type-decl))
       (not (union-protobuf-oneof? type-decl))
       (not (resource-extended? type-decl))
       (not (mutable-pojo? type-decl))
       (some (fn [^MethodDeclaration m]
               (not (.isStatic m)))
             (.getMethods type-decl))))

(defn variant-read-only?
  "Detects if a class is a read-only variant (discriminated, no builder, no public constructors)."
  [^TypeDeclaration type-decl]
  (and (instance? ClassOrInterfaceDeclaration type-decl)
       (some? (extract-discriminator type-decl))
       (not (has-builder? type-decl))
       (not (has-nested-builder? type-decl))
       (not (public-constructors? type-decl))
       (not (union-protobuf-oneof? type-decl))))

(defn variant-accessor? [type-decl]
  (and (has-nested-builder? type-decl)
       (if (instance? ClassOrInterfaceDeclaration type-decl)
         (let [extended (.getExtendedTypes type-decl)]
           (some (fn [^ClassOrInterfaceType t]
                   (let [n (.getNameAsString t)]
                     (and (not (= n "ServiceOptions"))
                          (or (string/ends-with? n "Options")
                              (string/ends-with? n "Definition")
                              (string/ends-with? n "Configuration")))))
                 extended))
         false)
       (some? (extract-discriminator type-decl))
       (not (union-protobuf-oneof? type-decl))))

(def ^:dynamic *throw-on-uncategorized?* false)

(defn categorize-class
  [^TypeDeclaration type-decl]
  (let [fqcn (if (.isPresent (.getFullyQualifiedName type-decl))
               (.get (.getFullyQualifiedName type-decl))
               (.getNameAsString type-decl))]
    (when (and (not (.isNestedType type-decl))
               (not (variant-accessor? type-decl))
               (extract-discriminator type-decl))
      (tel/log! :warn ["found potential non-accessor variant " fqcn]))
    (if (.isNestedType type-decl)
      (cond
        (accessor? type-decl)                 :nested/accessor-with-builder
        (union-protobuf-oneof? type-decl)     :nested/union-protobuf-oneof
        (protobuf-message? type-decl)         :nested/protobuf-message
        (string/ends-with? fqcn "Builder")    :nested/builder
        (lifecycle-client? type-decl)         :nested/client
        (collection-wrapper? type-decl)       :nested/collection-wrapper
        (instance? EnumDeclaration type-decl) :nested/enum
        (factory? type-decl)                  :nested/factory
        (json-type-info-interface? type-decl) :nested/union-abstract
        (functional-interface? type-decl)      :nested/functional-interface
        (string-enum? type-decl)              :nested/string-enum
        (abstract-union? type-decl)           :nested/union-abstract
        (union-tagged? type-decl)             :nested/union-tagged
        (mutable-pojo? type-decl)             :nested/mutable-pojo
        (static-variants? type-decl)          :nested/static-variants
        (and (static-factory? type-decl)
             (ambiguous-static-factory-signatures? type-decl)) :nested/factory
        (static-factory? type-decl)           :nested/static-factory
        (variant-read-only? type-decl)        :nested/variant-read-only
        (variant-pojo? type-decl)             :nested/variant-pojo
        (read-only? type-decl)                :nested/read-only
        (exception? type-decl)                :nested/read-only
        (pojo? type-decl)                     :nested/pojo
        (client-options? type-decl)           :nested/client-options
        (static-utilities? type-decl)         :nested/static-utilities
        :else  #! << REMOVING THIS BRANCH IS FORBIDDEN>>
        (let [msg (str "unknown category for nested-type: '" fqcn "'")]
          (if *throw-on-uncategorized?*
            (throw (ex-info msg {:type-decl type-decl}))
            (do
              (tel/log! :warn msg)
              :nested/other))))
      (cond
        (accessor? type-decl)                  :accessor-with-builder
        (union-protobuf-oneof? type-decl)      :union-protobuf-oneof
        (protobuf-message? type-decl)          :protobuf-message
        (lifecycle-client? type-decl)          :client
        (collection-wrapper? type-decl)        :collection-wrapper
        (mutable-pojo? type-decl)              :mutable-pojo
        (instance? EnumDeclaration type-decl)  :enum
        (factory? type-decl)                   :factory
        (json-type-info-interface? type-decl)  :union-abstract
        (functional-interface? type-decl)      :functional-interface
        (interface? type-decl)                 :interface
        (exception? type-decl)                 :read-only
        (string-enum? type-decl)               :string-enum
        (pojo? type-decl)                      :pojo
        (read-only? type-decl)                 :read-only
        (resource-extended? type-decl)         :resource-extended
        (sentinel? type-decl)                  :sentinel
        (static-variants? type-decl)           :static-variants
        (static-utilities? type-decl)          :static-utilities
        (static-factory? type-decl)            :static-factory
        (abstract-union? type-decl)            :union-abstract
        (concrete-union? type-decl)            :union-concrete
        (union-tagged? type-decl)              :union-tagged
        (variant-accessor? type-decl)          :variant-accessor
        (variant-read-only? type-decl)         :variant-read-only
        ; (stub? type-decl) :stub
        :else  #! << REMOVING THIS BRANCH IS FORBIDDEN>>
        (let [msg (str "unknown category for package-type: '" fqcn "'")]
          (if *throw-on-uncategorized?*
            (throw (ex-info msg {:type-decl type-decl}))
            (do
              (tel/log! :warn msg)
              :other)))))))

(defn get-package
  "Extracts the package name from a CompilationUnit."
  [^CompilationUnit cu]
  (if-let [pkg (.getPackageDeclaration cu)]
    (if (.isPresent pkg)
      (.getNameAsString (.get pkg))
      nil)
    nil))

(defn get-imports
  "Extracts imports from a CompilationUnit."
  [^CompilationUnit cu]
  (mapv (fn [^ImportDeclaration i]
          {:name (.getNameAsString i)
           :static? (.isStatic i)
           :asterisk? (.isAsterisk i)})
        (.getImports cu)))

(defn extract-payload-field [^TypeDeclaration type-decl]
  (let [fields (.getFields type-decl)
        vars (->> fields
                  (remove #(.isStatic %))
                  (mapcat #(.getVariables %)))]
    (when (= 2 (count vars))
      (let [discriminator (some #(when (contains? #{"type" "kind" "mode" "code"} (.getNameAsString %)) %) vars)
            payload (if discriminator
                      (first (remove #(= % discriminator) vars))
                      nil)]
        (when payload
          (.getNameAsString payload))))))

(defn extract-tag-field [^TypeDeclaration type-decl]
  (let [fields (.getFields type-decl)
        vars (->> fields
                  (remove #(.isStatic %))
                  (mapcat #(.getVariables %)))]
    (when (= 2 (count vars))
      (some (fn [v]
              (let [n (.getNameAsString v)]
                (when (contains? #{"type" "kind" "mode" "code"} n)
                  n)))
            vars))))

(defn process-type
  "Processes a single TypeDeclaration into a map containing its structure, members, and metadata."
  ([type-decl package imports options file-git-sha]
   (process-type type-decl package imports options file-git-sha {} #{} #{}))
  ([^TypeDeclaration type-decl package imports options file-git-sha parent-local-types parent-type-params parent-extended-peers]
   {:post [(or (sorted? %) (nil? %))]}
   (if (or (not (visible? type-decl options true true)) ;; Relaxed here
           (instance? AnnotationDeclaration type-decl)
           (and package (string/includes? package ".spi."))
           (u/excluded-type-name? (.getNameAsString type-decl))
           (and (:exempt-types options)
                (try
                  (if (.isPresent (.getFullyQualifiedName type-decl))
                    (contains? (:exempt-types options) (.get (.getFullyQualifiedName type-decl)))
                    false)
                  (catch Exception _ false))))
     nil
     (let [fqcn                (.get (.getFullyQualifiedName type-decl))
           current-type-params (extract-type-parameters type-decl)
           current-local-types (extract-local-types type-decl)
           local-types         (merge parent-local-types current-local-types)
           all-type-params     (into (set parent-type-params) current-type-params)
           package-peers       (if-let [peers-map (:dir-peers options)]
                                 (get peers-map (:current-file-dir options))
                                 #{})
           nested-peers        (if-let [nested-map (:nested-peers options)]
                                 (get nested-map (:current-file-dir options))
                                 {})
           raw-extends         (if (instance? ClassOrInterfaceDeclaration type-decl)
                                 (set (map #(.getNameAsString %) (.getExtendedTypes type-decl)))
                                 #{})
           ;; Current class extends these peers
           current-extended-peers (into #{} (filter #(contains? package-peers %)) raw-extends)
           ;; Merged extended peers (including parent's) for resolution scope
           all-extended-peers  (into parent-extended-peers current-extended-peers)

           solver              (build-type-solver package imports local-types all-type-params package-peers nested-peers all-extended-peers)
           className           (.getNameAsString type-decl)
           kind                (cond
                                 (instance? ClassOrInterfaceDeclaration type-decl)
                                 (if (.isInterface type-decl) :interface :class)
                                 (instance? EnumDeclaration type-decl) :enum
                                 :else :unknown)
           category            (categorize-class type-decl)
           payload-field       (when (or (= category :union-tagged)
                                         (= category :nested/union-tagged))
                                 (extract-payload-field type-decl))
           tag-field           (when (or (= category :union-tagged)
                                         (= category :nested/union-tagged))
                                 (extract-tag-field type-decl))
           [discriminator discriminator-key]
           (cond
             (or (= category :variant-accessor)
                 (= category :variant-read-only)
                 (= category :nested/variant-read-only)
                 (= category :nested/variant-pojo))
             [(extract-discriminator type-decl) nil]

             (= category :accessor-with-builder)
             (or (extract-singleton-discriminator type-decl) [nil nil])

             :else [nil nil])
           resource-id?        (resource-identifier? type-decl)
           nested              (->> (.getMembers type-decl)
                                    (filter #(and (instance? TypeDeclaration %) (visible? % options)))
                                    (mapv #(process-type % package imports options file-git-sha local-types all-type-params all-extended-peers))
                                    (remove nil?)
                                    vec)

           ;; Identify nested types that were hidden (e.g. package-private) so we can filter constructors using them
           nested-decls (filter #(instance? TypeDeclaration %) (.getMembers type-decl))
           hidden-nested (into #{}
                               (comp (remove #(visible? % options))
                                     (keep (fn [t]
                                             (get local-types (.getNameAsString t)))))
                               nested-decls)

           [extends implements] (if (instance? ClassOrInterfaceDeclaration type-decl)
                                  [(filterv #(not (u/excluded-type-name? (str %))) (extract-extends type-decl solver all-type-params))
                                   (filterv #(not (u/excluded-type-name? (str %))) (extract-implements type-decl solver all-type-params))]
                                  [[] []])
           annotations (extract-annotations type-decl)
           constructors (when (= kind :class)
                          (extract-constructors type-decl solver options all-type-params hidden-nested))
           checked-fields (when (and (= kind :class) (= category :accessor-with-builder))
                            (into (sorted-set)
                                  (mapcat extract-checked-fields)
                                  (.getConstructors ^ClassOrInterfaceDeclaration type-decl)))
           methods (extract-methods type-decl solver options all-type-params)
           adders (when (= category :nested/builder)
                    (extract-builder-adders type-decl solver options all-type-params))
           fields (extract-fields type-decl solver options all-type-params)
           modifiers (extract-modifiers type-decl)
           autovalue? (annotated-autovalue? annotations)]
       (when (and (= category :variant-accessor) (nil? discriminator))
         (throw (ex-info (str "Missing discriminator for variant-accessor: " className)
                         {:class className :package package})))
       (cond->
         (sorted-map
           :className className
           :package package
           :gcp/key (u/fqcn->gcp-key fqcn)
           :gcp/ns (u/fqcn->gcp-ns fqcn)
           :fqcn fqcn
           :category category
           :file-git-sha file-git-sha
           :doc (extract-javadoc type-decl)
           :abstract? (when (instance? ClassOrInterfaceDeclaration type-decl) (.isAbstract type-decl))
           :private? (not (or (.isPublic type-decl) (.isProtected type-decl) (.isPrivate type-decl))))
         autovalue? (assoc :autovalue? true)
         (seq modifiers) (assoc :modifiers modifiers)
         (seq fields) (assoc :fields fields)
         (seq current-type-params) (assoc :type-parameters current-type-params)
         (seq annotations) (assoc :annotations annotations)
         (seq methods) (assoc :methods methods)
         (seq adders) (assoc :adders adders)
         (seq nested) (assoc :nested nested)
         (seq extends) (assoc :extends extends)
         (seq implements) (assoc :implements implements)
         (seq constructors) (assoc :constructors constructors)
         (seq checked-fields) (assoc :checked-fields checked-fields)
         resource-id? (assoc :resource-identifier? true)
         payload-field (assoc :payload-field payload-field)
         tag-field (assoc :tag-field tag-field)
         discriminator (assoc :discriminator discriminator)
         discriminator-key (assoc :discriminator-key discriminator-key)
         (= kind :enum) (assoc :values (extract-enum-constants type-decl)))))))

(defn parse
  "Parses a Java file at the given path and returns a vector of processed type maps.
   Returns nil if parsing fails."
  [file-path options file-git-sha]
  (try
    (let [cu (StaticJavaParser/parse (FileInputStream. file-path))
          package (get-package cu)
          imports (get-imports cu)
          types (.getTypes cu)
          current-dir (.getAbsolutePath (.getParentFile (io/file file-path)))
          options' (assoc options :current-file-dir current-dir)]
      (->> types
           (map #(process-type % package imports options' file-git-sha))
           (remove nil?)
           vec))
    (catch Exception e
      (tel/log! :error ["Error parsing" file-path ":" (.getMessage e)])
      nil)))
