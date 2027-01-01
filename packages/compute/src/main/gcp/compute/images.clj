;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.images
  {:gcp.dev/facade-hash "113ebfe0-8883-5468-b64d-bc679cd4abdf"}
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.compute.images.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(def new-client core/new-client)

(def close-clients! core/close-clients!)

(defn discover
  "Unified discovery & validation entry point for gcp.compute.images."
  ([] (discovery/discover 'gcp.compute.images))
  ([action & args] (apply discovery/discover 'gcp.compute.images action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.compute.images."
  []
  (manifest/build-info 'gcp.compute.images))

#!----------------------------------------------------------------------------------------------------------------------
#! IMAGES

(defn delete-async
  "Invokes gcp.compute.images/delete-async.

Semantics: Async · Destructive

Preferred:
  (gcp.compute.images/delete-async {:request {:image \"example\", :project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.images/delete-async <cmd>)
    (gcp.compute.images/delete-async <request>)
  2 args:
    (gcp.compute.images/delete-async <client> <request>)

Parameters:
  <client>  :gcp.compute.images.core/client — A ImagesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.images.core/DeleteAsync — {:client :gcp.compute.images.core/client (opt), :op {:= :gcp.compute.images.core/DeleteAsync} (opt), :request :gcp.compute.v1/DeleteImageRequest (req)}
  <request> :gcp.compute.v1/DeleteImageRequest — A request message for Images.Delete.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.images/discover :validate 'delete-async [...])
  Schemas:      (gcp.compute.images/discover :schema :gcp.compute.images.core/DeleteAsync {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.images.core/client {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/DeleteImageRequest {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.images.core/DeleteAsync)
                (gcp.global/explain :gcp.compute.images.core/DeleteAsync <args>)"
  {:gcp/cmd :gcp.compute.images.core/DeleteAsync}
  [& args]
  (g/execute! (core/->DeleteAsync (vec args))))

(defn deprecate-async
  "Invokes gcp.compute.images/deprecate-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.images/deprecate-async <cmd>)
    (gcp.compute.images/deprecate-async <request>)
  2 args:
    (gcp.compute.images/deprecate-async <client> <request>)

Parameters:
  <client>  :gcp.compute.images.core/client — A ImagesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.images.core/DeprecateAsync — {:client :gcp.compute.images.core/client (opt), :op {:= :gcp.compute.images.core/DeprecateAsync} (opt), :request :gcp.compute.v1/DeprecateImageRequest (req)}
  <request> :gcp.compute.v1/DeprecateImageRequest — A request message for Images.Deprecate.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.images/discover :validate 'deprecate-async [...])
  Schemas:      (gcp.compute.images/discover :schema :gcp.compute.images.core/DeprecateAsync {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.images.core/client {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/DeprecateImageRequest {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.images.core/DeprecateAsync)
                (gcp.global/explain :gcp.compute.images.core/DeprecateAsync <args>)"
  {:gcp/cmd :gcp.compute.images.core/DeprecateAsync}
  [& args]
  (g/execute! (core/->DeprecateAsync (vec args))))

(defn get
  "Invokes gcp.compute.images/get.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.images/get {:request {:image \"example\", :project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.images/get <cmd>)
    (gcp.compute.images/get <request>)
  2 args:
    (gcp.compute.images/get <client> <request>)

Parameters:
  <client>  :gcp.compute.images.core/client — A ImagesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.images.core/Get — {:client :gcp.compute.images.core/client (opt), :op {:= :gcp.compute.images.core/Get} (opt), :request :gcp.compute.v1/GetImageRequest (req)}
  <request> :gcp.compute.v1/GetImageRequest — A request message for Images.Get.

Returns:
  :gcp.compute.v1/Image.

See Also:
  Validate:     (gcp.compute.images/discover :validate 'get [...])
  Schemas:      (gcp.compute.images/discover :schema :gcp.compute.images.core/Get {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.images.core/client {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/GetImageRequest {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/Image {:depth 2})
                (gcp.global/get-schema :gcp.compute.images.core/Get)
                (gcp.global/explain :gcp.compute.images.core/Get <args>)"
  {:gcp/cmd :gcp.compute.images.core/Get}
  [& args]
  (g/execute! (core/->Get (vec args))))

(defn get-from-family
  "Invokes gcp.compute.images/get-from-family.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.images/get-from-family {:request {:family \"example\", :project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.images/get-from-family <cmd>)
    (gcp.compute.images/get-from-family <request>)
  2 args:
    (gcp.compute.images/get-from-family <client> <request>)
    (gcp.compute.images/get-from-family <project> <family>)
  3 args:
    (gcp.compute.images/get-from-family <client> <project> <family>)

Parameters:
  <client>  :gcp.compute.images.core/client — A ImagesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.images.core/GetFromFamily — {:client :gcp.compute.images.core/client (opt), :op {:= :gcp.compute.images.core/GetFromFamily} (opt), :request :gcp.compute.v1/GetFromFamilyImageRequest (req)}
  <family>  :string
  <project> :string
  <request> :gcp.compute.v1/GetFromFamilyImageRequest — A request message for Images.GetFromFamily.

Returns:
  :gcp.compute.v1/Image.

See Also:
  Validate:     (gcp.compute.images/discover :validate 'get-from-family [...])
  Schemas:      (gcp.compute.images/discover :schema :gcp.compute.images.core/GetFromFamily {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.images.core/client {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/GetFromFamilyImageRequest {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/Image {:depth 2})
                (gcp.global/get-schema :gcp.compute.images.core/GetFromFamily)
                (gcp.global/explain :gcp.compute.images.core/GetFromFamily <args>)"
  {:gcp/cmd :gcp.compute.images.core/GetFromFamily}
  [& args]
  (g/execute! (core/->GetFromFamily (vec args))))

(defn get-iam-policy
  "Invokes gcp.compute.images/get-iam-policy.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.images/get-iam-policy {:request {:project \"example\", :resource \"example\"}})

Arities:
  1 arg:
    (gcp.compute.images/get-iam-policy <cmd>)
    (gcp.compute.images/get-iam-policy <request>)
  2 args:
    (gcp.compute.images/get-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.compute.images.core/client — A ImagesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.images.core/GetIamPolicy — {:client :gcp.compute.images.core/client (opt), :op {:= :gcp.compute.images.core/GetIamPolicy} (opt), :request :gcp.compute.v1/GetIamPolicyImageRequest (req)}
  <request> :gcp.compute.v1/GetIamPolicyImageRequest — A request message for Images.GetIamPolicy.

Returns:
  :gcp.compute.v1/Policy.

See Also:
  Validate:     (gcp.compute.images/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.compute.images/discover :schema :gcp.compute.images.core/GetIamPolicy {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.images.core/client {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/GetIamPolicyImageRequest {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/Policy {:depth 2})
                (gcp.global/get-schema :gcp.compute.images.core/GetIamPolicy)
                (gcp.global/explain :gcp.compute.images.core/GetIamPolicy <args>)"
  {:gcp/cmd :gcp.compute.images.core/GetIamPolicy}
  [& args]
  (g/execute! (core/->GetIamPolicy (vec args))))

(defn insert-async
  "Invokes gcp.compute.images/insert-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.images/insert-async <cmd>)
    (gcp.compute.images/insert-async <request>)
  2 args:
    (gcp.compute.images/insert-async <client> <request>)

Parameters:
  <client>  :gcp.compute.images.core/client — A ImagesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.images.core/InsertAsync — {:client :gcp.compute.images.core/client (opt), :op {:= :gcp.compute.images.core/InsertAsync} (opt), :request :gcp.compute.v1/InsertImageRequest (req)}
  <request> :gcp.compute.v1/InsertImageRequest — A request message for Images.Insert.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.images/discover :validate 'insert-async [...])
  Schemas:      (gcp.compute.images/discover :schema :gcp.compute.images.core/InsertAsync {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.images.core/client {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/InsertImageRequest {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.images.core/InsertAsync)
                (gcp.global/explain :gcp.compute.images.core/InsertAsync <args>)"
  {:gcp/cmd :gcp.compute.images.core/InsertAsync}
  [& args]
  (g/execute! (core/->InsertAsync (vec args))))

(defn list
  "Invokes gcp.compute.images/list.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.images/list {:request {:project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.images/list <cmd>)
    (gcp.compute.images/list <request>)
  2 args:
    (gcp.compute.images/list <client> <request>)

Parameters:
  <client>  :gcp.compute.images.core/client — A ImagesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.images.core/List — {:client :gcp.compute.images.core/client (opt), :op {:= :gcp.compute.images.core/List} (opt), :request :gcp.compute.v1/ListImagesRequest (req)}
  <request> :gcp.compute.v1/ListImagesRequest — A request message for Images.List.

Returns:
  lazy-seq of :gcp.compute.v1/Image.

See Also:
  Validate:     (gcp.compute.images/discover :validate 'list [...])
  Schemas:      (gcp.compute.images/discover :schema :gcp.compute.images.core/List {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.images.core/client {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/Image {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/ListImagesRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.images.core/List)
                (gcp.global/explain :gcp.compute.images.core/List <args>)"
  {:gcp/cmd :gcp.compute.images.core/List}
  [& args]
  (g/execute! (core/->List (vec args))))

(defn patch-async
  "Invokes gcp.compute.images/patch-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.images/patch-async <cmd>)
    (gcp.compute.images/patch-async <request>)
  2 args:
    (gcp.compute.images/patch-async <client> <request>)

Parameters:
  <client>  :gcp.compute.images.core/client — A ImagesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.images.core/PatchAsync — {:client :gcp.compute.images.core/client (opt), :op {:= :gcp.compute.images.core/PatchAsync} (opt), :request :gcp.compute.v1/PatchImageRequest (req)}
  <request> :gcp.compute.v1/PatchImageRequest — A request message for Images.Patch.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.images/discover :validate 'patch-async [...])
  Schemas:      (gcp.compute.images/discover :schema :gcp.compute.images.core/PatchAsync {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.images.core/client {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/PatchImageRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.images.core/PatchAsync)
                (gcp.global/explain :gcp.compute.images.core/PatchAsync <args>)"
  {:gcp/cmd :gcp.compute.images.core/PatchAsync}
  [& args]
  (g/execute! (core/->PatchAsync (vec args))))

(defn set-iam-policy
  "Invokes gcp.compute.images/set-iam-policy.

Semantics: Sync/Blocking · Create/Write

Arities:
  1 arg:
    (gcp.compute.images/set-iam-policy <cmd>)
    (gcp.compute.images/set-iam-policy <request>)
  2 args:
    (gcp.compute.images/set-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.compute.images.core/client — A ImagesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.images.core/SetIamPolicy — {:client :gcp.compute.images.core/client (opt), :op {:= :gcp.compute.images.core/SetIamPolicy} (opt), :request :gcp.compute.v1/SetIamPolicyImageRequest (req)}
  <request> :gcp.compute.v1/SetIamPolicyImageRequest — A request message for Images.SetIamPolicy.

Returns:
  :gcp.compute.v1/Policy.

See Also:
  Validate:     (gcp.compute.images/discover :validate 'set-iam-policy [...])
  Schemas:      (gcp.compute.images/discover :schema :gcp.compute.images.core/SetIamPolicy {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.images.core/client {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/Policy {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/SetIamPolicyImageRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.images.core/SetIamPolicy)
                (gcp.global/explain :gcp.compute.images.core/SetIamPolicy <args>)"
  {:gcp/cmd :gcp.compute.images.core/SetIamPolicy}
  [& args]
  (g/execute! (core/->SetIamPolicy (vec args))))

(defn set-labels-async
  "Invokes gcp.compute.images/set-labels-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.images/set-labels-async <cmd>)
    (gcp.compute.images/set-labels-async <request>)
  2 args:
    (gcp.compute.images/set-labels-async <client> <request>)

Parameters:
  <client>  :gcp.compute.images.core/client — A ImagesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.images.core/SetLabelsAsync — {:client :gcp.compute.images.core/client (opt), :op {:= :gcp.compute.images.core/SetLabelsAsync} (opt), :request :gcp.compute.v1/SetLabelsImageRequest (req)}
  <request> :gcp.compute.v1/SetLabelsImageRequest — A request message for Images.SetLabels.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.images/discover :validate 'set-labels-async [...])
  Schemas:      (gcp.compute.images/discover :schema :gcp.compute.images.core/SetLabelsAsync {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.images.core/client {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/SetLabelsImageRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.images.core/SetLabelsAsync)
                (gcp.global/explain :gcp.compute.images.core/SetLabelsAsync <args>)"
  {:gcp/cmd :gcp.compute.images.core/SetLabelsAsync}
  [& args]
  (g/execute! (core/->SetLabelsAsync (vec args))))

(defn test-iam-permissions
  "Invokes gcp.compute.images/test-iam-permissions.

Semantics: Sync/Blocking · Create/Write

Arities:
  1 arg:
    (gcp.compute.images/test-iam-permissions <cmd>)
    (gcp.compute.images/test-iam-permissions <request>)
  2 args:
    (gcp.compute.images/test-iam-permissions <client> <request>)

Parameters:
  <client>  :gcp.compute.images.core/client — A ImagesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.images.core/TestIamPermissions — {:client :gcp.compute.images.core/client (opt), :op {:= :gcp.compute.images.core/TestIamPermissions} (opt), :request :gcp.compute.v1/TestIamPermissionsImageRequest (req)}
  <request> :gcp.compute.v1/TestIamPermissionsImageRequest — A request message for Images.TestIamPermissions.

Returns:
  :gcp.compute.v1/TestPermissionsResponse.

See Also:
  Validate:     (gcp.compute.images/discover :validate 'test-iam-permissions [...])
  Schemas:      (gcp.compute.images/discover :schema :gcp.compute.images.core/TestIamPermissions {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.images.core/client {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/TestIamPermissionsImageRequest {:depth 2})
                (gcp.compute.images/discover :schema :gcp.compute.v1/TestPermissionsResponse {:depth 2})
                (gcp.global/get-schema :gcp.compute.images.core/TestIamPermissions)
                (gcp.global/explain :gcp.compute.images.core/TestIamPermissions <args>)"
  {:gcp/cmd :gcp.compute.images.core/TestIamPermissions}
  [& args]
  (g/execute! (core/->TestIamPermissions (vec args))))
