;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.DefaultContainerCategory
  {:doc "The category of the default container image."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.DefaultContainerCategory"
   :gcp.dev/certification
     {:base-seed 1798888670591
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888670591 :standard 1798888670592 :stress 1798888670593}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:50.593717776Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types DefaultContainerCategory
            DefaultContainerCategory$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for DefaultContainerCategory.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.agentplatform.types/DefaultContainerCategory.Known}
   "DEFAULT_CONTAINER_CATEGORY_UNSPECIFIED"
   "DEFAULT_CONTAINER_CATEGORY_COMPUTER_USE"
   "DEFAULT_CONTAINER_CATEGORY_SHELL_SANDBOX"])

(defn ^DefaultContainerCategory from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/DefaultContainerCategory
                  arg
                  :from-edn)
  (DefaultContainerCategory. arg))

(defn to-edn
  [^DefaultContainerCategory arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.agentplatform.types/DefaultContainerCategory
                      res
                      :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "The category of the default container image.",
    :gcp/category :string-enum,
    :gcp/key :gcp.agentplatform.types/DefaultContainerCategory}
   "DEFAULT_CONTAINER_CATEGORY_UNSPECIFIED"
   "DEFAULT_CONTAINER_CATEGORY_COMPUTER_USE"
   "DEFAULT_CONTAINER_CATEGORY_SHELL_SANDBOX"])

(global/include-registry!
  "gcp.agentplatform.types.DefaultContainerCategory"
  {:gcp.agentplatform.types/DefaultContainerCategory schema,
   :gcp.agentplatform.types/DefaultContainerCategory.Known Known-schema})