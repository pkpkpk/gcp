(ns gcp.build.util
  (:require
   [clojure.java.io :as io]
   [clojure.string :as string]
   [clojure.tools.build.api :as b]
   [deps-deploy.deps-deploy :as dd])
  (:import
   (java.io IOException)
   (java.net ConnectException SocketException SocketTimeoutException URI UnknownHostException)
   (java.net.http HttpClient HttpRequest HttpResponse$BodyHandlers)
   (java.security MessageDigest)
   (java.time Duration)
   (javax.net.ssl SSLException)))

(set! *print-namespace-maps* false)

(defn hash-dir
  "Calculates a hash of the contents of a directory and optional files.
   Uses SHA-256."
  [paths]
  (let [digest (MessageDigest/getInstance "SHA-256")
        files (->> paths
                   (map io/file)
                   (mapcat #(if (.isDirectory %) (file-seq %) [%]))
                   (filter #(.isFile %))
                   (sort-by #(.getPath %)))]
    (doseq [^java.io.File f files]
      (.update digest (.getBytes (.getPath f)))
      (.update digest (java.nio.file.Files/readAllBytes (.toPath f))))
    (->> (.digest digest)
         (map #(format "%02x" %))
         (apply str))))

(defn pom-template
  [{:keys [version description url tag]}]
  [[:description description]
   [:url url]
   [:licenses
    [:license
     [:name "MIT"]
     [:url "https://mit-license.org"]]]
   [:scm
    [:url "https://github.com/pkpkpk/gcp"]
    [:connection "scm:git:https://github.com/pkpkpk/gcp.git"]
    [:developerConnection "scm:git:ssh:git@github.com:pkpkpk/gcp.git"]
    [:tag (or tag (str "v" version))]]])

(defn jar
  [{:keys [src-dirs target-root lib version]
    :or {target-root "target"}
    :as pom}]
  (let [class-dir (str target-root "/classes")
        jar-file  (format "%s/%s-%s.jar" target-root (name lib) version)
        pom       (assoc pom :class-dir class-dir)]
    (b/delete {:path target-root})
    ;; Maven pom.xml allows only one <sourceDirectory>, so b/write-pom logs a harmless
    ;; "Skipping paths:" warning for extra :src-dirs; b/copy-dir below packages all of them.
    (b/write-pom pom)
    (b/copy-dir {:src-dirs   src-dirs
                 :target-dir class-dir})
    (b/jar {:class-dir class-dir
            :jar-file  jar-file})))

(defn install-local
  [{:keys [lib version target-root]
    :or {target-root "target"}
    :as pom}]
  (let [class-dir (str target-root "/classes")
        jar-file  (format "%s/%s-%s.jar" target-root (name lib) version)
        pom-file  (b/pom-path (assoc pom :class-dir class-dir))]
    (b/install {:basis     (:basis pom)
                :lib       lib
                :class-dir class-dir
                :version   version
                :jar-file  jar-file
                :pom-file  pom-file})))

(defn clojars-artifact-url
  "Returns the Clojars repository URL for a published Maven artifact file."
  [lib version ext]
  (let [group-path (if-let [ns-part (namespace lib)]
                     (string/replace ns-part "." "/")
                     (name lib))
        artifact (name lib)]
    (format "https://repo.clojars.org/%s/%s/%s/%s-%s.%s"
            group-path artifact version artifact version ext)))

(defn artifact-exists-on-clojars?
  "Sends an HTTP HEAD check to Clojars for the jar artifact.
   Returns true on HTTP 200 and false otherwise (including network errors)."
  [lib version]
  (try
    (let [client (-> (HttpClient/newBuilder)
                     (.connectTimeout (Duration/ofSeconds 10))
                     (.build))
          req (-> (HttpRequest/newBuilder (URI/create (clojars-artifact-url lib version "jar")))
                  (.method "HEAD" (java.net.http.HttpRequest$BodyPublishers/noBody))
                  (.timeout (Duration/ofSeconds 10))
                  (.build))
          resp (.send client req (HttpResponse$BodyHandlers/discarding))]
      (= 200 (.statusCode resp)))
    (catch Throwable _
      false)))

(defn transient-deploy-error?
  "Returns true if throwable t represents a transient DNS, socket, TLS, or 5xx
   transport failure rather than a permanent 4xx rejection."
  [t]
  (let [chain (take-while some? (iterate ex-cause t))
        msgs (keep #(some-> ^Throwable % .getMessage) chain)
        non-retryable? (some #(re-find #"(?i)(?:\b(?:400|401|403|409)\b|Unauthorized|Forbidden|Conflict|Bad Request)" %) msgs)]
    (if non-retryable?
      false
      (boolean
        (or (some #(or (instance? UnknownHostException %)
                       (instance? SocketTimeoutException %)
                       (instance? ConnectException %)
                       (instance? SocketException %)
                       (instance? SSLException %)
                       (instance? IOException %))
                  chain)
            (some #(re-find #"(?i)(50[0-9]|temporarily|timeout|timed out|connection reset|name or service not known|try again)" %)
                  msgs))))))

(defn deploy
  "Deploys the built jar and pom to Clojars with bounded backoff retries on
   transient errors. Before retrying non-SNAPSHOT releases, performs a HEAD
   check to avoid re-uploading an immutable artifact that already landed."
  [{:keys [lib version target-root]
    :or {target-root "target"}
    :as pom}
   & {:keys [max-attempts backoff-ms]
      :or {max-attempts 4 backoff-ms [2000 5000 10000]}}]
  (assert (some? (System/getenv "CLOJARS_USERNAME")))
  (assert (some? (System/getenv "CLOJARS_PASSWORD")))
  (let [class-dir (str target-root "/classes")
        jar-file  (format "%s/%s-%s.jar" target-root (name lib) version)
        pom-file  (b/pom-path (assoc pom :class-dir class-dir))
        snapshot? (string/ends-with? version "-SNAPSHOT")]
    (assert (.exists (io/file jar-file)))
    (loop [attempt 1]
      (if (and (> attempt 1)
               (not snapshot?)
               (artifact-exists-on-clojars? lib version))
        (do
          (println "Artifact already present on Clojars, skipping retry:" lib version)
          {:status :already-present :lib lib :version version})
        (let [[ok? val] (try
                          [true (dd/deploy {:artifact  jar-file
                                            :installer :remote
                                            :pom-file  pom-file})]
                          (catch Throwable t
                            [false t]))]
          (if ok?
            val
            (if (and (< attempt max-attempts)
                     (transient-deploy-error? val))
              (let [delay-ms (nth backoff-ms (min (dec attempt) (dec (count backoff-ms))) 2000)]
                (println (format "Deploy attempt %d/%d failed with transient error (%s). Retrying in %dms..."
                                 attempt max-attempts (.getMessage ^Throwable val) delay-ms))
                (Thread/sleep delay-ms)
                (recur (inc attempt)))
              (throw val))))))))

(comment
  (defn pom [{:keys [description lib sdk-version]}]
    (let [version (str sdk-version "-"
                       (.format (java.time.LocalDate/now)
                                (java.time.format.DateTimeFormatter/ofPattern "yyyy-MM-dd"))
                       "-SNAPSHOT")
          project {:paths [(.getPath src-root)]
                   :deps {global/lib {:mvn/version global/version}
                          'com.google.cloud/google-cloud-bigquery {:mvn/version bigquery-version}}}
          basis (b/create-basis {:project project})]
      {:src-dirs [(.getPath src-root)]
       :lib      lib
       :version  version
       :basis    basis
       :pom-data (util/pom-template {:version     version
                                     :description description
                                     :url         "https://github.com/pkpkpk/gcp"})}))

  (jar (pom))
  (deploy (pom)))
