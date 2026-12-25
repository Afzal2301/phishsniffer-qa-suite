# Bug log: PhishSniffer v2.0

**Environment:** https://phishsniffer.onrender.com
**Last automated run:** 25 December 2026

| ID | Title | Severity | Priority | Status |
|----|-------|----------|----------|--------|
| BUG-001 | Real domain flagged as typosquatting | Medium | High | Open, confirmed |
| BUG-002 | Guest scan report is lost on page refresh | Low | Low | Not yet reproduced |
| BUG-003 | Wrong file type is rejected late with a vague message | Low | Low | Not yet reproduced |
| BUG-004 | Login messages reveal whether a username exists | Medium | High | Open, confirmed |
| BUG-005 | `.EML` extension in capitals is rejected | Low | Medium | Open, confirmed |
| BUG-006 | Username made only of spaces is accepted | Medium | Medium | Open, confirmed |
| BUG-007 | Empty email returns a scan result | Low | Medium | Open, confirmed |

---

## BUG-001: Real domain flagged as typosquatting
- **Steps:** Send `POST /scan/url` with `{"url": "https://www.latimes.com/"}`.
- **Expected:** `typosquatting.detected` is `false`.
- **Actual:** `typosquatting.detected` is `true`.
- **Impact:** A legitimate site can be reported as a threat.
- **Likely cause:** The brand name "time" is matched inside "latimes".
- **Automated test:** `KnownBugTest.realDomainIsNotTyposquatting`

## BUG-002: Guest scan report is lost on page refresh
- **Steps:** Without logging in, scan an `.eml` file, then refresh the report page.
- **Expected:** The report stays, or the user is warned that it is not saved.
- **Suspected actual:** "Result not found." is shown.
- **Source:** Code review.

## BUG-003: Wrong file type is rejected late with a vague message
- **Steps:** On `/scan`, choose a `.txt` file with the file picker and click Analyse Now.
- **Expected:** "Only .eml files are accepted" is shown immediately.
- **Suspected actual:** The loading screen runs, then a generic failure message is shown.
- **Source:** Code review.

## BUG-004: Login messages reveal whether a username exists
- **Steps:** Log in with an unknown username. Then log in with a real username and a wrong password.
- **Expected:** Both show the same message.
- **Actual:** "Username not found" and "Incorrect password".
- **Impact:** An attacker can find valid usernames.
- **Automated test:** `KnownBugTest.loginErrorsLookTheSame`

## BUG-005: `.EML` extension in capitals is rejected
- **Steps:** Upload an email file named `MAIL.EML`.
- **Expected:** Status 200 and a scan report.
- **Actual:** Status 400.
- **Likely cause:** The extension check is case-sensitive.
- **Automated test:** `KnownBugTest.upperCaseExtensionAccepted`

## BUG-006: Username made only of spaces is accepted
- **Steps:** Register with a username containing only spaces (three or more).
- **Expected:** Status 400.
- **Actual:** Status 201 and the account is created.
- **Likely cause:** The length is checked without trimming.
- **Automated test:** `KnownBugTest.blankUsernameRejected`

## BUG-007: Empty email returns a scan result
- **Steps:** Send `POST /scan/email` with `{"raw_email": ""}`.
- **Expected:** Status 400.
- **Actual:** Status 200 with a scan result.
- **Automated test:** `KnownBugTest.emptyEmailRejected`