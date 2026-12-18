;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AvatarConfig
  {:doc "Configures the avatar to be used in the session."
   :file-git-sha "8e8146a3a8d6d37e8fe691a6f96e7fd2b055d988"
   :fqcn "com.google.genai.types.AvatarConfig"
   :gcp.dev/certification
     {:base-seed 1797599811227
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599811227 :standard 1797599811228 :stress 1797599811229}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:16:52.154774399Z"}}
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
  {:post [(global/strict! :gcp.genai.types/AvatarConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.audioBitrateBps arg)) (assoc :audioBitrateBps
                                            (when (.isPresent (.audioBitrateBps
                                                                arg))
                                              (.get (.audioBitrateBps arg))))
      (.isPresent (.avatarName arg)) (assoc :avatarName
                                       (when (.isPresent (.avatarName arg))
                                         (.get (.avatarName arg))))
      (.isPresent (.customizedAvatar arg))
        (assoc :customizedAvatar
          (when (.isPresent (.customizedAvatar arg))
            (CustomizedAvatar/to-edn (.get (.customizedAvatar arg)))))
      (.isPresent (.videoBitrateBps arg)) (assoc :videoBitrateBps
                                            (when (.isPresent (.videoBitrateBps
                                                                arg))
                                              (.get (.videoBitrateBps arg)))))))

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