# Changelog

## 13.5.2 (7496)

- Switched Monet Colorful Mode refinement from CIE LAB to Material 3 HCT to eliminate purple/indigo hue shift and match a deep midnight-navy Material 3 Dark palette (`#0A1421`–`#0C1622` base, `#132234`–`#182A3E` cards, `#223A54`–`#284361` pills/containers, `#8CB8E8`–`#9CC5F0` accents).
- Applied the same Colorful Mode Monet container/accent colors to non-premium profiles in `ProfileActivity` and `ProfileActionsView`.

## 13.5.1 (7495)

- Restored vibrant Colorful Mode chroma boost and dark/light surface tinting for `surface`, `surfaceContainer*`, `primaryContainer`, `secondaryContainer`, floating toolbar, and active navigation bar pill tokens so Monet palettes look rich instead of muted slate.

## 13.5.0 (7494)

- Synced with upstream `exteraSquad/exteraGram` `13.5.0` (341 upstream commits, including semantic Monet themes, `tlgen` migration, and CI runner hardening).
- Preserved all custom fork changes: `ProfileActivity` / `SharedMediaLayout` / `ProfileUiHelper` scroll-reset fixes, "Ban from the group" bar restoration, Groups in common fixes, Colorful Mode toggle, `.custom` side-by-side debug package, and persistent GitHub Releases CI signing.

## 13.2.6 (7307)

- Hardened group/channel `ProfileActivity` and `SharedMediaLayout` scroll preservation so returning from a nested fragment (such as a member's profile) keeps the exact `RecyclerListView` scroll position and collapsed header offset across transitions, re-measures, and background list updates.

## 13.2.5 (7306)

- Restored the sticky "Ban from the group" bar when opening a member's profile from a group (Members tab, member search, Manage Group members list, or group chat) where you have admin ban permissions.
- Updated the GitHub Release APK filename to include the app version number (`exteraGram-<version>-full-arm64-v8a.apk`) instead of only the date.

## 13.2.4 (7305)

- Fixed the group profile Members tab snapping/resetting back to the top with the header expanded when pressing Back from a member's profile.

## 13.2.3 (7304)

- Removed the "Create Group with <Name>" row from the Groups in common screen.
- Fixed overlapping header text ("Groups" colliding with the user's name) on the Groups in common screen.
- Added bottom padding/inset to the Groups in common list so the last group scrolls cleanly above the sticky "Ban from the group" bar.
