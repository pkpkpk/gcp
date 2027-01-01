;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Expr
  {:doc
     "<pre>\nRepresents a textual expression in the Common Expression Language (CEL)\nsyntax. CEL is a C-like expression language. The syntax and semantics of CEL\nare documented at https://github.com/google/cel-spec.\n\nExample (Comparison):\n\ntitle: \"Summary size limit\"\ndescription: \"Determines if a summary is less than 100 chars\"\nexpression: \"document.summary.size() &lt; 100\"\n\nExample (Equality):\n\ntitle: \"Requestor is owner\"\ndescription: \"Determines if requestor is the document owner\"\nexpression: \"document.owner == request.auth.claims.email\"\n\nExample (Logic):\n\ntitle: \"Public documents\"\ndescription: \"Determine whether the document should be publicly visible\"\nexpression: \"document.type != 'private' &amp;&amp; document.type != 'internal'\"\n\nExample (Data Manipulation):\n\ntitle: \"Notification string\"\ndescription: \"Create a notification string with a timestamp.\"\nexpression: \"'New message received at ' + string(document.create_time)\"\n\nThe exact variables and functions that may be referenced within an expression\nare determined by the service that evaluates it. See the service\ndocumentation for additional information.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Expr}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Expr"
   :gcp.dev/certification
     {:base-seed 1798810099188
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810099188 :standard 1798810099189 :stress 1798810099190}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:19.192866971Z"}}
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
      "<pre>\nRepresents a textual expression in the Common Expression Language (CEL)\nsyntax. CEL is a C-like expression language. The syntax and semantics of CEL\nare documented at https://github.com/google/cel-spec.\n\nExample (Comparison):\n\ntitle: \"Summary size limit\"\ndescription: \"Determines if a summary is less than 100 chars\"\nexpression: \"document.summary.size() &lt; 100\"\n\nExample (Equality):\n\ntitle: \"Requestor is owner\"\ndescription: \"Determines if requestor is the document owner\"\nexpression: \"document.owner == request.auth.claims.email\"\n\nExample (Logic):\n\ntitle: \"Public documents\"\ndescription: \"Determine whether the document should be publicly visible\"\nexpression: \"document.type != 'private' &amp;&amp; document.type != 'internal'\"\n\nExample (Data Manipulation):\n\ntitle: \"Notification string\"\ndescription: \"Create a notification string with a timestamp.\"\nexpression: \"'New message received at ' + string(document.create_time)\"\n\nThe exact variables and functions that may be referenced within an expression\nare determined by the service that evaluates it. See the service\ndocumentation for additional information.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Expr}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Expr}
   [:description
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Description of the expression. This is a longer text which\ndescribes the expression, e.g. when hovered over it in a UI.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@return The description.",
     :setter-doc
       "<pre>\nOptional. Description of the expression. This is a longer text which\ndescribes the expression, e.g. when hovered over it in a UI.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:expression
    {:optional true,
     :getter-doc
       "<pre>\nTextual representation of an expression in Common Expression Language\nsyntax.\n</pre>\n\n<code>optional string expression = 352031384;</code>\n\n@return The expression.",
     :setter-doc
       "<pre>\nTextual representation of an expression in Common Expression Language\nsyntax.\n</pre>\n\n<code>optional string expression = 352031384;</code>\n\n@param value The expression to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:location
    {:optional true,
     :getter-doc
       "<pre>\nOptional. String indicating the location of the expression for error\nreporting, e.g. a file name and a position in the file.\n</pre>\n\n<code>optional string location = 290430901;</code>\n\n@return The location.",
     :setter-doc
       "<pre>\nOptional. String indicating the location of the expression for error\nreporting, e.g. a file name and a position in the file.\n</pre>\n\n<code>optional string location = 290430901;</code>\n\n@param value The location to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:title
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Title for the expression, i.e. a short string describing\nits purpose. This can be used e.g. in UIs which allow to enter the\nexpression.\n</pre>\n\n<code>optional string title = 110371416;</code>\n\n@return The title.",
     :setter-doc
       "<pre>\nOptional. Title for the expression, i.e. a short string describing\nits purpose. This can be used e.g. in UIs which allow to enter the\nexpression.\n</pre>\n\n<code>optional string title = 110371416;</code>\n\n@param value The title to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.Expr" {:gcp.compute.v1/Expr schema})