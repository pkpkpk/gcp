;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LiveServerSessionResumptionUpdate
  {:doc
     "Update of the session resumption state.\n\n<p>Only sent if `session_resumption` was set in the connection config."
   :file-git-sha "88f6e069a97c2f6115e2e3f0cecbd8a393d026bb"
   :fqcn "com.google.genai.types.LiveServerSessionResumptionUpdate"
   :gcp.dev/certification
     {:base-seed 1798637241170
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637241170 :standard 1798637241171 :stress 1798637241172}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:21.174015215Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let long some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types LiveServerSessionResumptionUpdate
            LiveServerSessionResumptionUpdate$Builder]))

(declare from-edn to-edn)

(defn ^LiveServerSessionResumptionUpdate from-edn
  [arg]
  (global/strict! :gcp.genai.types/LiveServerSessionResumptionUpdate
                  arg
                  :from-edn)
  (let [builder (LiveServerSessionResumptionUpdate/builder)]
    (when (some? (get arg :lastConsumedClientMessageIndex))
      (.lastConsumedClientMessageIndex
        builder
        (long (get arg :lastConsumedClientMessageIndex))))
    (when (some? (get arg :newHandle))
      (.newHandle builder (get arg :newHandle)))
    (when (some? (get arg :resumable))
      (.resumable builder (get arg :resumable)))
    (.build builder)))

(defn to-edn
  [^LiveServerSessionResumptionUpdate arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.lastConsumedClientMessageIndex arg))
                  (assoc :lastConsumedClientMessageIndex
                    (when (.isPresent (.lastConsumedClientMessageIndex arg))
                      (.get (.lastConsumedClientMessageIndex arg))))
                (.isPresent (.newHandle arg)) (assoc :newHandle
                                                (when (.isPresent (.newHandle
                                                                    arg))
                                                  (.get (.newHandle arg))))
                (.isPresent (.resumable arg)) (assoc :resumable
                                                (when (.isPresent (.resumable
                                                                    arg))
                                                  (.get (.resumable arg)))))]
      (global/strict! :gcp.genai.types/LiveServerSessionResumptionUpdate
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Update of the session resumption state.\n\n<p>Only sent if `session_resumption` was set in the connection config.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LiveServerSessionResumptionUpdate}
   [:lastConsumedClientMessageIndex
    {:optional true,
     :getter-doc
       "Index of last message sent by client that is included in state represented by this\nSessionResumptionToken. Only sent when `SessionResumptionConfig.transparent` is set.\n\n<p>Presence of this index allows users to transparently reconnect and avoid issue of losing\nsome part of realtime audio input/video. If client wishes to temporarily disconnect (for\nexample as result of receiving GoAway) they can do it without losing state by buffering\nmessages sent since last `SessionResumptionTokenUpdate`. This field will enable them to limit\nbuffering (avoid keeping all requests in RAM).\n\n<p>Note: This should not be used for when resuming a session at some time later -- in those\ncases partial audio and video frames are likely not needed.",
     :setter-doc
       "Setter for lastConsumedClientMessageIndex.\n\n<p>lastConsumedClientMessageIndex: Index of last message sent by client that is included in\nstate represented by this SessionResumptionToken. Only sent when\n`SessionResumptionConfig.transparent` is set.\n\n<p>Presence of this index allows users to transparently reconnect and avoid issue of losing\nsome part of realtime audio input/video. If client wishes to temporarily disconnect (for\nexample as result of receiving GoAway) they can do it without losing state by buffering\nmessages sent since last `SessionResumptionTokenUpdate`. This field will enable them to limit\nbuffering (avoid keeping all requests in RAM).\n\n<p>Note: This should not be used for when resuming a session at some time later -- in those\ncases partial audio and video frames are likely not needed."}
    :i64]
   [:newHandle
    {:optional true,
     :getter-doc
       "New handle that represents state that can be resumed. Empty if `resumable`=false.",
     :setter-doc
       "Setter for newHandle.\n\n<p>newHandle: New handle that represents state that can be resumed. Empty if\n`resumable`=false."}
    [:string {:min 1, :gen/max 1}]]
   [:resumable
    {:optional true,
     :getter-doc
       "True if session can be resumed at this point. It might be not possible to resume session at\nsome points. In that case we send update empty new_handle and resumable=false. Example of such\ncase could be model executing function calls or just generating. Resuming session (using\nprevious session token) in such state will result in some data loss.",
     :setter-doc
       "Setter for resumable.\n\n<p>resumable: True if session can be resumed at this point. It might be not possible to\nresume session at some points. In that case we send update empty new_handle and\nresumable=false. Example of such case could be model executing function calls or just\ngenerating. Resuming session (using previous session token) in such state will result in some\ndata loss."}
    :boolean]])

(global/include-registry! "gcp.genai.types.LiveServerSessionResumptionUpdate"
                          {:gcp.genai.types/LiveServerSessionResumptionUpdate
                             schema})