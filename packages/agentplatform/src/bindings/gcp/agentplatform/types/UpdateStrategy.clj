;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.UpdateStrategy
  {:doc
     "The strategy for updating warm pool instances when the template is updated."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.UpdateStrategy"
   :gcp.dev/certification
     {:base-seed 1798888670826
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888670826 :standard 1798888670827 :stress 1798888670828}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:50.828732972Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types UpdateStrategy
            UpdateStrategy$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for UpdateStrategy.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.agentplatform.types/UpdateStrategy.Known}
   "UPDATE_STRATEGY_UNSPECIFIED" "ON_REPLENISH" "RECREATE"])

(defn ^UpdateStrategy from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/UpdateStrategy arg :from-edn)
  (UpdateStrategy. arg))

(defn to-edn
  [^UpdateStrategy arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.agentplatform.types/UpdateStrategy res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc
      "The strategy for updating warm pool instances when the template is updated.",
    :gcp/category :string-enum,
    :gcp/key :gcp.agentplatform.types/UpdateStrategy}
   "UPDATE_STRATEGY_UNSPECIFIED" "ON_REPLENISH" "RECREATE"])

(global/include-registry! "gcp.agentplatform.types.UpdateStrategy"
                          {:gcp.agentplatform.types/UpdateStrategy schema,
                           :gcp.agentplatform.types/UpdateStrategy.Known
                             Known-schema})