;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DeleteResourceJob
  {:doc "The return value of delete operation."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.DeleteResourceJob"
   :gcp.dev/certification
     {:base-seed 1797534768245
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534768245 :standard 1797534768246 :stress 1797534768247}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:12:49.142993201Z"}}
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
  {:post [(global/strict! :gcp.genai.types/DeleteResourceJob % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.done arg))
        (assoc :done (when (.isPresent (.done arg)) (.get (.done arg))))
      (.isPresent (.error arg)) (assoc :error
                                  (when (.isPresent (.error arg))
                                    (JobError/to-edn (.get (.error arg)))))
      (.isPresent (.name arg))
        (assoc :name (when (.isPresent (.name arg)) (.get (.name arg))))
      (.isPresent (.sdkHttpResponse arg))
        (assoc :sdkHttpResponse
          (when (.isPresent (.sdkHttpResponse arg))
            (HttpResponse/to-edn (.get (.sdkHttpResponse arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "The return value of delete operation.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/DeleteResourceJob}
   [:done
    {:optional true, :getter-doc "", :setter-doc "Setter for done.\n\n<p>done:"}
    :boolean]
   [:error
    {:optional true,
     :getter-doc "",
     :setter-doc "Setter for error.\n\n<p>error:"} :gcp.genai.types/JobError]
   [:name
    {:optional true, :getter-doc "", :setter-doc "Setter for name.\n\n<p>name:"}
    [:string {:min 1, :gen/max 1}]]
   [:sdkHttpResponse
    {:optional true,
     :getter-doc "Used to retain the full HTTP response.",
     :setter-doc
       "Setter for sdkHttpResponse.\n\n<p>sdkHttpResponse: Used to retain the full HTTP response."}
    :gcp.genai.types/HttpResponse]])

(global/include-registry! "gcp.genai.types.DeleteResourceJob"
                          {:gcp.genai.types/DeleteResourceJob schema})