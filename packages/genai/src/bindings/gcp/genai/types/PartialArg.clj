;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.PartialArg
  {:doc
     "Partial argument value of the function call. This data type is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.PartialArg"
   :gcp.dev/certification
     {:base-seed 1798842839110
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842839110 :standard 1798842839111 :stress 1798842839112}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:59.117224517Z"}}
  (:refer-clojure :only [assoc cond-> declare defn double get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.boolValue arg)) (assoc :boolValue
                                                (when (.isPresent (.boolValue
                                                                    arg))
                                                  (.get (.boolValue arg))))
                (.isPresent (.jsonPath arg))
                  (assoc :jsonPath
                    (when (.isPresent (.jsonPath arg)) (.get (.jsonPath arg))))
                (.isPresent (.nullValue arg))
                  (assoc :nullValue
                    (when (.isPresent (.nullValue arg))
                      (NullValue/to-edn (.get (.nullValue arg)))))
                (.isPresent (.numberValue arg)) (assoc :numberValue
                                                  (when (.isPresent
                                                          (.numberValue arg))
                                                    (.get (.numberValue arg))))
                (.isPresent (.stringValue arg)) (assoc :stringValue
                                                  (when (.isPresent
                                                          (.stringValue arg))
                                                    (.get (.stringValue arg))))
                (.isPresent (.willContinue arg))
                  (assoc :willContinue
                    (when (.isPresent (.willContinue arg))
                      (.get (.willContinue arg)))))]
      (global/strict! :gcp.genai.types/PartialArg res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Partial argument value of the function call. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/PartialArg}
   [:boolValue
    {:optional true,
     :doc
       "Setter for boolValue.\n\nboolValue: Optional. Represents a boolean value."}
    :boolean]
   [:jsonPath
    {:optional true,
     :doc
       "Setter for jsonPath.\n\njsonPath: Required. A JSON Path (RFC 9535) to the argument being streamed.\nhttps://datatracker.ietf.org/doc/html/rfc9535. e.g. \"$.foo.bar[0].data\"."}
    [:string {:min 1, :gen/max 1}]]
   [:nullValue
    {:optional true,
     :doc
       "Setter for nullValue.\n\nnullValue: Optional. Represents a null value."}
    :gcp.genai.types/NullValue]
   [:numberValue
    {:optional true,
     :doc
       "Setter for numberValue.\n\nnumberValue: Optional. Represents a double value."}
    :f64]
   [:stringValue
    {:optional true,
     :doc
       "Setter for stringValue.\n\nstringValue: Optional. Represents a string value."}
    [:string {:min 1, :gen/max 1}]]
   [:willContinue
    {:optional true,
     :doc
       "Setter for willContinue.\n\nwillContinue: Optional. Whether this is not the last part of the same json_path. If true,\nanother PartialArg message for the current json_path is expected to follow."}
    :boolean]])

(global/include-registry! "gcp.genai.types.PartialArg"
                          {:gcp.genai.types/PartialArg schema})