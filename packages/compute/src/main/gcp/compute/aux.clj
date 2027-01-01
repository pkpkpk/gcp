(ns gcp.compute.aux
  "Convenience helpers for Compute Engine long-running operations, VM configuration
   builders, serial-port log collection, and cost-guarded ephemeral instances."
  (:require
   [clojure.string :as string]
   [gcp.compute.instances :as instances])
  (:import
   (clojure.lang IBlockingDeref IDeref)))

(def ^:const default-operation-timeout-ms 300000)
(def ^:const default-max-run-duration-seconds 300)

(defn ensure-operation-ok!
  "Inspects a Compute Engine Operation EDN map.
   Throws structured ex-info if `:error` (with non-empty `:errors`) or
   `:httpErrorStatusCode` (>= 400) is present; otherwise returns `op`."
  {:gcp/contract {:arities {1 [:catn [:op :gcp.compute.v1/Operation]]}
                  :returns {:schema :gcp.compute.v1/Operation
                            :doc    "The validated Operation EDN map when no error is present."}}}
  [op]
  (let [http-code (:httpErrorStatusCode op)
        err       (:error op)
        has-err?  (boolean (and (map? err) (seq (:errors err))))
        bad-http? (and (number? http-code) (>= http-code 400))]
    (if (or has-err? bad-http?)
      (throw (ex-info (str "Compute Engine operation failed"
                           (when-let [n (:name op)] (str " (" n ")"))
                           (when bad-http? (str " [HTTP " http-code "]"))
                           (when-let [m (:httpErrorMessage op)] (str ": " m)))
                      (cond-> {:operation op}
                        (some? err) (assoc :error err)
                        (some? http-code) (assoc :http-error-status-code http-code)
                        (some? (:httpErrorMessage op)) (assoc :http-error-message (:httpErrorMessage op)))))
      op)))

(defn wait-operation!
  "Derefs a wrapped Compute Engine OperationFuture with an optional timeout
   (default 300,000 ms), throwing structured ex-info on timeout or ApiException,
   and validates the resolved Operation map via `ensure-operation-ok!`."
  {:gcp/contract {:arities {1 [:catn [:fut :any]]
                            2 [:catn [:fut :any] [:timeout-ms :int]]}
                  :returns {:schema :gcp.compute.v1/Operation
                            :doc    "Completed, error-checked Operation EDN map."}}}
  ([fut]
   (wait-operation! fut default-operation-timeout-ms))
  ([fut timeout-ms]
   (let [res (try
               (cond
                 (instance? IBlockingDeref fut)
                 (deref ^IBlockingDeref fut (long timeout-ms) ::timeout)

                 (instance? IDeref fut)
                 (deref ^IDeref fut)

                 :else
                 (throw (ex-info "Expected a derefable OperationFuture wrapper"
                                 {:future-class (some-> fut class str)})))
               (catch Throwable t
                 (throw (ex-info (str "Compute Engine operation threw while waiting: " (.getMessage t))
                                 {:timeout-ms timeout-ms
                                  :cause-class (str (class t))}
                                 t))))]
     (if (= ::timeout res)
       (throw (ex-info (str "Compute Engine operation timed out after " timeout-ms " ms")
                       {:timeout-ms timeout-ms
                        :reason     ::timeout}))
       (ensure-operation-ok! res)))))

(defn boot-disk-from-family
  "Builds a pure-EDN AttachedDisk map booted from a public or project image family.
   Defaults to `:image-project \"debian-cloud\"`, `:family \"debian-12\"`, `:auto-delete? true`."
  {:gcp/contract {:arities {0 [:catn]
                            1 [:catn [:opts :map]]}
                  :returns {:schema :gcp.compute.v1/AttachedDisk
                            :doc    "Boot AttachedDisk configuration map."}}}
  ([]
   (boot-disk-from-family {}))
  ([{:keys [image-project family disk-size-gb disk-type device-name auto-delete?]
     :or   {image-project "debian-cloud"
            family        "debian-12"
            auto-delete?  true}}]
   (let [init-params (cond-> {:sourceImage (str "projects/" image-project "/global/images/family/" family)}
                       (some? disk-size-gb) (assoc :diskSizeGb (long disk-size-gb))
                       (some? disk-type) (assoc :diskType disk-type))]
     (cond-> {:boot             true
              :autoDelete       (boolean auto-delete?)
              :type             "PERSISTENT"
              :initializeParams init-params}
       (some? device-name) (assoc :deviceName device-name)))))

