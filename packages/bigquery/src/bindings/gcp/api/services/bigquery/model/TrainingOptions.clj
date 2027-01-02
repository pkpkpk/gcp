;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.TrainingOptions
  {:doc
     "Options used in model training.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.TrainingOptions"
   :gcp.dev/certification
     {:base-seed 1798842818236
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798842818236 :standard 1798842818237 :stress 1798842818238}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:38.285351128Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn double get let long not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.api.services.bigquery.model.ArimaOrder :as ArimaOrder]
            [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model TrainingOptions]))

(declare from-edn to-edn)

(defn ^TrainingOptions from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/TrainingOptions
                  arg
                  :from-edn)
  (let [o (new TrainingOptions)]
    (when (some? (get arg :activationFn))
      (.setActivationFn o (get arg :activationFn)))
    (when (some? (get arg :adjustStepChanges))
      (.setAdjustStepChanges o (get arg :adjustStepChanges)))
    (when (some? (get arg :approxGlobalFeatureContrib))
      (.setApproxGlobalFeatureContrib o (get arg :approxGlobalFeatureContrib)))
    (when (some? (get arg :autoArima)) (.setAutoArima o (get arg :autoArima)))
    (when (some? (get arg :autoArimaMaxOrder))
      (.setAutoArimaMaxOrder o (long (get arg :autoArimaMaxOrder))))
    (when (some? (get arg :autoArimaMinOrder))
      (.setAutoArimaMinOrder o (long (get arg :autoArimaMinOrder))))
    (when (some? (get arg :autoClassWeights))
      (.setAutoClassWeights o (get arg :autoClassWeights)))
    (when (some? (get arg :batchSize))
      (.setBatchSize o (long (get arg :batchSize))))
    (when (some? (get arg :boosterType))
      (.setBoosterType o (get arg :boosterType)))
    (when (some? (get arg :budgetHours))
      (.setBudgetHours o (double (get arg :budgetHours))))
    (when (some? (get arg :calculatePValues))
      (.setCalculatePValues o (get arg :calculatePValues)))
    (when (some? (get arg :categoryEncodingMethod))
      (.setCategoryEncodingMethod o (get arg :categoryEncodingMethod)))
    (when (some? (get arg :cleanSpikesAndDips))
      (.setCleanSpikesAndDips o (get arg :cleanSpikesAndDips)))
    (when (some? (get arg :colorSpace))
      (.setColorSpace o (get arg :colorSpace)))
    (when (some? (get arg :colsampleBylevel))
      (.setColsampleBylevel o (double (get arg :colsampleBylevel))))
    (when (some? (get arg :colsampleBynode))
      (.setColsampleBynode o (double (get arg :colsampleBynode))))
    (when (some? (get arg :colsampleBytree))
      (.setColsampleBytree o (double (get arg :colsampleBytree))))
    (when (some? (get arg :contributionMetric))
      (.setContributionMetric o (get arg :contributionMetric)))
    (when (some? (get arg :dartNormalizeType))
      (.setDartNormalizeType o (get arg :dartNormalizeType)))
    (when (some? (get arg :dataFrequency))
      (.setDataFrequency o (get arg :dataFrequency)))
    (when (some? (get arg :dataSplitColumn))
      (.setDataSplitColumn o (get arg :dataSplitColumn)))
    (when (some? (get arg :dataSplitEvalFraction))
      (.setDataSplitEvalFraction o (double (get arg :dataSplitEvalFraction))))
    (when (some? (get arg :dataSplitMethod))
      (.setDataSplitMethod o (get arg :dataSplitMethod)))
    (when (some? (get arg :decomposeTimeSeries))
      (.setDecomposeTimeSeries o (get arg :decomposeTimeSeries)))
    (when (some? (get arg :dimensionIdColumns))
      (.setDimensionIdColumns o (seq (get arg :dimensionIdColumns))))
    (when (some? (get arg :distanceType))
      (.setDistanceType o (get arg :distanceType)))
    (when (some? (get arg :dropout))
      (.setDropout o (double (get arg :dropout))))
    (when (some? (get arg :earlyStop)) (.setEarlyStop o (get arg :earlyStop)))
    (when (some? (get arg :enableGlobalExplain))
      (.setEnableGlobalExplain o (get arg :enableGlobalExplain)))
    (when (some? (get arg :endpointIdleTtl))
      (.setEndpointIdleTtl o (get arg :endpointIdleTtl)))
    (when (some? (get arg :feedbackType))
      (.setFeedbackType o (get arg :feedbackType)))
    (when (some? (get arg :fitIntercept))
      (.setFitIntercept o (get arg :fitIntercept)))
    (when (some? (get arg :forecastLimitLowerBound))
      (.setForecastLimitLowerBound o
                                   (double (get arg :forecastLimitLowerBound))))
    (when (some? (get arg :forecastLimitUpperBound))
      (.setForecastLimitUpperBound o
                                   (double (get arg :forecastLimitUpperBound))))
    (when (some? (get arg :hiddenUnits))
      (.setHiddenUnits o (seq (get arg :hiddenUnits))))
    (when (some? (get arg :holidayRegion))
      (.setHolidayRegion o (get arg :holidayRegion)))
    (when (some? (get arg :holidayRegions))
      (.setHolidayRegions o (seq (get arg :holidayRegions))))
    (when (some? (get arg :horizon)) (.setHorizon o (long (get arg :horizon))))
    (when (some? (get arg :hparamTuningObjectives))
      (.setHparamTuningObjectives o (seq (get arg :hparamTuningObjectives))))
    (when (some? (get arg :huggingFaceModelId))
      (.setHuggingFaceModelId o (get arg :huggingFaceModelId)))
    (when (some? (get arg :includeDrift))
      (.setIncludeDrift o (get arg :includeDrift)))
    (when (some? (get arg :initialLearnRate))
      (.setInitialLearnRate o (double (get arg :initialLearnRate))))
    (when (some? (get arg :inputLabelColumns))
      (.setInputLabelColumns o (seq (get arg :inputLabelColumns))))
    (when (some? (get arg :instanceWeightColumn))
      (.setInstanceWeightColumn o (get arg :instanceWeightColumn)))
    (when (some? (get arg :integratedGradientsNumSteps))
      (.setIntegratedGradientsNumSteps
        o
        (long (get arg :integratedGradientsNumSteps))))
    (when (some? (get arg :itemColumn))
      (.setItemColumn o (get arg :itemColumn)))
    (when (some? (get arg :kmeansInitializationColumn))
      (.setKmeansInitializationColumn o (get arg :kmeansInitializationColumn)))
    (when (some? (get arg :kmeansInitializationMethod))
      (.setKmeansInitializationMethod o (get arg :kmeansInitializationMethod)))
    (when (some? (get arg :l1RegActivation))
      (.setL1RegActivation o (double (get arg :l1RegActivation))))
    (when (some? (get arg :l1Regularization))
      (.setL1Regularization o (double (get arg :l1Regularization))))
    (when (some? (get arg :l2Regularization))
      (.setL2Regularization o (double (get arg :l2Regularization))))
    (when (some? (get arg :labelClassWeights))
      (.setLabelClassWeights o
                             (global/stringify-keys (get arg
                                                         :labelClassWeights))))
    (when (some? (get arg :learnRate))
      (.setLearnRate o (double (get arg :learnRate))))
    (when (some? (get arg :learnRateStrategy))
      (.setLearnRateStrategy o (get arg :learnRateStrategy)))
    (when (some? (get arg :lossType)) (.setLossType o (get arg :lossType)))
    (when (some? (get arg :machineType))
      (.setMachineType o (get arg :machineType)))
    (when (some? (get arg :maxIterations))
      (.setMaxIterations o (long (get arg :maxIterations))))
    (when (some? (get arg :maxParallelTrials))
      (.setMaxParallelTrials o (long (get arg :maxParallelTrials))))
    (when (some? (get arg :maxReplicaCount))
      (.setMaxReplicaCount o (long (get arg :maxReplicaCount))))
    (when (some? (get arg :maxTimeSeriesLength))
      (.setMaxTimeSeriesLength o (long (get arg :maxTimeSeriesLength))))
    (when (some? (get arg :maxTreeDepth))
      (.setMaxTreeDepth o (long (get arg :maxTreeDepth))))
    (when (some? (get arg :minAprioriSupport))
      (.setMinAprioriSupport o (double (get arg :minAprioriSupport))))
    (when (some? (get arg :minRelativeProgress))
      (.setMinRelativeProgress o (double (get arg :minRelativeProgress))))
    (when (some? (get arg :minReplicaCount))
      (.setMinReplicaCount o (long (get arg :minReplicaCount))))
    (when (some? (get arg :minSplitLoss))
      (.setMinSplitLoss o (double (get arg :minSplitLoss))))
    (when (some? (get arg :minTimeSeriesLength))
      (.setMinTimeSeriesLength o (long (get arg :minTimeSeriesLength))))
    (when (some? (get arg :minTreeChildWeight))
      (.setMinTreeChildWeight o (long (get arg :minTreeChildWeight))))
    (when (some? (get arg :modelGardenModelName))
      (.setModelGardenModelName o (get arg :modelGardenModelName)))
    (when (some? (get arg :modelRegistry))
      (.setModelRegistry o (get arg :modelRegistry)))
    (when (some? (get arg :modelUri)) (.setModelUri o (get arg :modelUri)))
    (when (some? (get arg :nonSeasonalOrder))
      (.setNonSeasonalOrder o
                            (ArimaOrder/from-edn (get arg :nonSeasonalOrder))))
    (when (some? (get arg :numClusters))
      (.setNumClusters o (long (get arg :numClusters))))
    (when (some? (get arg :numFactors))
      (.setNumFactors o (long (get arg :numFactors))))
    (when (some? (get arg :numParallelTree))
      (.setNumParallelTree o (long (get arg :numParallelTree))))
    (when (some? (get arg :numPrincipalComponents))
      (.setNumPrincipalComponents o (long (get arg :numPrincipalComponents))))
    (when (some? (get arg :numTrials))
      (.setNumTrials o (long (get arg :numTrials))))
    (when (some? (get arg :optimizationStrategy))
      (.setOptimizationStrategy o (get arg :optimizationStrategy)))
    (when (some? (get arg :optimizer)) (.setOptimizer o (get arg :optimizer)))
    (when (some? (get arg :pcaExplainedVarianceRatio))
      (.setPcaExplainedVarianceRatio o
                                     (double (get arg
                                                  :pcaExplainedVarianceRatio))))
    (when (some? (get arg :pcaSolver)) (.setPcaSolver o (get arg :pcaSolver)))
    (when (some? (get arg :reservationAffinityKey))
      (.setReservationAffinityKey o (get arg :reservationAffinityKey)))
    (when (some? (get arg :reservationAffinityType))
      (.setReservationAffinityType o (get arg :reservationAffinityType)))
    (when (some? (get arg :reservationAffinityValues))
      (.setReservationAffinityValues o
                                     (seq (get arg
                                               :reservationAffinityValues))))
    (when (some? (get arg :sampledShapleyNumPaths))
      (.setSampledShapleyNumPaths o (long (get arg :sampledShapleyNumPaths))))
    (when (some? (get arg :scaleFeatures))
      (.setScaleFeatures o (get arg :scaleFeatures)))
    (when (some? (get arg :standardizeFeatures))
      (.setStandardizeFeatures o (get arg :standardizeFeatures)))
    (when (some? (get arg :subsample))
      (.setSubsample o (double (get arg :subsample))))
    (when (some? (get arg :testColumn))
      (.setIsTestColumn o (get arg :testColumn)))
    (when (some? (get arg :tfVersion)) (.setTfVersion o (get arg :tfVersion)))
    (when (some? (get arg :timeSeriesDataColumn))
      (.setTimeSeriesDataColumn o (get arg :timeSeriesDataColumn)))
    (when (some? (get arg :timeSeriesIdColumn))
      (.setTimeSeriesIdColumn o (get arg :timeSeriesIdColumn)))
    (when (some? (get arg :timeSeriesIdColumns))
      (.setTimeSeriesIdColumns o (seq (get arg :timeSeriesIdColumns))))
    (when (some? (get arg :timeSeriesLengthFraction))
      (.setTimeSeriesLengthFraction o
                                    (double (get arg
                                                 :timeSeriesLengthFraction))))
    (when (some? (get arg :timeSeriesTimestampColumn))
      (.setTimeSeriesTimestampColumn o (get arg :timeSeriesTimestampColumn)))
    (when (some? (get arg :treeMethod))
      (.setTreeMethod o (get arg :treeMethod)))
    (when (some? (get arg :trendSmoothingWindowSize))
      (.setTrendSmoothingWindowSize o
                                    (long (get arg :trendSmoothingWindowSize))))
    (when (some? (get arg :userColumn))
      (.setUserColumn o (get arg :userColumn)))
    (when (some? (get arg :vertexAiModelVersionAliases))
      (.setVertexAiModelVersionAliases
        o
        (seq (get arg :vertexAiModelVersionAliases))))
    (when (some? (get arg :walsAlpha))
      (.setWalsAlpha o (double (get arg :walsAlpha))))
    (when (some? (get arg :warmStart)) (.setWarmStart o (get arg :warmStart)))
    (when (some? (get arg :xgboostVersion))
      (.setXgboostVersion o (get arg :xgboostVersion)))
    o))

