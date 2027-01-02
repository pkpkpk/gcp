;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingChunkWeb
  {:doc
     "A `Web` chunk is a piece of evidence that comes from a web page. It contains the URI of the web\npage, the title of the page, and the domain of the page. This is used to provide the user with a\nlink to the source of the information."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.GroundingChunkWeb"
   :gcp.dev/certification
     {:base-seed 1798842848213
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842848213 :standard 1798842848214 :stress 1798842848215}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:08.217840761Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types GroundingChunkWeb
            GroundingChunkWeb$Builder]))

(declare from-edn to-edn)

(defn ^GroundingChunkWeb from-edn
  [arg]
  (global/strict! :gcp.genai.types/GroundingChunkWeb arg :from-edn)
  (let [builder (GroundingChunkWeb/builder)]
    (when (some? (get arg :domain)) (.domain builder (get arg :domain)))
    (when (some? (get arg :title)) (.title builder (get arg :title)))
    (when (some? (get arg :uri)) (.uri builder (get arg :uri)))
    (.build builder)))

(defn to-edn
  [^GroundingChunkWeb arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.domain arg)) (assoc :domain
                                             (when (.isPresent (.domain arg))
                                               (.get (.domain arg))))
                (.isPresent (.title arg)) (assoc :title
                                            (when (.isPresent (.title arg))
                                              (.get (.title arg))))
                (.isPresent (.uri arg)) (assoc :uri
                                          (when (.isPresent (.uri arg))
                                            (.get (.uri arg)))))]
      (global/strict! :gcp.genai.types/GroundingChunkWeb res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A `Web` chunk is a piece of evidence that comes from a web page. It contains the URI of the web\npage, the title of the page, and the domain of the page. This is used to provide the user with a\nlink to the source of the information.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GroundingChunkWeb}
   [:domain
    {:optional true,
     :doc
       "Setter for domain.\n\ndomain: The domain of the web page that contains the evidence. This can be used to filter\nout low-quality sources. This field is not supported in Gemini API."}
    [:string {:min 1, :gen/max 1}]]
   [:title
    {:optional true,
     :doc
       "Setter for title.\n\ntitle: The title of the web page that contains the evidence."}
    [:string {:min 1, :gen/max 1}]]
   [:uri
    {:optional true,
     :doc
       "Setter for uri.\n\nuri: The URI of the web page that contains the evidence."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.GroundingChunkWeb"
                          {:gcp.genai.types/GroundingChunkWeb schema})