(defn spot-scheduling
  "Builds a pure-EDN Scheduling map configured for Spot provisioning with
   instanceTerminationAction \"DELETE\" and optional API-level maxRunDuration."
  {:gcp/contract {:arities {0 [:catn]
                            1 [:catn [:opts :map]]}
                  :returns {:schema :gcp.compute.v1/Scheduling
                            :doc    "Spot Scheduling configuration map."}}}
  ([]
   (spot-scheduling {}))
  ([{:keys [max-run-duration-seconds termination-action on-host-maintenance automatic-restart?]
     :or   {termination-action "DELETE"}}]
   (cond-> {:provisioningModel         "SPOT"
            :instanceTerminationAction termination-action}
     (some? max-run-duration-seconds) (assoc :maxRunDuration {:seconds (long max-run-duration-seconds)})
     (some? on-host-maintenance) (assoc :onHostMaintenance on-host-maintenance)
     (some? automatic-restart?) (assoc :automaticRestart (boolean automatic-restart?)))))

(defn default-network-interface
  "Builds a pure-EDN NetworkInterface map referencing the default VPC network
   (or an explicit `:network` / `:subnetwork`), with optional NAT external IP."
  {:gcp/contract {:arities {0 [:catn]
                            1 [:catn [:opts :map]]}
                  :returns {:schema :gcp.compute.v1/NetworkInterface
                            :doc    "NetworkInterface configuration map."}}}
  ([]
   (default-network-interface {}))
  ([{:keys [network subnetwork external-ip?]
     :or   {network      "global/networks/default"
            external-ip? true}}]
   (cond-> {:network network}
     (some? subnetwork) (assoc :subnetwork subnetwork)
     external-ip? (assoc :accessConfigs [{:name "External NAT"
                                          :type "ONE_TO_ONE_NAT"}]))))

(defn metadata-items
  "Converts a Clojure map `{k v}` into a Compute Engine Metadata EDN map
   `{:items [{:key (name k) :value (str v)} ...]}`."
  {:gcp/contract {:arities {1 [:catn [:m :map]]}
                  :returns {:schema :gcp.compute.v1/Metadata
                            :doc    "Compute Metadata map with :items vector."}}}
  [m]
  {:items (mapv (fn [[k v]]
                  {:key   (if (ident? k) (name k) (str k))
                   :value (str v)})
                m)})

(defn read-serial-port-log
  "Fetches serial port output for an instance via `gcp.compute.instances/get-serial-port-output`.
   Defaults to port 1. Returns `{:contents \"...\" :next <offset>}` (omitting absent keys)."
  {:gcp/contract {:arities {1 [:catn [:opts :map]]}
                  :returns {:schema :map
                            :doc    "Serial port output map with :contents and optional :next."}}}
  [{:keys [client project zone instance port start]
    :or   {port 1}}]
  (let [req (cond-> {:project  project
                     :zone     zone
                     :instance instance
                     :port     (int port)}
              (some? start) (assoc :start (long start)))
        out (if (some? client)
              (instances/get-serial-port-output client req)
              (instances/get-serial-port-output req))]
    (cond-> {:contents (or (:contents out) "")}
      (some? (:next out)) (assoc :next (:next out)))))

(defn- enforce-kill-switch
  "Merges a mandatory API-level maxRunDuration + instanceTerminationAction \"DELETE\"
   kill-switch into the instance resource's :scheduling map so a crashed JVM cannot
   leak a billable VM beyond `max-run-duration-seconds`."
  [instance-resource max-run-duration-seconds]
  (let [max-sec  (long (or max-run-duration-seconds default-max-run-duration-seconds))
        sched    (or (:scheduling instance-resource) {})
        cur-dur  (get-in sched [:maxRunDuration :seconds])
        safe-sec (if (number? cur-dur) (min (long cur-dur) max-sec) max-sec)]
    (assoc instance-resource
           :scheduling (assoc sched
                              :maxRunDuration            {:seconds safe-sec}
                              :instanceTerminationAction "DELETE"))))

