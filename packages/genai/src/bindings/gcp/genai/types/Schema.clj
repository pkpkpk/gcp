;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Schema
  {:doc
     "Schema is used to define the format of input/output data.\n\nRepresents a select subset of an [OpenAPI 3.0 schema\nobject](https://spec.openapis.org/oas/v3.0.3#schema-object). More fields may be added in the\nfuture as needed."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.Schema"
   :gcp.dev/certification
     {:base-seed 1798842841439
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842841439 :standard 1798842841440 :stress 1798842841441}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:01.695045250Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn double get let long mapv seq
                   simple-keyword? some? when])
  (:require [gcp.genai.types.Type :as Type]
            [gcp.global :as global])
  (:import [com.google.genai.types Schema Schema$Builder]))

(declare from-edn to-edn)

(defn ^Schema from-edn
  [arg]
  (global/strict! :gcp.genai.types/Schema arg :from-edn)
  (let [builder (Schema/builder)]
    (when (seq (get arg :anyOf))
      (.anyOf builder (mapv from-edn (get arg :anyOf))))
    (when (some? (get arg :default)) (.default_ builder (get arg :default)))
    (when (some? (get arg :description))
      (.description builder (get arg :description)))
    (when (seq (get arg :enum)) (.enum_ builder (seq (get arg :enum))))
    (when (some? (get arg :example)) (.example builder (get arg :example)))
    (when (some? (get arg :format)) (.format builder (get arg :format)))
    (when (some? (get arg :items)) (.items builder (from-edn (get arg :items))))
    (when (some? (get arg :maxItems))
      (.maxItems builder (long (get arg :maxItems))))
    (when (some? (get arg :maxLength))
      (.maxLength builder (long (get arg :maxLength))))
    (when (some? (get arg :maxProperties))
      (.maxProperties builder (long (get arg :maxProperties))))
    (when (some? (get arg :maximum))
      (.maximum builder (double (get arg :maximum))))
    (when (some? (get arg :minItems))
      (.minItems builder (long (get arg :minItems))))
    (when (some? (get arg :minLength))
      (.minLength builder (long (get arg :minLength))))
    (when (some? (get arg :minProperties))
      (.minProperties builder (long (get arg :minProperties))))
    (when (some? (get arg :minimum))
      (.minimum builder (double (get arg :minimum))))
    (when (some? (get arg :nullable)) (.nullable builder (get arg :nullable)))
    (when (some? (get arg :pattern)) (.pattern builder (get arg :pattern)))
    (when (seq (get arg :properties))
      (.properties builder
                   (global/stringify-keys (get arg :properties) from-edn)))
    (when (seq (get arg :propertyOrdering))
      (.propertyOrdering builder (seq (get arg :propertyOrdering))))
    (when (seq (get arg :required))
      (.required builder (seq (get arg :required))))
    (when (some? (get arg :title)) (.title builder (get arg :title)))
    (when (some? (get arg :type))
      (.type builder (Type/from-edn (get arg :type))))
    (.build builder)))

