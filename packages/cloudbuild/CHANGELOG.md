# Changelog

## 3.108.0.0 (2027-01-02)

- Upstream SDK: `com.google.cloud/google-cloud-build` `3.108.0` (initial release).
- Runtime: `gcp.global` `2027.01.02.113212` ([global changelog](../global/CHANGELOG.md)).

### Added
- Initial release of Clojure 1.12+ EDN bindings and generated facades for Cloud Build v1 (`gcp.cloudbuild`) and Cloud Build v2 Repositories (`gcp.cloudbuild.repositories`) covering 51 RPCs and 20 wrapped `OperationFuture` long-running operations.
- Certified bindings for Cloud Build v1 resources (builds, build triggers, worker pools, SCM configs) and v2 resources (2nd-gen connections, repositories).
- Zero-config `clj-kondo` exports, canonical contracts, bundled offline `README.md` (`(discover :readme)`), and `discovery.edn` metadata.
