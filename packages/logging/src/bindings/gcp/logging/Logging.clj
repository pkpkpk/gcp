;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.logging.Logging
  {:doc nil
   :file-git-sha "a902eaf5d58fbeb11f473777c73b66106a87fd72"
   :fqcn "com.google.cloud.logging.Logging"
   :gcp.dev/certification
     {:base-seed 0
      :manifest "1197a708-75f2-5541-8ac3-4fcaae3ae67f"
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :reason :client
      :skipped true
      :timestamp "2026-12-30T13:22:10.811843557Z"}}
  (:refer-clojure :only
                  [case conj defn fn int into-array nth reduce-kv reduced
                   simple-keyword?])
  (:require [gcp.foreign.com.google.cloud :as cloud]
            [gcp.global :as global]
            [gcp.logging.custom.LogDestinationName :as LogDestinationName])
  (:import [com.google.cloud MonitoredResource]
           [com.google.cloud.logging Logging Logging$EntryListOption
            Logging$EntryListOption$OptionType Logging$ListOption
            Logging$ListOption$OptionType Logging$SortingField
            Logging$SortingOrder Logging$TailOption
            Logging$TailOption$OptionType Logging$WriteOption
            Logging$WriteOption$OptionType]))

(def ListOption$OptionType-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.logging/Logging.ListOption.OptionType} "PAGE_SIZE"
   "PAGE_TOKEN"])

(do (defn ^Logging$ListOption/1 ListOption-Array-from-edn
      [arg]
      (global/strict! :gcp.logging/Logging.ListOption arg :from-edn)
      (into-array Logging$ListOption
                  (reduce-kv
                    (fn [acc k v]
                      (case k
                        :pageSize (conj acc
                                        (Logging$ListOption/pageSize (int v)))
                        :pageToken (conj acc (Logging$ListOption/pageToken v))
                        acc))
                    []
                    arg)))
    (defn ^Logging$ListOption ListOption-from-edn
      [arg]
      (global/strict! :gcp.logging/Logging.ListOption arg :from-edn)
      (reduce-kv (fn [acc k v]
                   (case k
                     :pageSize (reduced (Logging$ListOption/pageSize (int v)))
                     :pageToken (reduced (Logging$ListOption/pageToken v))
                     acc))
                 nil
                 arg)))

(def ListOption-schema
  [:maybe
   {:closed true,
    :doc
      "Class for specifying options for listing sinks, monitored resources and monitored resource\ndescriptors.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.logging/Logging.ListOption}
   [:map {:closed true}
    [:pageSize
     {:optional true,
      :doc
        "Returns an option to specify the maximum number of resources returned per page."}
     :i32]
    [:pageToken
     {:optional true,
      :doc
        "Returns an option to specify the page token from which to start listing resources."}
     [:string {:min 1, :gen/max 1}]]]])

(def WriteOption$OptionType-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.logging/Logging.WriteOption.OptionType} "LOG_NAME" "RESOURCE"
   "LABELS" "LOG_DESTINATION" "AUTO_POPULATE_METADATA" "PARTIAL_SUCCESS"])

(do
  (defn ^Logging$WriteOption/1 WriteOption-Array-from-edn
    [arg]
    (global/strict! :gcp.logging/Logging.WriteOption arg :from-edn)
    (into-array
      Logging$WriteOption
      (reduce-kv
        (fn [acc k v]
          (case k
            :logName (conj acc (Logging$WriteOption/logName v))
            :resource (conj acc
                            (Logging$WriteOption/resource
                              (cloud/MonitoredResource-from-edn v)))
            :labels
              (conj acc (Logging$WriteOption/labels (global/stringify-keys v)))
            :destination (conj acc
                               (Logging$WriteOption/destination
                                 (LogDestinationName/from-edn v)))
            :autoPopulateMetadata
              (conj acc (Logging$WriteOption/autoPopulateMetadata v))
            :partialSuccess (conj acc (Logging$WriteOption/partialSuccess v))
            acc))
        []
        arg)))
  (defn ^Logging$WriteOption WriteOption-from-edn
    [arg]
    (global/strict! :gcp.logging/Logging.WriteOption arg :from-edn)
    (reduce-kv (fn [acc k v]
                 (case k
                   :logName (reduced (Logging$WriteOption/logName v))
                   :resource (reduced (Logging$WriteOption/resource
                                        (cloud/MonitoredResource-from-edn v)))
                   :labels (reduced (Logging$WriteOption/labels
                                      (global/stringify-keys v)))
                   :destination (reduced (Logging$WriteOption/destination
                                           (LogDestinationName/from-edn v)))
                   :autoPopulateMetadata
                     (reduced (Logging$WriteOption/autoPopulateMetadata v))
                   :partialSuccess (reduced (Logging$WriteOption/partialSuccess
                                              v))
                   acc))
               nil
               arg)))

