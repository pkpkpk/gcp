# Changelog

## 1.164.0.3 (2027-01-02)

- Upstream SDK status: unchanged `com.google.cloud/google-cloud-pubsub` `1.164.0`.
- Runtime: bumped `gcp.global` to `2027.01.02.113212` ([global changelog](../global/CHANGELOG.md)).

### Changed
- **Optional dependency (`org.clojure/core.async`):** Removed `org.clojure/core.async` from base transitive dependencies; primary `gcp.pubsub` facades no longer pull it in. Callers using `gcp.pubsub.aux.subscriber` must declare `org.clojure/core.async` (e.g. `1.8.741`) in their own `deps.edn`.
- Replaced load-time `malli.util/assoc` schema construction in `SchemaService`, `SubscriptionAdmin`, and `TopicAdmin` with pure-EDN `gcp.global/assoc-map-schema`, eliminating eager `sci.core` loading at namespace require time.
- Regenerated bindings with cleaned docstrings, minimal `:refer-clojure :only`, bundled offline `README.md` (`(discover :readme)`), and explicit-presence empty-string support.

## 1.164.0.2 (2026-12-29)

- Upstream SDK status: unchanged `com.google.cloud/google-cloud-pubsub` `1.164.0`.
- Runtime: bumped `gcp.global` to `2026.12.29.120856` ([global changelog](../global/CHANGELOG.md)).

### Added
- Added `gcp.pubsub.aux.subscriber/{subscribe,make-receiver,build-subscriber-config}` and `:gcp/contract` metadata across `Publisher` and `aux.subscriber`.
- Added `gcp.pubsub.Publisher/{publish,publish-all-outstanding,resume-publish,get-batching-settings,get-hedging-settings,coerce-pubsub-message,tracked-emulator-channel}`.
- Added `gcp.pubsub.Publisher/from-edn` support for `:credentialsProvider`, `:channelProvider`, and explicit `:emulatorHost`, plus exported `clj-kondo` configuration.

### Changed
- Enhanced `gcp.pubsub.aux.subscriber/{subscribe-channel,shutdown}` with structured subscriber shutdown settings and delivery handling.
- `gcp.pubsub.Publisher/publish-message` now accepts structured `:gcp.pubsub.v1/PubsubMessage` EDN maps (attributes, ordering keys, binary or string `:data`) and returns the message ID `ApiFuture`.
- `gcp.pubsub.Publisher/shutdown` adds timeout/unit arities and cleanly terminates `ManagedChannel` instances created for emulator connections.

## 1.164.0.1 (2026-12-27)

- Upstream SDK: `com.google.cloud/google-cloud-pubsub` `1.164.0`
- 2da1221 support run/tasks/artifactregistry/scheduler/secretmanager, full regen suite

## 1.164.0.0 (2026-12-22)

- Upstream SDK: `com.google.cloud/google-cloud-pubsub` `1.162.0` -> `1.164.0`
- 6f728f0 generate facades, release gating, discovery WIP

## 1.162.0.2 (2026-12-14)

- Upstream SDK: `com.google.cloud/google-cloud-pubsub` `1.162.0`
- Maintenance release.

## 1.162.0.1 (2026-12-11)

- Upstream SDK: `com.google.cloud/google-cloud-pubsub` `1.162.0`
- b1e0a82 pubsub: fillout topic/subscription/schema admin apis

## 1.162.0.0 (2026-12-11)

- Upstream SDK: `com.google.cloud/google-cloud-pubsub` `1.150.0` -> `1.162.0`
- 59b2fc9 modernize pubsub WIP
- 25923b0 pubsub tweaks

## 1.150.0.1 (2026-05-02)

- Upstream SDK: `com.google.cloud/google-cloud-pubsub` `1.150.0`
- 76d4567 bq.aux/export-query, add threeten to global
- 109060d pubsub WIP
- 2a60b30 setup pubsub api services
- 9729fdd new build+state layout, bq complete
- 028e88a layout tweaks, protobuf-message + union-proto cats
- acc52c4 bq dwim api wip
- df754ae build pass, spinoff foreign
- 466d8dc foreign pass
- 0b78709 reorg to package layout, colocate schemas
