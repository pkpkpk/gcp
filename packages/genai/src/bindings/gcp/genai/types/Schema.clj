;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Schema
  {:doc
     "Schema is used to define the format of input/output data.\n\n<p>Represents a select subset of an [OpenAPI 3.0 schema\nobject](https://spec.openapis.org/oas/v3.0.3#schema-object). More fields may be added in the\nfuture as needed."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.Schema"
   :gcp.dev/certification
     {:base-seed 1798637222854
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637222854 :standard 1798637222855 :stress 1798637222856}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:03.097806228Z"}}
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
      "Schema is used to define the format of input/output data.\n\n<p>Represents a select subset of an [OpenAPI 3.0 schema\nobject](https://spec.openapis.org/oas/v3.0.3#schema-object). More fields may be added in the\nfuture as needed.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Schema}
   [:anyOf
    {:optional true,
     :getter-doc
       "Optional. The instance must be valid against any (one or more) of the subschemas listed in\n`any_of`.",
     :setter-doc
       "Setter for anyOf.\n\n<p>anyOf: Optional. The instance must be valid against any (one or more) of the subschemas\nlisted in `any_of`."}
    [:sequential {:min 1, :gen/max 2} [:ref :gcp.genai.types/Schema]]]
   [:default
    {:optional true,
     :getter-doc
       "Optional. Default value to use if the field is not specified.",
     :setter-doc
       "Setter for default_.\n\n<p>default_: Optional. Default value to use if the field is not specified."}
    :any]
   [:description
    {:optional true,
     :getter-doc
       "Optional. Describes the data. The model uses this field to understand the purpose of the schema\nand how to use it. It is a best practice to provide a clear and descriptive explanation for the\nschema and its properties here, rather than in the prompt.",
     :setter-doc
       "Setter for description.\n\n<p>description: Optional. Describes the data. The model uses this field to understand the\npurpose of the schema and how to use it. It is a best practice to provide a clear and\ndescriptive explanation for the schema and its properties here, rather than in the prompt."}
    [:string {:min 1, :gen/max 1}]]
   [:enum
    {:optional true,
     :getter-doc
       "Optional. Possible values of the field. This field can be used to restrict a value to a fixed\nset of values. To mark a field as an enum, set `format` to `enum` and provide the list of\npossible values in `enum`. For example: 1. To define directions: `{type:STRING, format:enum,\nenum:[\"EAST\", \"NORTH\", \"SOUTH\", \"WEST\"]}` 2. To define apartment numbers: `{type:INTEGER,\nformat:enum, enum:[\"101\", \"201\", \"301\"]}`",
     :setter-doc
       "Setter for enum_.\n\n<p>enum_: Optional. Possible values of the field. This field can be used to restrict a value\nto a fixed set of values. To mark a field as an enum, set `format` to `enum` and provide the\nlist of possible values in `enum`. For example: 1. To define directions: `{type:STRING,\nformat:enum, enum:[\"EAST\", \"NORTH\", \"SOUTH\", \"WEST\"]}` 2. To define apartment numbers:\n`{type:INTEGER, format:enum, enum:[\"101\", \"201\", \"301\"]}`"}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:example
    {:optional true,
     :getter-doc "Optional. Example of an instance of this schema.",
     :setter-doc
       "Setter for example.\n\n<p>example: Optional. Example of an instance of this schema."}
    :any]
   [:format
    {:optional true,
     :getter-doc
       "Optional. The format of the data. For `NUMBER` type, format can be `float` or `double`. For\n`INTEGER` type, format can be `int32` or `int64`. For `STRING` type, format can be `email`,\n`byte`, `date`, `date-time`, `password`, and other formats to further refine the data type.",
     :setter-doc
       "Setter for format.\n\n<p>format: Optional. The format of the data. For `NUMBER` type, format can be `float` or\n`double`. For `INTEGER` type, format can be `int32` or `int64`. For `STRING` type, format can\nbe `email`, `byte`, `date`, `date-time`, `password`, and other formats to further refine the\ndata type."}
    [:string {:min 1, :gen/max 1}]]
   [:items
    {:optional true,
     :getter-doc
       "Optional. If type is `ARRAY`, `items` specifies the schema of elements in the array.",
     :setter-doc
       "Setter for items.\n\n<p>items: Optional. If type is `ARRAY`, `items` specifies the schema of elements in the\narray."}
    [:ref :gcp.genai.types/Schema]]
   [:maxItems
    {:optional true,
     :getter-doc
       "Optional. If type is `ARRAY`, `max_items` specifies the maximum number of items in an array.",
     :setter-doc
       "Setter for maxItems.\n\n<p>maxItems: Optional. If type is `ARRAY`, `max_items` specifies the maximum number of items\nin an array."}
    :i64]
   [:maxLength
    {:optional true,
     :getter-doc
       "Optional. If type is `STRING`, `max_length` specifies the maximum length of the string.",
     :setter-doc
       "Setter for maxLength.\n\n<p>maxLength: Optional. If type is `STRING`, `max_length` specifies the maximum length of the\nstring."}
    :i64]
   [:maxProperties
    {:optional true,
     :getter-doc
       "Optional. If type is `OBJECT`, `max_properties` specifies the maximum number of properties that\ncan be provided.",
     :setter-doc
       "Setter for maxProperties.\n\n<p>maxProperties: Optional. If type is `OBJECT`, `max_properties` specifies the maximum\nnumber of properties that can be provided."}
    :i64]
   [:maximum
    {:optional true,
     :getter-doc
       "Optional. If type is `INTEGER` or `NUMBER`, `maximum` specifies the maximum allowed value.",
     :setter-doc
       "Setter for maximum.\n\n<p>maximum: Optional. If type is `INTEGER` or `NUMBER`, `maximum` specifies the maximum\nallowed value."}
    :f64]
   [:minItems
    {:optional true,
     :getter-doc
       "Optional. If type is `ARRAY`, `min_items` specifies the minimum number of items in an array.",
     :setter-doc
       "Setter for minItems.\n\n<p>minItems: Optional. If type is `ARRAY`, `min_items` specifies the minimum number of items\nin an array."}
    :i64]
   [:minLength
    {:optional true,
     :getter-doc
       "Optional. If type is `STRING`, `min_length` specifies the minimum length of the string.",
     :setter-doc
       "Setter for minLength.\n\n<p>minLength: Optional. If type is `STRING`, `min_length` specifies the minimum length of the\nstring."}
    :i64]
   [:minProperties
    {:optional true,
     :getter-doc
       "Optional. If type is `OBJECT`, `min_properties` specifies the minimum number of properties that\ncan be provided.",
     :setter-doc
       "Setter for minProperties.\n\n<p>minProperties: Optional. If type is `OBJECT`, `min_properties` specifies the minimum\nnumber of properties that can be provided."}
    :i64]
   [:minimum
    {:optional true,
     :getter-doc
       "Optional. If type is `INTEGER` or `NUMBER`, `minimum` specifies the minimum allowed value.",
     :setter-doc
       "Setter for minimum.\n\n<p>minimum: Optional. If type is `INTEGER` or `NUMBER`, `minimum` specifies the minimum\nallowed value."}
    :f64]
   [:nullable
    {:optional true,
     :getter-doc "Optional. Indicates if the value of this field can be null.",
     :setter-doc
       "Setter for nullable.\n\n<p>nullable: Optional. Indicates if the value of this field can be null."}
    :boolean]
   [:pattern
    {:optional true,
     :getter-doc
       "Optional. If type is `STRING`, `pattern` specifies a regular expression that the string must\nmatch.",
     :setter-doc
       "Setter for pattern.\n\n<p>pattern: Optional. If type is `STRING`, `pattern` specifies a regular expression that the\nstring must match."}
    [:string {:min 1, :gen/max 1}]]
   [:properties
    {:optional true,
     :getter-doc
       "Optional. If type is `OBJECT`, `properties` is a map of property names to schema definitions\nfor each property of the object.",
     :setter-doc
       "Setter for properties.\n\n<p>properties: Optional. If type is `OBJECT`, `properties` is a map of property names to\nschema definitions for each property of the object."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:ref :gcp.genai.types/Schema]]]
   [:propertyOrdering
    {:optional true,
     :getter-doc
       "Optional. Order of properties displayed or used where order matters. This is not a standard\nfield in OpenAPI specification, but can be used to control the order of properties.",
     :setter-doc
       "Setter for propertyOrdering.\n\n<p>propertyOrdering: Optional. Order of properties displayed or used where order matters.\nThis is not a standard field in OpenAPI specification, but can be used to control the order\nof properties."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:required
    {:optional true,
     :getter-doc
       "Optional. If type is `OBJECT`, `required` lists the names of properties that must be present.",
     :setter-doc
       "Setter for required.\n\n<p>required: Optional. If type is `OBJECT`, `required` lists the names of properties that\nmust be present."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:title
    {:optional true,
     :getter-doc "Optional. Title for the schema.",
     :setter-doc
       "Setter for title.\n\n<p>title: Optional. Title for the schema."}
    [:string {:min 1, :gen/max 1}]]
   [:type
    {:optional true,
     :getter-doc "Optional. Data type of the schema field.",
     :setter-doc
       "Setter for type.\n\n<p>type: Optional. Data type of the schema field."}
    :gcp.genai.types/Type]])

(global/include-registry! "gcp.genai.types.Schema"
                          {:gcp.genai.types/Schema schema})