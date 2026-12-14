<!-- markdownlint-disable -->

# Hardening Report: nnichols--clojure-lint-action/v10

> This file was generated automatically by the hardening agent.

**Policy SHA:** `374911c4be584df24e6da57af2d990570ef0f859`

**Test Policy SHA:** `843adf9e4b8f85d0c08b27b9d0b09dd094b54702`

**Harden Agent Version:** `2`

Action **nnichols--clojure-lint-action/v10** was hardened automatically. 2 finding(s) were identified and resolved across 1 iteration(s).

## Findings Fixed

### unsafe-shell (severity: high)

Carried forward from this version's previous harden, which fixed it; fix it again unless the code no longer has the problem. The Dockerfile pipes a remotely-fetched shell script directly to `sh` without first saving it to a file for inspection. The script is fetched from the mutable `master` branch of the reviewdog repository, so a compromised or tampered install.sh would be executed immediately inside the Docker build. Pattern matched: `wget -O - -q https://raw.githubusercontent.com/reviewdog/reviewdog/master/install.sh| sh -s -- -b /usr/local/bin/ ${REVIEWDOG_VERSION}`

Locations:

- `Dockerfile:7`

### prior-fix (severity: high)

Carried forward from this version's previous harden, which fixed it; fix it again unless the code no longer has the problem. The previous harden changed Dockerfile without recording a finding for it, and this analysis reported nothing there. Re-apply its security changes unless the code no longer needs them. The previous patch:
```diff
diff --git a/Dockerfile b/Dockerfile
index 4941a4a..bd3ff5b 100644
--- a/Dockerfile
+++ b/Dockerfile
@@ -4,7 +4,9 @@ FROM clojure:temurin-21-tools-deps-alpine@sha256:e7534968e364dd5457785a57d8e8e4b
 # https://github.com/reviewdog/reviewdog/blob/master/CHANGELOG.md#v0210---2025-09-03
 ENV REVIEWDOG_VERSION=v0.21.0
 
-RUN wget -O - -q https://raw.githubusercontent.com/reviewdog/reviewdog/master/install.sh| sh -s -- -b /usr/local/bin/ ${REVIEWDOG_VERSION}
+RUN wget -O /tmp/install-reviewdog.sh -q https://raw.githubusercontent.com/reviewdog/reviewdog/${REVIEWDOG_VERSION}/install.sh \
+    && sh /tmp/install-reviewdog.sh -b /usr/local/bin/ ${REVIEWDOG_VERSION} \
+    && rm /tmp/install-reviewdog.sh
 
 COPY lint.sh /lint.sh
 

```

Locations:

- `Dockerfile`

## Iteration Notes

### Iteration 1

**Fixes applied:** unsafe-shell, prior-fix

**Notes:**

Dockerfile: reviewdog install.sh now downloaded to a file from the tag pinned by REVIEWDOG_VERSION (not master), executed separately with '-s --' dropped so the script gets -b as $1, then removed. Re-applies the previous harden's patch.

