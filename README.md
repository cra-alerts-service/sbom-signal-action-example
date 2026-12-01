# SBOM Signal Action: example

[![Actively exploited vulnerabilities: checked](https://github.com/cra-alerts-service/sbom-signal-action-example/actions/workflows/exploited.yml/badge.svg?branch=main)](https://sbomsignal.com/badge/?repo=cra-alerts-service/sbom-signal-action-example)

A small Maven project that shows the [SBOM Signal GitHub Action](https://github.com/marketplace/actions/sbom-signal-exploited-vulnerability-check) at work.

The project first used log4j 2.14.1, which has Log4Shell (CVE-2021-44228) and CVE-2021-45046, both on the lists of actively exploited vulnerabilities. In the [Actions tab](../../actions), the first run of the check fails and its job summary shows the vulnerabilities and the versions that fix them. After the update to log4j 2.17.1, the check passes.

The whole setup is one file, [.github/workflows/exploited.yml](.github/workflows/exploited.yml). The action makes a CycloneDX SBOM of the repository with Syft and checks it against the CISA KEV and ENISA EUVD lists of actively exploited vulnerabilities, which matter for the reporting duty of the EU Cyber Resilience Act (Article 14).

This code is an example only and is never built or deployed.

More: [sbomsignal.com](https://sbomsignal.com)