(def WriteOption-schema
  [:maybe
   {:closed true,
    :doc "Class for specifying options for writing log entries.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.logging/Logging.WriteOption}
   [:map {:closed true}
    [:logName
     {:optional true,
      :doc
        "Returns an option to specify a default log name (see {@link\ncom.google.cloud.logging.LogEntry#getLogName() LogEntry#getLogName()}) for those log entries\nthat do not specify their own log name. Example: {@code syslog}."}
     [:string {:min 1, :gen/max 1}]]
    [:resource
     {:optional true,
      :doc
        "Returns an option to specify a default monitored resource (see {@link\ncom.google.cloud.logging.LogEntry#getResource() LogEntry#getResource()}) for those log\nentries that do not specify their own resource."}
     :gcp.foreign.com.google.cloud/MonitoredResource]
    [:labels
     {:optional true,
      :doc
        "Sets an option to specify (key, value) pairs that are added to the {@link\ncom.google.cloud.logging.LogEntry#getLabels() LogEntry#getLabels()} of each log entry\nwritten, except when a log entry already has a value associated to the same key."}
     [:map-of [:or simple-keyword? [:string {:min 1}]]
      [:string {:min 1, :gen/max 1}]]]
    [:destination
     {:optional true,
      :doc
        "Returns an option to specify a log destination resource path (see {@link LogDestinationName}\nfor details)"}
     :gcp.logging/LogDestinationName]
    [:autoPopulateMetadata
     {:optional true,
      :doc
        "Returns an option to opt-out automatic population of log entries metadata fields that are not\nset."}
     :boolean]
    [:partialSuccess
     {:optional true,
      :doc
        "Returns an option to set partialSuccess flag. See <a\nhref=\"https://cloud.google.com/logging/docs/reference/v2/rest/v2/entries/write#body.request_body.FIELDS.partial_success\">the\nAPI documentation</a> for more details."}
     :boolean]]])

(def SortingField-schema
  [:enum
   {:closed true,
    :doc "Fields according to which log entries can be sorted.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.logging/Logging.SortingField} "TIMESTAMP"])

(def SortingOrder-schema
  [:enum
   {:closed true,
    :doc "Sorting orders available when listing log entries.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.logging/Logging.SortingOrder} "DESCENDING" "ASCENDING"])

(def EntryListOption$OptionType-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.logging/Logging.EntryListOption.OptionType} "ORDER_BY"
   "FILTER" "ORGANIZATION" "BILLINGACCOUNT" "FOLDER"])

(do
  (defn ^Logging$EntryListOption/1 EntryListOption-Array-from-edn
    [arg]
    (global/strict! :gcp.logging/Logging.EntryListOption arg :from-edn)
    (into-array
      Logging$EntryListOption
      (reduce-kv
        (fn [acc k v]
          (case k
            :pageSize (conj acc (Logging$EntryListOption/pageSize (int v)))
            :pageToken (conj acc (Logging$EntryListOption/pageToken v))
            :sortOrder (conj acc
                             (Logging$EntryListOption/sortOrder
                               (Logging$SortingField/valueOf (nth v 0))
                               (Logging$SortingOrder/valueOf (nth v 1))))
            :filter (conj acc (Logging$EntryListOption/filter v))
            :organization (conj acc (Logging$EntryListOption/organization v))
            :billingAccount (conj acc
                                  (Logging$EntryListOption/billingAccount v))
            :folder (conj acc (Logging$EntryListOption/folder v))
            acc))
        []
        arg)))
  (defn ^Logging$EntryListOption EntryListOption-from-edn
    [arg]
    (global/strict! :gcp.logging/Logging.EntryListOption arg :from-edn)
    (reduce-kv
      (fn [acc k v]
        (case k
          :pageSize (reduced (Logging$EntryListOption/pageSize (int v)))
          :pageToken (reduced (Logging$EntryListOption/pageToken v))
          :sortOrder (reduced (Logging$EntryListOption/sortOrder
                                (Logging$SortingField/valueOf (nth v 0))
                                (Logging$SortingOrder/valueOf (nth v 1))))
          :filter (reduced (Logging$EntryListOption/filter v))
          :organization (reduced (Logging$EntryListOption/organization v))
          :billingAccount (reduced (Logging$EntryListOption/billingAccount v))
          :folder (reduced (Logging$EntryListOption/folder v))
          acc))
      nil
      arg)))

(def EntryListOption-schema
  [:maybe
   {:closed true,
    :doc "Class for specifying options for listing log entries.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.logging/Logging.EntryListOption}
   [:map {:closed true}
    [:pageSize
     {:optional true,
      :doc
        "Returns an option to specify the maximum number of log entries returned per page."}
     :i32]
    [:pageToken
     {:optional true,
      :doc
        "Returns an option to specify the page token from which to start listing log entries."}
     [:string {:min 1, :gen/max 1}]]
    [:sortOrder
     {:optional true,
      :doc
        "Returns an option to sort log entries. If not specified, log entries are sorted in ascending\n(most-recent last) order with respect to the {@link\ncom.google.cloud.logging.LogEntry#getTimestamp() LogEntry#getTimestamp()} value."}
     [:tuple [:enum {:closed true} "TIMESTAMP"]
      [:enum {:closed true} "DESCENDING" "ASCENDING"]]]
    [:filter
     {:optional true,
      :doc
        "Returns an option to specify a filter to the log entries to be listed.\n\n@see <a href= \"https://cloud.google.com/logging/docs/view/advanced_filters\">Advanced Logs\n    Filters</a>"}
     [:string {:min 1, :gen/max 1}]]
    [:organization
     {:optional true,
      :doc
        "Returns an option to specify an organization for the log entries to be listed."}
     [:string {:min 1, :gen/max 1}]]
    [:billingAccount
     {:optional true,
      :doc
        "Returns an option to specify a billingAccount for the log entries to be listed."}
     [:string {:min 1, :gen/max 1}]]
    [:folder
     {:optional true,
      :doc
        "Returns an option to specify a folder for the log entries to be listed."}
     [:string {:min 1, :gen/max 1}]]]])

(def TailOption$OptionType-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.logging/Logging.TailOption.OptionType} "FILTER" "BUFFERWINDOW"
   "PROJECT" "ORGANIZATION" "BILLINGACCOUNT" "FOLDER"])

(do
  (defn ^Logging$TailOption/1 TailOption-Array-from-edn
    [arg]
    (global/strict! :gcp.logging/Logging.TailOption arg :from-edn)
    (into-array
      Logging$TailOption
      (reduce-kv
        (fn [acc k v]
          (case k
            :filter (conj acc (Logging$TailOption/filter v))
            :bufferWindow (conj acc (Logging$TailOption/bufferWindow v))
            :organization (conj acc (Logging$TailOption/organization v))
            :billingAccount (conj acc (Logging$TailOption/billingAccount v))
            :folder (conj acc (Logging$TailOption/folder v))
            :project (conj acc (Logging$TailOption/project v))
            acc))
        []
        arg)))
  (defn ^Logging$TailOption TailOption-from-edn
    [arg]
    (global/strict! :gcp.logging/Logging.TailOption arg :from-edn)
    (reduce-kv (fn [acc k v]
                 (case k
                   :filter (reduced (Logging$TailOption/filter v))
                   :bufferWindow (reduced (Logging$TailOption/bufferWindow v))
                   :organization (reduced (Logging$TailOption/organization v))
                   :billingAccount (reduced (Logging$TailOption/billingAccount
                                              v))
                   :folder (reduced (Logging$TailOption/folder v))
                   :project (reduced (Logging$TailOption/project v))
                   acc))
               nil
               arg)))

(def TailOption-schema
  [:maybe
   {:closed true,
    :doc "Class for specifying options for tailing log entries.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.logging/Logging.TailOption}
   [:map {:closed true}
    [:filter
     {:optional true,
      :doc
        "Returns an option to specify a filter to the log entries to be tailed.\n\n@see <a href= \"https://cloud.google.com/logging/docs/view/advanced_filters\">Advanced Logs\n    Filters</a>"}
     [:string {:min 1, :gen/max 1}]]
    [:bufferWindow
     {:optional true,
      :doc
        "Returns an option to specify the amount of time to buffer log entries at the server before\nbeing returned to prevent out of order results due to late arriving log entries. Valid values\nare between 0-60000 ms. Default is 2000 ms.\n\n@see <a href=\n    \"https://developers.google.com/protocol-buffers/docs/reference/google.protobuf#google.protobuf.Duration\">Duration\n    format</a>"}
     [:string {:min 1, :gen/max 1}]]
    [:organization
     {:optional true,
      :doc
        "Returns an option to specify an organization for the log entries to be tailed."}
     [:string {:min 1, :gen/max 1}]]
    [:billingAccount
     {:optional true,
      :doc
        "Returns an option to specify a billingAccount for the log entries to be tailed."}
     [:string {:min 1, :gen/max 1}]]
    [:folder
     {:optional true,
      :doc
        "Returns an option to specify a folder for the log entries to be tailed."}
     [:string {:min 1, :gen/max 1}]]
    [:project
     {:optional true,
      :doc
        "Returns an option to specify a project for the log entries to be tailed."}
     [:string {:min 1, :gen/max 1}]]]])

(global/include-registry!
  "gcp.logging.Logging"
  {:gcp.logging/Logging.EntryListOption EntryListOption-schema,
   :gcp.logging/Logging.EntryListOption.OptionType
     EntryListOption$OptionType-schema,
   :gcp.logging/Logging.ListOption ListOption-schema,
   :gcp.logging/Logging.ListOption.OptionType ListOption$OptionType-schema,
   :gcp.logging/Logging.SortingField SortingField-schema,
   :gcp.logging/Logging.SortingOrder SortingOrder-schema,
   :gcp.logging/Logging.TailOption TailOption-schema,
   :gcp.logging/Logging.TailOption.OptionType TailOption$OptionType-schema,
   :gcp.logging/Logging.WriteOption WriteOption-schema,
   :gcp.logging/Logging.WriteOption.OptionType WriteOption$OptionType-schema})