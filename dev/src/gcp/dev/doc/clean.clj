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

(defn- extract-block-tags
  [raw]
  (let [see    (->> (re-seq #"(?im)^\s*@see\s+(.+)$" raw)
                    (mapv (comp string/trim second)))
        params (->> (re-seq #"(?im)^\s*@param\s+(\S+)\s+(.+)$" raw)
                    (into (sorted-map)
                          (map (fn [[_ k v]] [k (string/trim v)]))))
        ret    (some-> (re-find #"(?im)^\s*@return\s+(.+)$" raw)
                       second
                       string/trim)
        throws (->> (re-seq #"(?im)^\s*@throws\s+(.+)$" raw)
                    (mapv (comp string/trim second)))]
    (cond-> {}
      (seq see)    (assoc :see see)
      (seq params) (assoc :params params)
      ret          (assoc :return ret)
      (seq throws) (assoc :throws throws))))

(defn- strip-block-tags
  [s]
  (string/replace s #"(?im)^\s*@(?:see|param|return|throws)\b.*(?:\r?\n|$)" ""))

(defn- normalize-inline-markup
  [s]
  (-> s
      (string/replace #"(?is)<pre\b[^>]*>(.*?)</pre>"
                      (fn [[_ body]]
                        (let [inner (if-let [[_ c] (re-matches #"(?is)\s*\{@code\s+(.*?)\}\s*" body)]
                                      c
                                      body)]
                          (str "\n```\n" (string/trim (decode-entities inner)) "\n```\n"))))
      (string/replace #"(?is)<a\b[^>]*href=[\"']([^\"']+)[\"'][^>]*>(.*?)</a>"
                      (fn [[_ href label]]
                        (let [clean-label (string/trim label)]
                          (if (string/blank? clean-label)
                            href
                            (str clean-label " (" href ")")))))
      (string/replace #"(?is)\{@code\s+([^}]*)\}" "`$1`")
      (string/replace #"(?is)\{@link(?:plain)?\s+([^}]*)\}" "`$1`")
      (string/replace #"(?is)<code\b[^>]*>(.*?)</code>" "`$1`")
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
