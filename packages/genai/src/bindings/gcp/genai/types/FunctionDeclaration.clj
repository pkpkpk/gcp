;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FunctionDeclaration
  {:doc
     "Structured representation of a function declaration as defined by the [OpenAPI 3.0\nspecification](https://spec.openapis.org/oas/v3.0.3). Included in this declaration are the\nfunction name, description, parameters and response type. This FunctionDeclaration is a\nrepresentation of a block of code that can be used as a `Tool` by the model and executed by the\nclient."
   :file-git-sha "a37253910516da0ccd4073f3ff677c8eb2224eff"
   :fqcn "com.google.genai.types.FunctionDeclaration"
   :gcp.dev/certification
     {:base-seed 1798842841746
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842841746 :standard 1798842841747 :stress 1798842841748}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:01.873691461Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.Behavior :as Behavior]
            [gcp.genai.types.Schema :as Schema]
            [gcp.global :as global])
  (:import [com.google.genai.types FunctionDeclaration
            FunctionDeclaration$Builder]))

(declare from-edn to-edn)

(defn ^FunctionDeclaration from-edn
  [arg]
  (global/strict! :gcp.genai.types/FunctionDeclaration arg :from-edn)
  (let [builder (FunctionDeclaration/builder)]
    (when (some? (get arg :behavior))
      (.behavior builder (Behavior/from-edn (get arg :behavior))))
    (when (some? (get arg :description))
      (.description builder (get arg :description)))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :parameters))
      (.parameters builder (Schema/from-edn (get arg :parameters))))
    (when (some? (get arg :parametersJsonSchema))
      (.parametersJsonSchema builder (get arg :parametersJsonSchema)))
    (when (some? (get arg :response))
      (.response builder (Schema/from-edn (get arg :response))))
    (when (some? (get arg :responseJsonSchema))
      (.responseJsonSchema builder (get arg :responseJsonSchema)))
    (.build builder)))

(defn to-edn
  [^FunctionDeclaration arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.behavior arg))
                  (assoc :behavior
                    (when (.isPresent (.behavior arg))
                      (Behavior/to-edn (.get (.behavior arg)))))
                (.isPresent (.description arg)) (assoc :description
                                                  (when (.isPresent
                                                          (.description arg))
                                                    (.get (.description arg))))
                (.isPresent (.name arg)) (assoc :name
                                           (when (.isPresent (.name arg))
                                             (.get (.name arg))))
                (.isPresent (.parameters arg))
                  (assoc :parameters
                    (when (.isPresent (.parameters arg))
                      (Schema/to-edn (.get (.parameters arg)))))
                (.isPresent (.parametersJsonSchema arg))
                  (assoc :parametersJsonSchema
                    (when (.isPresent (.parametersJsonSchema arg))
                      (.get (.parametersJsonSchema arg))))
                (.isPresent (.response arg))
                  (assoc :response
                    (when (.isPresent (.response arg))
                      (Schema/to-edn (.get (.response arg)))))
                (.isPresent (.responseJsonSchema arg))
                  (assoc :responseJsonSchema
                    (when (.isPresent (.responseJsonSchema arg))
                      (.get (.responseJsonSchema arg)))))]
      (global/strict! :gcp.genai.types/FunctionDeclaration res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Structured representation of a function declaration as defined by the [OpenAPI 3.0\nspecification](https://spec.openapis.org/oas/v3.0.3). Included in this declaration are the\nfunction name, description, parameters and response type. This FunctionDeclaration is a\nrepresentation of a block of code that can be used as a `Tool` by the model and executed by the\nclient.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/FunctionDeclaration}
   [:behavior
    {:optional true,
     :doc
       "Setter for behavior.\n\nbehavior: Optional. Specifies the function Behavior. If not specified, the system keeps\nthe current function call behavior. This field is currently only supported by the\nBidiGenerateContent method."}
    :gcp.genai.types/Behavior]
   [:description
    {:optional true,
     :doc
       "Setter for description.\n\ndescription: Optional. Description and purpose of the function. Model uses it to decide\nhow and whether to call the function."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "Setter for name.\n\nname: Required. The name of the function to call. Must start with a letter or an\nunderscore. Must be a-z, A-Z, 0-9, or contain underscores, dots, colons and dashes, with a\nmaximum length of 128."}
    [:string {:min 1, :gen/max 1}]]
   [:parameters
    {:optional true,
     :doc
       "Setter for parameters.\n\nparameters: Optional. Describes the parameters to this function in JSON Schema Object\nformat. Reflects the Open API 3.03 Parameter Object. string Key: the name of the parameter.\nParameter names are case sensitive. Schema Value: the Schema defining the type used for the\nparameter. For function with no parameters, this can be left unset. Parameter names must\nstart with a letter or an underscore and must only contain chars a-z, A-Z, 0-9, or\nunderscores with a maximum length of 64. Example with 1 required and 1 optional parameter:\ntype: OBJECT properties: param1: type: STRING param2: type: INTEGER required: - param1"}
    :gcp.genai.types/Schema]
   [:parametersJsonSchema
    {:optional true,
     :doc
       "Setter for parametersJsonSchema.\n\nparametersJsonSchema: Optional. Describes the parameters to the function in JSON Schema\nformat. The schema must describe an object where the properties are the parameters to the\nfunction. For example: ``` { \"type\": \"object\", \"properties\": { \"name\": { \"type\": \"string\" },\n\"age\": { \"type\": \"integer\" } }, \"additionalProperties\": false, \"required\": [\"name\", \"age\"],\n\"propertyOrdering\": [\"name\", \"age\"] } ``` This field is mutually exclusive with `parameters`."}
    :any]
   [:response
    {:optional true,
     :doc
       "Setter for response.\n\nresponse: Optional. Describes the output from this function in JSON Schema format.\nReflects the Open API 3.03 Response Object. The Schema defines the type used for the response\nvalue of the function."}
    :gcp.genai.types/Schema]
   [:responseJsonSchema
    {:optional true,
     :doc
       "Setter for responseJsonSchema.\n\nresponseJsonSchema: Optional. Describes the output from this function in JSON Schema\nformat. The value specified by the schema is the response value of the function. This field\nis mutually exclusive with `response`."}
    :any]])

(global/include-registry! "gcp.genai.types.FunctionDeclaration"
                          {:gcp.genai.types/FunctionDeclaration schema})