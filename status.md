# UI/UX Improvements — Implementation Status Tracker

**Branch:** `qa`  
**Design Spec:** [`desing.md`](file:///home/shunya/Projects/uniqmaleoveradmin/desing.md)  
**Detailed Review & Wireframes:** [`docs/UI_IMPROVEMENT_REVIEW.md`](file:///home/shunya/Projects/uniqmaleoveradmin/docs/UI_IMPROVEMENT_REVIEW.md)  
**Reference Screenshots:** [`screens/`](file:///home/shunya/Projects/uniqmaleoveradmin/screens) (`360dp × 718dp` Vivo 1811)  
**Last Updated:** 2026-12-01

---

## Overall Progress

| Category | Total | Done | In Progress | Pending |
|---|---:|---:|---:|---:|
| **Global / Navigation** | 3 | 3 | 0 | 0 |
| **P0 — Critical Layout & Data Bugs** | 5 | 5 | 0 | 0 |
| **P1 — High-Impact UX & Hierarchy** | 6 | 6 | 0 | 0 |
| **P2 — Polish & Consistency** | 6 | 6 | 0 | 0 |
| **Total** | **20** | **20** | **0** | **0** |

> **Backend Impact:** All 20 items are **Frontend-only** (`presentation/` & `navigation/`), except `UI-08` (double `+91` in WhatsApp number), which can be fixed in frontend display/input sanitization with an optional seed-default cleanup in `SettingsRepositoryImpl`.

---

## Global / Cross-Screen System Fixes

| ID | Task | Screens | Backend Change? | Status |
|---|---|---|---|---|
| **UI-01** | Fix **Bottom Navigation Bar mid-word wrapping** (`Dashbo/ard`, `Appoin/tments`, `Service/s`, `Remind/ers`, `Setting/s`) by consolidating to 5 tabs or compact 1-line labels (`maxLines = 1, softWrap = false`) | All main tabs (`02`–`10`) | No | `[x] Done` |
| **UI-02** | Standardize **Top Header** across all main tabs (light `#FBF5F7` background, Serif `#8E294D` title, concise subtitle — replace heavy solid Burgundy `TopAppBar` on Services, Reminders, Settings, and Sans-Serif on Clients) | `02`, `03`, `04`, `05`, `06`, `07` | No | `[x] Done` |
| **UI-03** | Add **`88dp` bottom content padding** on scrollable lists/grids so FABs never cover cards | `02`, `03`, `04` | No | `[x] Done` |

---

## P0 — Critical Layout & Data Display Bugs

| ID | Screen | Issue & Fix | Backend Change? | Status |
|---|---|---|---|---|
| **UI-04** | **Dashboard** ([`02_dashboard.png`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/02_dashboard.png)) | Fix **KPI card text/icon overlap** (`Scheduled Volume`, `Collected Revenue`, `Outstanding Due` collide with right-side icons on `360dp` width — stack icon above or use compact labels) | No | `[x] Done` |
| **UI-05** | **Dashboard** ([`02_dashboard.png`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/02_dashboard.png)) | Fix **FAB covering `Cancelled` KPI card** and clipping `Completed` (combine `Booked / Completed / Cancelled` into one compact summary card) | No | `[x] Done` |
| **UI-06** | **Appointments** ([`03_appointments.png`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/03_appointments.png)) | Fix **right-edge tab clipping** (`Cancelled` cut off as `Canc` — use `ScrollableTabRow` or compact `FilterChip` row) | No | `[x] Done` |
| **UI-07** | **Settings — Ops** ([`09_settings_security_ops.png`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/09_settings_security_ops.png)) | Fix **`60 min` chip wrapping** onto 2 lines in Slot Duration (`maxLines = 1, softWrap = false` or `15m / 30m / 45m / 60m`) | No | `[x] Done` |
| **UI-08** | **Settings — Comms** ([`10_settings_comms_ops.png`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/10_settings_comms_ops.png)) | Fix **double `+91` prefix** in WhatsApp Contact Number (`+91 919876543210` → `+91 9876543210` by stripping leading `91` on display/input) | Optional (frontend-only works; seed cleanup optional) | `[x] Done` |

---

## P1 — High-Impact UX & Information Hierarchy

| ID | Screen | Improvement | Backend Change? | Status |
|---|---|---|---|---|
| **UI-09** | **PIN Lock** ([`01_pin_lock.png`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/01_pin_lock.png)) | Add **`16dp+` bottom padding** above system nav bar, reduce middle dead-zone, increase empty PIN dot contrast, and reserve `24dp` error/lockout slot | No | `[x] Done` |
| **UI-10** | **Dashboard** ([`02_dashboard.png`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/02_dashboard.png)) | Make **`Today's Live Schedule` visible above the fold** by compacting Backup Banner into a single-line `48dp` strip with local shield/backup icon | No | `[x] Done` |
| **UI-11** | **Dashboard** ([`02_dashboard.png`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/02_dashboard.png)) | Format raw ISO date `2026-12-01` → human-readable `Tue, 01 Dec 2026` | No | `[x] Done` |
| **UI-12** | **Appointments** ([`03_appointments.png`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/03_appointments.png)) | Smart empty state: show **`+ Book Appointment`** CTA when DB has 0 appointments; show `Clear Filters` only when search/filter is active | No | `[x] Done` |
| **UI-13** | **Settings** ([`07`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/07_settings.png)–[`10`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/10_settings_comms_ops.png)) | Convert long stacked Settings into **collapsible accordion cards** so `Security`, `WhatsApp & UPI`, and `Backup` are reachable without 5 screens of scrolling | No | `[x] Done` |
| **UI-14** | **Settings — Branding** ([`07_settings.png`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/07_settings.png)) | Fix **Wallpaper preview overlap** (move placeholder/change action to top-right `"Change Wallpaper"` pill; keep preview label clean at bottom) | No | `[x] Done` |

---

## P2 — Polish, Copy & Discoverability

| ID | Screen | Improvement | Backend Change? | Status |
|---|---|---|---|---|
| **UI-15** | **Services** ([`04_services.png`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/04_services.png)) | Compact empty image placeholders (`84dp` height) so 6 cards fit cleanly, replace button-like price border with clean bold price + edit icon, and add search bar | No | `[x] Done` |
| **UI-16** | **Clients** ([`05_clients.png`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/05_clients.png)) | Match Serif display header font, add `+ Book First Visit` CTA in empty state, and add client filter chips (`All`, `Repeat (2+)`, `₹1,000+`) | No | `[x] Done` |
| **UI-17** | **Reminders** ([`06_reminders.png`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/06_reminders.png)) | Add quick link/card to **Edit WhatsApp Template** and a `+ Book for Tomorrow` CTA when tomorrow's queue is empty | No | `[x] Done` |
| **UI-18** | **Settings — Security** ([`09_settings_security_ops.png`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/09_settings_security_ops.png)) | Replace developer jargon (`"Protected with PBKDF2 & Android Keystore"`) with plain copy (`"4-digit owner passcode active"`) | No | `[x] Done` |
| **UI-19** | **Settings** ([`09`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/09_settings_security_ops.png)–[`10`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/10_settings_comms_ops.png)) | Replace raw OS emojis (`🔒`, `💬`, `💳`, `🔔`, `📦`) in section headers with consistent Material vector icons | No | `[x] Done` |
| **UI-20** | **Remaining Screens** ([`11`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/11_settings_template_preview.png)–[`14`](file:///home/shunya/Projects/uniqmaleoveradmin/screens/14_book_appointment.png)) | Review Reminder Template preview & Booking Sheet screenshots and log any additional polish items (fixed `Reset Default` wrapping; logged Booking Sheet polish in Part 3) | No | `[x] Done` |

---

## Verification Checklist (Per Fix Batch)

- [x] `./gradlew detekt` passes with 0 issues
- [x] `./gradlew testDebugUnitTest` passes 100% green
- [x] `./gradlew assembleDebug` builds cleanly
- [x] Verified on `360dp` physical device (`adb -s 6d176c27`) with updated screenshots in `screens/`
