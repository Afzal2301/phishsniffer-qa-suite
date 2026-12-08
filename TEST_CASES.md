# Test cases: PhishSniffer

| ID | Area | Test case | Expected result | Status |
|----|------|-----------|-----------------|--------|
| TC-00 | Home | Click "Start Investigating" | Scan page opens | Automated |
| TC-01 | Register | Register with new valid details | Account created, dashboard opens | Automated |
| TC-01b | Register | Register with an invalid email | "Enter a valid email address" | Automated |
| TC-01c | Register | Register with a 5-character password | "Password must be at least 6 characters" | Automated |
| TC-02 | Register | Register with a username that already exists | "Username already taken", no new account | Automated |
| TC-03 | Login | Login with correct details | Dashboard opens, user is signed in | Automated |
| TC-04 | Login | Login with a wrong password | "Incorrect password", stays on login | Automated |
| TC-04b | Login | Login with an unknown username | "Username not found", stays on login | Automated |
| TC-05 | Login | Login with empty fields | "Enter your username" | Automated |
| TC-06 | Scan | Upload a valid .eml file (no login) | Report with risk score 0-100, verdict and AI narrative | Automated |
| TC-07 | Scan | Upload a file that is not .eml | Rejected with an error message | Automated |
| TC-08 | Dashboard | Scan while logged in, then open dashboard/history | New scan appears in the list | Planned |
| TC-09 | Login | Sign out and confirm | Back to the logged-out home page | Automated |
| TC-10 | Scan | Scan `latimes-link.eml` (link to latimes.com) | Link should NOT be flagged as typosquatting | Manual (fails, see BUG-001) |
| TC-11 | Scan | Scan a URL on the "URL SCAN" tab | Report opens | Planned |
| TC-12 | Export | Export a report as JSON/PDF/HTML (logged in) | File downloads | Planned |
