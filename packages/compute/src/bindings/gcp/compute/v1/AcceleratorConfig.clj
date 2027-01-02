;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.AcceleratorConfig
  {:doc
     "A specification of the type and number of accelerator cards attached to the\ninstance.\n\nProtobuf type `google.cloud.compute.v1.AcceleratorConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.AcceleratorConfig"
   :gcp.dev/certification
     {:base-seed 1798842824165
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842824165 :standard 1798842824166 :stress 1798842824167}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:44.169073267Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 AcceleratorConfig
            AcceleratorConfig$Builder]))

(declare from-edn to-edn)

(defn ^AcceleratorConfig from-edn
  [arg]
  (global/strict! :gcp.compute.v1/AcceleratorConfig arg :from-edn)
  (let [builder (AcceleratorConfig/newBuilder)]
    (when (some? (get arg :acceleratorCount))
      (.setAcceleratorCount builder (int (get arg :acceleratorCount))))
    (when (some? (get arg :acceleratorType))
      (.setAcceleratorType builder (get arg :acceleratorType)))
    (.build builder)))

(defn to-edn
  [^AcceleratorConfig arg]
  (when arg
    (let [res (cond-> {}
                (.hasAcceleratorCount arg) (assoc :acceleratorCount
                                             (.getAcceleratorCount arg))
                (.hasAcceleratorType arg) (assoc :acceleratorType
                                            (.getAcceleratorType arg)))]
      (global/strict! :gcp.compute.v1/AcceleratorConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A specification of the type and number of accelerator cards attached to the\ninstance.\n\nProtobuf type `google.cloud.compute.v1.AcceleratorConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/AcceleratorConfig}
   [:acceleratorCount
    {:optional true,
     :doc
       "The number of the guest accelerator cards exposed to this instance.\n\n`optional int32 accelerator_count = 504879675;`"}
    :i32]
   [:acceleratorType
    {:optional true,
     :doc
       "Full or partial URL of the accelerator type resource to attach to this\ninstance. For example:projects/my-project/zones/us-central1-c/acceleratorTypes/nvidia-tesla-p100\nIf you are creating an instance template, specify only the\naccelerator name.\nSee GPUs on Compute Engine\nfor a full list of accelerator types.\n\n`optional string accelerator_type = 138031246;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.AcceleratorConfig"
                          {:gcp.compute.v1/AcceleratorConfig schema})