(defn- await-boot-marker!
  [{:keys [client project zone instance boot-marker boot-timeout-ms poll-interval-ms]
    :or   {boot-timeout-ms  180000
           poll-interval-ms 5000}}]
  (let [deadline (+ (System/currentTimeMillis) (long boot-timeout-ms))]
    (loop [start 0]
      (let [res      (read-serial-port-log (cond-> {:project  project
                                                     :zone     zone
                                                     :instance instance
                                                     :start    start}
                                             (some? client) (assoc :client client)))
            contents (or (:contents res) "")
            next-pos (or (:next res) start)]
        (cond
          (string/includes? contents boot-marker)
          contents

          (>= (System/currentTimeMillis) deadline)
          (throw (ex-info (str "Timed out waiting for boot marker " (pr-str boot-marker)
                               " on instance " instance)
                          {:project     project
                           :zone        zone
                           :instance    instance
                           :boot-marker boot-marker
                           :timeout-ms  boot-timeout-ms}))

          :else
          (do
            (Thread/sleep (long poll-interval-ms))
            (recur (long next-pos))))))))

(defn with-ephemeral-instance
  "Creates an ephemeral Compute Engine VM with a mandatory API-level `maxRunDuration`
   (default 300s) + `instanceTerminationAction \"DELETE\"` kill-switch, optionally waits
   for `:boot-marker` in the serial-port log, invokes `(f instance-info)`, and guarantees
   `instances/delete-async` (awaited via `wait-operation!`) in a `finally` block.

   `opts` keys:
   - `:project` (required), `:zone` (required), `:instance-resource` (required, must have `:name`)
   - `:client` (optional InstancesClient / settings map)
   - `:max-run-duration-seconds` (default 300; capped if caller supplied a larger value)
   - `:operation-timeout-ms` (default 300000)
   - `:boot-marker` (optional substring to await on serial port 1)
   - `:boot-timeout-ms` (default 180000), `:poll-interval-ms` (default 5000)"
  {:gcp/contract {:arities {2 [:catn [:opts :map] [:f 'ifn?]]}
                  :returns {:schema :any
                            :doc    "Return value of (f instance-info)."}}}
  [{:keys [client project zone instance-resource max-run-duration-seconds
           operation-timeout-ms boot-marker boot-timeout-ms poll-interval-ms]
    :or   {operation-timeout-ms default-operation-timeout-ms}} f]
  (let [inst-name (:name instance-resource)
        _         (when-not (and (string? project) (string? zone) (string? inst-name))
                    (throw (ex-info "with-ephemeral-instance requires string :project, :zone, and (:name :instance-resource)"
                                    {:project project :zone zone :instance-name inst-name})))
        safe-res  (enforce-kill-switch instance-resource max-run-duration-seconds)
        ins-req   {:project          project
                   :zone             zone
                   :instanceResource safe-res}
        ins-fut   (if (some? client)
                    (instances/insert-async client ins-req)
                    (instances/insert-async ins-req))
        ins-op    (wait-operation! ins-fut operation-timeout-ms)]
    (try
      (let [marker-log (when (some? boot-marker)
                         (await-boot-marker! (cond-> {:project     project
                                                      :zone        zone
                                                      :instance    inst-name
                                                      :boot-marker boot-marker}
                                               (some? client) (assoc :client client)
                                               (some? boot-timeout-ms) (assoc :boot-timeout-ms boot-timeout-ms)
                                               (some? poll-interval-ms) (assoc :poll-interval-ms poll-interval-ms))))
            info       (cond-> {:project           project
                                :zone              zone
                                :instance          inst-name
                                :insert-operation  ins-op
                                :instance-resource safe-res}
                         (some? marker-log) (assoc :boot-log marker-log))]
        (f info))
      (finally
        (let [del-req {:project  project
                       :zone     zone
                       :instance inst-name}
              del-fut (if (some? client)
                        (instances/delete-async client del-req)
                        (instances/delete-async del-req))]
          (wait-operation! del-fut operation-timeout-ms))))))
