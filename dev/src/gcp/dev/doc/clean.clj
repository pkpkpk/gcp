(ns gcp.dev.doc.clean
  "Stage 0 deterministic Javadoc normalizer ($0 API cost).
   Decodes HTML entities, extracts <pre> blocks and Javadoc tags (@see, @param, @return, @throws),
   normalizes inline HTML/tags, and detects trivial getter/setter stubs."
  (:require
    [clojure.string :as string]))

(defn decode-entities
  "Decodes common HTML entities found in protobuf/Java Javadocs."
  [s]
  (when s
    (-> s
        (string/replace "&lt;" "<")
        (string/replace "&gt;" ">")
        (string/replace "&quot;" "\"")
        (string/replace "&#39;" "'")
        (string/replace "&#42;" "*")
        (string/replace "&#47;" "/")
        (string/replace "&nbsp;" " ")
        (string/replace "&amp;" "&"))))

(defn extract-pre-blocks
  "Extracts <pre>...</pre> blocks (stripping inner {@code ...} wrappers if present)
   into a vector of decoded strings."
  [s]
  (if (or (nil? s) (string/blank? s))
    []
    (->> (re-seq #"(?is)<pre\b[^>]*>(.*?)</pre>" s)
         (mapv (fn [[_ body]]
                 (let [unwrapped (if-let [[_ inner] (re-matches #"(?is)\s*\{@code\s+(.*?)\}\s*" body)]
                                   inner
                                   body)]
                   (-> unwrapped
                       decode-entities
                       string/trim)))))))

(defn trivial-doc?
  "Returns true when text is blank or a trivial 1-sentence getter/setter stub."
  [text]
  (if (or (nil? text) (string/blank? text))
    true
    (let [trimmed (string/trim text)]
      (boolean
        (re-matches #"(?i)(returns|gets|sets)\s+(the|a|an)?\s*[\w\s`._-]{1,60}\.?" trimmed)))))

(defn first-sentence
  "Returns the first sentence (or trimmed single line) of text for concise inline docs."
  [text]
  (when (and text (not (string/blank? text)))
    (let [collapsed (-> text
                        (string/replace #"\s+" " ")
                        string/trim)]
      (if-let [[_ sent] (re-matches #"^(.*?[.!?])(?:\s+.*|$)" collapsed)]
        sent
        collapsed))))

(defn- collapse-ws
  [s]
  (some-> s (string/replace #"\s+" " ") string/trim))

(defn- extract-block-tags
  [raw]
  (let [matches (re-seq #"(?ims)^\s*@(see|param|return|throws)\b(.*?)(?=(?:\r?\n\s*@\w+|\r?\n\s*\r?\n|\z))" raw)]
    (reduce
      (fn [acc [_ tag-name body]]
        (let [clean-body (collapse-ws body)]
          (if (string/blank? clean-body)
            acc
            (case (string/lower-case tag-name)
              "see"    (update acc :see (fnil conj []) clean-body)
              "param"  (if-let [[_ k v] (re-matches #"(\S+)\s+(.*)" clean-body)]
                         (update acc :params (fnil assoc (sorted-map)) k (string/trim v))
                         acc)
              "return" (if (:return acc) acc (assoc acc :return clean-body))
              "throws" (update acc :throws (fnil conj []) clean-body)
              acc))))
      {}
      matches)))

(defn- strip-block-tags
  [s]
  (string/replace s #"(?ims)^\s*@(?:see|param|return|throws)\b.*?(?=(?:\r?\n\s*@\w+|\r?\n\s*\r?\n|\z))" ""))

(defn- normalize-inline-markup
  [s]
  (-> s
      (string/replace #"(?is)<pre\b[^>]*>(.*?)</pre>"
                      (fn [[_ body]]
                        (if-let [[_ c] (re-matches #"(?is)\s*\{@code\s+(.*?)\}\s*" body)]
                          (str "\n```\n" (string/trim c) "\n```\n")
                          (str "\n\n" (string/trim body) "\n\n"))))
      (string/replace #"(?is)<a\b[^>]*href\s*=\s*[\"']([^\"']+)[\"'][^>]*>(.*?)</a>"
                      (fn [[_ href label]]
                        (let [clean-label (collapse-ws label)]
                          (cond
                            (string/blank? clean-label) href
                            (= clean-label href) href
                            :else (str clean-label " (" href ")")))))
      (string/replace #"(?is)\{@code\s+([^}]*)\}"
                      (fn [[_ inner]]
                        (let [c (collapse-ws inner)]
                          (if (string/blank? c) "" (str "`" c "`")))))
      (string/replace #"(?is)\{@link(?:plain)?\s+([^}]*)\}"
                      (fn [[_ inner]]
                        (let [c (collapse-ws inner)]
                          (if (string/blank? c) "" (str "`" c "`")))))
      (string/replace #"(?is)<code\b[^>]*>(.*?)</code>"
                      (fn [[_ inner]]
                        (let [c (collapse-ws inner)]
                          (if (string/blank? c) "" (str "`" c "`")))))
      (string/replace #"(?is)<li\b[^>]*>" "\n- ")
      (string/replace #"(?is)</li>" "")
      (string/replace #"(?is)</?(?:ul|ol)\b[^>]*>" "\n")
      (string/replace #"(?is)<p\b[^>]*>" "\n\n")
      (string/replace #"(?is)</p>" "\n")
      (string/replace #"(?is)<br\s*/?>" "\n")
      (string/replace #"(?is)<[^>]+>" "")
      decode-entities
      (string/replace #"[ \t]+\n" "\n")
      (string/replace #"\n{3,}" "\n\n")
      string/trim))

(defn extract-see-urls
  "Extracts distinct HTTP/HTTPS URLs from @see tag strings into a vector (or nil when empty)."
  [see-tags]
  (let [urls (->> see-tags
                  (mapcat (fn [tag]
                            (let [s    (decode-entities (str tag))
                                  href (map second (re-seq #"(?is)<a\b[^>]*href\s*=\s*[\"'](https?://[^\"']+)[\"']" s))]
                              (if (seq href)
                                href
                                (map #(string/replace % #"[.,;]+$" "")
                                     (re-seq #"https?://[^\s<>\")]+" s))))))
                  (map string/trim)
                  (remove string/blank?)
                  distinct
                  vec)]
    (when (seq urls)
      urls)))

(defn clean-javadoc
  "Deterministically normalizes a raw Javadoc string into structured data.
   Omits empty optional keys (:raw-pre-blocks, :see, :params, :return, :throws)."
  [raw-doc]
  (if (or (nil? raw-doc) (string/blank? raw-doc))
    {:text "" :trivial? true}
    (let [pre-blocks (extract-pre-blocks raw-doc)
          tags       (extract-block-tags raw-doc)
          body       (-> raw-doc
                         strip-block-tags
                         normalize-inline-markup)]
      (cond-> (merge {:text     body
                      :trivial? (trivial-doc? body)}
                     tags)
        (seq pre-blocks) (assoc :raw-pre-blocks pre-blocks)))))

(defn clean-doc-meta
  "Returns a compact schema metadata map containing cleaned :doc and optional :gcp/see URLs.
   Omits absent/empty keys (never emits :doc nil or empty :gcp/see)."
  [raw-doc]
  (if (or (nil? raw-doc) (string/blank? raw-doc))
    {}
    (let [{:keys [text see]} (clean-javadoc raw-doc)
          urls               (extract-see-urls see)]
      (cond-> {}
        (not (string/blank? text)) (assoc :doc text)
        (seq urls)                 (assoc :gcp/see urls)))))

(defn- norm-ws
  [s]
  (-> s
      string/lower-case
      (string/replace #"\s+" " ")
      string/trim))

(defn- doc-stem
  [s]
  (-> s
      norm-ws
      (string/replace #"^(?:returns|gets|sets|specifies|retrieves)\s+" "")
      (string/replace #"[.\s]+$" "")))

(defn merge-field-docs
  "Cleans and deterministically deduplicates a getter/setter Javadoc pair onto {:doc ...},
   preserving :setter-doc only when it carries genuinely distinct semantics.
   Extracts distinct @see URLs into :gcp/see (omitted when empty)."
  [getter-raw setter-raw]
  (let [g-clean  (when (and getter-raw (not (string/blank? getter-raw))) (clean-javadoc getter-raw))
        s-clean  (when (and setter-raw (not (string/blank? setter-raw))) (clean-javadoc setter-raw))
        g-text   (when-let [t (:text g-clean)] (when-not (string/blank? t) t))
        s-text   (when-let [t (:text s-clean)] (when-not (string/blank? t) t))
        see-urls (extract-see-urls (concat (:see g-clean) (:see s-clean)))
        base     (cond
                   (and (nil? g-text) (nil? s-text))
                   {}

                   (nil? s-text)
                   {:doc g-text}

                   (nil? g-text)
                   {:doc s-text}

                   (= (doc-stem g-text) (doc-stem s-text))
                   {:doc (if (>= (count g-text) (count s-text)) g-text s-text)}

                   (and (trivial-doc? g-text) (not (trivial-doc? s-text)))
                   {:doc s-text}

                   (and (trivial-doc? s-text) (not (trivial-doc? g-text)))
                   {:doc g-text}

                   (string/includes? (norm-ws s-text) (norm-ws g-text))
                   {:doc s-text}

                   (string/includes? (norm-ws g-text) (norm-ws s-text))
                   {:doc g-text}

                   :else
                   {:doc g-text :setter-doc s-text})]
    (cond-> base
      (seq see-urls) (assoc :gcp/see see-urls))))
