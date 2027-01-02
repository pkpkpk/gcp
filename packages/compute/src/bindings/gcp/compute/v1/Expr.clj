;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Expr
  {:doc
     "Represents a textual expression in the Common Expression Language (CEL)\nsyntax. CEL is a C-like expression language. The syntax and semantics of CEL\nare documented at https://github.com/google/cel-spec.\n\nExample (Comparison):\n\ntitle: \"Summary size limit\"\ndescription: \"Determines if a summary is less than 100 chars\"\nexpression: \"document.summary.size() < 100\"\n\nExample (Equality):\n\ntitle: \"Requestor is owner\"\ndescription: \"Determines if requestor is the document owner\"\nexpression: \"document.owner == request.auth.claims.email\"\n\nExample (Logic):\n\ntitle: \"Public documents\"\ndescription: \"Determine whether the document should be publicly visible\"\nexpression: \"document.type != 'private' && document.type != 'internal'\"\n\nExample (Data Manipulation):\n\ntitle: \"Notification string\"\ndescription: \"Create a notification string with a timestamp.\"\nexpression: \"'New message received at ' + string(document.create_time)\"\n\nThe exact variables and functions that may be referenced within an expression\nare determined by the service that evaluates it. See the service\ndocumentation for additional information.\n\nProtobuf type `google.cloud.compute.v1.Expr`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Expr"
   :gcp.dev/certification
     {:base-seed 1798842825537
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842825537 :standard 1798842825538 :stress 1798842825539}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:45.541791920Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Expr Expr$Builder]))

(declare from-edn to-edn)

(defn ^Expr from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Expr arg :from-edn)
  (let [builder (Expr/newBuilder)]
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :expression))
      (.setExpression builder (get arg :expression)))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :title)) (.setTitle builder (get arg :title)))
    (.build builder)))

(defn to-edn
  [^Expr arg]
  (when arg
    (let [res (cond-> {}
                (.hasDescription arg) (assoc :description (.getDescription arg))
                (.hasExpression arg) (assoc :expression (.getExpression arg))
                (.hasLocation arg) (assoc :location (.getLocation arg))
                (.hasTitle arg) (assoc :title (.getTitle arg)))]
      (global/strict! :gcp.compute.v1/Expr res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents a textual expression in the Common Expression Language (CEL)\nsyntax. CEL is a C-like expression language. The syntax and semantics of CEL\nare documented at https://github.com/google/cel-spec.\n\nExample (Comparison):\n\ntitle: \"Summary size limit\"\ndescription: \"Determines if a summary is less than 100 chars\"\nexpression: \"document.summary.size() < 100\"\n\nExample (Equality):\n\ntitle: \"Requestor is owner\"\ndescription: \"Determines if requestor is the document owner\"\nexpression: \"document.owner == request.auth.claims.email\"\n\nExample (Logic):\n\ntitle: \"Public documents\"\ndescription: \"Determine whether the document should be publicly visible\"\nexpression: \"document.type != 'private' && document.type != 'internal'\"\n\nExample (Data Manipulation):\n\ntitle: \"Notification string\"\ndescription: \"Create a notification string with a timestamp.\"\nexpression: \"'New message received at ' + string(document.create_time)\"\n\nThe exact variables and functions that may be referenced within an expression\nare determined by the service that evaluates it. See the service\ndocumentation for additional information.\n\nProtobuf type `google.cloud.compute.v1.Expr`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Expr}
   [:description
    {:optional true,
     :doc
       "Optional. Description of the expression. This is a longer text which\ndescribes the expression, e.g. when hovered over it in a UI.\n\n`optional string description = 422937596;`"}
    [:string {:gen/max 1}]]
   [:expression
    {:optional true,
     :doc
       "Textual representation of an expression in Common Expression Language\nsyntax.\n\n`optional string expression = 352031384;`"}
    [:string {:gen/max 1}]]
   [:location
    {:optional true,
     :doc
       "Optional. String indicating the location of the expression for error\nreporting, e.g. a file name and a position in the file.\n\n`optional string location = 290430901;`"}
    [:string {:gen/max 1}]]
   [:title
    {:optional true,
     :doc
       "Optional. Title for the expression, i.e. a short string describing\nits purpose. This can be used e.g. in UIs which allow to enter the\nexpression.\n\n`optional string title = 110371416;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.Expr" {:gcp.compute.v1/Expr schema})