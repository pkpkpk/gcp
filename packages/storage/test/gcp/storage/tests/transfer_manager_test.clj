(ns gcp.storage.tests.transfer-manager-test
  (:require
   [clojure.java.io :as io]
   [clojure.test :refer [deftest is testing]]
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.storage :as storage]
   [gcp.storage.custom.DownloadJob :as DJ]
   [gcp.storage.custom.DownloadResult :as DR]
   [gcp.storage.custom.ParallelDownloadConfig :as PDC]
   [gcp.storage.custom.ParallelUploadConfig :as PUC]
   [gcp.storage.custom.TransferManagerConfig :as TMC]
   [gcp.storage.custom.UploadJob :as UJ]
   [gcp.storage.custom.UploadResult :as UR]
   [gcp.storage.transfer-manager :as tm]
   [gcp.storage.transfer-manager.core :as tmc])
  (:import
   (com.google.api.core ApiFutures)
   (com.google.cloud.storage BlobInfo)
   (com.google.cloud.storage.transfermanager
     DownloadJob
     DownloadResult
     ParallelDownloadConfig
     ParallelUploadConfig
     TransferManager
     TransferManagerConfig
     TransferStatus
     UploadJob
     UploadResult)
   (java.io File)
   (java.nio.file Files Path Paths)))

(deftest config-bindings-test
  (testing "TransferManagerConfig roundtrip"
    (let [cfg (TMC/from-edn
                {:maxWorkers                    4
                 :perWorkerBufferSize           (* 8 1024 1024)
                 :allowDivideAndConquerDownload true
                 :allowParallelCompositeUpload  false
                 :storageOptions                {:projectId "p1"}})
          edn (TMC/to-edn cfg)]
      (is (instance? TransferManagerConfig cfg))
      (is (= 4 (:maxWorkers edn)))
      (is (= (* 8 1024 1024) (:perWorkerBufferSize edn)))
      (is (true? (:allowDivideAndConquerDownload edn)))
      (is (false? (:allowParallelCompositeUpload edn)))
      (is (= "p1" (get-in edn [:storageOptions :projectId])))))

  (testing "ParallelUploadConfig from-edn/to-edn"
    (let [cfg (PUC/from-edn
                {:bucketName          "my-bucket"
                 :prefix              "uploads"
                 :skipIfExists        true
                 :writeOptsPerRequest {:predefinedAcl "PRIVATE"}})
          edn (PUC/to-edn cfg)]
      (is (instance? ParallelUploadConfig cfg))
      (is (= {:bucketName   "my-bucket"
              :prefix       "uploads"
              :skipIfExists true}
             edn))))

  (testing "ParallelDownloadConfig from-edn/to-edn"
    (let [dir (Paths/get "/tmp/tm-dl" (make-array String 0))
          cfg (PDC/from-edn
                {:bucketName        "my-bucket"
                 :downloadDirectory dir
                 :stripPrefix       "uploads/"
                 :optionsPerRequest {:userProject "p1"}})
          edn (PDC/to-edn cfg)]
      (is (instance? ParallelDownloadConfig cfg))
      (is (= "my-bucket" (:bucketName edn)))
      (is (= "uploads/" (:stripPrefix edn)))
      (is (instance? Path (:downloadDirectory edn))))))

(deftest result-and-job-bindings-test
  (let [blob-info (BlobInfo/newBuilder "b" "o")
        blob-info (.build blob-info)]
    (testing "UploadResult SUCCESS and FAILED_TO_START"
      (let [ok (UR/to-edn
                 (-> (UploadResult/newBuilder blob-info TransferStatus/SUCCESS)
                     (.setUploadedBlob blob-info)
                     .build))
            fail (UR/to-edn
                   (-> (UploadResult/newBuilder blob-info TransferStatus/FAILED_TO_START)
                       (.setException (RuntimeException. "boom"))
                       .build))]
        (is (= "SUCCESS" (:status ok)))
        (is (= "b" (get-in ok [:uploadedBlob :blobId :bucket])))
        (is (= "FAILED_TO_START" (:status fail)))
        (is (map? (:exception fail)))))

    (testing "DownloadResult SUCCESS and FAILED_TO_START"
      (let [dest (Paths/get "/tmp/o" (make-array String 0))
            ok   (DR/to-edn
                   (-> (DownloadResult/newBuilder blob-info TransferStatus/SUCCESS)
                       (.setOutputDestination dest)
                       .build))
            fail (DR/to-edn
                   (-> (DownloadResult/newBuilder blob-info TransferStatus/FAILED_TO_START)
                       (.setException (RuntimeException. "boom"))
                       .build))]
        (is (= "SUCCESS" (:status ok)))
        (is (= dest (:outputDestination ok)))
        (is (= "FAILED_TO_START" (:status fail)))
        (is (map? (:exception fail)))))

    (testing "UploadJob and DownloadJob to-edn"
      (let [u-cfg (PUC/from-edn {:bucketName "b"})
            u-res (-> (UploadResult/newBuilder blob-info TransferStatus/SUCCESS)
                      (.setUploadedBlob blob-info)
                      .build)
            u-job (-> (UploadJob/newBuilder)
                      (.setParallelUploadConfig u-cfg)
                      (.setUploadResults [(ApiFutures/immediateFuture u-res)])
                      .build)
            u-edn (UJ/to-edn u-job)
            d-cfg (PDC/from-edn {:bucketName "b" :downloadDirectory "/tmp"})
            d-res (-> (DownloadResult/newBuilder blob-info TransferStatus/SUCCESS)
                      (.setOutputDestination (Paths/get "/tmp/o" (make-array String 0)))
                      .build)
            d-job (-> (DownloadJob/newBuilder)
                      (.setParallelDownloadConfig d-cfg)
                      (.setDownloadResults [(ApiFutures/immediateFuture d-res)])
                      .build)
            d-edn (DJ/to-edn d-job)]
        (is (= 1 (count (:uploadResults u-edn))))
        (is (= "SUCCESS" (get-in u-edn [:uploadResults 0 :status])))
        (is (= 1 (count (:downloadResults d-edn))))
        (is (= "SUCCESS" (get-in d-edn [:downloadResults 0 :status])))))))

