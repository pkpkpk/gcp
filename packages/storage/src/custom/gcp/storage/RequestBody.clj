(ns gcp.storage.RequestBody
  {:fqcn "com.google.cloud.storage.RequestBody"}
  (:require [gcp.global :as g])
  (:import (com.google.cloud.storage RequestBody)
           (java.io File)
           (java.nio ByteBuffer)
           (java.nio.charset StandardCharsets)
           (java.nio.file Path)))

(def schema
  [:or
   {:closed       true
    :doc          "Payload for MultipartUploadClient.uploadPart"
    :gcp/category :custom
    :gcp/key      :gcp.storage/RequestBody}
   (g/instance-schema com.google.cloud.storage.RequestBody)
   :nil
   bytes?
   :string
   (g/instance-schema java.nio.ByteBuffer)
   (g/instance-schema java.nio.file.Path)
   (g/instance-schema java.io.File)])

(defn ^RequestBody from-edn
  [arg]
  (cond
    (instance? RequestBody arg) arg
    (nil? arg)                  (RequestBody/empty)
    (bytes? arg)                (RequestBody/of (into-array ByteBuffer [(ByteBuffer/wrap arg)]))
    (string? arg)               (RequestBody/of (into-array ByteBuffer [(ByteBuffer/wrap (.getBytes ^String arg StandardCharsets/UTF_8))]))
    (instance? ByteBuffer arg)  (RequestBody/of (into-array ByteBuffer [arg]))
    (instance? Path arg)        (RequestBody/of ^Path arg)
    (instance? File arg)        (RequestBody/of (.toPath ^File arg))
    :else (throw (ex-info "Invalid RequestBody" {:arg arg :type (type arg)}))))

(defn to-edn
  [^RequestBody arg]
  (when arg
    (.getContent arg)))

(g/include-registry! "gcp.storage.RequestBody" {:gcp.storage/RequestBody schema})
