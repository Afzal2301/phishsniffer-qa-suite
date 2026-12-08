# Bug log: PhishSniffer v2.0

Found while testing the live app at https://phishsniffer.onrender.com (December 2026).

| ID | Severity | Title | Status |
|----|----------|-------|--------|
| BUG-001 | Medium | Real domain flagged as typosquatting (false positive) | Observed on live app |
| BUG-002 | Low | Guest scan report disappears on page refresh | To verify on live app |
| BUG-003 | Low | Wrong file type from the file picker is only rejected after a full scan, with a vague message | To verify on live app (TC-07 covers it) |
| BUG-004 | Medium | Login messages reveal whether a username exists | Confirmed (TC-04 and TC-04b show both messages) |

---

## BUG-001: Real domain flagged as typosquatting
- **Severity:** Medium (wrong verdict, can mislead an analyst)
- **Steps:** Open /scan, upload `src/test/resources/testdata/latimes-link.eml` (contains only a link to https://www.latimes.com/), click Analyse Now.
- **Expected:** latimes.com is not reported as a typosquat.
- **Actual:** the report says the brand "time" is embedded in the non-brand domain "latimes.com".
- **Likely cause:** the brand check seems to match plain text, so a short brand name matches any domain that happens to contain those letters.
- **Evidence:** _add screenshot of the report_

## BUG-002: Guest scan report disappears on page refresh
- **Severity:** Low
- **Steps:** Without logging in, scan an .eml file. On the report page, press F5.
- **Expected:** the report stays, or the user is told that the report is only saved for signed-in users.
- **Actual (from the frontend code):** the page shows "Result not found." because guest results are kept only in memory. The scan page says "No account needed", so this can surprise users.
- **Evidence:** _add screenshot after confirming_

## BUG-003: Wrong file type is rejected late with a vague message
- **Severity:** Low
- **Steps:** Open /scan, choose a `.txt` file through the file picker (drag and drop is checked, the picker is not), click Analyse Now.
- **Expected:** "Only .eml files are accepted" straight away, as with drag and drop.
- **Actual:** the full loading screen runs, then a generic "Scan failed" message appears.
- **Evidence:** _add screenshot after confirming_

## BUG-004: Login messages reveal whether a username exists
- **Severity:** Medium (security: username enumeration)
- **Steps:** Try to log in with an unknown username, then with a real username and a wrong password.
- **Expected:** the same message in both cases, for example "Invalid username or password".
- **Actual:** "Username not found" for the first, "Incorrect password" for the second, so an attacker can find which usernames exist.
- **Evidence:** automated tests `unknownUsernameShowsError` and `wrongPasswordShowsError`