(deftest dwim-test
  (let [cli (tm/client)]
    (is (instance? TransferManager cli))
    (testing "discover-commands"
      (let [cmds (dwim/discover-commands 'gcp.storage.transfer-manager.core)]
        (is (= 2 (count cmds)))
        (is (contains? cmds :gcp.storage.transfer-manager.core/DownloadBlobs))
        (is (contains? cmds :gcp.storage.transfer-manager.core/UploadFiles))))

    (testing "->UploadFiles"
      (let [cfg {:bucketName "b"}]
        (is (= {:op :gcp.storage.transfer-manager.core/UploadFiles :files ["/tmp/a.txt"] :config cfg}
               (tmc/->UploadFiles [["/tmp/a.txt"] cfg])))
        (is (= {:op :gcp.storage.transfer-manager.core/UploadFiles :client cli :files ["/tmp/a.txt"] :config cfg}
               (tmc/->UploadFiles [cli ["/tmp/a.txt"] cfg])))))

    (testing "->DownloadBlobs"
      (let [blobs [{:blobId {:bucket "b" :name "a.txt"}}]
            cfg   {:bucketName "b" :downloadDirectory "/tmp"}]
        (is (= {:op :gcp.storage.transfer-manager.core/DownloadBlobs :blobs blobs :config cfg}
               (tmc/->DownloadBlobs [blobs cfg])))
        (is (= {:op :gcp.storage.transfer-manager.core/DownloadBlobs :client cli :blobs blobs :config cfg}
               (tmc/->DownloadBlobs [cli blobs cfg])))))))

(deftest ^:live live-upload-download-test
  (let [bucket   (str "gcp-tm-test-" (random-uuid))
        tmp-dir  (.toFile (Files/createTempDirectory "gcp-tm-test-" (make-array java.nio.file.attribute.FileAttribute 0)))
        dl-dir   (.toFile (Files/createTempDirectory "gcp-tm-dl-" (make-array java.nio.file.attribute.FileAttribute 0)))
        f1       (io/file tmp-dir "one.txt")
        f2       (io/file tmp-dir "two.txt")]
    (spit f1 "hello-one")
    (spit f2 "hello-two")
    (try
      (storage/create-bucket {:name bucket :location "US-EAST1"})
      (let [u-job (tm/upload-files [(.toPath f1) (.toPath f2)]
                                   {:bucketName bucket})
            u-results (:uploadResults u-job)]
        (is (= 2 (count u-results)))
        (is (every? #(= "SUCCESS" (:status %)) u-results))
        (let [blobs (mapv :uploadedBlob u-results)
              d-job (tm/download-blobs blobs
                                       {:bucketName        bucket
                                        :downloadDirectory (.toPath dl-dir)
                                        :stripPrefix       (str (.getAbsolutePath tmp-dir) "/")})
              d-results (:downloadResults d-job)]
          (is (= 2 (count d-results)))
          (is (every? #(= "SUCCESS" (:status %)) d-results))
          (is (= #{"hello-one" "hello-two"}
                 (into #{} (map #(slurp (.toFile ^Path (:outputDestination %)))) d-results)))))
      (finally
        (when (storage/get-bucket bucket)
          (let [blobs (storage/list-blobs bucket)]
            (when (seq blobs)
              (storage/delete-many-blobs (mapv :blobId blobs))))
          (storage/delete-bucket bucket))
        (doseq [f (reverse (file-seq tmp-dir))] (.delete f))
        (doseq [f (reverse (file-seq dl-dir))] (.delete f))))))
