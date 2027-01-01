;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AvatarConfig
  {:doc "Configures the avatar to be used in the session."
   :file-git-sha "8e8146a3a8d6d37e8fe691a6f96e7fd2b055d988"
   :fqcn "com.google.genai.types.AvatarConfig"
   :gcp.dev/certification
     {:base-seed 1798637225114
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225114 :standard 1798637225115 :stress 1798637225116}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.131811584Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.genai.types.CustomizedAvatar :as CustomizedAvatar]
            [gcp.global :as global])
  (:import [com.google.genai.types AvatarConfig AvatarConfig$Builder]))

(declare from-edn to-edn)

(defn ^AvatarConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/AvatarConfig arg :from-edn)
  (let [builder (AvatarConfig/builder)]
    (when (some? (get arg :audioBitrateBps))
      (.audioBitrateBps builder (int (get arg :audioBitrateBps))))
    (when (some? (get arg :avatarName))
      (.avatarName builder (get arg :avatarName)))
    (when (some? (get arg :customizedAvatar))
      (.customizedAvatar builder
                         (CustomizedAvatar/from-edn (get arg
                                                         :customizedAvatar))))
    (when (some? (get arg :videoBitrateBps))
      (.videoBitrateBps builder (int (get arg :videoBitrateBps))))
    (.build builder)))

(defn to-edn
  [^AvatarConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.audioBitrateBps arg))
                  (assoc :audioBitrateBps
                    (when (.isPresent (.audioBitrateBps arg))
                      (.get (.audioBitrateBps arg))))
                (.isPresent (.avatarName arg)) (assoc :avatarName
                                                 (when (.isPresent (.avatarName
                                                                     arg))
                                                   (.get (.avatarName arg))))
                (.isPresent (.customizedAvatar arg))
                  (assoc :customizedAvatar
                    (when (.isPresent (.customizedAvatar arg))
                      (CustomizedAvatar/to-edn (.get (.customizedAvatar arg)))))
                (.isPresent (.videoBitrateBps arg))
                  (assoc :videoBitrateBps
                    (when (.isPresent (.videoBitrateBps arg))
                      (.get (.videoBitrateBps arg)))))]
      (global/strict! :gcp.genai.types/AvatarConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Configures the avatar to be used in the session.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/AvatarConfig}
   [:audioBitrateBps
    {:optional true,
     :getter-doc "The bitrate of compressed audio.",
     :setter-doc
       "Setter for audioBitrateBps.\n\n<p>audioBitrateBps: The bitrate of compressed audio."}
    :i32]
   [:avatarName
    {:optional true,
     :getter-doc "Pre-built avatar id.",
     :setter-doc
       "Setter for avatarName.\n\n<p>avatarName: Pre-built avatar id."}
    [:string {:min 1, :gen/max 1}]]
   [:customizedAvatar
    {:optional true,
     :getter-doc "Customized avatar appearance with a reference image.",
     :setter-doc
       "Setter for customizedAvatar.\n\n<p>customizedAvatar: Customized avatar appearance with a reference image."}
    :gcp.genai.types/CustomizedAvatar]
   [:videoBitrateBps
    {:optional true,
     :getter-doc "The bitrate of compressed video output.",
     :setter-doc
       "Setter for videoBitrateBps.\n\n<p>videoBitrateBps: The bitrate of compressed video output."}
    :i32]])

(global/include-registry! "gcp.genai.types.AvatarConfig"
                          {:gcp.genai.types/AvatarConfig schema})