(ns gcp.storage.multipart-upload-test
  (:require [clojure.test :refer [deftest is testing]]
            [gcp.global :as g]
            [gcp.storage.MultipartUploadSettings :as MultipartUploadSettings]
            [gcp.storage.RequestBody :as RequestBody]
            [gcp.storage.multipart-upload :as mu]
            [gcp.storage.multipart-upload.core :as core]
            [gcp.storage.multipartupload.model.AbortMultipartUploadRequest :as AbortReq]
            [gcp.storage.multipartupload.model.CompleteMultipartUploadRequest :as CompleteReq]
            [gcp.storage.multipartupload.model.CreateMultipartUploadRequest :as CreateReq]
            [gcp.storage.multipartupload.model.ListMultipartUploadsRequest :as ListUploadsReq]
            [gcp.storage.multipartupload.model.ListPartsRequest :as ListPartsReq]
            [gcp.storage.multipartupload.model.ObjectLockMode :as ObjectLockMode]
            [gcp.storage.multipartupload.model.UploadPartRequest :as UploadPartReq])
  (:import (com.google.cloud.storage MultipartUploadSettings RequestBody)
           (com.google.cloud.storage.multipartupload.model ObjectLockMode)
           (java.nio ByteBuffer)))

(deftest settings-and-payload-test
  (testing "MultipartUploadSettings coercion"
    (let [settings (MultipartUploadSettings/from-edn {:projectId "test-proj"})]
      (is (instance? MultipartUploadSettings settings))
      (binding [g/*strict-mode* true]
        (is (= "test-proj"
               (get-in (MultipartUploadSettings/to-edn settings) [:options :projectId]))))))
  (testing "RequestBody coercions"
    (is (instance? RequestBody (RequestBody/from-edn nil)))
    (is (instance? RequestBody (RequestBody/from-edn (.getBytes "hello"))))
    (is (instance? RequestBody (RequestBody/from-edn "hello")))
    (is (instance? RequestBody (RequestBody/from-edn (ByteBuffer/wrap (.getBytes "hello")))))))

(deftest model-roundtrip-test
  (testing "ObjectLockMode"
    (is (= com.google.cloud.storage.multipartupload.model.ObjectLockMode/GOVERNANCE
           (ObjectLockMode/from-edn :GOVERNANCE)))
    (is (= "COMPLIANCE"
           (ObjectLockMode/to-edn com.google.cloud.storage.multipartupload.model.ObjectLockMode/COMPLIANCE))))
  (testing "Request round-trips"
    (is (= {:bucket "b" :key "k" :contentType "text/plain"}
           (CreateReq/to-edn (CreateReq/from-edn {:bucket "b" :key "k" :contentType "text/plain"}))))
    (is (= {:bucket "b" :key "k" :uploadId "u1" :partNumber 1}
           (UploadPartReq/to-edn (UploadPartReq/from-edn {:bucket "b" :key "k" :uploadId "u1" :partNumber 1}))))
    (is (= {:bucket "b" :key "k" :uploadId "u1"
            :multipartUpload {:parts [{:partNumber 1 :eTag "e1"}]}}
           (CompleteReq/to-edn
             (CompleteReq/from-edn {:bucket "b" :key "k" :uploadId "u1"
                                    :multipartUpload {:parts [{:partNumber 1 :eTag "e1"}]}}))))
    (is (= {:bucket "b" :key "k" :uploadId "u1"}
           (AbortReq/to-edn (AbortReq/from-edn {:bucket "b" :key "k" :uploadId "u1"}))))
    (is (= {:bucket "b" :prefix "p/"}
           (ListUploadsReq/to-edn (ListUploadsReq/from-edn {:bucket "b" :prefix "p/"}))))
    (is (= {:bucket "b" :key "k" :uploadId "u1"}
           (ListPartsReq/to-edn (ListPartsReq/from-edn {:bucket "b" :key "k" :uploadId "u1"}))))))

(deftest dwim-and-facade-test
  (testing "dwim command constructors"
    (is (= :gcp.storage.multipart-upload.core/CreateMultipartUpload
           (:op (core/->CreateMultipartUpload [{:bucket "b" :key "k"}]))))
    (is (= :gcp.storage.multipart-upload.core/UploadPart
           (:op (core/->UploadPart [{:bucket "b" :key "k" :uploadId "u1" :partNumber 1} "hello"]))))
    (is (= :gcp.storage.multipart-upload.core/CompleteMultipartUpload
           (:op (core/->CompleteMultipartUpload [{:bucket "b" :key "k" :uploadId "u1" :multipartUpload {:parts []}}]))))
    (is (= :gcp.storage.multipart-upload.core/AbortMultipartUpload
           (:op (core/->AbortMultipartUpload [{:bucket "b" :key "k" :uploadId "u1"}]))))
    (is (= :gcp.storage.multipart-upload.core/ListMultipartUploads
           (:op (core/->ListMultipartUploads [{:bucket "b"}]))))
    (is (= :gcp.storage.multipart-upload.core/ListParts
           (:op (core/->ListParts [{:bucket "b" :key "k" :uploadId "u1"}])))))
  (testing "facade metadata"
    (is (= 'gcp.storage.multipart-upload (:package (mu/discovery))))
    (is (= 'gcp.storage.multipart-upload (:package (mu/build-info))))))
