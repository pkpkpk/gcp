;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DeleteResourceJob
  {:doc "The return value of delete operation."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.DeleteResourceJob"
   :gcp.dev/certification
     {:base-seed 1798842869763
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842869763 :standard 1798842869764 :stress 1798842869765}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:29.773735122Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.HttpResponse :as HttpResponse]
            [gcp.genai.types.JobError :as JobError]
            [gcp.global :as global])
  (:import [com.google.genai.types DeleteResourceJob
            DeleteResourceJob$Builder]))

(declare from-edn to-edn)

(defn ^DeleteResourceJob from-edn
  [arg]
  (global/strict! :gcp.genai.types/DeleteResourceJob arg :from-edn)
  (let [builder (DeleteResourceJob/builder)]
    (when (some? (get arg :done)) (.done builder (get arg :done)))
    (when (some? (get arg :error))
      (.error builder (JobError/from-edn (get arg :error))))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :sdkHttpResponse))
      (.sdkHttpResponse builder
                        (HttpResponse/from-edn (get arg :sdkHttpResponse))))
    (.build builder)))

(defn to-edn
  [^DeleteResourceJob arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.done arg))
                (assoc :done (when (.isPresent (.done arg)) (.get (.done arg))))
              (.isPresent (.error arg)) (assoc :error
                                          (when (.isPresent (.error arg))
                                            (JobError/to-edn (.get (.error
                                                                     arg)))))
              (.isPresent (.name arg))
                (assoc :name (when (.isPresent (.name arg)) (.get (.name arg))))
              (.isPresent (.sdkHttpResponse arg))
                (assoc :sdkHttpResponse
                  (when (.isPresent (.sdkHttpResponse arg))
                    (HttpResponse/to-edn (.get (.sdkHttpResponse arg))))))]
      (global/strict! :gcp.genai.types/DeleteResourceJob res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "The return value of delete operation.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/DeleteResourceJob}
   [:done {:optional true, :doc "Setter for done.\n\ndone:"} :boolean]
   [:error {:optional true, :doc "Setter for error.\n\nerror:"}
    :gcp.genai.types/JobError]
   [:name {:optional true, :doc "Setter for name.\n\nname:"}
    [:string {:min 1, :gen/max 1}]]
   [:sdkHttpResponse
    {:optional true,
     :doc
       "Setter for sdkHttpResponse.\n\nsdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]])

(global/include-registry! "gcp.genai.types.DeleteResourceJob"
                          {:gcp.genai.types/DeleteResourceJob schema})