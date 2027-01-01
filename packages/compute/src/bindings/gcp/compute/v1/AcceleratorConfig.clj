;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.AcceleratorConfig
  {:doc
     "<pre>\nA specification of the type and number of accelerator cards attached to the\ninstance.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AcceleratorConfig}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.AcceleratorConfig"
   :gcp.dev/certification
     {:base-seed 1798810097910
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810097910 :standard 1798810097911 :stress 1798810097912}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:17.913233223Z"}}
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
      "<pre>\nA specification of the type and number of accelerator cards attached to the\ninstance.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AcceleratorConfig}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/AcceleratorConfig}
   [:acceleratorCount
    {:optional true,
     :getter-doc
       "<pre>\nThe number of the guest accelerator cards exposed to this instance.\n</pre>\n\n<code>optional int32 accelerator_count = 504879675;</code>\n\n@return The acceleratorCount.",
     :setter-doc
       "<pre>\nThe number of the guest accelerator cards exposed to this instance.\n</pre>\n\n<code>optional int32 accelerator_count = 504879675;</code>\n\n@param value The acceleratorCount to set.\n@return This builder for chaining."}
    :i32]
   [:acceleratorType
    {:optional true,
     :getter-doc
       "<pre>\nFull or partial URL of the accelerator type resource to attach to this\ninstance. For example:projects/my-project/zones/us-central1-c/acceleratorTypes/nvidia-tesla-p100\nIf you are creating an instance template, specify only the\naccelerator name.\nSee GPUs on Compute Engine\nfor a full list of accelerator types.\n</pre>\n\n<code>optional string accelerator_type = 138031246;</code>\n\n@return The acceleratorType.",
     :setter-doc
       "<pre>\nFull or partial URL of the accelerator type resource to attach to this\ninstance. For example:projects/my-project/zones/us-central1-c/acceleratorTypes/nvidia-tesla-p100\nIf you are creating an instance template, specify only the\naccelerator name.\nSee GPUs on Compute Engine\nfor a full list of accelerator types.\n</pre>\n\n<code>optional string accelerator_type = 138031246;</code>\n\n@param value The acceleratorType to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.AcceleratorConfig"
                          {:gcp.compute.v1/AcceleratorConfig schema})