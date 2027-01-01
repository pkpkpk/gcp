(ns gcp.dev.pkg.registry
  "Leaf registry for GCP package definitions plus shared global/foreign definitions.
   Individual package namespaces under gcp.dev.packages.* register themselves here on load."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg.layout :as layout]))

(def global
  {:name             'gcp.global
   :lib              'com.github.pkpkpk/gcp.global
   :description      "global malli registry & utilities for gcp bindings"
   :package-prefixes #{"gcp.global"}
   :package-root     (io/file layout/packages-root "global")
   :src-root         (io/file layout/packages-root "global" "src")
   :state-root       (io/file layout/state-root "global")})

(def foreign
  {:name             'gcp.foreign
   :description      "bindings for transitive foreign types using in gcp bindings"
   :package-prefixes #{"com.google.protobuf" "com.google.type" "com.google.rpc" "com.google.iam" "com.google.auth" "com.google.api" "com.google.cloud" "com.google.gson" "io.opentelemetry" "org.threeten"}
   :package-root     (io/file layout/packages-root "global")
   :src-root         (io/file layout/packages-root "global" "src")
   :mappings     '{com.google.cloud.MonitoredResource                                  gcp.foreign.com.google.cloud
                   com.google.cloud.MonitoredResourceDescriptor                        gcp.foreign.com.google.cloud
                   com.google.cloud.Policy                                             gcp.foreign.com.google.cloud
                   com.google.cloud.RetryOption                                        gcp.foreign.com.google.cloud
                   com.google.longrunning.Operation                                    gcp.foreign.com.google.longrunning
                   com.google.longrunning.stub.OperationsStub                          gcp.foreign.com.google.longrunning.stub
                   com.google.longrunning.stub.GrpcOperationsStub                      gcp.foreign.com.google.longrunning.stub
                   com.google.cloud.FieldSelector                                      gcp.foreign.com.google.cloud
                   com.google.cloud.ReadChannel                                        gcp.foreign.com.google.cloud
                   com.google.cloud.Restorable                                         gcp.foreign.com.google.cloud
                   com.google.cloud.RestorableState                                    gcp.foreign.com.google.cloud
                   com.google.cloud.Role                                               gcp.foreign.com.google.cloud
                   com.google.cloud.ServiceFactory                                     gcp.foreign.com.google.cloud
                   com.google.cloud.ServiceOptions                                     gcp.foreign.com.google.cloud
                   com.google.cloud.ServiceRpc                                         gcp.foreign.com.google.cloud
                   com.google.cloud.StringEnumType                                     gcp.foreign.com.google.cloud
                   com.google.cloud.StringEnumValue                                    gcp.foreign.com.google.cloud
                   com.google.cloud.TransportOptions                                   gcp.foreign.com.google.cloud
                   com.google.cloud.Tuple                                              gcp.foreign.com.google.cloud
                   com.google.cloud.WriteChannel                                       gcp.foreign.com.google.cloud
                   com.google.cloud.location.Location                                  gcp.foreign.com.google.cloud.location
                   com.google.cloud.location.GetLocationRequest                        gcp.foreign.com.google.cloud.location
                   com.google.cloud.location.ListLocationsRequest                      gcp.foreign.com.google.cloud.location
                   com.google.cloud.location.ListLocationsResponse                     gcp.foreign.com.google.cloud.location
                   com.google.cloud.spi.ServiceRpcFactory                              gcp.foreign.com.google.cloud.spi
                   com.google.gson.JsonObject                                          gcp.foreign.com.google.gson
                   com.google.type.Date                                                gcp.foreign.com.google.type
                   com.google.type.Expr                                                gcp.foreign.com.google.type
                   com.google.type.Expr.Builder                                        gcp.foreign.com.google.type
                   com.google.type.Interval                                            gcp.foreign.com.google.type
                   com.google.type.Interval.Builder                                    gcp.foreign.com.google.type
                   com.google.type.LatLng                                              gcp.foreign.com.google.type
                   com.google.common.util.concurrent.ListenableFuture                  gcp.foreign.com.google.common.util.concurrent
                   com.google.common.collect.ImmutableList                             gcp.foreign.com.google.common.collect
                   com.google.api.LabelDescriptor                                      gcp.foreign.com.google.api
                   com.google.api.MonitoredResource                                    gcp.foreign.com.google.api
                   com.google.api.MonitoredResourceDescriptor                          gcp.foreign.com.google.api
                   com.google.api.HttpBody                                             gcp.foreign.com.google.api
                   com.google.api.resourcenames.ResourceName                           gcp.foreign.com.google.api.resourcenames
                   com.google.api.core.ApiFuture                                       gcp.foreign.com.google.api.core
                   com.google.api.core.ApiService                                      gcp.foreign.com.google.api.core
                   com.google.api.core.AbstractApiService                              gcp.foreign.com.google.api.core
                   com.google.api.gax.batching.FlowControlSettings                     gcp.foreign.com.google.api.gax.batching
                   com.google.api.gax.batching.BatchingSettings                        gcp.foreign.com.google.api.gax.batching
                   com.google.api.gax.paging.Page                                      gcp.foreign.com.google.api.gax.paging
                   com.google.api.gax.paging.AsyncPage                                 gcp.foreign.com.google.api.gax.paging
                   com.google.api.gax.longrunning.OperationFuture                      gcp.foreign.com.google.api.gax.longrunning
                   com.google.api.gax.retrying.RetrySettings                           gcp.foreign.com.google.api.gax.retrying
                   com.google.api.gax.retrying.ResultRetryAlgorithm                    gcp.foreign.com.google.api.gax.retrying
                   com.google.api.gax.rpc.BidiStream                                   gcp.foreign.com.google.api.gax.rpc
                   com.google.api.gax.rpc.ClientContext                                gcp.foreign.com.google.api.gax.rpc
                   com.google.api.gax.grpc.GrpcStubCallableFactory                     gcp.foreign.com.google.api.gax.grpc
                   com.google.api.gax.httpjson.longrunning.OperationsClient            gcp.foreign.com.google.api.gax.httpjson.longrunning
                   com.google.api.gax.httpjson.longrunning.stub.OperationsStub         gcp.foreign.com.google.api.gax.httpjson.longrunning.stub
                   com.google.api.gax.httpjson.longrunning.stub.HttpJsonOperationsStub gcp.foreign.com.google.api.gax.httpjson.longrunning.stub
                   com.google.api.gax.core.BackgroundResource                          gcp.foreign.com.google.api.gax.core
                   com.google.api.gax.httpjson.HttpJsonStubCallableFactory             gcp.foreign.com.google.api.gax.httpjson
                   com.google.api.gax.rpc.ApiClientHeaderProvider                      gcp.foreign.com.google.api.gax.rpc
                   com.google.api.gax.rpc.ApiException                                 gcp.foreign.com.google.api.gax.rpc
                   com.google.api.gax.rpc.BatchingCallSettings                         gcp.foreign.com.google.api.gax.rpc
                   com.google.api.gax.rpc.ClientSettings                               gcp.foreign.com.google.api.gax.rpc
                   com.google.api.gax.rpc.HeaderProvider                               gcp.foreign.com.google.api.gax.rpc
                   com.google.api.gax.rpc.OperationCallSettings                        gcp.foreign.com.google.api.gax.rpc
                   com.google.api.gax.rpc.PageContext                                  gcp.foreign.com.google.api.gax.rpc
                   com.google.api.gax.rpc.PagedCallSettings                            gcp.foreign.com.google.api.gax.rpc
                   com.google.api.gax.rpc.ServerStreamingCallSettings                  gcp.foreign.com.google.api.gax.rpc
                   com.google.api.gax.rpc.StreamingCallSettings                        gcp.foreign.com.google.api.gax.rpc
                   com.google.api.gax.rpc.TransportChannelProvider                     gcp.foreign.com.google.api.gax.rpc
                   com.google.api.gax.rpc.UnaryCallSettings                            gcp.foreign.com.google.api.gax.rpc
                   com.google.rpc.Status                                               gcp.foreign.com.google.rpc
                   com.google.iam.v1.Policy                                            gcp.foreign.com.google.iam.v1
                   com.google.iam.v1.GetIamPolicyRequest                               gcp.foreign.com.google.iam.v1
                   com.google.iam.v1.SetIamPolicyRequest                               gcp.foreign.com.google.iam.v1
                   com.google.iam.v1.TestIamPermissionsRequest                         gcp.foreign.com.google.iam.v1
                   com.google.iam.v1.TestIamPermissionsResponse                        gcp.foreign.com.google.iam.v1
                   com.google.iam.v1.ResourcePolicyMember                              gcp.foreign.com.google.iam.v1
                   com.google.iam.v1.ResourcePolicyMember.Builder                      gcp.foreign.com.google.iam.v1

                   com.google.auth.Credentials                                         gcp.foreign.com.google.auth
                   com.google.auth.ServiceAccountSigner                                gcp.foreign.com.google.auth

                   com.google.protobuf.Timestamp                                       gcp.foreign.com.google.protobuf
                   com.google.protobuf.ByteString                                      gcp.foreign.com.google.protobuf
                   com.google.protobuf.Any                                             gcp.foreign.com.google.protobuf
                   com.google.protobuf.Any.Builder                                     gcp.foreign.com.google.protobuf
                   com.google.protobuf.NullValue                                       gcp.foreign.com.google.protobuf
                   com.google.protobuf.Struct                                          gcp.foreign.com.google.protobuf
                   com.google.protobuf.Value                                           gcp.foreign.com.google.protobuf
                   com.google.protobuf.ProtocolStringList                              gcp.foreign.com.google.protobuf
                   com.google.protobuf.Duration                                        gcp.foreign.com.google.protobuf
                   com.google.protobuf.BoolValue                                       gcp.foreign.com.google.protobuf
                   com.google.protobuf.Empty                                           gcp.foreign.com.google.protobuf
                   com.google.protobuf.FieldMask                                       gcp.foreign.com.google.protobuf
                   com.google.protobuf.FieldMask.Builder                               gcp.foreign.com.google.protobuf
                   com.google.protobuf.LazyStringArrayList                             gcp.foreign.com.google.protobuf
                   com.google.protobuf.ListValue                                       gcp.foreign.com.google.protobuf

                   io.opentelemetry.api.OpenTelemetry                                  gcp.foreign.io.opentelemetry.api
                   io.opentelemetry.api.common.Attributes                              gcp.foreign.io.opentelemetry.api.common
                   io.opentelemetry.api.trace.Tracer                                   gcp.foreign.io.opentelemetry.api.trace

                   org.threeten.extra.PeriodDuration                                   gcp.foreign.org.threeten.extra
                   org.threeten.bp.Duration                                            gcp.foreign.org.threeten.bp}})

(defonce *packages (atom {}))

(defn register!
  "Registers a package definition map under pkg-key."
  [pkg-key pkg]
  (assert (keyword? pkg-key))
  (assert (map? pkg))
  (swap! *packages assoc pkg-key pkg)
  pkg)

(defn packages
  "Returns the map of registered pkg-key -> package definition."
  []
  @*packages)