(defn to-edn
  [^TrainingOptions arg]
  (when arg
    (let [res
            (cond-> {}
              (some->> (.getActivationFn arg)
                       (not= ""))
                (assoc :activationFn (.getActivationFn arg))
              (.getAdjustStepChanges arg) (assoc :adjustStepChanges
                                            (.getAdjustStepChanges arg))
              (.getApproxGlobalFeatureContrib arg)
                (assoc :approxGlobalFeatureContrib
                  (.getApproxGlobalFeatureContrib arg))
              (.getAutoArima arg) (assoc :autoArima (.getAutoArima arg))
              (.getAutoArimaMaxOrder arg) (assoc :autoArimaMaxOrder
                                            (.getAutoArimaMaxOrder arg))
              (.getAutoArimaMinOrder arg) (assoc :autoArimaMinOrder
                                            (.getAutoArimaMinOrder arg))
              (.getAutoClassWeights arg) (assoc :autoClassWeights
                                           (.getAutoClassWeights arg))
              (.getBatchSize arg) (assoc :batchSize (.getBatchSize arg))
              (some->> (.getBoosterType arg)
                       (not= ""))
                (assoc :boosterType (.getBoosterType arg))
              (.getBudgetHours arg) (assoc :budgetHours (.getBudgetHours arg))
              (.getCalculatePValues arg) (assoc :calculatePValues
                                           (.getCalculatePValues arg))
              (some->> (.getCategoryEncodingMethod arg)
                       (not= ""))
                (assoc :categoryEncodingMethod (.getCategoryEncodingMethod arg))
              (.getCleanSpikesAndDips arg) (assoc :cleanSpikesAndDips
                                             (.getCleanSpikesAndDips arg))
              (some->> (.getColorSpace arg)
                       (not= ""))
                (assoc :colorSpace (.getColorSpace arg))
              (.getColsampleBylevel arg) (assoc :colsampleBylevel
                                           (.getColsampleBylevel arg))
              (.getColsampleBynode arg) (assoc :colsampleBynode
                                          (.getColsampleBynode arg))
              (.getColsampleBytree arg) (assoc :colsampleBytree
                                          (.getColsampleBytree arg))
              (some->> (.getContributionMetric arg)
                       (not= ""))
                (assoc :contributionMetric (.getContributionMetric arg))
              (some->> (.getDartNormalizeType arg)
                       (not= ""))
                (assoc :dartNormalizeType (.getDartNormalizeType arg))
              (some->> (.getDataFrequency arg)
                       (not= ""))
                (assoc :dataFrequency (.getDataFrequency arg))
              (some->> (.getDataSplitColumn arg)
                       (not= ""))
                (assoc :dataSplitColumn (.getDataSplitColumn arg))
              (.getDataSplitEvalFraction arg) (assoc :dataSplitEvalFraction
                                                (.getDataSplitEvalFraction arg))
              (some->> (.getDataSplitMethod arg)
                       (not= ""))
                (assoc :dataSplitMethod (.getDataSplitMethod arg))
              (.getDecomposeTimeSeries arg) (assoc :decomposeTimeSeries
                                              (.getDecomposeTimeSeries arg))
              (seq (.getDimensionIdColumns arg))
                (assoc :dimensionIdColumns (seq (.getDimensionIdColumns arg)))
              (some->> (.getDistanceType arg)
                       (not= ""))
                (assoc :distanceType (.getDistanceType arg))
              (.getDropout arg) (assoc :dropout (.getDropout arg))
              (.getEarlyStop arg) (assoc :earlyStop (.getEarlyStop arg))
              (.getEnableGlobalExplain arg) (assoc :enableGlobalExplain
                                              (.getEnableGlobalExplain arg))
              (some->> (.getEndpointIdleTtl arg)
                       (not= ""))
                (assoc :endpointIdleTtl (.getEndpointIdleTtl arg))
              (some->> (.getFeedbackType arg)
                       (not= ""))
                (assoc :feedbackType (.getFeedbackType arg))
              (.getFitIntercept arg) (assoc :fitIntercept
                                       (.getFitIntercept arg))
              (.getForecastLimitLowerBound arg) (assoc :forecastLimitLowerBound
                                                  (.getForecastLimitLowerBound
                                                    arg))
              (.getForecastLimitUpperBound arg) (assoc :forecastLimitUpperBound
                                                  (.getForecastLimitUpperBound
                                                    arg))
              (seq (.getHiddenUnits arg)) (assoc :hiddenUnits
                                            (seq (.getHiddenUnits arg)))
              (some->> (.getHolidayRegion arg)
                       (not= ""))
                (assoc :holidayRegion (.getHolidayRegion arg))
              (seq (.getHolidayRegions arg)) (assoc :holidayRegions
                                               (seq (.getHolidayRegions arg)))
              (.getHorizon arg) (assoc :horizon (.getHorizon arg))
              (seq (.getHparamTuningObjectives arg))
                (assoc :hparamTuningObjectives
                  (seq (.getHparamTuningObjectives arg)))
              (some->> (.getHuggingFaceModelId arg)
                       (not= ""))
                (assoc :huggingFaceModelId (.getHuggingFaceModelId arg))
              (.getIncludeDrift arg) (assoc :includeDrift
                                       (.getIncludeDrift arg))
              (.getInitialLearnRate arg) (assoc :initialLearnRate
                                           (.getInitialLearnRate arg))
              (seq (.getInputLabelColumns arg))
                (assoc :inputLabelColumns (seq (.getInputLabelColumns arg)))
              (some->> (.getInstanceWeightColumn arg)
                       (not= ""))
                (assoc :instanceWeightColumn (.getInstanceWeightColumn arg))
              (.getIntegratedGradientsNumSteps arg)
                (assoc :integratedGradientsNumSteps
                  (.getIntegratedGradientsNumSteps arg))
              (some->> (.getItemColumn arg)
                       (not= ""))
                (assoc :itemColumn (.getItemColumn arg))
              (some->> (.getKmeansInitializationColumn arg)
                       (not= ""))
                (assoc :kmeansInitializationColumn
                  (.getKmeansInitializationColumn arg))
              (some->> (.getKmeansInitializationMethod arg)
                       (not= ""))
                (assoc :kmeansInitializationMethod
                  (.getKmeansInitializationMethod arg))
              (.getL1RegActivation arg) (assoc :l1RegActivation
                                          (.getL1RegActivation arg))
              (.getL1Regularization arg) (assoc :l1Regularization
                                           (.getL1Regularization arg))
              (.getL2Regularization arg) (assoc :l2Regularization
                                           (.getL2Regularization arg))
              (seq (.getLabelClassWeights arg))
                (assoc :labelClassWeights
                  (global/keywordize-keys (.getLabelClassWeights arg)))
              (.getLearnRate arg) (assoc :learnRate (.getLearnRate arg))
              (some->> (.getLearnRateStrategy arg)
                       (not= ""))
                (assoc :learnRateStrategy (.getLearnRateStrategy arg))
              (some->> (.getLossType arg)
                       (not= ""))
                (assoc :lossType (.getLossType arg))
              (some->> (.getMachineType arg)
                       (not= ""))
                (assoc :machineType (.getMachineType arg))
              (.getMaxIterations arg) (assoc :maxIterations
                                        (.getMaxIterations arg))
              (.getMaxParallelTrials arg) (assoc :maxParallelTrials
                                            (.getMaxParallelTrials arg))
              (.getMaxReplicaCount arg) (assoc :maxReplicaCount
                                          (.getMaxReplicaCount arg))
              (.getMaxTimeSeriesLength arg) (assoc :maxTimeSeriesLength
                                              (.getMaxTimeSeriesLength arg))
              (.getMaxTreeDepth arg) (assoc :maxTreeDepth
                                       (.getMaxTreeDepth arg))
              (.getMinAprioriSupport arg) (assoc :minAprioriSupport
                                            (.getMinAprioriSupport arg))
              (.getMinRelativeProgress arg) (assoc :minRelativeProgress
                                              (.getMinRelativeProgress arg))
              (.getMinReplicaCount arg) (assoc :minReplicaCount
                                          (.getMinReplicaCount arg))
              (.getMinSplitLoss arg) (assoc :minSplitLoss
                                       (.getMinSplitLoss arg))
              (.getMinTimeSeriesLength arg) (assoc :minTimeSeriesLength
                                              (.getMinTimeSeriesLength arg))
              (.getMinTreeChildWeight arg) (assoc :minTreeChildWeight
                                             (.getMinTreeChildWeight arg))
              (some->> (.getModelGardenModelName arg)
                       (not= ""))
                (assoc :modelGardenModelName (.getModelGardenModelName arg))
              (some->> (.getModelRegistry arg)
                       (not= ""))
                (assoc :modelRegistry (.getModelRegistry arg))
              (some->> (.getModelUri arg)
                       (not= ""))
                (assoc :modelUri (.getModelUri arg))
              (.getNonSeasonalOrder arg) (assoc :nonSeasonalOrder
                                           (ArimaOrder/to-edn
                                             (.getNonSeasonalOrder arg)))
              (.getNumClusters arg) (assoc :numClusters (.getNumClusters arg))
              (.getNumFactors arg) (assoc :numFactors (.getNumFactors arg))
              (.getNumParallelTree arg) (assoc :numParallelTree
                                          (.getNumParallelTree arg))
              (.getNumPrincipalComponents arg)
                (assoc :numPrincipalComponents (.getNumPrincipalComponents arg))
              (.getNumTrials arg) (assoc :numTrials (.getNumTrials arg))
              (some->> (.getOptimizationStrategy arg)
                       (not= ""))
                (assoc :optimizationStrategy (.getOptimizationStrategy arg))
              (some->> (.getOptimizer arg)
                       (not= ""))
                (assoc :optimizer (.getOptimizer arg))
              (.getPcaExplainedVarianceRatio arg)
                (assoc :pcaExplainedVarianceRatio
                  (.getPcaExplainedVarianceRatio arg))
              (some->> (.getPcaSolver arg)
                       (not= ""))
                (assoc :pcaSolver (.getPcaSolver arg))
              (some->> (.getReservationAffinityKey arg)
                       (not= ""))
                (assoc :reservationAffinityKey (.getReservationAffinityKey arg))
              (some->> (.getReservationAffinityType arg)
                       (not= ""))
                (assoc :reservationAffinityType
                  (.getReservationAffinityType arg))
              (seq (.getReservationAffinityValues arg))
                (assoc :reservationAffinityValues
                  (seq (.getReservationAffinityValues arg)))
              (.getSampledShapleyNumPaths arg)
                (assoc :sampledShapleyNumPaths (.getSampledShapleyNumPaths arg))
              (.getScaleFeatures arg) (assoc :scaleFeatures
                                        (.getScaleFeatures arg))
              (.getStandardizeFeatures arg) (assoc :standardizeFeatures
                                              (.getStandardizeFeatures arg))
              (.getSubsample arg) (assoc :subsample (.getSubsample arg))
              (some->> (.getIsTestColumn arg)
                       (not= ""))
                (assoc :testColumn (.getIsTestColumn arg))
              (some->> (.getTfVersion arg)
                       (not= ""))
                (assoc :tfVersion (.getTfVersion arg))
              (some->> (.getTimeSeriesDataColumn arg)
                       (not= ""))
                (assoc :timeSeriesDataColumn (.getTimeSeriesDataColumn arg))
              (some->> (.getTimeSeriesIdColumn arg)
                       (not= ""))
                (assoc :timeSeriesIdColumn (.getTimeSeriesIdColumn arg))
              (seq (.getTimeSeriesIdColumns arg))
                (assoc :timeSeriesIdColumns (seq (.getTimeSeriesIdColumns arg)))
              (.getTimeSeriesLengthFraction arg)
                (assoc :timeSeriesLengthFraction
                  (.getTimeSeriesLengthFraction arg))
              (some->> (.getTimeSeriesTimestampColumn arg)
                       (not= ""))
                (assoc :timeSeriesTimestampColumn
                  (.getTimeSeriesTimestampColumn arg))
              (some->> (.getTreeMethod arg)
                       (not= ""))
                (assoc :treeMethod (.getTreeMethod arg))
              (.getTrendSmoothingWindowSize arg)
                (assoc :trendSmoothingWindowSize
                  (.getTrendSmoothingWindowSize arg))
              (some->> (.getUserColumn arg)
                       (not= ""))
                (assoc :userColumn (.getUserColumn arg))
              (seq (.getVertexAiModelVersionAliases arg))
                (assoc :vertexAiModelVersionAliases
                  (seq (.getVertexAiModelVersionAliases arg)))
              (.getWalsAlpha arg) (assoc :walsAlpha (.getWalsAlpha arg))
              (.getWarmStart arg) (assoc :warmStart (.getWarmStart arg))
              (some->> (.getXgboostVersion arg)
                       (not= ""))
                (assoc :xgboostVersion (.getXgboostVersion arg)))]
      (global/strict! :gcp.api.services.bigquery.model/TrainingOptions
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Options used in model training.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/TrainingOptions}
   [:activationFn
    {:optional true, :doc "Activation function of the neural nets."}
    [:string {:min 1, :gen/max 1}]]
   [:adjustStepChanges
    {:optional true,
     :doc
       "If true, detect step changes and make data adjustment in the input time series."}
    :boolean]
   [:approxGlobalFeatureContrib
    {:optional true,
     :doc
       "Whether to use approximate feature contribution method in XGBoost model explanation for global\nexplain."}
    :boolean]
   [:autoArima {:optional true, :doc "Whether to enable auto ARIMA or not."}
    :boolean]
   [:autoArimaMaxOrder
    {:optional true, :doc "The max value of the sum of non-seasonal p and q."}
    :i64]
   [:autoArimaMinOrder
    {:optional true, :doc "The min value of the sum of non-seasonal p and q."}
    :i64]
   [:autoClassWeights
    {:optional true,
     :doc
       "Whether to calculate class weights automatically based on the popularity of each label."}
    :boolean]
   [:batchSize {:optional true, :doc "Batch size for dnn models."} :i64]
   [:boosterType {:optional true, :doc "Booster type for boosted tree models."}
    [:string {:min 1, :gen/max 1}]]
   [:budgetHours {:optional true, :doc "Budget in hours for AutoML training."}
    :f64]
   [:calculatePValues
    {:optional true,
     :doc
       "Whether or not p-value test should be computed for this model. Only available for linear and\nlogistic regression models."}
    :boolean]
   [:categoryEncodingMethod
    {:optional true, :doc "Categorical feature encoding method."}
    [:string {:min 1, :gen/max 1}]]
   [:cleanSpikesAndDips
    {:optional true,
     :doc "If true, clean spikes and dips in the input time series."} :boolean]
   [:colorSpace
    {:optional true,
     :doc
       "Enums for color space, used for processing images in Object Table. See more details at\nhttps://www.tensorflow.org/io/tutorials/colorspace."}
    [:string {:min 1, :gen/max 1}]]
   [:colsampleBylevel
    {:optional true,
     :doc "Subsample ratio of columns for each level for boosted tree models."}
    :f64]
   [:colsampleBynode
    {:optional true,
     :doc
       "Subsample ratio of columns for each node(split) for boosted tree models."}
    :f64]
   [:colsampleBytree
    {:optional true,
     :doc
       "Subsample ratio of columns when constructing each tree for boosted tree models."}
    :f64]
   [:contributionMetric
    {:optional true,
     :doc
       "The contribution metric. Applies to contribution analysis models. Allowed formats supported are\nfor summable and summable ratio contribution metrics. These include expressions such as\n`SUM(x)` or `SUM(x)/SUM(y)`, where x and y are column names from the base table."}
    [:string {:min 1, :gen/max 1}]]
   [:dartNormalizeType
    {:optional true,
     :doc
       "Type of normalization algorithm for boosted tree models using dart booster."}
    [:string {:min 1, :gen/max 1}]]
   [:dataFrequency {:optional true, :doc "The data frequency of a time series."}
    [:string {:min 1, :gen/max 1}]]
   [:dataSplitColumn
    {:optional true,
     :doc
       "The column to split data with. This column won't be used as a feature. 1. When\ndata_split_method is CUSTOM, the corresponding column should be boolean. The rows with true\nvalue tag are eval data, and the false are training data. 2. When data_split_method is SEQ, the\nfirst DATA_SPLIT_EVAL_FRACTION rows (from smallest to largest) in the corresponding column are\nused as training data, and the rest are eval data. It respects the order in Orderable data\ntypes: https://cloud.google.com/bigquery/docs/reference/standard-sql/data-\ntypes#data_type_properties"}
    [:string {:min 1, :gen/max 1}]]
   [:dataSplitEvalFraction
    {:optional true,
     :doc
       "The fraction of evaluation data over the whole input data. The rest of data will be used as\ntraining data. The format should be double. Accurate to two decimal places. Default value is\n0.2."}
    :f64]
   [:dataSplitMethod
    {:optional true,
     :doc "The data split type for training and evaluation, e.g. RANDOM."}
    [:string {:min 1, :gen/max 1}]]
   [:decomposeTimeSeries
    {:optional true,
     :doc "If true, perform decompose time series and save the results."}
    :boolean]
   [:dimensionIdColumns
    {:optional true,
     :doc
       "Optional. Names of the columns to slice on. Applies to contribution analysis models."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:distanceType {:optional true, :doc "Distance type for clustering models."}
    [:string {:min 1, :gen/max 1}]]
   [:dropout {:optional true, :doc "Dropout probability for dnn models."} :f64]
   [:earlyStop
    {:optional true,
     :doc
       "Whether to stop early when the loss doesn't improve significantly any more (compared to\nmin_relative_progress). Used only for iterative training algorithms."}
    :boolean]
   [:enableGlobalExplain
    {:optional true, :doc "If true, enable global explanation during training."}
    :boolean]
   [:endpointIdleTtl
    {:optional true,
     :doc
       "The idle TTL of the endpoint before the resources get destroyed. The default value is 6.5\nhours."}
    [:string {:min 1, :gen/max 1}]]
   [:feedbackType
    {:optional true,
     :doc
       "Feedback type that specifies which algorithm to run for matrix factorization."}
    [:string {:min 1, :gen/max 1}]]
   [:fitIntercept
    {:optional true,
     :doc "Whether the model should include intercept during model training."}
    :boolean]
   [:forecastLimitLowerBound
    {:optional true,
     :doc
       "The forecast limit lower bound that was used during ARIMA model training with limits. To see\nmore details of the algorithm: https://otexts.com/fpp2/limits.html"}
    :f64]
   [:forecastLimitUpperBound
    {:optional true,
     :doc
       "The forecast limit upper bound that was used during ARIMA model training with limits."}
    :f64]
   [:hiddenUnits {:optional true, :doc "Hidden units for dnn models."}
    [:sequential {:min 1, :gen/max 2} :i64]]
   [:holidayRegion
    {:optional true,
     :doc
       "The geographical region based on which the holidays are considered in time series modeling. If\na valid value is specified, then holiday effects modeling is enabled."}
    [:string {:min 1, :gen/max 1}]]
   [:holidayRegions
    {:optional true,
     :doc
       "A list of geographical regions that are used for time series modeling."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:horizon
    {:optional true,
     :doc "The number of periods ahead that need to be forecasted."} :i64]
   [:hparamTuningObjectives
    {:optional true,
     :doc "The target evaluation metrics to optimize the hyperparameters for."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:huggingFaceModelId
    {:optional true,
     :doc
       "The id of a Hugging Face model. For example, `google/gemma-2-2b-it`."}
    [:string {:min 1, :gen/max 1}]]
   [:includeDrift
    {:optional true, :doc "Include drift when fitting an ARIMA model."}
    :boolean]
   [:initialLearnRate
    {:optional true,
     :doc
       "Specifies the initial learning rate for the line search learn rate strategy."}
    :f64]
   [:inputLabelColumns
    {:optional true, :doc "Name of input label columns in training data."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:instanceWeightColumn
    {:optional true,
     :doc
       "Name of the instance weight column for training data. This column isn't be used as a feature."}
    [:string {:min 1, :gen/max 1}]]
   [:integratedGradientsNumSteps
    {:optional true,
     :doc
       "Number of integral steps for the integrated gradients explain method."}
    :i64]
   [:itemColumn
    {:optional true,
     :doc "Item column specified for matrix factorization models."}
    [:string {:min 1, :gen/max 1}]]
   [:kmeansInitializationColumn
    {:optional true,
     :doc
       "The column used to provide the initial centroids for kmeans algorithm when\nkmeans_initialization_method is CUSTOM."}
    [:string {:min 1, :gen/max 1}]]
   [:kmeansInitializationMethod
    {:optional true,
     :doc "The method used to initialize the centroids for kmeans algorithm."}
    [:string {:min 1, :gen/max 1}]]
   [:l1RegActivation
    {:optional true, :doc "L1 regularization coefficient to activations."} :f64]
   [:l1Regularization {:optional true, :doc "L1 regularization coefficient."}
    :f64]
   [:l2Regularization {:optional true, :doc "L2 regularization coefficient."}
    :f64]
   [:labelClassWeights
    {:optional true,
     :doc
       "Weights associated with each label class, for rebalancing the training data. Only applicable\nfor classification models."}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :f64]]
   [:learnRate
    {:optional true,
     :doc
       "Learning rate in training. Used only for iterative training algorithms."}
    :f64]
   [:learnRateStrategy
    {:optional true,
     :doc "The strategy to determine learn rate for the current iteration."}
    [:string {:min 1, :gen/max 1}]]
   [:lossType
    {:optional true, :doc "Type of loss function used during training run."}
    [:string {:min 1, :gen/max 1}]]
   [:machineType
    {:optional true,
     :doc "The type of the machine used to deploy and serve the model."}
    [:string {:min 1, :gen/max 1}]]
   [:maxIterations
    {:optional true,
     :doc
       "The maximum number of iterations in training. Used only for iterative training algorithms."}
    :i64]
   [:maxParallelTrials
    {:optional true, :doc "Maximum number of trials to run in parallel."} :i64]
   [:maxReplicaCount
    {:optional true,
     :doc
       "The maximum number of machine replicas that will be deployed on an endpoint. The default value\nis equal to min_replica_count."}
    :i64]
   [:maxTimeSeriesLength
    {:optional true,
     :doc
       "The maximum number of time points in a time series that can be used in modeling the trend\ncomponent of the time series. Don't use this option with the `timeSeriesLengthFraction` or\n`minTimeSeriesLength` options."}
    :i64]
   [:maxTreeDepth
    {:optional true, :doc "Maximum depth of a tree for boosted tree models."}
    :i64]
   [:minAprioriSupport
    {:optional true,
     :doc
       "The apriori support minimum. Applies to contribution analysis models."}
    :f64]
   [:minRelativeProgress
    {:optional true,
     :doc
       "When early_stop is true, stops training when accuracy improvement is less than\n'min_relative_progress'. Used only for iterative training algorithms."}
    :f64]
   [:minReplicaCount
    {:optional true,
     :doc
       "The minimum number of machine replicas that will be always deployed on an endpoint. This value\nmust be greater than or equal to 1. The default value is 1."}
    :i64]
   [:minSplitLoss
    {:optional true, :doc "Minimum split loss for boosted tree models."} :f64]
   [:minTimeSeriesLength
    {:optional true,
     :doc
       "The minimum number of time points in a time series that are used in modeling the trend\ncomponent of the time series. If you use this option you must also set the\n`timeSeriesLengthFraction` option. This training option ensures that enough time points are\navailable when you use `timeSeriesLengthFraction` in trend modeling. This is particularly\nimportant when forecasting multiple time series in a single query using `timeSeriesIdColumn`.\nIf the total number of time points is less than the `minTimeSeriesLength` value, then the query\nuses all available time points."}
    :i64]
   [:minTreeChildWeight
    {:optional true,
     :doc
       "Minimum sum of instance weight needed in a child for boosted tree models."}
    :i64]
   [:modelGardenModelName
    {:optional true,
     :doc
       "The name of a Vertex model garden publisher model. Format is\n`publishers/{publisher}/models/{model}@{optional_version_id}`."}
    [:string {:min 1, :gen/max 1}]]
   [:modelRegistry {:optional true, :doc "The model registry."}
    [:string {:min 1, :gen/max 1}]]
   [:modelUri
    {:optional true,
     :doc
       "Google Cloud Storage URI from which the model was imported. Only applicable for imported\nmodels."}
    [:string {:min 1, :gen/max 1}]]
   [:nonSeasonalOrder
    {:optional true,
     :doc
       "A specification of the non-seasonal part of the ARIMA model: the three components (p, d, q) are\nthe AR order, the degree of differencing, and the MA order."}
    :gcp.api.services.bigquery.model/ArimaOrder]
   [:numClusters
    {:optional true, :doc "Number of clusters for clustering models."} :i64]
   [:numFactors
    {:optional true,
     :doc "Num factors specified for matrix factorization models."} :i64]
   [:numParallelTree
    {:optional true,
     :doc
       "Number of parallel trees constructed during each iteration for boosted tree models."}
    :i64]
   [:numPrincipalComponents
    {:optional true,
     :doc
       "Number of principal components to keep in the PCA model. Must be <= the number of features."}
    :i64]
   [:numTrials
    {:optional true,
     :doc "Number of trials to run this hyperparameter tuning job."} :i64]
   [:optimizationStrategy
    {:optional true,
     :doc "Optimization strategy for training linear regression models."}
    [:string {:min 1, :gen/max 1}]]
   [:optimizer
    {:optional true, :doc "Optimizer used for training the neural nets."}
    [:string {:min 1, :gen/max 1}]]
   [:pcaExplainedVarianceRatio
    {:optional true,
     :doc
       "The minimum ratio of cumulative explained variance that needs to be given by the PCA model."}
    :f64]
   [:pcaSolver {:optional true, :doc "The solver for PCA."}
    [:string {:min 1, :gen/max 1}]]
   [:reservationAffinityKey
    {:optional true,
     :doc
       "Corresponds to the label key of a reservation resource used by Vertex AI. To target a\nSPECIFIC_RESERVATION by name, use `compute.googleapis.com/reservation-name` as the key and\nspecify the name of your reservation as its value."}
    [:string {:min 1, :gen/max 1}]]
   [:reservationAffinityType
    {:optional true,
     :doc
       "Specifies the reservation affinity type used to configure a Vertex AI resource. The default\nvalue is `NO_RESERVATION`."}
    [:string {:min 1, :gen/max 1}]]
   [:reservationAffinityValues
    {:optional true,
     :doc
       "Corresponds to the label values of a reservation resource used by Vertex AI. This must be the\nfull resource name of the reservation or reservation block."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:sampledShapleyNumPaths
    {:optional true,
     :doc "Number of paths for the sampled Shapley explain method."} :i64]
   [:scaleFeatures
    {:optional true,
     :doc
       "If true, scale the feature values by dividing the feature standard deviation. Currently only\napply to PCA."}
    :boolean]
   [:standardizeFeatures
    {:optional true,
     :doc "Whether to standardize numerical features. Default to true."}
    :boolean]
   [:subsample
    {:optional true,
     :doc
       "Subsample fraction of the training data to grow tree to prevent overfitting for boosted tree\nmodels."}
    :f64]
   [:testColumn
    {:optional true,
     :doc
       "Name of the column used to determine the rows corresponding to control and test. Applies to\ncontribution analysis models."}
    [:string {:min 1, :gen/max 1}]]
   [:tfVersion
    {:optional true,
     :doc
       "Based on the selected TF version, the corresponding docker image is used to train external\nmodels."}
    [:string {:min 1, :gen/max 1}]]
   [:timeSeriesDataColumn
    {:optional true,
     :doc "Column to be designated as time series data for ARIMA model."}
    [:string {:min 1, :gen/max 1}]]
   [:timeSeriesIdColumn
    {:optional true,
     :doc
       "The time series id column that was used during ARIMA model training."}
    [:string {:min 1, :gen/max 1}]]
   [:timeSeriesIdColumns
    {:optional true,
     :doc
       "The time series id columns that were used during ARIMA model training."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:timeSeriesLengthFraction
    {:optional true,
     :doc
       "The fraction of the interpolated length of the time series that's used to model the time series\ntrend component. All of the time points of the time series are used to model the non-trend\ncomponent. This training option accelerates modeling training without sacrificing much\nforecasting accuracy. You can use this option with `minTimeSeriesLength` but not with\n`maxTimeSeriesLength`."}
    :f64]
   [:timeSeriesTimestampColumn
    {:optional true,
     :doc "Column to be designated as time series timestamp for ARIMA model."}
    [:string {:min 1, :gen/max 1}]]
   [:treeMethod
    {:optional true,
     :doc "Tree construction algorithm for boosted tree models."}
    [:string {:min 1, :gen/max 1}]]
   [:trendSmoothingWindowSize
    {:optional true,
     :doc
       "Smoothing window size for the trend component. When a positive value is specified, a center\nmoving average smoothing is applied on the history trend. When the smoothing window is out of\nthe boundary at the beginning or the end of the trend, the first element or the last element is\npadded to fill the smoothing window before the average is applied."}
    :i64]
   [:userColumn
    {:optional true,
     :doc "User column specified for matrix factorization models."}
    [:string {:min 1, :gen/max 1}]]
   [:vertexAiModelVersionAliases
    {:optional true,
     :doc
       "The version aliases to apply in Vertex AI model registry. Always overwrite if the version\naliases exists in a existing model."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:walsAlpha
    {:optional true,
     :doc
       "Hyperparameter for matrix factoration when implicit feedback type is specified."}
    :f64]
   [:warmStart
    {:optional true, :doc "Whether to train a model from the last checkpoint."}
    :boolean]
   [:xgboostVersion
    {:optional true,
     :doc "User-selected XGBoost versions for training of XGBoost models."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.api.services.bigquery.model.TrainingOptions"
                          {:gcp.api.services.bigquery.model/TrainingOptions
                             schema})