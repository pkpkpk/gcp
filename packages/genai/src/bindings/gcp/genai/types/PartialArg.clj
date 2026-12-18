;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.PartialArg
  {:doc
     "Partial argument value of the function call. This data type is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.PartialArg"
   :gcp.dev/certification
     {:base-seed 1797599514303
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599514303 :standard 1797599514304 :stress 1797599514305}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:11:55.122067489Z"}}
  (:require [gcp.genai.types.NullValue :as NullValue]
            [gcp.global :as global])
  (:import [com.google.genai.types PartialArg PartialArg$Builder]))

(declare from-edn to-edn)

(defn ^PartialArg from-edn
  [arg]
  (global/strict! :gcp.genai.types/PartialArg arg :from-edn)
  (let [builder (PartialArg/builder)]
    (when (some? (get arg :boolValue))
      (.boolValue builder (get arg :boolValue)))
    (when (some? (get arg :jsonPath)) (.jsonPath builder (get arg :jsonPath)))
    (when (some? (get arg :nullValue))
      (.nullValue builder (NullValue/from-edn (get arg :nullValue))))
    (when (some? (get arg :numberValue))
      (.numberValue builder (double (get arg :numberValue))))
    (when (some? (get arg :stringValue))
      (.stringValue builder (get arg :stringValue)))
    (when (some? (get arg :willContinue))
      (.willContinue builder (get arg :willContinue)))
    (.build builder)))

(defn to-edn
  [^PartialArg arg]
  {:post [(global/strict! :gcp.genai.types/PartialArg % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.boolValue arg)) (assoc :boolValue
                                      (when (.isPresent (.boolValue arg))
                                        (.get (.boolValue arg))))
      (.isPresent (.jsonPath arg)) (assoc :jsonPath
                                     (when (.isPresent (.jsonPath arg))
                                       (.get (.jsonPath arg))))
      (.isPresent (.nullValue arg)) (assoc :nullValue
                                      (when (.isPresent (.nullValue arg))
                                        (NullValue/to-edn (.get (.nullValue
                                                                  arg)))))
      (.isPresent (.numberValue arg)) (assoc :numberValue
                                        (when (.isPresent (.numberValue arg))
                                          (.get (.numberValue arg))))
      (.isPresent (.stringValue arg)) (assoc :stringValue
                                        (when (.isPresent (.stringValue arg))
                                          (.get (.stringValue arg))))
      (.isPresent (.willContinue arg)) (assoc :willContinue
                                         (when (.isPresent (.willContinue arg))
                                           (.get (.willContinue arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Partial argument value of the function call. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/PartialArg}
   [:boolValue
    {:optional true,
     :getter-doc "Optional. Represents a boolean value.",
     :setter-doc
       "Setter for boolValue.\n\n<p>boolValue: Optional. Represents a boolean value."}
    :boolean]
   [:jsonPath
    {:optional true,
     :getter-doc
       "Required. A JSON Path (RFC 9535) to the argument being streamed.\nhttps://datatracker.ietf.org/doc/html/rfc9535. e.g. \"$.foo.bar[0].data\".",
     :setter-doc
       "Setter for jsonPath.\n\n<p>jsonPath: Required. A JSON Path (RFC 9535) to the argument being streamed.\nhttps://datatracker.ietf.org/doc/html/rfc9535. e.g. \"$.foo.bar[0].data\"."}
    [:string {:min 1, :gen/max 1}]]
   [:nullValue
    {:optional true,
     :getter-doc "Optional. Represents a null value.",
     :setter-doc
       "Setter for nullValue.\n\n<p>nullValue: Optional. Represents a null value."}
    :gcp.genai.types/NullValue]
   [:numberValue
    {:optional true,
     :getter-doc "Optional. Represents a double value.",
     :setter-doc
       "Setter for numberValue.\n\n<p>numberValue: Optional. Represents a double value."}
    :f64]
   [:stringValue
    {:optional true,
     :getter-doc "Optional. Represents a string value.",
     :setter-doc
       "Setter for stringValue.\n\n<p>stringValue: Optional. Represents a string value."}
    [:string {:min 1, :gen/max 1}]]
   [:willContinue
    {:optional true,
     :getter-doc
       "Optional. Whether this is not the last part of the same json_path. If true, another PartialArg\nmessage for the current json_path is expected to follow.",
     :setter-doc
       "Setter for willContinue.\n\n<p>willContinue: Optional. Whether this is not the last part of the same json_path. If true,\nanother PartialArg message for the current json_path is expected to follow."}
    :boolean]])

(global/include-registry! "gcp.genai.types.PartialArg"
                          {:gcp.genai.types/PartialArg schema})