(defn to-edn
  [^Schema arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.anyOf arg)) (assoc :anyOf
                                          (when (.isPresent (.anyOf arg))
                                            (mapv to-edn (.get (.anyOf arg)))))
              (.isPresent (.default_ arg)) (assoc :default
                                             (when (.isPresent (.default_ arg))
                                               (.get (.default_ arg))))
              (.isPresent (.description arg)) (assoc :description
                                                (when (.isPresent (.description
                                                                    arg))
                                                  (.get (.description arg))))
              (.isPresent (.enum_ arg)) (assoc :enum
                                          (when (.isPresent (.enum_ arg))
                                            (seq (.get (.enum_ arg)))))
              (.isPresent (.example arg)) (assoc :example
                                            (when (.isPresent (.example arg))
                                              (.get (.example arg))))
              (.isPresent (.format arg)) (assoc :format
                                           (when (.isPresent (.format arg))
                                             (.get (.format arg))))
              (.isPresent (.items arg)) (assoc :items
                                          (when (.isPresent (.items arg))
                                            (to-edn (.get (.items arg)))))
              (.isPresent (.maxItems arg)) (assoc :maxItems
                                             (when (.isPresent (.maxItems arg))
                                               (.get (.maxItems arg))))
              (.isPresent (.maxLength arg))
                (assoc :maxLength
                  (when (.isPresent (.maxLength arg)) (.get (.maxLength arg))))
              (.isPresent (.maxProperties arg))
                (assoc :maxProperties
                  (when (.isPresent (.maxProperties arg))
                    (.get (.maxProperties arg))))
              (.isPresent (.maximum arg)) (assoc :maximum
                                            (when (.isPresent (.maximum arg))
                                              (.get (.maximum arg))))
              (.isPresent (.minItems arg)) (assoc :minItems
                                             (when (.isPresent (.minItems arg))
                                               (.get (.minItems arg))))
              (.isPresent (.minLength arg))
                (assoc :minLength
                  (when (.isPresent (.minLength arg)) (.get (.minLength arg))))
              (.isPresent (.minProperties arg))
                (assoc :minProperties
                  (when (.isPresent (.minProperties arg))
                    (.get (.minProperties arg))))
              (.isPresent (.minimum arg)) (assoc :minimum
                                            (when (.isPresent (.minimum arg))
                                              (.get (.minimum arg))))
              (.isPresent (.nullable arg)) (assoc :nullable
                                             (when (.isPresent (.nullable arg))
                                               (.get (.nullable arg))))
              (.isPresent (.pattern arg)) (assoc :pattern
                                            (when (.isPresent (.pattern arg))
                                              (.get (.pattern arg))))
              (.isPresent (.properties arg))
                (assoc :properties
                  (when (.isPresent (.properties arg))
                    (global/keywordize-keys (.get (.properties arg)) to-edn)))
              (.isPresent (.propertyOrdering arg))
                (assoc :propertyOrdering
                  (when (.isPresent (.propertyOrdering arg))
                    (seq (.get (.propertyOrdering arg)))))
              (.isPresent (.required arg)) (assoc :required
                                             (when (.isPresent (.required arg))
                                               (seq (.get (.required arg)))))
              (.isPresent (.title arg)) (assoc :title
                                          (when (.isPresent (.title arg))
                                            (.get (.title arg))))
              (.isPresent (.type arg)) (assoc :type
                                         (when (.isPresent (.type arg))
                                           (Type/to-edn (.get (.type arg))))))]
      (global/strict! :gcp.genai.types/Schema res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Schema is used to define the format of input/output data.\n\nRepresents a select subset of an [OpenAPI 3.0 schema\nobject](https://spec.openapis.org/oas/v3.0.3#schema-object). More fields may be added in the\nfuture as needed.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Schema}
   [:anyOf
    {:optional true,
     :doc
       "Setter for anyOf.\n\nanyOf: Optional. The instance must be valid against any (one or more) of the subschemas\nlisted in `any_of`."}
    [:sequential {:min 1, :gen/max 2} [:ref :gcp.genai.types/Schema]]]
   [:default
    {:optional true,
     :doc
       "Setter for default_.\n\ndefault_: Optional. Default value to use if the field is not specified."}
    :any]
   [:description
    {:optional true,
     :doc
       "Setter for description.\n\ndescription: Optional. Describes the data. The model uses this field to understand the\npurpose of the schema and how to use it. It is a best practice to provide a clear and\ndescriptive explanation for the schema and its properties here, rather than in the prompt."}
    [:string {:min 1, :gen/max 1}]]
   [:enum
    {:optional true,
     :doc
       "Setter for enum_.\n\nenum_: Optional. Possible values of the field. This field can be used to restrict a value\nto a fixed set of values. To mark a field as an enum, set `format` to `enum` and provide the\nlist of possible values in `enum`. For example: 1. To define directions: `{type:STRING,\nformat:enum, enum:[\"EAST\", \"NORTH\", \"SOUTH\", \"WEST\"]}` 2. To define apartment numbers:\n`{type:INTEGER, format:enum, enum:[\"101\", \"201\", \"301\"]}`"}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:example
    {:optional true,
     :doc
       "Setter for example.\n\nexample: Optional. Example of an instance of this schema."}
    :any]
   [:format
    {:optional true,
     :doc
       "Setter for format.\n\nformat: Optional. The format of the data. For `NUMBER` type, format can be `float` or\n`double`. For `INTEGER` type, format can be `int32` or `int64`. For `STRING` type, format can\nbe `email`, `byte`, `date`, `date-time`, `password`, and other formats to further refine the\ndata type."}
    [:string {:min 1, :gen/max 1}]]
   [:items
    {:optional true,
     :doc
       "Setter for items.\n\nitems: Optional. If type is `ARRAY`, `items` specifies the schema of elements in the\narray."}
    [:ref :gcp.genai.types/Schema]]
   [:maxItems
    {:optional true,
     :doc
       "Setter for maxItems.\n\nmaxItems: Optional. If type is `ARRAY`, `max_items` specifies the maximum number of items\nin an array."}
    :i64]
   [:maxLength
    {:optional true,
     :doc
       "Setter for maxLength.\n\nmaxLength: Optional. If type is `STRING`, `max_length` specifies the maximum length of the\nstring."}
    :i64]
   [:maxProperties
    {:optional true,
     :doc
       "Setter for maxProperties.\n\nmaxProperties: Optional. If type is `OBJECT`, `max_properties` specifies the maximum\nnumber of properties that can be provided."}
    :i64]
   [:maximum
    {:optional true,
     :doc
       "Setter for maximum.\n\nmaximum: Optional. If type is `INTEGER` or `NUMBER`, `maximum` specifies the maximum\nallowed value."}
    :f64]
   [:minItems
    {:optional true,
     :doc
       "Setter for minItems.\n\nminItems: Optional. If type is `ARRAY`, `min_items` specifies the minimum number of items\nin an array."}
    :i64]
   [:minLength
    {:optional true,
     :doc
       "Setter for minLength.\n\nminLength: Optional. If type is `STRING`, `min_length` specifies the minimum length of the\nstring."}
    :i64]
   [:minProperties
    {:optional true,
     :doc
       "Setter for minProperties.\n\nminProperties: Optional. If type is `OBJECT`, `min_properties` specifies the minimum\nnumber of properties that can be provided."}
    :i64]
   [:minimum
    {:optional true,
     :doc
       "Setter for minimum.\n\nminimum: Optional. If type is `INTEGER` or `NUMBER`, `minimum` specifies the minimum\nallowed value."}
    :f64]
   [:nullable
    {:optional true,
     :doc
       "Setter for nullable.\n\nnullable: Optional. Indicates if the value of this field can be null."}
    :boolean]
   [:pattern
    {:optional true,
     :doc
       "Setter for pattern.\n\npattern: Optional. If type is `STRING`, `pattern` specifies a regular expression that the\nstring must match."}
    [:string {:min 1, :gen/max 1}]]
   [:properties
    {:optional true,
     :doc
       "Setter for properties.\n\nproperties: Optional. If type is `OBJECT`, `properties` is a map of property names to\nschema definitions for each property of the object."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:ref :gcp.genai.types/Schema]]]
   [:propertyOrdering
    {:optional true,
     :doc
       "Setter for propertyOrdering.\n\npropertyOrdering: Optional. Order of properties displayed or used where order matters.\nThis is not a standard field in OpenAPI specification, but can be used to control the order\nof properties."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:required
    {:optional true,
     :doc
       "Setter for required.\n\nrequired: Optional. If type is `OBJECT`, `required` lists the names of properties that\nmust be present."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:title
    {:optional true,
     :doc "Setter for title.\n\ntitle: Optional. Title for the schema."}
    [:string {:min 1, :gen/max 1}]]
   [:type
    {:optional true,
     :doc "Setter for type.\n\ntype: Optional. Data type of the schema field."}
    :gcp.genai.types/Type]])

(global/include-registry! "gcp.genai.types.Schema"
                          {:gcp.genai.types/Schema schema})