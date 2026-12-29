(ns gcp.global.manifest
  (:require [clojure.java.io :as io]
            [clojure.string :as string])
  (:import (java.net JarURLConnection)
           (java.util Properties)
           (java.util.jar Attributes JarEntry JarFile Manifest)))

(defn- namespace-class [ns-sym]
  (Class/forName (str (string/replace (str ns-sym) "-" "_") "__init")))

(defn- ^JarFile jar-file
  [ns]
  (when-let [resource (io/resource (str (string/replace (str (ns-name ns)) "." "/") ".clj"))]
    (when (= "jar" (.getProtocol resource))
      (let [connection (.openConnection resource)]
        (when (instance? JarURLConnection connection)
          (.getJarFile ^JarURLConnection connection))))))

(defn ^Manifest manifest
  [ns]
  (when-let [^JarFile jar (jar-file ns)]
    (.getManifest jar)))

(defn resources
  [ns]
  (when-let [^JarFile jar (jar-file ns)]
    (try
      (->> (.entries jar)
           enumeration-seq
           (remove #(.isDirectory ^JarEntry %))
           (mapv #(.getName ^JarEntry %)))
      (finally
        (.close jar)))))

(defn manifest-info
  [ns]
  (when-let [attrs (manifest ns)]
    (into {}
          (map (fn [[k v]]
                 [(keyword (str (ns-name ns))
                           (string/lower-case
                             (string/replace (str k) "_" "-")))
                  v]))
          attrs)))

(defn build-info
  [ns]
  (let [prefix (str (ns-name ns))]
    {(keyword prefix "manifest") (manifest-info ns)
     (keyword prefix "resources") (resources ns)}))

(defonce ^:private version-cache (atom {}))

(defn clear-version-cache!
  "Clears cached library-version lookups."
  []
  (reset! version-cache {}))

(defn pom-properties
  "Reads META-INF/maven/com.github.pkpkpk/<artifact-name>/pom.properties from the classpath,
   returning {:version ... :group-id ... :artifact-id ...} or nil if absent."
  [artifact-name]
  (when (string? artifact-name)
    (when-let [res (io/resource (str "META-INF/maven/com.github.pkpkpk/" artifact-name "/pom.properties"))]
      (try
        (with-open [in (.openStream res)]
          (let [props (doto (Properties.) (.load in))
                ver   (.getProperty props "version")]
            (when (seq ver)
              {:version     ver
               :group-id    (.getProperty props "groupId")
               :artifact-id (.getProperty props "artifactId")})))
        (catch Throwable _ nil)))))

(defn infer-artifact-name
  "Infers a Maven artifact name (e.g. \"gcp.storage\", \"gcp.iam-policy\") from a schema key,
   facade symbol, namespace, or string."
  [target]
  (let [ns-str (cond
                 (instance? clojure.lang.Namespace target) (name (ns-name target))
                 (keyword? target)                         (or (namespace target) (name target))
                 (symbol? target)                          (or (namespace target) (name target))
                 (string? target)                          (first (string/split target #"/"))
                 :else                                     nil)]
    (when (and ns-str (string/starts-with? ns-str "gcp."))
      (let [parts (string/split ns-str #"\.")]
        (when (>= (count parts) 2)
          (string/replace (str (first parts) "." (second parts)) "_" "-"))))))

(defn- jar-implementation-version
  [artifact-name]
  (when-let [ns-obj (some-> artifact-name symbol find-ns)]
    (try
      (when-let [^Manifest mf (manifest ns-obj)]
        (some-> ^Attributes (.getMainAttributes mf)
                (.getValue "Implementation-Version")
                not-empty))
      (catch Throwable _ nil))))

(defn library-version
  "Resolves the library version string for `target` (schema keyword, facade symbol, namespace,
   or artifact string) from pom.properties, JAR MANIFEST.MF, or gcp.global pom.properties.
   Returns \"unknown\" when running from unpacked source without Maven metadata."
  ([] (library-version 'gcp.global))
  ([target]
   (let [artifact (or (infer-artifact-name target) "gcp.global")]
     (if-let [cached (get @version-cache artifact)]
       cached
       (let [resolved (or (:version (pom-properties artifact))
                          (jar-implementation-version artifact)
                          (when-let [gv (or (:version (pom-properties "gcp.global"))
                                            (jar-implementation-version "gcp.global"))]
                            (if (= artifact "gcp.global")
                              gv
                              (str artifact " (global " gv ")")))
                          "unknown")]
         (swap! version-cache assoc artifact resolved)
         resolved)))))
