;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Content
  {:doc "Contains the multi-part content of a message."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.Content"
   :gcp.dev/certification
     {:base-seed 1798637222143
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637222143 :standard 1798637222144 :stress 1798637222145}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:02.369494764Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.genai.types.Part :as Part]
            [gcp.global :as global])
  (:import [com.google.genai.types Content Content$Builder]))

(declare from-edn to-edn)

(defn ^Content from-edn
  [arg]
  (global/strict! :gcp.genai.types/Content arg :from-edn)
  (let [builder (Content/builder)]
    (when (seq (get arg :parts))
      (.parts builder (mapv Part/from-edn (get arg :parts))))
    (when (some? (get arg :role)) (.role builder (get arg :role)))
    (.build builder)))

(defn to-edn
  [^Content arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.parts arg)) (assoc :parts
                                            (when (.isPresent (.parts arg))
                                              (mapv Part/to-edn
                                                (.get (.parts arg)))))
                (.isPresent (.role arg)) (assoc :role
                                           (when (.isPresent (.role arg))
                                             (.get (.role arg))))
                (some->> (.text arg)
                         (not= ""))
                  (assoc :text (.text arg)))]
      (global/strict! :gcp.genai.types/Content res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Contains the multi-part content of a message.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Content}
   [:parts
    {:optional true,
     :getter-doc
       "List of parts that constitute a single message. Each part may have a different IANA MIME type.",
     :setter-doc
       "Setter for parts.\n\n<p>parts: List of parts that constitute a single message. Each part may have a different IANA\nMIME type."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Part]]
   [:role
    {:optional true,
     :getter-doc
       "Optional. The producer of the content. Must be either 'user' or 'model'. If not set, the\nservice will default to 'user'.",
     :setter-doc
       "Setter for role.\n\n<p>role: Optional. The producer of the content. Must be either 'user' or 'model'. If not set,\nthe service will default to 'user'."}
    [:string {:min 1, :gen/max 1}]]
   [:text
    {:optional true,
     :read-only? true,
     :getter-doc
       "Returns the concatenation of all text parts in this content.\n\n<p>Returns null if there are no parts in the content. Returns an empty string if parts exists\nbut none of the parts contain text."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.Content"
                          {:gcp.genai.types/Content schema})